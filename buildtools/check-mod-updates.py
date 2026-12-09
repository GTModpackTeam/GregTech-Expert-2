#!/usr/bin/env python3
# Check manifest.json against the latest CurseForge files for 1.12.2 and
# report outdated mods as a GitHub issue (optionally applying safe updates).
#
# A mod is outdated when its manifest fileID is not the newest 1.12.2 file.
# Updates are applied only when safe: the latest file is a release and the
# major version does not increase. Major bumps, betas and alphas are listed
# in the issue for manual review.
#
# Usage:
#   uv run --directory ./buildtools python ./check-mod-updates.py \
#       --repo OWNER/REPO [--dry-run]
#
# GH_TOKEN must be set (in CI it is github.token). The script never modifies
# manifest.json; it only reports outdated mods via a GitHub issue.

import argparse
import datetime
import json
import os
import re
import sys
import time
from pathlib import Path

import requests

CURSE_TOOLS_API = "https://api.curse.tools"
GITHUB_API = "https://api.github.com"
USER_AGENT = "GTE2-mod-update-check/1.0"
GAME_VERSION = "1.12.2"
RELEASE_TYPE = {1: "release", 2: "beta", 3: "alpha"}
MANIFEST_PATH = Path(__file__).resolve().parent.parent / "manifest.json"

# Version extraction (shared logic with annotate-renovate-pr.py): strip the
# .jar suffix and "!" prefix, remove standalone MC-version tokens and
# trailing "+buildhash" metadata, then take the last version-like token.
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
            if resp.status_code < 500 and resp.status_code != 429:
                resp.raise_for_status()
                return resp
            last_error = requests.HTTPError(f"HTTP {resp.status_code}", response=resp)
        if attempt < retries:
            time.sleep(2 ** (attempt - 1))
    raise RuntimeError(f"{method} {url} failed after {retries} attempts") from last_error


def extract_version(filename):
    """Extract a human-readable version from a CurseForge filename."""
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


def major_of(version):
    m = re.match(r"^(\d+)", version or "")
    return int(m.group(1)) if m else None


def curse_url(result):
    """CurseForge page URL; /mc-mods/{projectID} 404s, so slugs are required."""
    if result["slug"]:
        return f"https://www.curseforge.com/minecraft/mc-mods/{result['slug']}"
    return f"https://www.curseforge.com/minecraft/mc-mods/search?q={result['project_id']}"


def check_mod(entry):
    """Return a dict describing one manifest entry's update status."""
    pid, cur_file = entry["projectID"], entry["fileID"]
    result = {
        "project_id": pid,
        "cur_file": cur_file,
        "name": str(pid),
        "slug": "",
        "status": "unknown",
        "cur_version": "",
        "latest_file": None,
        "latest_version": "",
        "release_type": "",
        "major_bump": False,
    }
    try:
        data = request("GET", f"{CURSE_TOOLS_API}/v1/mods/{pid}").json().get("data") or {}
    except (requests.RequestException, RuntimeError, ValueError):
        result["status"] = "error"
        return result
    result["name"] = data.get("name") or str(pid)
    result["slug"] = data.get("slug") or ""
    index = [e for e in data.get("latestFilesIndexes") or [] if e.get("gameVersion") == GAME_VERSION]
    if not index:
        result["status"] = "no-1.12.2-file"
        return result
    latest = index[0]  # latestFilesIndexes is ordered newest first
    if str(latest.get("fileId")) == str(cur_file):
        result["status"] = "up-to-date"
        return result
    result["latest_file"] = latest["fileId"]
    result["latest_version"] = extract_version(latest.get("filename") or "")
    result["release_type"] = RELEASE_TYPE.get(latest.get("releaseType"), "unknown")
    try:
        cur_data = request("GET", f"{CURSE_TOOLS_API}/v1/mods/{pid}/files/{cur_file}").json().get("data") or {}
        result["cur_version"] = extract_version(cur_data.get("fileName") or "")
    except (requests.RequestException, RuntimeError, ValueError):
        pass
    cur_major, lat_major = major_of(result["cur_version"]), major_of(result["latest_version"])
    result["major_bump"] = cur_major is not None and lat_major is not None and lat_major > cur_major
    result["status"] = "outdated"
    return result


