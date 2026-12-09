#!/usr/bin/env bash
# Opens an interactive psql session on the lab database. Extra args are passed to psql, e.g.
#   ./scripts/psql.sh -c "select * from lab001_user_profile"
set -euo pipefail
cd "$(dirname "$0")/.."
tty_flag=$([ -t 0 ] && echo "" || echo "-T")
exec docker compose exec $tty_flag postgres psql -U archlab -d archlab "$@"
