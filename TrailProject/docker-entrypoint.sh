#!/bin/sh
set -eu

# Render supplies a PostgreSQL connection URI. JDBC expects a JDBC URL.
case "${DATABASE_URL:-}" in
  postgresql://*|postgres://*)
    address="${DATABASE_URL#*://}"
    address="${address#*@}"
    export DATABASE_URL="jdbc:postgresql://$address"
    ;;
esac

exec java -jar /app/app.jar
