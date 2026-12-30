# KnockbackMovementAnalyzer — scalar movement observation prototype

## Purpose
This standalone expansion analyzes scalar values explicitly supplied by a caller. The source provides only a finite-number observation store. It does not collect player movement, identify knockback events, calculate velocity, or determine whether movement is legitimate.

## Original API and behavior preserved
The original package and non-final public `KnockbackMovementAnalyzer` class are retained. The following public methods remain:
- `record(double value)` — accepts finite values and ignores NaN and positive/negative infinity.
- `size()` — returns the number of accepted values.
- `snapshot()` — returns an unmodifiable defensive copy in insertion order.
- `mean()` — returns 0.0 for an empty collection; otherwise sums values in insertion order using double arithmetic and divides by the count.
- `reset()` — clears the stored values.

The original class was not synchronized, and the prototype does not silently change its threading contract. Additive `createSnapshot()` and `analyze()` methods provide access to the extended analysis.

## Java files
- **KnockbackMovementAnalyzer.java** — Preserves the original non-final public class and all five original methods, finite-value acceptance, ignored non-finite values, insertion order, unmodifiable defensive-copy snapshot, empty mean of 0.0, insertion-order summation, and reset behavior. Adds `createSnapshot()` and `analyze()`.
- **KnockbackMovementSnapshot.java** — Adds an immutable defensive copy of scalar observations, preserving order and exposing count and empty-state accessors.
- **KnockbackMovementSettings.java** — Adds an analysis-only maximum sample count, defaulting to 10,000. It does not limit the original recording method.
- **KnockbackMovementValidation.java** — Adds immutable validation state and diagnostic messages.
- **KnockbackMovementValidator.java** — Checks missing inputs, non-positive analysis limits, oversized snapshots, and null/non-finite values in externally constructed snapshots. Non-finite values cannot be added through the original recorder.
- **KnockbackMovementStatistics.java** — Stores sample count, negative/zero/positive totals, rising/falling/equal adjacent transitions, minimum, maximum, mean, median, nearest-rank P90/P95, population standard deviation, and average absolute adjacent change.
- **KnockbackMovementAnalysisResult.java** — Combines structural validation with optional descriptive statistics.
- **KnockbackMovementAnalysisEngine.java** — Computes distribution and sequence metrics. Uses insertion order for the mean and adjacent comparisons, a separate sorted copy for distribution metrics, nearest-rank percentiles, and population standard deviation. Does not reorder or mutate the source snapshot.
- **KnockbackMovementAnalysisService.java** — Coordinates validation and analysis with default or injected dependencies.
- **KnockbackMovementQuery.java** — Defines optional inclusive minimum/maximum values and optional negative/zero/positive sign criteria.
- **KnockbackMovementFilter.java** — Filters finite observations by supplied bounds and sign criteria, returning an unmodifiable list.
- **KnockbackMovementReportFormatter.java** — Produces readable validation and statistical reports while stating the source's semantic limitations.

## Example
```java
KnockbackMovementAnalyzer analyzer = new KnockbackMovementAnalyzer();
analyzer.record(0.42D);
analyzer.record(0.51D);
KnockbackMovementAnalysisResult result = analyzer.analyze();
String report = new KnockbackMovementReportFormatter().format(result);
```

## Interpretation boundaries
The original source names the class after knockback movement but stores only caller-provided scalar doubles. It does not define whether a value is velocity, displacement, distance, a normalized score, an axis component, or another measurement. It does not define units, coordinate system, sample interval, capture point, knockback source, expected physics, player/environment state, potion/effect modifiers, server correction behavior, or legitimate thresholds. No semantic assumptions or cheat classifications were introduced. Negative finite values are accepted by the original recorder and remain accepted.

No Minecraft/Forge hooks, live movement or packet capture, knockback event detection, physics calculations, persistence, networking, Supabase, GUI/HUD, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank, or permission integration was added.

Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, concurrency behavior, and in-game behavior have not been verified.
