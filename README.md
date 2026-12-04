# ERIVO Windows Cloud Desktop

An experimental Ubuntu 24.04 + XFCE desktop running inside GitHub Codespaces, viewed from an Android browser through noVNC.

> This is a Linux desktop, not Microsoft Windows. The Windows-inspired theme is a visual design choice. Codespaces is a temporary development environment, not a permanent always-on cloud PC.

## Included

- Ubuntu 24.04 base image
- XFCE desktop, terminal and Thunar file manager
- TigerVNC bound to localhost only
- noVNC browser client on port 6080
- Codespaces port 6080 configured as Private
- Start and stop scripts

## Start from Android

1. Open https://github.com/erivobd/erivo-windows
2. Tap Code, then Codespaces, then Create codespace on main.
3. Choose a 2-core machine if offered. Do not choose a paid machine size.
4. Wait for the container build to finish.
5. Open the integrated terminal and run:

   ```bash
   erivo-start-desktop
   ```

6. Open the Ports tab. Find port 6080 labelled ERIVO Ubuntu Desktop (noVNC).
7. Confirm its visibility is Private, then open the forwarded address. In noVNC, tap Connect.

If Codespaces does not show the Ports tab in the mobile layout, open the Codespace in the browser desktop-site mode.

## Stop the desktop

Run this in the terminal:

```bash
erivo-stop-desktop
```

Then stop the Codespace from the GitHub Codespaces menu when finished. Codespaces may also stop automatically after its idle timeout.

## Free-tier and billing safety

- This project does not create a cloud server by itself. The desktop runs only while its Codespace is running.
- GitHub Free includes a limited monthly Codespaces allowance. Allowances and machine availability can change; check GitHub Settings, Billing and licensing, Usage.
- Do not add a payment method or enable paid usage for this project.
- If the free allowance is exhausted, stop using Codespaces until the allowance resets.
- Keep port 6080 Private. Do not change it to Public. The VNC server listens only on localhost; the browser gateway is intended to be reached through the authenticated private Codespaces forwarding URL.
- Do not store passwords, API keys, personal files, or sensitive data in this test environment. Codespaces is ephemeral and may be deleted.

## Limitations

- This is an experimental remote Linux desktop, not a full Windows PC.
- It is not guaranteed to remain online, preserve sessions, or provide unlimited free usage.
- XFCE/noVNC performance depends on network speed and the Codespaces machine.
- This repository currently provides the Codespaces desktop environment only; it does not yet contain the ERIVO Android APK.

## Project

ERIVO Windows Cloud Edition — Ubuntu desktop with a Windows-inspired interface, controlled from an Android phone.
