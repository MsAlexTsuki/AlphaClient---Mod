# AbsorptionTimer Prototype

## Purpose
A caller-driven absorption-effect timer model for tracking effect durations, remaining time, warning state, pause/resume, and renderer-neutral snapshots. The original `staffops/ideas/AbsorptionTimer.java` was only a planning marker and contained no runtime logic.

## Data flow
A caller supplies an `AbsorptionEffect` with an ID, player ID, type, amplifier, start time and expiry time. `AbsorptionTimerService` validates and stores it. The service derives remaining time, progress and ACTIVE/WARNING/EXPIRED/PAUSED state using an injectable clock. A future Forge adapter can translate Minecraft potion/effect events into this model; that adapter is not part of this prototype.

## Behavior
- Supports POTION_EFFECT, GOLDEN_APPLE, ENCHANTED_GOLDEN_APPLE and CUSTOM source types.
- Tracks multiple effects independently by caller-provided ID.
- Re-tracking an existing ID updates its effect data.
- Enforces a configurable maximum number of tracked entries.
- Supports pause/resume with accumulated pause time excluded from countdown.
- Calculates warning state from a configurable remaining-time threshold.
- Can retain expired timers for display or explicitly prune them.
- Produces progress values clamped to 0.0–1.0 and sorted views by remaining time.
- Keeps bounded lifecycle history and defensive immutable snapshots.
- Uses millisecond timestamps and an injectable clock.

## Integration boundaries
This prototype does not inspect Minecraft player potion effects, detect golden-apple consumption, register Forge events, render a HUD, add keybinds, or persist data. Callers must supply accurate effect IDs and timestamps. No Supabase, telemetry, rank/permission changes, AlphaClient Core integration or AlphaLauncher changes are included. The existing PotionGappleCooldownTimers idea is separate and unchanged.

## Java inventory
- **AbsorptionEffect.java** — Immutable caller-supplied effect identity, player, display label, type, amplifier and start/expiry timestamps.
- **AbsorptionEffectState.java** — Defines ACTIVE, WARNING, EXPIRED and PAUSED presentation states derived from timer data.
- **AbsorptionEffectType.java** — Distinguishes potion absorption, golden apple, enchanted golden apple and custom effect sources.
- **AbsorptionTimer.java** — Keeps the original idea class name and descriptive constants as a compatibility marker; directs callers to the independent service package and does not pretend the old marker performed runtime work.
- **AbsorptionTimerCalculator.java** — Performs pure remaining-time and normalized progress calculations, including paused-time accounting.
- **AbsorptionTimerClock.java** — Injectable millisecond clock boundary for deterministic timing.
- **AbsorptionTimerController.java** — Exposes timer tracking, pause/resume, removal, views, settings, pruning and snapshots to future UI callers.
- **AbsorptionTimerEntry.java** — Stores one effect and pause bookkeeping without mutating the caller's effect model.
- **AbsorptionTimerFormatter.java** — Formats remaining durations as M:SS or H:MM:SS without Minecraft rendering dependencies.
- **AbsorptionTimerHistoryRepository.java** — Defines append, read and clear operations for timer lifecycle history.
- **AbsorptionTimerRecord.java** — Immutable lifecycle audit entry containing timestamp, effect ID, player ID and event type.
- **AbsorptionTimerRepository.java** — Defines storage operations for active and retained absorption timer entries.
- **AbsorptionTimerResult.java** — Carries operation status, effect identity and a diagnostic message.
- **AbsorptionTimerResultCode.java** — Enumerates track, update, removal, pause, resume, capacity and validation outcomes.
- **AbsorptionTimerService.java** — Coordinates validation, bounded tracking, update, pause/resume accounting, expiry state, history, ordering, settings and snapshots.
- **AbsorptionTimerSettings.java** — Immutable configuration for feature enablement, warning threshold, tracked-effect capacity, expired retention and history capacity.
- **AbsorptionTimerSettingsValidation.java** — Returns an immutable collection of configuration validation errors.
- **AbsorptionTimerSettingsValidator.java** — Validates warning threshold and configured tracking/history capacities.
- **AbsorptionTimerSnapshot.java** — Captures settings, presentation views and lifecycle history as defensive immutable lists.
- **AbsorptionTimerView.java** — Combines an entry with derived state, remaining milliseconds and normalized progress for renderers.
- **InMemoryAbsorptionTimerHistoryRepository.java** — Provides synchronized bounded in-memory lifecycle history with oldest-entry eviction.
- **InMemoryAbsorptionTimerRepository.java** — Provides synchronized insertion-ordered in-memory timer storage and defensive snapshots.
- **SystemAbsorptionTimerClock.java** — Supplies wall-clock milliseconds through the injectable clock interface.

## Verification
The branch tree, original marker and generated source/documentation inventory were checked. Compilation, automated tests, Java 8 / Forge 1.8.9 compatibility, live Minecraft effect detection and HUD behavior have not been verified.
