# POOJA AI — Android starter

This is a cloud-buildable Android starter project for POOJA AI.

## Current status
- Android app shell and chat screen
- Language selector for Odia, Hindi and English
- GitHub Actions workflow that builds a debug APK and uploads it as an artifact

**Important:** This starter does NOT yet contain an AI model. Its replies are placeholders. It is not yet an offline AI assistant. A compatible on-device model/runtime must be integrated and tested separately before claiming offline AI functionality. Speech recognition and speech output are also not included in this starter.

## Build in GitHub
1. Upload the contents of this folder to the root of your `POOJA-AI` repository (not the ZIP file itself).
2. Open the repository's **Actions** tab.
3. Select **Build POOJA AI APK** and tap **Run workflow** (or wait for the push build).
4. Open the completed run and download the `POOJA-AI-debug` artifact.
5. Extract the downloaded ZIP on Android and install `app-debug.apk`. You may need to allow installation from your browser/files app.

The debug APK is for testing. A release-signed APK is a later step.
