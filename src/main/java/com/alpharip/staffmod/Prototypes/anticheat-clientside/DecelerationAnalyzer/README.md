# DecelerationAnalyzer

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/DecelerationAnalyzer/`  
**Branch:** `mod-ideas`

## Source behavior preserved
The original `DecelerationAnalyzer` stores caller-supplied finite `double` observations. Its public API consists of `addObservation(double)`, `getObservations()`, `getObservationCount()`, `getAverage()`, and `clear()`. The prototype facade retains these method names and return types. Collection access is synchronized and returned observations remain defensive, unmodifiable snapshots.

## What the prototype analyzes
The source provides no timestamps, units, entity identity, movement vectors, or event types. The prototype therefore does not claim to calculate physical deceleration. It treats values as an ordered, unit-agnostic numeric sequence and calculates:
- First discrete differences between consecutive samples.
- Second discrete differences (the change between consecutive first differences).
- Counts of decreasing, increasing, and unchanged steps.
- Minimum, maximum, arithmetic mean, total change, mean change per sample interval, and mean absolute change.
- Largest observed decrease and optional significant-decrease count based on a caller-configured threshold.
- A coarse increasing/decreasing/flat/mixed sequence trend.

All differences are per sample index. They are not rates per second because no timestamps or sampling interval are present.

## Java file inventory
| File | Responsibility |
|---|---|
| `DecelerationAnalyzer.java` | Preserves the original five-method collector API and adds an optional analysis entry point. |
| `DecelerationSettings.java` | Configures maximum observations and the optional minimum decrease threshold. |
| `DecelerationValidation.java` | Immutable validation result and diagnostics. |
| `DecelerationValidator.java` | Validates required inputs, configured limits, null values, and non-finite observations. |
| `DecelerationSample.java` | Represents one indexed input observation. |
| `DecelerationStep.java` | Stores one sample's value, first difference, second difference, and decrease flags. |
| `DecelerationTrend.java` | Defines the coarse sequence trend classifications. |
| `DecelerationStatistics.java` | Holds descriptive aggregate metrics and direction counts. |
| `DecelerationAnalysis.java` | Immutable aggregate of validation, indexed samples, step results, statistics, and trend. |
| `DecelerationEngine.java` | Performs validation and computes discrete differences and descriptive metrics. |
| `DecelerationService.java` | Provides the analysis service entry point. |
| `DecelerationReportFormatter.java` | Formats results and explicitly documents the interpretation limits. |

## Example
```java
DecelerationAnalyzer collector = new DecelerationAnalyzer();
collector.addObservation(4.0D);
collector.addObservation(3.2D);
collector.addObservation(2.9D);
DecelerationAnalysis analysis = collector.analyze(new DecelerationSettings(500, 0.5D));
String report = new DecelerationReportFormatter().format(analysis);
```

## Boundaries and verification
This prototype processes only finite numeric values explicitly supplied by its caller. It does not collect Minecraft/Forge movement events, read player velocity, measure elapsed time, derive blocks-per-second or acceleration units, account for ground/air/liquid/vehicle states, detect knockback, calibrate cheat thresholds, issue cheat verdicts, or trigger alerts or punishments. It includes no persistence, Supabase, GUI, runtime/Core integration, Alpha Launcher changes, rank changes, or permission changes.

Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, concurrency stress testing, and in-game behavior have not been verified.
