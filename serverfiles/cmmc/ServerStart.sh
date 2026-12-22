#!/usr/bin/env sh

# Read the settings.
. ./settings.sh

# Remove the GroovyScript cache so scripts are recompiled cleanly.
rm -rf cache/groovy

# Start the server.
start_server() {
    java -server -Xms${MIN_RAM} -Xmx${MAX_RAM} ${JAVA_PARAMETERS} @libraries/com/cleanroommc/cleanroom/${CLEANROOM_VERSION}/unix_args.txt nogui "$@"
}

echo "Starting GregTech Expert Server (Cleanroom for Java 25-26)..."
start_server
