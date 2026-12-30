# Daily Missions Prototype

## Purpose
This standalone prototype expands the original `DailyMissions.java` foundation into a daily-mission domain service. It supports caller-defined missions, bounded progress, completion state, daily progress keys, event history, diagnostics and summary statistics.

## Java file responsibilities
- **DailyMissions.java** — Compatibility copy of the original idea, retaining its enabled flag, option map, record/search API, progress map and `resetForDay` behavior.
- **DailyMissionsPrototype.java** — Composition root wiring settings, repository, history, event log, day provider and service.
- **MissionSettings.java** — Immutable limits for definitions, per-mission progress and history.
- **MissionDayProvider.java / SystemMissionDayProvider.java** — Injectable daily boundary and default JVM-local calendar date provider.
- **MissionDefinition.java** — Immutable mission ID, title, description, target and enabled state.
- **MissionProgress.java** — Immutable progress snapshot for one mission/day, clamped to target and carrying completion state.
- **MissionProgressKey.java** — Stable mission/day composite repository key with value equality.
- **MissionRecord.java** — Immutable progress-change history record.
- **MissionResultCode.java / MissionResult.java** — Typed outcomes and optional progress snapshot.
- **MissionRepository.java / InMemoryMissionRepository.java** — Storage contract and synchronized process-local implementation for definitions and daily progress.
- **MissionHistory.java / InMemoryMissionHistory.java** — Bounded newest-first history of progress changes.
- **MissionEvent.java / MissionEventLog.java** — Bounded diagnostic event stream, separate from gameplay events.
- **MissionStatistics.java / MissionAnalytics.java** — Completion totals and completion ratio for the selected day.
- **MissionFormatter.java** — Readable mission progress and statistics formatting.
- **DailyMissionService.java** — Validates caller input, registers definitions, applies progress, prevents progress beyond target, tracks completion, supports explicit reset, and exposes today's state and statistics.

## Basic usage
```java
DailyMissionsPrototype prototype = new DailyMissionsPrototype();
DailyMissionService missions = prototype.getService();
missions.register(new MissionDefinition("daily_kills", "Get 10 kills", "Caller-defined example", 10, true));
missions.addProgress("daily_kills", 3);
missions.addProgress("daily_kills", 7);
MissionStatistics stats = missions.statisticsToday();
```

## Daily reset semantics
Progress is stored under a day key. The default provider uses `LocalDate.now()` in the JVM's local timezone. A caller can inject a different `MissionDayProvider` for a server-defined reset boundary. The service does not silently delete previous days; each day's progress is stored separately. `resetToday()` explicitly clears only current-day progress records.

## Boundaries
- Progress changes are supplied explicitly by a caller; no kill, mining, movement, playtime or other Minecraft/Forge events are collected.
- Mission definitions are caller-provided. No game-specific mission catalog or reward values are invented.
- Storage is process-local and in-memory; progress does not survive restart.
- History and diagnostics are bounded and in-memory.
- No GUI, key binding, command, launcher integration, production module registration, Supabase, networking, telemetry or permission/rank changes are included.
- The prototype does not grant rewards or modify player inventory/account state.
- Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.
