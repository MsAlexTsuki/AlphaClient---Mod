# MovementSequenceAnalyzer — Descriptive scalar sequence prototype

## Preserved source API and behavior

The original public class stores finite caller-supplied scalar doubles. This prototype preserves the public class and all original methods: `record(double)`, `size()`, `snapshot()`, `mean()`, and `reset()`. It continues to ignore NaN and positive/negative infinity, stores values in insertion order, returns an unmodifiable defensive copy, returns `0.0D` for an empty mean, and uses insertion-order summation. The collector remains unsynchronized and unbounded. Added methods provide immutable snapshots and analysis entry points.

## Java files

- **MovementSequenceAnalyzer.java** — Preserves the original public class and record, size, snapshot, mean and reset methods. Preserves finite-value acceptance, ignored NaN/infinities, insertion-order storage, unmodifiable defensive-copy snapshots, empty mean 0.0D and original unsynchronized behavior. Adds snapshot and analysis entry points.
- **MovementSequenceSnapshot.java** — Adds an immutable defensive copy preserving sample insertion order.
- **MovementSequenceSettings.java** — Adds analysis-only sample limits (default 10,000) and optional percentile calculations without limiting recording.
- **MovementSequenceValidation.java** — Represents immutable validation status and diagnostics.
- **MovementSequenceValidator.java** — Checks missing inputs, invalid limits, excessive snapshots and invalid externally supplied values.
- **MovementSequenceStatistics.java** — Stores count, sign counts, adjacent rising/falling/equal counts, sum, mean, min/max, median, population variance/standard deviation, mean absolute adjacent step and nearest-rank percentiles.
- **MovementSequenceAnalysisResult.java** — Combines validation and optional statistics.
- **MovementSequenceAnalysisEngine.java** — Calculates descriptive distribution and sequence metrics, preserving insertion order for transitions and sorting a separate copy for distribution statistics.
- **MovementSequenceAnalysisService.java** — Coordinates validation and analysis with default or injected dependencies.
- **MovementSequenceQuery.java** — Validates optional inclusive value bounds and non-negative adjacent-step magnitude bounds.
- **MovementSequenceFilter.java** — Filters scalar values by inclusive range while preserving order and not mutating the snapshot.
- **MovementSequenceTransition.java** — Represents one adjacent pair with original indices, values, signed delta and absolute delta.
- **MovementSequenceTransitionBuilder.java** — Builds adjacent transitions in original sample order.
- **MovementSequenceWindow.java** — Represents a validated half-open index window.
- **MovementSequenceWindowSelector.java** — Selects an immutable copy of a requested index window without mutating source samples.
- **MovementSequenceReportFormatter.java** — Formats validation and statistics with explicit semantic limitations.

## Example

```java
MovementSequenceAnalyzer analyzer = new MovementSequenceAnalyzer();
analyzer.record(1.0D);
analyzer.record(2.0D);
analyzer.record(1.5D);
MovementSequenceAnalysisResult result = analyzer.analyze();
String report = new MovementSequenceReportFormatter().format(result);
```

## Interpretation and integration limits

The source defines only finite scalar values. It does not specify whether a value is a coordinate, velocity, distance, angle, score, or another measurement. It does not define units, sampling interval, player identity/state, movement mode, environmental modifiers, server corrections, or legitimate movement criteria. Statistics and transitions are descriptive only. No normalized movement score, pattern label, threshold, cheat classification, or action is inferred.

The filter selects individual scalar values by value bounds; adjacent-step bounds are query metadata for downstream callers and are not applied by the value filter. Index windows are half-open. Percentiles use the nearest-rank method. No Minecraft/Forge hooks, live movement capture, packet interception, persistence, networking, Supabase, GUI/HUD, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank or permission integration is included.

## Verification

The source and repository structure were inspected. Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, concurrency behavior, and in-game behavior have not been verified.
