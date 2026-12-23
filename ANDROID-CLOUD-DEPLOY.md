# Free Claude Code — Android client + cloud backend

This repository contains the original Python backend, a minimal native Android WebView client, a Render Blueprint, and a GitHub Actions workflow to build a debug APK.

## Build APK on GitHub (no local computer required)
1. Push the repository to GitHub.
2. Open the repository's **Actions** tab.
3. Select **Build Android APK** and press **Run workflow** (or push a change under `android-app/`).
4. When the run succeeds, open it and download the `free-claude-code-debug-apk` artifact. Extract it and install `app-debug.apk` on Android. You may need to allow installs from your browser/files app.

The app is a connection client, not an offline copy of the Python backend. It accepts an HTTPS backend URL and displays that service in a WebView. The current FCC Admin UI is designed to remain loopback-only; this client does not bypass that security boundary. Use a supported authenticated API client/workflow rather than exposing the admin UI publicly.

## Render
The `render.yaml` Blueprint uses Docker, a paid Starter service, and a persistent disk. Deploying requires the user's own Render/GitHub authorization and a valid provider credential. Do not commit secrets. The service has not been deployed or tested from this repository. Check Render build and health logs before use.

## Limitations
- The APK is a debug build, not a Play Store release or signed production APK.
- The Android client has not been run on a physical device or emulator here.
- The Render service has not been deployed or verified; account authorization and provider credentials are required.
