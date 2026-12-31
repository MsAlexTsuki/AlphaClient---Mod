# MovementConsistencyScore

**Branch:** `mod-ideas`

## Purpose

This prototype preserves the original finite-scalar collector and adds opt-in descriptive statistics for the collected values. It does not collect Minecraft movement data and does not produce a cheat verdict.

## Preserved public API

- `addValue(double value)`: stores finite values and ignores NaN and positive/negative infinity.
- `getCount()`: returns the number of stored values.
- `getValues()`: returns an unmodifiable defensive copy in insertion order.
- `getMean()`: returns 0.0D when empty; otherwise sums values in insertion order and divides by count.
- `clear()`: clears the collection.

The original class remains non-final, unsynchronized and unbounded. Analysis settings do not change collection behavior.

## Java files

| File | Responsibility |
|---|---|
| `MovementConsistencyScore.java` | Preserves the original five-method collector and adds snapshot and analysis convenience methods. |
| `MovementConsistencySnapshot.java` | Immutable defensive copy preserving value order. |
| `MovementConsistencySettings.java` | Analysis-only maximum value count, default 10,000. |
| `MovementConsistencyValidation.java` | Immutable validation outcome and diagnostics. |
| `MovementConsistencyValidator.java` | Checks missing inputs, invalid limits, excessive snapshots and invalid external values. |
| `MovementConsistencyStatistics.java` | Immutable count, mean, range, median, variance, standard deviation, mean absolute deviation, coefficient of variation and adjacent transition counts. |
| `MovementConsistencyAnalysisResult.java` | Combines validation and optional statistics. |
| `MovementConsistencyAnalysisEngine.java` | Calculates descriptive distribution and order-sensitive metrics without mutating the snapshot. |
| `MovementConsistencyAnalysisService.java` | Coordinates validation and analysis with default or injected dependencies. |
| `MovementConsistencyQuery.java` | Optional inclusive numeric bounds and sign selector. |
| `MovementConsistencyFilter.java` | Filters a snapshot without changing the source. |
| `MovementConsistencyReportFormatter.java` | Formats validation and descriptive statistics, with interpretation boundaries. |

## Example

```java
MovementConsistencyScore collector = new MovementConsistencyScore();
collector.addValue(0.20D);
collector.addValue(0.21D);
collector.addValue(0.19D);

MovementConsistencyAnalysisResult result = collector.analyze();
String report = new MovementConsistencyReportFormatter().format(result);
```

## Interpretation limits

The source defines only finite scalar values. It does not define units, what is being measured, sample timing, expected ranges, player state, movement mode, environmental modifiers, server corrections or what constitutes legitimate consistency. The prototype therefore reports generic statistics only. Coefficient of variation is undefined when the mean is zero and is represented as NaN. No normalized score, threshold, movement model or cheat classification is inferred.

No Minecraft/Forge hooks, live movement capture, packet interception, persistence, networking, Supabase, GUI/HUD, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank or permission integration is included.

## Verification

Repository presence and documentation can be checked on the branch. Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases and in-game behavior have not been verified.
