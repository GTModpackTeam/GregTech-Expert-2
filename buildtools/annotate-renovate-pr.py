#!/usr/bin/env python3
# Rewrite a Renovate PR's numeric dependency table into a rich mod table.
#
# manifest.json stores only numeric projectIDs, so Renovate's PR tables can
# only show IDs. This script parses the numeric table, resolves each mod via
# api.curse.tools, and replaces it with | Mod (linked) | old -> new version |.
# Idempotent; also deletes legacy "<!-- renovate-mod-names -->" comments.
#
# Usage (GH_TOKEN must be set; in CI it is github.token):
#   uv run --directory ./buildtools python ./annotate-renovate-pr.py \
#       --repo OWNER/REPO --pr 54 [--dry-run]

import argparse
import os
import re
import sys
import time

import requests

GITHUB_API = "https://api.github.com"
CURSE_TOOLS_API = "https://api.curse.tools"
USER_AGENT = "GTE2-renovate-annotate/1.0"
LEGACY_COMMENT_MARKER = "<!-- renovate-mod-names -->"

# | 1064321 | major | `8406201` -> `9828820` |
NUMERIC_ROW_RE = re.compile(r"^\s*\|\s*(\d{2,9})\s*\|.*`(\d+)`.*`(\d+)`.*\|\s*$")
TABLE_HEADER_RE = re.compile(r"^\|\s*Package\s*\|")
TABLE_ROW_RE = re.compile(r"^\s*\|")
SEPARATOR_ROW_RE = re.compile(r"^\s*\|[\s:|-]*\|\s*$")

# Version extraction: strip .jar/"!" prefix, remove standalone MC-version
# tokens (1.12 / 1.12.x / mc1.12.x) and trailing "+buildhash" metadata, then
# take the last version-like token.
MC_VERSION_TOKEN_RE = re.compile(r"(^|[^0-9A-Za-z])(mc)?1\.12(\.[0-9]+)?([-_+.]|$)")
BUILD_HASH_RE = re.compile(r"\+[0-9A-Za-z]+$")
VERSION_TOKEN_RE = re.compile(r"(?<![A-Za-z0-9.])\d+(?:\.\d+)*(?:-[0-9A-Za-z.]+)*")
BARE_MC_VERSION_RE = re.compile(r"1\.12(\.[0-9]+)?")


def request(method, url, *, token=None, retries=3, **kwargs):
    """HTTP request with retries on transient failures; returns the Response."""
    headers = {"User-Agent": USER_AGENT, "Accept": "application/vnd.github+json"}
    if token:
        headers["Authorization"] = f"Bearer {token}"
    headers.update(kwargs.pop("headers", {}))
    last_error = None
    for attempt in range(1, retries + 1):
        resp = None
        try:
            resp = requests.request(method, url, headers=headers, timeout=30, **kwargs)
        except (requests.ConnectionError, requests.Timeout) as exc:
            last_error = exc
        if resp is not None:
            # Retry on server errors and rate limits; surface other 4xx as-is.
            if resp.status_code < 500 and resp.status_code != 429:
                resp.raise_for_status()
                return resp
            last_error = requests.HTTPError(f"HTTP {resp.status_code}", response=resp)
        if attempt < retries:
            time.sleep(2 ** (attempt - 1))
    raise RuntimeError(f"{method} {url} failed after {retries} attempts") from last_error


def extract_version(filename):
    """Extract a human-readable version from a CurseForge filename.

    Falls back to the cleaned filename when nothing version-like is found.
    """
    s = filename
    if s.endswith(".jar"):
        s = s[:-4]
    if s.startswith("!"):
        s = s[1:]
    s = BUILD_HASH_RE.sub("", s)
    s = MC_VERSION_TOKEN_RE.sub(r"\1\4", s)
    matches = VERSION_TOKEN_RE.findall(s)
    version = matches[-1] if matches else ""
    if not version or BARE_MC_VERSION_RE.fullmatch(version):
        version = s
    return version


def parse_numeric_rows(body):
    """Return the numeric dependency-table rows, in order, de-duplicated."""
    rows = []
    seen = set()
    for line in body.splitlines():
        m = NUMERIC_ROW_RE.match(line)
        if not m:
            continue
        key = (m.group(1), m.group(2), m.group(3))
        if key in seen:
            continue
        seen.add(key)
        rows.append({"project_id": m.group(1), "old_file_id": m.group(2), "new_file_id": m.group(3)})
    return rows


def resolve_mod(project_id, old_file_id, new_file_id):
    """Return (name, slug, old_filename, new_filename); any may be empty.

    One call for name/slug/new version (new fileID matched inside
    latestFilesIndexes), one for the old version (old files are not in
    latestFilesIndexes). Failures are non-fatal: unresolvable rows keep
    their numeric ID.
    """
    name = slug = old_filename = new_filename = ""
    try:
        data = request("GET", f"{CURSE_TOOLS_API}/v1/mods/{project_id}").json().get("data") or {}
        name = data.get("name") or ""
        slug = data.get("slug") or ""
        for entry in data.get("latestFilesIndexes") or []:
            if str(entry.get("fileId")) == new_file_id:
                new_filename = entry.get("filename") or ""
                break
    except (requests.RequestException, RuntimeError, ValueError):
        pass
    try:
        data = request("GET", f"{CURSE_TOOLS_API}/v1/mods/{project_id}/files/{old_file_id}").json().get("data") or {}
        old_filename = data.get("fileName") or ""
    except (requests.RequestException, RuntimeError, ValueError):
        pass
    return name, slug, old_filename, new_filename


