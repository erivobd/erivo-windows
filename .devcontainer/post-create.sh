#!/usr/bin/env bash
set -euo pipefail

mkdir -p "$HOME/.vnc" "$HOME/.config/xfce4"
chmod 700 "$HOME/.vnc"

cat > "$HOME/.vnc/xstartup" <<'EOF'
#!/bin/sh
unset SESSION_MANAGER
unset DBUS_SESSION_BUS_ADDRESS
exec dbus-launch --exit-with-session startxfce4
EOF
chmod +x "$HOME/.vnc/xstartup"

echo
echo "ERIVO Windows Cloud Desktop is installed."
echo "Start it with: erivo-start-desktop"
echo "Stop it with: erivo-stop-desktop"
echo "Keep the forwarded port PRIVATE."
