# Daily Best Kill Streak — Prototype

**Branch:** `mod-ideas`  
**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/DailyBestKillStreak/`  
**Package:** `com.alpharip.staffmod.prototypes.dailybestkillstreak`

## Purpose and behavior

Tracks a caller-identified subject's current kill streak and best streak for each calendar date. A kill increments the current streak and daily kill count, updating the best when exceeded. A death resets only the current streak and increments the death count; the daily best remains. Each subject/date pair has a separate record, so prior days are retained.

## Java file index

### Entry point and compatibility
- **DailyBestKillStreakPrototype.java** — Composition root for settings, in-memory repository, bounded history, diagnostics, date provider and service.
- **DailyBestKillStreak.java** — Compatibility copy of the original public API and behavior: `startDay`, `recordKill`, `recordDeath`, and its three getters. Kept in the original package namespace; not wired into production.

### Domain, dates and validation
- **DailyKillStreak.java** — Immutable per-subject/per-date state with current/best streak, kills, deaths and update timestamp; rejects inconsistent counters.
- **KillStreakSession.java** — Internal mutable accumulator used to apply an event before creating an immutable snapshot.
- **KillStreakRecord.java** — Immutable individual KILL/DEATH observation with date, resulting counters and timestamp.
- **KillStreakSettings.java** — Immutable subject-count, history and diagnostic retention limits.
- **KillStreakDateProvider.java** — Injectable date source for explicit timezone/server-reset adapters.
- **SystemKillStreakDateProvider.java** — Default date source using JVM local date/timezone.
- **KillStreakValidator.java** — Validates subject ID, date and timestamp and provides required-text checks.
- **KillStreakValidationIssue.java** — Field-specific validation finding.
- **KillStreakValidationResult.java** — Immutable list of validation findings.

### Results and storage
- **KillStreakResultCode.java** — Typed accepted, invalid, capacity, not-found and cleared outcomes.
- **KillStreakResult.java** — Structured outcome with message and optional daily snapshot.
- **KillStreakRepository.java** — Replaceable daily-record persistence contract.
- **InMemoryKillStreakRepository.java** — Synchronized process-local implementation with date/subject lookup and immutable list snapshots.
- **KillStreakHistory.java** — Contract for event history.
- **KillStreakHistoryEntry.java** — Adds a local sequence number to one event record.
- **InMemoryKillStreakHistory.java** — Bounded, synchronized, newest-first process-local history.

### Analytics and presentation
- **KillStreakStatistics.java** — Immutable aggregate totals and best-streak metrics.
- **KillStreakAnalytics.java** — Calculates totals, highest daily best/current streak and average daily best from supplied snapshots.
- **KillStreakSnapshot.java** — Immutable subject-level collection of daily records and aggregate statistics.
- **KillStreakQuery.java** — Case-insensitive subject substring query and positive result limit.
- **KillStreakFilter.java** — Non-mutating query filter with result cap.
- **KillStreakEventType.java** — Diagnostic categories for accepted kills/deaths, invalid input and record clearing.
- **KillStreakEvent.java** — Immutable timestamped diagnostic entry.
- **KillStreakEventLog.java** — Bounded synchronized local diagnostic log.
- **KillStreakFormatter.java** — Human-readable daily and aggregate summaries.
- **KillStreakCsvExporter.java** — Returns CSV text in memory; does not write a file.
- **DailyKillStreakService.java** — Validates events, updates daily state, preserves best streaks, stores snapshots, appends history/diagnostics and exposes lookups, aggregate snapshots and explicit daily removal.

## Event flow

1. Caller supplies a subject ID and kill/death event, optionally with an explicit date and timestamp.
2. Service validates all inputs.
3. It loads or initializes the matching subject/date state.
4. Kill increments current streak and kill count and conditionally updates best; death resets current streak and increments deaths.
5. The service stores an immutable daily snapshot and appends the event to bounded history and diagnostics.
6. Callers can retrieve daily state, subject-level statistics, formatted summaries or in-memory CSV text.

## Example

```java
DailyBestKillStreakPrototype prototype = new DailyBestKillStreakPrototype();
DailyKillStreakService service = prototype.getService();
service.recordKill("player-uuid");
service.recordKill("player-uuid");
service.recordDeath("player-uuid");
DailyKillStreak today = service.getDay("player-uuid", java.time.LocalDate.now());
System.out.println(new KillStreakFormatter().format(today));
```

Use a stable caller-approved subject identifier. The prototype does not decide whether a Minecraft username, UUID or Alpha account ID is authoritative.

## Boundaries and verification

- Caller-driven only: no Minecraft/Forge event listener, packet inspection, live kill detection, GUI, keybind, command or automatic registration.
- In-memory repository, history and diagnostics are lost on process exit. CSV output is text only.
- Default day boundary is the JVM local date; target-server reset time/timezone remains an integration decision.
- No Supabase, network activity, telemetry, AlphaClient Core/`development`, Alpha Launcher, rank or StaffMods permission changes.
- No server-side truth, anti-cheat verdicts or punishments are inferred.
- Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.
