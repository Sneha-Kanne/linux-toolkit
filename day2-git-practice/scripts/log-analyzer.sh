#!/bin/bash
set -euo pipefail

LOG="${1:-app.log}"
REPORT="$(dirname "$LOG")/error-report.txt"

if [ ! -f "$LOG" ]; then
    echo "Log file not found: $LOG"
    exit 1
fi

grep -i "error" "$LOG" | sort | uniq -c | sort -rn | head -5 > "$REPORT" || true
echo "Report saved to $REPORT"
cat "$REPORT"
