#!/usr/bin/env bash
set -euo pipefail

DISPLAY_NUM=":1"
VNC_PORT="5901"
NOVNC_PORT="6080"
GEOMETRY="${ERIVO_DESKTOP_SIZE:-1280x800}"
DEPTH="${ERIVO_DESKTOP_DEPTH:-24}"

command -v tigervncserver >/dev/null 2>&1 || { echo "TigerVNC is missing." >&2; exit 1; }
command -v websockify >/dev/null 2>&1 || { echo "websockify is missing." >&2; exit 1; }

if pgrep -af "Xtigervnc :1" >/dev/null 2>&1; then
  echo "VNC desktop already running on :1."
else
  tigervncserver "$DISPLAY_NUM" -localhost yes -SecurityTypes None -geometry "$GEOMETRY" -depth "$DEPTH"
fi

echo
echo "Open the PRIVATE forwarded port 6080 in your Codespace."
echo "In noVNC, tap Connect."
echo "Never change port visibility to Public."
echo

exec websockify --web=/usr/share/novnc 0.0.0.0:"$NOVNC_PORT" localhost:"$VNC_PORT"
