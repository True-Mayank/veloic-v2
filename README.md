# VELOIC - Feel Every Frequency 🎵

A premium, offline-first Android music player featuring an expandable mini-player, Dark & Cinematic design, custom folder scoping, and DSP audio processing.

## Features
- **Library-First Experience**: Always browsing, never stuck in a separate "Now Playing" page.
- **Persistent Mini-Player**: Bottom-anchored player controls that seamlessly interact with your audio.
- **Folder Scoping**: Auto-detects audio folders with full control to include, exclude, or rescan folders on demand.
- **Media3 & ExoPlayer Core**: Robust background audio playback via `MediaSessionService`.
- **Modern Jetpack Compose UI**: Fast, responsive, dark-mode-first aesthetic.

## Building the APK

You can build the APK locally or push this repository to GitHub to let GitHub Actions compile the APK automatically.

### Option 1: GitHub Actions (Recommended)
1. Push this repository to your GitHub account:
   ```bash
   git remote add origin <your-github-repo-url>
   git push -u origin main
   ```
2. Navigate to the **Actions** tab on your GitHub repository.
3. The **Build Android APK** workflow will trigger automatically and compile the debug APK.
4. Download the compiled `veloic-debug-apk` artifact from the run summary and install it directly on your phone!

### Option 2: Local Build
Ensure you have the Android SDK installed, then run:
```bash
gradle assembleDebug
```
The APK will be generated at:
`app/build/outputs/apk/debug/app-debug.apk`
