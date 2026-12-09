#!/usr/bin/env bash
# Starts the Spring Boot backend on :8080 with a JDWP debug agent on :5005
# (attach with the IntelliJ run configuration "Attach to backend :5005").
set -euo pipefail
cd "$(dirname "$0")/../backend"
exec ./mvnw spring-boot:run \
  -Dspring-boot.run.jvmArguments="-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=*:5005"
