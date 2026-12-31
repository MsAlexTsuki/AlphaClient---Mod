# Alpha Genesis Intro Prototype

## Purpose
A standalone first-start introduction sequence model for AlphaClient. The prototype expands the original one-time playback flag into a configurable, phase-based intro controller while preserving the original idea's enabled/shown behavior.

## Features
- Preserve the original `NAME`, `CATEGORY`, `STATUS`, and `REQUIRED_ACCESS` constants.
- Preserve `setEnabled`, `isEnabled`, `shouldPlay`, and `resetForTesting`.
- Model the intro as Fade In, Logo Reveal, Title Reveal, Hold, and Fade Out phases.
- Configure each phase duration with validated millisecond bounds.
- Track playback states: Not Started, Playing, Completed, and Skipped.
- Support skip policy, replay, and reset operations.
- Generate immutable normalized render frames through an animator interface.
- Expose settings snapshots and a preference service for a future settings screen.
- Publish playback state changes through listener interfaces.
- Keep a state-store abstraction for first-start completion tracking.

## Java files
- `AlphaGenesisIntro.java` — Compatibility facade and original idea API.
- `IntroPhase.java`, `IntroState.java`, `IntroStep.java` — Playback enums.
- `IntroSettings.java`, `IntroConfigSnapshot.java`, `IntroPreferenceService.java` — Configurable settings and immutable settings view.
- `IntroValidator.java` — Duration and progress validation.
- `IntroStateStore.java`, `InMemoryIntroStateStore.java` — Completion-state storage contract and in-memory implementation.
- `IntroTimeline.java` — Ordered sequence and phase durations.
- `IntroController.java`, `IntroSession.java`, `IntroCompletionPolicy.java` — Playback lifecycle and first-start eligibility.
- `IntroFrame.java`, `IntroAnimator.java`, `DefaultIntroAnimator.java`, `IntroPreviewService.java` — Render-neutral animation data and preview.
- `IntroPlaybackListener.java`, `IntroEventBus.java` — Playback event subscription.

## Scope and limitations
- Prototype only on the `mod-ideas` branch.
- The supplied state store is in-memory only; first-start completion does not survive process restarts yet.
- No actual logo assets, rendering code, audio, Minecraft/Forge hooks, startup screen, or GUI settings screen are connected.
- No launcher integration, Supabase, network calls, or production client integration.
- `REQUIRED_ACCESS` remains `Unconfirmed`; this prototype does not change access or rank rules.

## Verification
Repository paths and source files were checked after creation. Compilation, automated tests, and in-game behavior have not been verified.
