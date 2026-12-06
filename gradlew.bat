@echo off
set APP_HOME=%~dp0
java -Xmx64m -Xms64m -jar "%APP_HOME%gradle\wrapper\gradle-wrapper.jar" %*
