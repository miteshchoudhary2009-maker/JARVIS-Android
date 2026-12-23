# JARVIS JEE AI — Android starter

This is the first Android starter build. It provides a Compose home screen and a GitHub Actions workflow that builds a debug APK.

## Build on GitHub (no Android Studio)
1. Create a GitHub repository named `JARVIS-Android`.
2. Upload the contents of this ZIP to the repository root (including the hidden `.github` folder).
3. Open the repository's **Actions** tab.
4. If prompted, enable Actions. Select **Build JARVIS JEE AI APK** and press **Run workflow**.
5. Open the completed run and download the artifact named `JARVIS-JEE-AI-debug-apk`.

## Current scope
The screen is a starter UI only. Live online AI, offline language model, voice activation, microphone/background services, and real JEE PYQ database are not connected yet. Add API credentials securely through GitHub Secrets/backend; never hard-code private API keys in the Android app.
