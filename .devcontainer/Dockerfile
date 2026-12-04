FROM mcr.microsoft.com/devcontainers/base:ubuntu-24.04

ENV DEBIAN_FRONTEND=noninteractive
ENV TZ=Etc/UTC

RUN apt-get update \
    && apt-get install -y --no-install-recommends \
       xfce4 xfce4-goodies xfce4-terminal thunar mousepad \
       dbus-x11 tigervnc-standalone-server tigervnc-common \
       novnc websockify xterm fonts-dejavu fonts-liberation \
       ca-certificates curl procps \
    && apt-get clean \
    && rm -rf /var/lib/apt/lists/*

COPY .devcontainer/erivo-start-desktop.sh /usr/local/bin/erivo-start-desktop
COPY .devcontainer/erivo-stop-desktop.sh /usr/local/bin/erivo-stop-desktop
RUN chmod +x /usr/local/bin/erivo-start-desktop /usr/local/bin/erivo-stop-desktop

EXPOSE 6080
