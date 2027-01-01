# ChatDetectedEventTimers expansion

## Purpose

This folder is an additive expansion of the existing `ChatDetectedEventTimers` prototype. It uses the original idea's file naming family, `ChatEventTimers*.java`, and focuses on manually managed named countdowns. The existing `ChatDetectedEventTimers` files are not moved, renamed, overwritten or deleted.

The original idea source is `staffops/ideas/ChatEventTimers.java`. Its public operation shape is represented by the compatibility facade in this folder.

## Java file inventory

- **ChatEventTimers.java** — Compatibility facade preserving the original set, get, active and remove method shapes and case-insensitive manual timer map behavior; exposes the separate expansion service.
- **ChatEventTimersClock.java** — Provides an injectable millisecond clock boundary for deterministic tests and future integrations.
- **ChatEventTimersController.java** — Exposes UI-neutral operations for a future timer GUI, HUD or keybind adapter without importing Minecraft classes.
- **ChatEventTimersFormatter.java** — Formats countdowns as MM:SS or HH:MM:SS and adds PAUSED or EXPIRED labels without Minecraft rendering dependencies.
- **ChatEventTimersRepository.java** — Defines the storage contract for insertion, case-insensitive lookup, removal and immutable timer snapshots.
- **ChatEventTimersResult.java** — Carries an immutable operation status, readable message and optional affected timer.
- **ChatEventTimersResultCode.java** — Defines stable result codes for successful operations, missing timers, invalid input, capacity limits and invalid state transitions.
- **ChatEventTimersService.java** — Coordinates manual timer creation and refresh, lookup, pause/resume, time adjustment, active sorting, expiry cleanup, capacity enforcement and immutable snapshots.
- **ChatEventTimersSettings.java** — Defines validated maximum timer count, maximum name length and whether expired timers remain visible in storage.
- **ChatEventTimersSnapshot.java** — Captures an immutable timer collection at one timestamp and derives active and expired subsets.
- **ChatEventTimersSortOrder.java** — Defines insertion, alphabetical, shortest-remaining and longest-remaining timer-list ordering.
- **ChatEventTimersState.java** — Defines RUNNING, PAUSED and EXPIRED lifecycle states for manually managed timers.
- **ChatEventTimersTimer.java** — Immutable timer entity containing its name, start time, original duration, deadline, pause remainder and lifecycle state; provides remaining-time, expiry, pause, resume and adjustment calculations.
- **ChatEventTimersValidator.java** — Centralizes name, timestamp and duration validation using configured name-length limits.
- **InMemoryChatEventTimersRepository.java** — Implements synchronized, insertion-ordered, process-local timer storage with Locale.ROOT case-insensitive keys and defensive list snapshots.
- **SystemChatEventTimersClock.java** — Supplies the default system wall-clock implementation.

## Core behavior

- Create or refresh a timer by name and duration.
- Resolve timer names case-insensitively while preserving the first/current display spelling.
- Retrieve a timer, list active timers and remove a timer.
- Pause and resume a countdown while retaining its remaining duration.
- Add or subtract time from a running or paused timer.
- Sort active timers by insertion order, name, shortest remaining time or longest remaining time.
- Retain expired timers by default for inspection, or configure cleanup to remove them.
- Enforce a configurable timer capacity and maximum name length.
- Return immutable operation results and snapshots.
- Format remaining time as `MM:SS` or `HH:MM:SS`.

## Relationship with ChatDetectedEventTimers

The existing prototype is the chat-message-driven side: a caller supplies chat text, configured regular-expression rules are evaluated, and matches create or refresh timers.

This expansion is the manual-management side: callers explicitly start, pause, resume, adjust, inspect and remove timers. It deliberately does not duplicate or modify the existing rule matcher, chat detection service, or existing timer repository.

## Usage outline

1. Construct `ChatEventTimersService` or use the default constructor.
2. Call `start(name, durationMillis)` to create or refresh a timer.
3. Use `pause(name)`, `resume(name)` and `adjust(name, deltaMillis)` for lifecycle control.
4. Use `listActive()` or `snapshot()` to retrieve read-only views.
5. Use `remove(name)` or `cleanupExpired()` to remove timers.

The compatibility facade `ChatEventTimers` keeps the original `set(name, now, duration)`, `get(name)`, `active(now)` and `remove(name)` method signatures. It also exposes `getService()` for expanded operations. The compatibility facade maintains its original independent manual timer collection; the expanded service is a separate API.

## Boundaries and verification

- The repository is in-memory; timers are lost when the process exits.
- No Forge chat listener, event-bus registration, HUD renderer, GUI, keybind or Minecraft runtime hook is included.
- No automatic chat parsing or server-specific event patterns are included here; those belong to the existing `ChatDetectedEventTimers` prototype.
- No Supabase, network synchronization, telemetry, rank checks or AlphaLauncher changes are included.
- No Java compilation or automated test execution is claimed by this change.
- Java 8 / Forge 1.8.9 runtime compatibility and in-game behavior remain to be verified.

## Package

`com.alpharip.staffmod.chateventtimersexpansion`
