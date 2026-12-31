# AverageCombatCps Prototype

## Purpose
This prototype expands the original caller-driven counter. The original methods `recordCombatClick()`, `addCombatDuration(long)`, `getAverageCps()`, the two getters and `reset()` remain available with their original behavior. The expanded service accepts externally supplied session samples and produces descriptive aggregate reports.

## Capabilities
- Preserve the original click counter and duration accumulator.
- Immutable snapshots of click counts and duration.
- Validate sample values and configurable minimum data requirements.
- Calculate overall CPS from total clicks divided by total duration.
- Calculate mean, median, minimum and maximum per-session CPS.
- Summarize caller-defined combat sessions and build a simple bucket timeline.
- Store bounded process-local analysis history and filter it.
- Format a readable report that distinguishes data sufficiency from a cheating verdict.

## Java file inventory

| File | Responsibility |
|---|---|
| `AverageCombatCps.java` | Compatibility facade preserving every original public method and exposing snapshot and analysis helpers.
| `CombatCpsSample.java` | Immutable caller-supplied click count and duration pair with a direct CPS calculation.
| `CombatCpsSettings.java` | Configures minimum aggregate duration, minimum session count and history capacity.
| `CombatCpsValidation.java` | Represents a validation success or rejection with an explanatory message.
| `CombatCpsValidator.java` | Rejects null samples, negative clicks/durations and invalid analysis settings.
| `CombatCpsStatistics.java` | Stores total clicks/duration, weighted overall CPS and per-session descriptive statistics.
| `CombatCpsClassification.java` | Describes data availability only: no data, insufficient duration, insufficient sessions or available.
| `CombatCpsResult.java` | Carries validation status, data sufficiency classification and optional aggregate statistics.
| `CombatCpsAggregator.java` | Aggregates session samples and calculates weighted overall CPS plus mean/median/range of session CPS.
| `CombatCpsTimelinePoint.java` | Represents one caller-defined time bucket and its calculated CPS.
| `CombatCpsTimeline.java` | Builds sequential timeline points from pre-bucketed caller samples and a supplied bucket width.
| `CombatCpsSession.java` | Models a caller-defined combat session with ID, start/end times and sample.
| `CombatCpsSessionValidator.java` | Checks session identity, time ordering and consistency between elapsed time and sample duration.
| `CombatCpsSessionSummary.java` | Creates a compact immutable summary for one session.
| `CombatCpsHistoryEntry.java` | Stores the recording time and result of an aggregate analysis.
| `CombatCpsHistory.java` | Defines replaceable add/snapshot/clear operations for result history.
| `InMemoryCombatCpsHistory.java` | Provides synchronized, bounded, newest-first process-local history.
| `CombatCpsQuery.java` | Defines optional classification and minimum-session filters for history.
| `CombatCpsHistoryFilter.java` | Filters history snapshots without mutating stored records.
| `CombatCpsService.java` | Coordinates validation, aggregation, data-sufficiency classification and bounded history.
| `CombatCpsReportFormatter.java` | Formats descriptive statistics and explicitly states that no cheating determination is made.

## Example

```java
AverageCombatCps counter = new AverageCombatCps();
counter.recordCombatClick();
counter.recordCombatClick();
counter.addCombatDuration(2000L);
double currentCps = counter.getAverageCps();

List<CombatCpsSample> sessions = Arrays.asList(
    new CombatCpsSample(24L, 3000L),
    new CombatCpsSample(30L, 4000L)
);
CombatCpsResult result = new CombatCpsService().analyze(
    sessions, CombatCpsSettings.defaults()
);
String report = new CombatCpsReportFormatter().format(result);
```

All counts and durations in this example are supplied by the caller. No click event listener or combat detector is included.

## Calculation semantics
- **Overall CPS** = total clicks × 1000 / total duration in milliseconds. This weights sessions by their duration.
- **Mean session CPS** is the arithmetic mean of each session's CPS; **median** is the middle session value (or midpoint of the two middle values).
- Data availability classification is based only on configured minimum duration and session count.
- Timeline generation expects samples already grouped into equal-width buckets. It does not infer timestamps or fill missing buckets.
- The compatibility facade intentionally retains the original behavior: only positive durations are added; counters are not automatically synchronized or overflow-protected.

## Boundaries
**Present:** caller-driven counting, immutable samples, validation, aggregation, session summaries, pre-bucketed timeline, process-local history, filtering and text report formatting.

**Not included:** Minecraft/Forge combat-state detection, click event hooks, packet capture, automatic player monitoring, GUI, commands, keybinds, staff alerts, cheat verdicts, punishments, persistent storage, Supabase, telemetry, production registration, Core, the `development` branch, Alpha Launcher or rank/permission changes.

## Verification
The original source API and current repository inventory were inspected. Repository contents are checked after writing. Compilation, automated tests and in-game behavior have not been verified.
