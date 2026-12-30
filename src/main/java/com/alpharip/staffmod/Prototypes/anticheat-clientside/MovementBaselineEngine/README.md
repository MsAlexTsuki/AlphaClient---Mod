# MovementBaselineEngine

**Branch:** `mod-ideas`  
**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/MovementBaselineEngine/`

## Purpose

This standalone prototype expands the original finite-scalar observation collector into a validation-aware descriptive baseline analysis component. It accepts values supplied by the caller; it does not collect player movement from Minecraft.

## Preserved original API

The original public class remains in package `com.alpharip.staffmod.staffops.ideas` and retains:

- `addObservation(double value)`: accepts finite values and ignores NaN and positive/negative infinity.
- `getObservations()`: returns an unmodifiable defensive copy in insertion order.
- `getObservationCount()`: returns the number of accepted observations.
- `getAverage()`: returns `0.0D` when empty; otherwise sums in insertion order and divides by the observation count.
- `clear()`: removes all observations.

The original collector remains unsynchronized and unbounded. The analysis sample limit does not alter recording behavior.

## Java files

| File | Responsibility |
|---|---|
| `MovementBaselineEngine.java` | Preserves the original collector API and behavior; adds `createSnapshot()` and `analyze()` convenience methods. |
| `MovementBaselineSnapshot.java` | Immutable defensive copy of observations, preserving insertion order. |
| `MovementBaselineSettings.java` | Configures the analysis-only maximum sample count (default 10,000). |
| `MovementBaselineValidation.java` | Immutable validation outcome and diagnostic messages. |
| `MovementBaselineValidator.java` | Checks missing inputs, invalid limits, excessive sample counts and invalid externally supplied values. |
| `MovementBaselineStatistics.java` | Immutable count, transition direction counts, minimum, maximum, mean, median, population standard deviation and average absolute adjacent change. |
| `MovementBaselineAnalysisResult.java` | Combines validation with optional statistics. |
| `MovementBaselineAnalysisEngine.java` | Calculates distribution and adjacent-sequence metrics without mutating the snapshot. |
| `MovementBaselineAnalysisService.java` | Coordinates validation and analysis and supports dependency injection. |
| `MovementBaselineQuery.java` | Defines optional inclusive numeric bounds and sign selection. |
| `MovementBaselineFilter.java` | Filters immutable snapshots without changing the source. |
| `MovementBaselineReportFormatter.java` | Produces a readable validation and statistics report with interpretation boundaries. |

## Example

```java
MovementBaselineEngine collector = new MovementBaselineEngine();
collector.addObservation(0.12D);
collector.addObservation(0.15D);
collector.addObservation(0.11D);

MovementBaselineSnapshot snapshot = collector.createSnapshot();
MovementBaselineAnalysisResult result =
        new MovementBaselineAnalysisService().analyze(snapshot);
String report = new MovementBaselineReportFormatter().format(result);
```

## Interpretation and integration boundaries

The original source defines only finite scalar doubles. It does not specify whether a value is speed, displacement, acceleration, a normalized score or another measurement. Units, coordinate system, sample interval, source, player state, movement mode, environmental modifiers, server corrections and legitimate thresholds are not defined. The prototype therefore reports generic descriptive statistics only. It does not derive a movement baseline threshold or classify cheating.

No Minecraft/Forge hooks, live movement capture, packet interception, persistence, networking, Supabase, GUI/HUD, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank or permission integration are included.

## Verification status

The source and documentation are present in the repository. Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases and in-game behavior have not been verified.
