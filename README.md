# Mosh Plugin for LobiShell

This is a **standalone Android project** — open `saftssh-mosh-plugin/` as its own Android Studio
project. It is NOT a module of the main LobiShell app.

## What this is

Provides the `mosh-client` binary
([mosh.org](https://mosh.org), [github.com/mobile-shell/mosh](https://github.com/mobile-shell/mosh))
to the main LobiShell app for Mosh connections, via a single bound service.
**applicationId:** `de.lobianco.saftssh.mosh`.

`mosh-client` is licensed GPL-3.0 — see [`LICENSE.txt`](LICENSE.txt) for the full text. As a
combined work incorporating GPL-3.0-licensed code, this plugin is likewise GPL-3.0. Source for
this plugin itself is this repository.

## Why a separate plugin, not part of the main app

The main LobiShell app is closed-source and paid; GPL-3.0 code cannot be bundled into it directly.
This plugin is its own free/open-source app that the main app binds to at runtime — the same
pattern used by LobiShell's other protocol plugins (RustDesk, the Linux userland, RDP/VNC).
