# VELOIC - Music Player Design Document

## 1. Intent and Why
VELOIC is a premium, offline-first Android music player designed to deliver an immersive, "Dark & Cinematic" listening experience. The intent is to provide a clutter-free, library-focused interface where playback control is always within reach, and audio quality (including advanced effects) is prioritized over superficial visuals.

## 2. Goals & Non-Goals
- **Goals:** 
    - Deliver a professional, offline-first audio experience.
    - Implement a persistent, expandable mini-player architecture (removing "Now Playing" navigation).
    - Build a high-performance audio pipeline including Crossfade and "Slow + Reverb" processing.
    - Enable granular control over music folders (Auto-detect, Exclude/Remove, Rescan).
- **Non-Goals:**
    - No streaming or cloud-based music services.
    - No unnecessary visual clutter (excessive neon, gradients, or animations).
    - No social features or account management.

## 3. Constraints
- **Platform:** Native Android (Kotlin, Jetpack Compose).
- **Playback Engine:** Single `MediaSession`-managed `ExoPlayer` instance.
- **Data:** Offline persistent storage via `Room` and `DataStore`.

## 4. Approaches Considered
- **Approach A (Multi-Activity):** Standard Android navigation. *Discarded: Cluttered, breaks the "Library-First" flow.*
- **Approach B (Single-Activity, Persistent Mini-Player):** Uses a `BottomSheet` or bottom-aligned overlay to maintain playback context while browsing. *Recommended: Aligns perfectly with the "No Now Playing navigation" rule.*

## 5. Implementation Decisions
- **Architecture:** MVVM, Hilt for dependency injection, `Media3` for playback, `Room` for library/playlist data.
- **UI/UX:** Dark & Cinematic (Midnight Black, Graphite, Violet).
- **Folder Management:** Use Storage Access Framework (SAF) for persistent folder URI access combined with a Room-backed "Folder Watchlist" (Include/Exclude/Rescan).

## 6. What's Left to the Builder
- Implementing the precise DSP logic for the `Slow + Reverb` processing pipeline.
- Ensuring the `Folder Watchlist` filter logic is performant across large libraries.
- Fine-tuning the 5 custom themes for accessibility and contrast consistency.
