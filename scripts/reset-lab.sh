#!/usr/bin/env bash
# Resets the lab DATA to its original state (code is not touched).
# Drops every table, then the next backend start re-runs all Liquibase changesets (schema + seed data).
set -euo pipefail
cd "$(dirname "$0")/.."

docker compose up -d --wait postgres
docker compose exec -T postgres psql -U archlab -d archlab -v ON_ERROR_STOP=1 \
  -c "DROP SCHEMA public CASCADE; CREATE SCHEMA public AUTHORIZATION archlab;"

echo
echo "Database emptied. Restart the backend now so Liquibase recreates the schema and seed data:"
echo "  (stop the running backend, then)  ./scripts/backend.sh"
