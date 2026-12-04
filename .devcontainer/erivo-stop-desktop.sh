#!/usr/bin/env bash
set -euo pipefail
pkill -f "websockify.*6080" || true
tigervncserver -kill :1 >/dev/null 2>&1 || true
echo "ERIVO Desktop stopped."
