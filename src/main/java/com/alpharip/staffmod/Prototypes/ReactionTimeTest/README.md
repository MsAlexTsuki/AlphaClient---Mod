# Reaction Time Test

**Branch:** `mod-ideas`  
**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/ReactionTimeTest/`  
**Package:** `com.alpharip.staffmod.prototypes.reactiontimetest`

## Purpose

A standalone Minecraft 1.8.9 reaction-time practice prototype. The player starts a session, waits for a randomly delayed green signal, and clicks as quickly as possible. Clicking before the signal is a false start. The default session contains five trials.

## Java files

- `ReactionTimeTest.java` — prototype entry point and module metadata.
- `ReactionTimeConfig.java` — immutable trial, delay, history, and rating settings.
- `ReactionTimePhase.java` — session lifecycle states.
- `ReactionTimeRating.java` — configurable performance bands.
- `ReactionTimeTrial.java` — immutable per-attempt record.
- `ReactionTimeResult.java` — average, median, best, false-start, and duration summary.
- `ReactionTimeStats.java` — bounded in-memory history and all-time best.
- `ReactionTimeSession.java` — timing engine, random signal delay, false-start handling, and trial progression.
- `ReactionTimeService.java` — session orchestration and result aggregation.
- `ReactionTimeSnapshot.java` — immutable state for display.
- `ReactionTimeGuiModel.java` — UI-facing instructions and formatted summary.
- `ReactionTimeTestGui.java` — initial Minecraft 1.8.9 `GuiScreen`.
- `ReactionTimeValidator.java` — settings and value validation.
- `ReactionTimeCsvExporter.java` — exports a completed result to CSV text.

## Scope and boundaries

- Local-only prototype; no Supabase, network calls, credentials, or remote persistence.
- No changes to AlphaClient Core, `development`, Alpha Launcher, rank rules, or StaffMods permissions.
- No menu registration or keybind is added. An approved owner must open `ReactionTimeTestGui`.
- The GUI uses the Minecraft 1.8.9 client GUI API. It is an initial screen, not a fully integrated module.
- Session history exists in memory only and is lost when the process exits.
- CSV export returns text; choosing a file path and writing it are left to the caller.
- Compilation, Forge 1.8.9 API compatibility, and in-game behavior have not been verified.
