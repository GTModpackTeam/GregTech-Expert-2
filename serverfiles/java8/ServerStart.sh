#!/usr/bin/env sh

# Read the settings.
. ./settings.sh

# Remove the GroovyScript cache so scripts are recompiled cleanly.
rm -rf cache/groovy

# Start the server.
start_server() {
    java -server -Xms${MIN_RAM} -Xmx${MAX_RAM} -XX:MaxMetaspaceSize=${Max_MetaspaceSize} ${JAVA_PARAMETERS} -jar ${SERVER_JAR} nogui
}

echo "Starting Starting GregTech Expert Server..."
start_server