def classify(results):
    """Split check results into (updatable, needs_review) lists."""
    updatable, review = [], []
    for r in results:
        if r["status"] != "outdated":
            continue
        if r["release_type"] == "release" and not r["major_bump"]:
            updatable.append(r)
        else:
            review.append(r)
    return updatable, review


def build_issue_body(results, updatable, review):
    """Build the Markdown issue body listing outdated mods."""
    outdated = updatable + review
    lines = [
        f"## Mod updates for {GAME_VERSION}",
        "",
        f"Checked {len(results)} mods against the latest CurseForge files.",
        f"**{len(updatable)} safe updates** (release, no major bump), "
        f"**{len(review)} need review** (major bump, beta or alpha).",
        "",
    ]
    if updatable:
        lines += ["### Safe updates", "", "| Mod | Version | fileID |", "|---|---|---|"]
        for r in sorted(updatable, key=lambda x: x["name"].lower()):
            lines.append(
                f"| [{r['name']}]({curse_url(r)}) "
                f"| {r['cur_version']} → {r['latest_version']} "
                f"| `{r['cur_file']}` → `{r['latest_file']}` |"
            )
        lines.append("")
    if review:
        lines += ["### Needs review", "", "| Mod | Version | fileID | Why |", "|---|---|---|---|"]
        for r in sorted(review, key=lambda x: x["name"].lower()):
            reasons = []
            if r["major_bump"]:
                reasons.append("major version bump")
            if r["release_type"] in ("beta", "alpha"):
                reasons.append(f"{r['release_type']} release")
            lines.append(
                f"| [{r['name']}]({curse_url(r)}) "
                f"| {r['cur_version']} → {r['latest_version']} "
                f"| `{r['cur_file']}` → `{r['latest_file']}` "
                f"| {', '.join(reasons)} |"
            )
        lines.append("")
    errors = [r for r in results if r["status"] in ("error", "no-1.12.2-file", "unknown")]
    if errors:
        lines += ["### Unresolved", ""]
        for r in errors:
            lines.append(f"- {r['name']} ({r['project_id']}): {r['status']}")
        lines.append("")
    lines += [
        "---",
        f"_Generated {datetime.date.today().isoformat()} by `buildtools/check-mod-updates.py`._",
    ]
    return "\n".join(lines)


def open_issue(repo, title, body, token):
    """Open (or update) the mod-update issue; returns its HTML URL."""
    # Reuse an open issue with the same title instead of duplicating.
    existing = request(
        "GET",
        f"{GITHUB_API}/repos/{repo}/issues",
        token=token,
        params={"state": "open", "per_page": 100},
    ).json()
    for issue in existing:
        if issue.get("title") == title and "pull_request" not in issue:
            request("PATCH", f"{GITHUB_API}/repos/{repo}/issues/{issue['number']}", token=token, json={"body": body})
            print(f"Updated existing issue #{issue['number']}")
            return issue["html_url"]
    issue = request("POST", f"{GITHUB_API}/repos/{repo}/issues", token=token, json={"title": title, "body": body}).json()
    print(f"Opened issue #{issue['number']}")
    return issue["html_url"]


def main():
    parser = argparse.ArgumentParser(
        description="Check manifest.json for outdated CurseForge mods and report via a GitHub issue."
    )
    parser.add_argument("--repo", required=True, help="Repository as OWNER/REPO")
    parser.add_argument("--dry-run", action="store_true", help="Print the issue body without opening an issue")
    args = parser.parse_args()

    token = os.environ.get("GH_TOKEN")
    if not token:
        sys.exit("GH_TOKEN is not set")

    with open(MANIFEST_PATH, encoding="utf-8") as f:
        manifest = json.load(f)

    results = [check_mod(entry) for entry in manifest["files"]]
    updatable, review = classify(results)
    print(f"Checked {len(results)} mods: {len(updatable)} safe updates, {len(review)} need review")

    title = f"Mod updates for {GAME_VERSION} ({datetime.date.today().isoformat()})"
    body = build_issue_body(results, updatable, review)

    if args.dry_run:
        print()
        print(body)
        return

    url = open_issue(args.repo, title, body, token)
    print(url)


if __name__ == "__main__":
    main()
