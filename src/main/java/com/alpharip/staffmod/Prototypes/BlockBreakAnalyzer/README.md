# BlockBreakAnalyzer Prototype

## Purpose
This prototype expands the original event collector into a caller-driven analysis toolkit. The original `BlockBreakAnalyzer.BreakEvent` nested class and `add`, `getEvents`, and `clear` methods are retained. The nested event preserves the original timestamp, coordinates, block type and duration behavior: null block types become empty strings, block type is trimmed, and negative durations are clamped to zero.

## Java file inventory
| Java file | Responsibility |
|---|---|
| `BlockBreakAnalyzer.java` | Preserves the original BreakEvent fields, constructor normalization, synchronized add/getEvents/clear methods and immutable snapshots; adds an optional analysis entry point. |
| `BlockPosition.java` | Represents immutable X/Y/Z coordinates and supplies value equality, hashing and readable formatting. |
| `BlockBreakRecord.java` | Provides a standalone immutable event record while retaining null-type normalization and negative-duration clamping. |
| `BlockBreakBatch.java` | Groups supplied records under a batch ID and exposes an immutable defensive copy. |
| `BlockBreakSettings.java` | Defines history capacity, maximum accepted duration and timestamp/block-type validation policies. |
| `BlockBreakValidationIssue.java` | Describes one validation problem with a stable code, message and record index. |
| `BlockBreakValidationResult.java` | Collects validation issues and exposes an overall validity state. |
| `BlockBreakValidator.java` | Checks batch identity, null records, timestamps, block labels, duration limits and settings. |
| `BlockBreakDurationStats.java` | Stores count, minimum, maximum and average duration values. |
| `BlockBreakTypeStats.java` | Summarizes count and total/average duration for one block type. |
| `BlockBreakTimelinePoint.java` | Represents the number of supplied events in one time bucket. |
| `BlockBreakStatistics.java` | Combines batch totals, duration statistics and per-block-type summaries. |
| `BlockBreakStatisticsCalculator.java` | Calculates event totals, duration aggregates and grouped block-type statistics. |
| `BlockBreakTimeline.java` | Exposes an immutable ordered collection of time-bucket counts. |
| `BlockBreakTimelineBuilder.java` | Groups timestamps into fixed-width buckets for timeline analysis. |
| `BlockBreakPositionSummary.java` | Stores unique-coordinate and repeated-coordinate counts. |
| `BlockBreakPositionAnalyzer.java` | Counts repeated block coordinates without classifying them as suspicious. |
| `BlockBreakAnalysis.java` | Bundles batch identity, statistics, timeline and position summary. |
| `BlockBreakAnalysisStatus.java` | Distinguishes invalid input, an empty batch and completed analysis. |
| `BlockBreakAnalysisResult.java` | Wraps status, validation outcome and optional successful analysis data. |
| `BlockBreakHistoryEntry.java` | Adds a recording timestamp to one completed analysis result. |
| `BlockBreakHistory.java` | Defines add, snapshot and clear operations for replaceable history storage. |
| `InMemoryBlockBreakHistory.java` | Implements synchronized, bounded, newest-first process-local history. |
| `BlockBreakHistoryQuery.java` | Defines optional batch-ID and minimum-event-count history criteria. |
| `BlockBreakHistoryFilter.java` | Filters history entries without mutating retained history. |
| `BlockBreakAnalysisService.java` | Coordinates validation, statistics, timeline, position analysis and optional bounded history. |
| `BlockBreakReportFormatter.java` | Formats validation failures and analysis summaries into readable diagnostic text. |

## Example
```java
BlockBreakAnalysisService service = new BlockBreakAnalysisService();
List<BlockBreakRecord> records = Arrays.asList(
    new BlockBreakRecord(1000L, 10, 64, -3, "minecraft:stone", 850L),
    new BlockBreakRecord(2200L, 11, 64, -3, "minecraft:stone", 920L)
);
BlockBreakAnalysisResult result = service.analyze(
    new BlockBreakBatch("session-1", records), BlockBreakSettings.defaults()
);
String report = new BlockBreakReportFormatter().format(result);
```
All records are supplied by the caller. The prototype does not listen to Minecraft events.

## Analysis behavior
- Statistics include event count, total duration, minimum/maximum/average duration and per-block-type totals.
- Timeline buckets use a fixed 1,000 ms width in the service. The standalone builder accepts another positive width.
- Position analysis counts unique and repeated coordinates; it does not classify repeats as suspicious.
- Default validation requires a non-empty block type and non-negative timestamp and accepts any non-negative duration.
- History is bounded and process-local.

## Scope boundaries
**Included:** event records, batch validation, duration and block-type statistics, timeline aggregation, coordinate repetition counts, history, filtering and reports.

**Not included:** live Minecraft/Forge hooks, world inspection, packet interception, block-break permission checks, anti-cheat verdicts, player identity, GUI, commands, staff alerts, punishments, persistent storage, Supabase, telemetry upload, production registration, Core, the `development` branch, Alpha Launcher or rank/permission changes.

## Verification status
The original source and repository state were inspected. Prototype files and documentation are checked after creation. Compilation, automated tests and in-game behavior have not been verified.
