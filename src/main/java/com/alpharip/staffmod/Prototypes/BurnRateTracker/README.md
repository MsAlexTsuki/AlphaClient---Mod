# Burn Rate Tracker

## Purpose

Burn Rate Tracker is a local KitMap/HCF prototype for measuring resource consumption across player lives and sessions. It counts confirmed golden-apple (gap), potion, and ender-pearl consumption, records kills, calculates consumables per kill, and retains a bounded history of completed lives.

The original idea was a small manual counter. This prototype preserves that API while separating event input, life state, immutable snapshots, session aggregation, history queries, statistics, and presentation data.

## Java file inventory

- **BurnRateTracker.java** — Compatibility facade preserving the original no-argument constructor, resetLife(), manual record methods, counter getters, and getItemsPerKill(). It delegates to the expanded service.
- **BurnRateTrackerService.java** — Main coordinator. Accepts validated observations, rejects duplicate event IDs within a bounded de-duplication window, opens/closes lives, tracks session totals, exposes active snapshots, filters history, calculates retained-history statistics, and resets local session state.
- **BurnRateLifeTracker.java** — Owns mutable counters for one life, applies item/kill increments, guards against updates after closure and integer overflow, and creates immutable snapshots.
- **BurnRateLifeSnapshot.java** — Immutable per-life result containing start/end timestamps, resource counts, kill count, total consumables, and consumables-per-kill ratio.
- **BurnRateItem.java** — Defines the supported resource categories: golden apples, potions, and ender pearls.
- **BurnRateEvent.java** — Immutable event envelope with validated event ID, event type, optional resource category, positive amount, and timestamp. Factory methods create consumption, kill, life-start, and life-end observations.
- **BurnRateEventSource.java** — Adapter contract for a future Minecraft/Forge event bridge. The prototype does not implement or register a concrete game event source.
- **BurnRateSettings.java** — Immutable local settings for enable state, kill counting, and bounded history capacity, with safe defaults.
- **BurnRateSessionSummary.java** — Immutable aggregate of session-wide resource and kill totals plus the current life snapshot.
- **BurnRateHistory.java** — Thread-safe bounded storage of completed lives, returned newest-first through defensive unmodifiable copies.
- **BurnRateQuery.java** — Validated filters for minimum kills, maximum consumables, and result limit.
- **BurnRateStatistics.java** — Immutable aggregate statistics over retained completed-life history, including average consumables per kill.
- **BurnRateHudModel.java** — Renderer-independent view model for the current life. It supplies values and visibility state but does not draw an in-game HUD.
- **BurnRateReportFormatter.java** — Locale-stable plain-text formatting for life and session summaries, suitable for a later chat/debug/HUD adapter.

## Event and lifecycle flow

1. A future adapter observes a real game event and creates a BurnRateEvent with a stable unique ID and timestamp.
2. The adapter calls BurnRateTrackerService.accept(event).
3. Consumption events increment one resource category by the supplied amount. Kill events increment the kill count when enabled.
4. A life-start event closes the previous active life (if any) and opens the next life. A life-end event closes and stores the current life.
5. The service retains completed lives up to the configured capacity. History queries are newest-first and may filter by kills, consumption total, and result count.
6. Session summary totals remain separate from bounded history, so trimming old history does not silently reduce the current session totals.

## Accuracy and integration boundaries

- **Confirmed consumption only:** selecting, holding, swapping, or attempting to use an item must not be counted. A concrete adapter must identify a reliable signal that the item was consumed. The prototype does not guess from inventory selection.
- **Kill attribution:** the service accepts explicit kill observations. A concrete adapter must establish a reliable kill signal and avoid counting assists, unrelated deaths, or duplicate notifications as kills.
- **Life boundaries:** the adapter must call life-start/life-end at the correct death, respawn, and server-transition boundaries. The core does not subscribe to Minecraft events itself.
- **Event IDs:** IDs must be unique for each observation. Duplicate IDs are ignored while retained in the 2,048-entry de-duplication window.
- **History:** completed-life history is in memory only and bounded by settings. Session totals and history are cleared by resetSession; no disk or remote persistence is included.
- **HUD:** BurnRateHudModel is only data. No renderer, keybind, menu entry, or Mixin is installed.
- **No backend:** no Supabase, network calls, database schema, credentials, or remote synchronization are included.

## Verification status

This is a standalone Java prototype with no concrete Forge/Minecraft event adapter. Java compilation, Java 8/Forge compatibility, automated tests, event accuracy, HUD rendering, and in-game behavior have not been verified. Production use requires an approved adapter and integration into the actual client lifecycle.
