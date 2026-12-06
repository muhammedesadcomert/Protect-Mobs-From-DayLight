#!/bin/sh
# Minimal Gradle wrapper launcher; run `gradle wrapper` locally if gradle-wrapper.jar is not present.
APP_HOME=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
exec java -Xmx64m -Xms64m -jar "$APP_HOME/gradle/wrapper/gradle-wrapper.jar" "$@"
