#!/usr/bin/env bash
set -euo pipefail

# Authorize all invoices in the date range through the V2 endpoint.
#
# Usage:
#   ROQUI_API_KEY=api_xxx ./authorize.sh 2026-12-01 2026-12-09
#
# Optional:
#   ROQUI_BASE_URL  API base URL (default: http://localhost:8080)

BASE_URL="${ROQUI_BASE_URL:-http://localhost:8080}"
API_KEY="${ROQUI_API_KEY:?ROQUI_API_KEY environment variable is required}"
START_DATE="${1:?Start date is required (YYYY-MM-DD)}"
END_DATE="${2:?End date is required (YYYY-MM-DD)}"

http --check-status --ignore-stdin POST \
  "${BASE_URL}/roqui/v2/invoice/authorize/dates/${START_DATE}/${END_DATE}" \
  "X-API-KEY: ${API_KEY}"