def resolve_rows(rows):
    """Resolve each numeric row to a display label and version string."""
    resolved = []
    for row in rows:
        name, slug, old_filename, new_filename = resolve_mod(
            row["project_id"], row["old_file_id"], row["new_file_id"]
        )
        if not name and not old_filename and not new_filename:
            resolved.append({"row": row, "label": row["project_id"], "version": "-", "resolved": False})
            continue
        if slug:
            label = f"[{name}](https://www.curseforge.com/minecraft/mc-mods/{slug})"
        else:
            label = name
        if not label:
            label = row["project_id"]
        old_version = extract_version(old_filename) if old_filename else ""
        new_version = extract_version(new_filename) if new_filename else ""
        if old_version and new_version:
            version = f"{old_version} → {new_version}"
        elif new_version:
            version = new_version
        elif old_version:
            version = old_version
        else:
            version = "-"
        resolved.append({"row": row, "label": label, "version": version, "resolved": True})
    return resolved


def find_table(lines):
    """Return (header_index, row_indices) of the first dependency table, or None."""
    for i, line in enumerate(lines):
        if TABLE_HEADER_RE.match(line):
            row_idxs = []
            j = i + 1
            while j < len(lines) and TABLE_ROW_RE.match(lines[j]):
                row_idxs.append(j)
                j += 1
            return i, row_idxs
    return None


def build_rich_table(resolved):
    """Build the 2-column rich table for a pure-numeric dependency table."""
    lines = ["| Mod | Version |", "|---|---|"]
    for entry in resolved:
        lines.append(f"| {entry['label']} | {entry['version']} |")
    return "\n".join(lines)


def rewrite_in_place(lines, numeric_idxs, resolved):
    """Mixed table: replace numeric rows in place, keep the 3-column layout."""
    by_key = {
        (e["row"]["project_id"], e["row"]["old_file_id"], e["row"]["new_file_id"]): e
        for e in resolved
    }
    out = list(lines)
    for idx in numeric_idxs:
        m = NUMERIC_ROW_RE.match(lines[idx])
        entry = by_key.get((m.group(1), m.group(2), m.group(3)))
        if entry is None:
            continue
        cells = [c.strip() for c in lines[idx].split("|")]
        update = cells[2] if len(cells) > 2 else ""
        out[idx] = f"| {entry['label']} | {update} | {entry['version']} |"
    return "\n".join(out)


def rewrite_body(body, resolved):
    """Replace the numeric dependency table; return (new_body, note)."""
    lines = body.splitlines()
    table = find_table(lines)
    if table is None:
        return body, "no dependency table found"
    header_idx, row_idxs = table

    numeric_idxs = []
    other_idxs = []
    for idx in row_idxs:
        line = lines[idx]
        if NUMERIC_ROW_RE.match(line):
            numeric_idxs.append(idx)
        elif not SEPARATOR_ROW_RE.match(line):
            other_idxs.append(idx)

    if not numeric_idxs:
        return body, "no numeric rows in the dependency table"

    if other_idxs:
        # Mixed table: replace numeric rows in place, keep named rows.
        return rewrite_in_place(lines, numeric_idxs, resolved), "mixed table; replaced numeric rows in place"

    # Pure numeric table: replace the whole table with the rich 2-column table.
    new_table = build_rich_table(resolved)
    out = lines[:header_idx] + new_table.splitlines() + lines[row_idxs[-1] + 1:]
    return "\n".join(out), "replaced the dependency table"


def delete_legacy_comments(repo, pr_number, token):
    """Delete legacy "<!-- renovate-mod-names -->" comments from the old approach."""
    deleted = 0
    page = 1
    while True:
        comments = request(
            "GET",
            f"{GITHUB_API}/repos/{repo}/issues/{pr_number}/comments",
            token=token,
            params={"per_page": 100, "page": page},
        ).json()
        if not comments:
            break
        for comment in comments:
            if (comment.get("body") or "").startswith(LEGACY_COMMENT_MARKER):
                request("DELETE", f"{GITHUB_API}/repos/{repo}/issues/comments/{comment['id']}", token=token)
                print(f"Deleted legacy mod-names comment {comment['id']}")
                deleted += 1
        if len(comments) < 100:
            break
        page += 1
    return deleted


def main():
    parser = argparse.ArgumentParser(
        description="Rewrite a Renovate PR's numeric dependency table into a rich mod table."
    )
    parser.add_argument("--repo", required=True, help="Repository as OWNER/REPO")
    parser.add_argument("--pr", required=True, type=int, help="Pull request number")
    parser.add_argument("--dry-run", action="store_true", help="Print the result without changing the PR")
    args = parser.parse_args()

    token = os.environ.get("GH_TOKEN")
    if not token:
        sys.exit("GH_TOKEN is not set")

    pr = request("GET", f"{GITHUB_API}/repos/{args.repo}/pulls/{args.pr}", token=token).json()
    body = pr.get("body") or ""

    rows = parse_numeric_rows(body)
    if not rows:
        print("No numeric dependency table in PR body; nothing to rewrite.")
    else:
        resolved = resolve_rows(rows)
        new_body, note = rewrite_body(body, resolved)
        if new_body == body:
            print(f"Body unchanged ({note}); nothing to do.")
        elif args.dry_run:
            print(f"Dry run: {note} for PR #{args.pr}")
            print()
            print(new_body)
        else:
            request("PATCH", f"{GITHUB_API}/repos/{args.repo}/pulls/{args.pr}", token=token, json={"body": new_body})
            print(f"Rewrote the dependency table on PR #{args.pr} ({note})")

    if args.dry_run:
        print("\nDry run: skipping legacy comment cleanup.")
        return
    delete_legacy_comments(args.repo, args.pr, token)


if __name__ == "__main__":
    main()