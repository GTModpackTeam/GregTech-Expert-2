@echo off

call settings.bat

if exist cache\groovy rmdir /s /q cache\groovy

:start_server
echo Starting GregTech Expert Server (Cleanroom for Java 25-26)...
java -server -Xms%MIN_RAM% -Xmx%MAX_RAM% %JAVA_PARAMETERS% @libraries/com/cleanroommc/cleanroom/${CLEANROOM_VERSION}/unix_args.txt nogui "$@"
pause
exit /B

goto start_server
