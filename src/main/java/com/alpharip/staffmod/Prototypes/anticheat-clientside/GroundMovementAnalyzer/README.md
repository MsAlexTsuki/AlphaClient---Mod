# GroundMovementAnalyzer

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/GroundMovementAnalyzer/`  
**Branch:** `mod-ideas`

## Purpose

This prototype expands the original numeric observation list into an optional descriptive-analysis pipeline. The source does not identify what the supplied doubles represent, so this prototype does not assign units or assume that a value is a Y-coordinate, velocity, displacement, ground-distance, or collision result.

## Preserved source API and behavior

The original class remains in package `com.alpharip.staffmod.staffops.ideas` and remains non-final. It preserves all five original public methods:

- `addObservation(double value)`
- `getObservations()`
- `getObservationCount()`
- `getAverage()`
- `clear()`

Behavior preserved:
- NaN and positive/negative infinity are ignored by `addObservation`.
- Every finite double is appended in insertion order without normalization.
- `getObservations()` returns an unmodifiable defensive copy.
- `getObservationCount()` returns the number of stored values.
- `getAverage()` returns `0.0D` for an empty list; otherwise it sums in insertion order using Java double arithmetic and divides by the number of observations. This retains the source's floating-point overflow/rounding behavior.
- `clear()` removes all stored observations.
- Recording is not capped. The optional maximum is applied only during analysis.
- Access to the mutable collection is synchronized in the expanded implementation.

## Java files

- **GroundMovementAnalyzer.java** — Preserves the original package, non-final class, five public methods, finite-value filter, insertion order, defensive getter, empty-average result, and insertion-order average calculation. Adds synchronized access, immutable snapshots, and optional analysis.
- **GroundMovementSnapshot.java** — Provides an immutable defensive copy of numeric observations.
- **GroundMovementAnalysisSettings.java** — Defines an analysis-only maximum observation count, default 10,000; recording remains uncapped.
- **GroundMovementValidation.java** — Stores immutable structural diagnostics and validity state.
- **GroundMovementValidator.java** — Checks missing inputs, invalid analysis limits, over-limit snapshots, null entries, and non-finite values in externally created snapshots.
- **GroundMovementStatistics.java** — Stores sample count, negative/zero/positive counts, minimum, maximum, average, and median.
- **GroundMovementAnalysisResult.java** — Combines validation and optional statistics.
- **GroundMovementAnalysisEngine.java** — Calculates descriptive statistics. The average uses insertion-order summation to match the original method's arithmetic behavior; median uses a separately sorted copy and does not reorder stored observations.
- **GroundMovementAnalysisService.java** — Provides default-settings and caller-configured analysis entry points.
- **GroundMovementReportFormatter.java** — Produces readable reports and states that numeric observations alone do not establish ground contact or prove cheating.

## Example

```java
GroundMovementAnalyzer analyzer = new GroundMovementAnalyzer();
analyzer.addObservation(0.12D);
analyzer.addObservation(0.18D);
analyzer.addObservation(-0.03D);

GroundMovementAnalysisResult result = analyzer.analyze();
String report = new GroundMovementReportFormatter().format(result);
```

The example values are illustrative only. The original source does not define their meaning or units.

## Boundaries and verification

- No Minecraft/Forge movement hooks, player/world lookup, collision checks, block-state inspection, packet capture, or event subscription.
- No ground-contact inference, coordinate interpretation, physics model, movement threshold, flight detection, confidence score, alert, punishment, or cheat verdict.
- No persistence, networking, Supabase, GUI, HUD, AlphaClient Core, Alpha Launcher, rank, or permission integration.
- Compilation, automated tests, Java 8/Forge compatibility, concurrency stress testing, and in-game behavior have not been verified.
