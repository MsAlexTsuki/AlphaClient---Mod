# RotationConsistencyScore Prototype

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/RotationConsistencyScore/`  
**Package:** `com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationConsistencyScore`

## Purpose

This prototype expands the original finite-double observation collector into a bounded analysis pipeline. The original source calls its values a rotation consistency score, but it does not define the score's scale, units, meaning, calculation, expected range or interpretation. The implementation therefore treats values as opaque finite numeric observations and reports descriptive statistics only.

## Java files

- `RotationConsistencyScore.java` — Preserves the original public class name and all five original methods: `record(double)`, `size()`, `snapshot()`, `mean()` and `reset()`. It continues to ignore NaN/infinite input, retain accepted values in insertion order, return an unmodifiable defensive copy, return 0 for an empty mean and use the original sum-then-divide mean calculation. Adds snapshot and analysis entry points.
- `RotationConsistencySnapshot.java` — Provides an immutable defensive list copy for analysis, separate from the live collector.
- `RotationConsistencySettings.java` — Holds an explicit maximum sample count for bounded analysis. It deliberately defines no score threshold, target range or default interpretation.
- `RotationConsistencyIssue.java` — Represents one validation diagnostic with a stable code, message and optional source index.
- `RotationConsistencyValidation.java` — Exposes an immutable issue list and overall validity state.
- `RotationConsistencyValidator.java` — Validates required inputs, a positive sample cap, sample count and finite values in externally supplied snapshots. It does not change the original collector's acceptance behavior.
- `RotationConsistencySample.java` — Associates each value with its insertion-order index.
- `RotationConsistencyStatistics.java` — Stores count, minimum, maximum, mean, median, P25, P75, population variance, population standard deviation and range.
- `RotationConsistencyStatisticsCalculator.java` — Calculates distribution statistics from a sorted copy, uses interpolated percentiles and computes population variance without reordering the source observations.
- `RotationConsistencyChange.java` — Represents the arithmetic difference between two adjacent recorded values, retaining both indexes and values.
- `RotationConsistencySequenceAnalyzer.java` — Builds adjacent-value changes in insertion order. These are differences between opaque scores, not physical yaw/pitch rotation measurements.
- `RotationConsistencyWindow.java` — Defines a validated half-open sample-index range.
- `RotationConsistencyWindowSelector.java` — Selects indexed samples inside a requested range without mutating the full result.
- `RotationConsistencyComparison.java` — Compares sample counts and means from two separately calculated distributions.
- `RotationConsistencyResult.java` — Combines validation, indexed samples, distribution statistics and adjacent-value changes in immutable collections.
- `RotationConsistencyAnalysisEngine.java` — Builds samples, descriptive statistics and adjacent changes only when validation succeeds.
- `RotationConsistencyAnalysisService.java` — Coordinates validation and analysis and supports injected validator/engine collaborators.
- `RotationConsistencyReportFormatter.java` — Formats validation diagnostics, distribution metrics and sequence-change counts with an explicit interpretation warning.

## Example

```java
RotationConsistencyScore collector = new RotationConsistencyScore();
collector.record(0.82D);
collector.record(0.79D);
collector.record(0.84D);

RotationConsistencySettings settings = new RotationConsistencySettings(1000);
RotationConsistencyResult result = collector.analyze(settings);
String report = new RotationConsistencyReportFormatter().format(result);
```

The example values are arbitrary demonstration observations. They are not a recommended scale or expected legitimate values.

## Interpretation boundaries

The original source does not calculate a score from player rotations. It only stores finite doubles supplied by a caller and calculates their arithmetic mean. It does not define whether higher or lower values are better, whether values are normalized, or what constitutes consistency. Consequently, this prototype does not invent a consistency formula, score bands, thresholds, confidence values, anomaly labels or cheat verdicts. Adjacent differences, percentiles and dispersion are descriptive mathematics only.

No live mouse/input capture, yaw/pitch collection, packet interception, Minecraft/Forge hooks, GUI/HUD, persistence, Supabase, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank or permission integration was added.

## Verification status

The original source and current repository documentation were inspected. The prototype files and documentation were committed to `mod-ideas`; the original source file was removed after its API and behavior were preserved. Compilation, automated tests, Java/Forge compatibility, numerical edge cases, concurrency and in-game behavior have not been verified.
