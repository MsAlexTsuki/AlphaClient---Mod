# AlphaReplayCore Prototype

## Purpose
A standalone Java prototype for a replay-session domain. The original idea file only defined an enabled flag and a mutable list of string records; it did not describe or implement Minecraft event capture, replay rendering, or runtime hooks. The session, timeline, marker, and playback model below is therefore a prototype interpretation of the `AlphaReplayCore` name, not a claim about existing production behavior.

## Included Java components
- `AlphaReplayCore` — entry point; preserves the original public enabled-state and string-record methods and exposes the replay manager.
- `ReplayManager` — composes recording, storage, validation, playback, and immutable overview snapshots.
- `ReplaySession`, `ReplaySessionStatus`, `ReplayEvent`, `ReplayEventType`, and `ReplayMarker` — session lifecycle, timestamped event data, event categories, and timeline markers.
- `ReplayRecorder`, `ReplayRecorderState`, `ReplaySettings`, `ReplayClock`, and `SystemReplayClock` — explicit recording lifecycle, configurable event limits and capture filters, and an injectable clock.
- `ReplayStorage` and `InMemoryReplayStorage` — replaceable storage contract with process-local storage only.
- `ReplayTimeline`, `ReplayStatistics`, `ReplaySearchQuery`, and `ReplaySearchService` — timeline view, basic session statistics, and local name/ID search.
- `ReplayPlaybackController`, `ReplayPlaybackService`, and `ReplayPlaybackState` — load, play, pause, stop, seek, playback speed, and due-event retrieval.
- `ReplayValidator` and `ReplaySnapshot` — basic event-order validation and read-only manager overview data.
- `ReplayListener` and `ReplayEventListener` — listener contracts for future UI/runtime adapters.

## Current prototype behavior
- Recording sessions are started explicitly by a caller; events are supplied explicitly as typed name/payload values.
- Event timestamps are relative to the session start and account for paused recording time.
- Recording supports pause/resume/stop, markers, configurable event limits, and optional chat/input filtering.
- Completed sessions are retained in an in-memory repository and can be listed, searched, loaded, or deleted while the process remains alive.
- Playback exposes a timeline position, seek controls, speed from 0.1x to 8x, and events that become due as the caller advances playback.
- The legacy string-record API remains available separately from structured replay sessions.

## Not included / integration required
- No automatic Minecraft 1.8.9/Forge event capture, player/world state serialization, entity tracking, packet capture, or deterministic simulation.
- No actual rendering of a replay world, camera controls, spectator UI, HUD, keybinds, or GUI screens.
- No disk persistence, compression, binary codec, import/export file format, cloud sync, network transport, Supabase, or launcher integration.
- No rank/permission policy has been defined or enforced.
- The prototype does not connect to AlphaClient production modules or modify the existing client.

## Verification status
Source files were added to the `mod-ideas` branch. Compilation, automated tests, and in-game behavior have not been verified. This is a design prototype, not a production-ready replay system.
