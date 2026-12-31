# LiquidMovementAnalyzer — standalone analysis prototype

## Purpose
This prototype expands the original finite-double observation collector into a caller-driven analysis component. It does not collect Minecraft state or decide whether a player is cheating.

## Preserved source API
The public, non-final `LiquidMovementAnalyzer` remains in package `com.alpharip.staffmod.staffops.ideas` and preserves:
- `record(double)`: accepts finite values and ignores NaN and positive/negative infinity.
- `size()`: returns the number of retained observations.
- `snapshot()`: returns an unmodifiable defensive copy in insertion order.
- `mean()`: returns `0.0D` when empty; otherwise sums in insertion order and divides by count.
- `reset()`: clears the observations.

The original collector remains unsynchronized. This prototype does not silently change its threading contract.

## Java files
- **LiquidMovementAnalyzer.java** — Compatibility facade retaining the original API and adding snapshot/analysis entry points.
- **LiquidMovementSnapshot.java** — Immutable defensive copy of observations with count and empty-state accessors.
- **LiquidMovementSettings.java** — Analysis-only maximum sample limit, default 10,000; does not limit recording.
- **LiquidMovementValidation.java** — Immutable validation state and diagnostic messages.
- **LiquidMovementValidator.java** — Checks missing inputs, positive analysis limit, sample-count limit and invalid externally supplied values.
- **LiquidMovementStatistics.java** — Immutable descriptive counts, adjacent transitions, minimum, maximum, mean, median, population standard deviation and average absolute adjacent change.
- **LiquidMovementAnalysisResult.java** — Combines validation and optional statistics.
- **LiquidMovementAnalysisEngine.java** — Calculates scalar distribution and adjacent-sequence metrics without mutating the snapshot.
- **LiquidMovementAnalysisService.java** — Coordinates validation and analysis with injectable dependencies.
- **LiquidMovementQuery.java** — Defines optional inclusive numeric bounds and sign selection (-1 negative, 0 zero, 1 positive; other values do not restrict sign).
- **LiquidMovementFilter.java** — Filters snapshots by optional bounds and sign and returns an unmodifiable result.
- **LiquidMovementReportFormatter.java** — Formats validation and descriptive statistics while stating interpretation limits.

## Example
```java
LiquidMovementAnalyzer analyzer = new LiquidMovementAnalyzer();
analyzer.record(0.12D);
analyzer.record(0.18D);
LiquidMovementAnalysisResult result = analyzer.analyze();
String report = new LiquidMovementReportFormatter().format(result);
```

## Interpretation and boundaries
The original source defines only finite scalar doubles. It does not define whether a value is liquid movement speed, vertical velocity, displacement, distance, a normalized score, or another measurement. It does not define units, coordinate system, sample interval, water/lava state, player position, movement mode, environmental modifiers, capture point, server correction behavior, or legitimate thresholds. The prototype therefore reports generic scalar statistics only. Statistics and changes are not evidence of cheating.

No Forge/Minecraft hooks, live movement capture, packet interception, liquid-state detection, physics model, thresholds, automated verdicts, punishments, GUI/HUD, persistence, networking, Supabase, AlphaClient Core, Alpha Launcher, rank or permission integration are included.

## Verification status
Source and documentation have been authored for the `mod-ideas` branch. Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases and in-game behavior have not been verified.
