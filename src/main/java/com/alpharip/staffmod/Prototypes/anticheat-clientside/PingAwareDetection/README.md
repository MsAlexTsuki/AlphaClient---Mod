# PingAwareDetection prototype

## Original behavior preserved
The original `com.alpharip.staffmod.staffops.ideas.PingAwareDetection` stores caller-supplied `double` ping measurements. This prototype preserves `record(double)`, `snapshot()`, `average()` and `clear()`. It accepts finite values greater than or equal to zero; rejects NaN, infinities and negative values; preserves insertion order; returns an unmodifiable defensive-copy snapshot; returns 0.0 for an empty average; and retains the original double summation and unsynchronized, unbounded collector behavior.

## Expanded analysis
The optional analysis layer creates indexed samples and calculates count, minimum, maximum, mean, median, P95, P99, population standard deviation and range. A configurable high-side flag marks samples above mean plus a standard-deviation multiplier (default 1.5). This is a descriptive statistical heuristic only. The prototype also supports immutable index-window selection and before/after mean comparison.

## Java files
- **PingAwareDetection.java** — Preserves record(double), snapshot(), average() and clear() exactly, including finite/non-negative acceptance, insertion order, unmodifiable defensive-copy snapshots, zero for an empty average, original double summation and unsynchronized/unbounded storage. Adds snapshot and analysis entry points.
- **PingMeasurementSnapshot.java** — Adds an immutable defensive copy of ping samples preserving their original order.
- **PingAnalysisSettings.java** — Adds an analysis-only maximum sample count and configurable high-side outlier multiplier.
- **PingValidationIssue.java** — Adds an immutable indexed validation issue with a stable code and explanation.
- **PingValidationResult.java** — Adds an immutable collection of validation issues and overall validity state.
- **PingValidator.java** — Checks required inputs, positive analysis limit, finite non-negative multiplier, snapshot size and finite non-negative sample values.
- **PingSample.java** — Adds an immutable indexed ping measurement used by the analysis layer.
- **PingDistributionStatistics.java** — Stores count, minimum, maximum, mean, median, P95, P99, population standard deviation and range.
- **PingStatisticsCalculator.java** — Calculates descriptive statistics and interpolated percentiles from a sorted copy without changing source order.
- **PingOutlier.java** — Stores an indexed high-side observation and the statistical threshold used.
- **PingOutlierDetector.java** — Flags values above mean plus a configurable standard-deviation multiplier; flags are descriptive, not cheat verdicts.
- **PingAnalysisResult.java** — Combines validation, indexed samples, distribution statistics and outlier flags.
- **PingAnalysisService.java** — Coordinates validation, indexed sample creation, statistics and high-side statistical flags.
- **PingWindow.java** — Defines a validated half-open sample-index range.
- **PingWindowSelector.java** — Selects an immutable sample window without changing the source analysis.
- **PingComparison.java** — Compares before/after sample counts and means and exposes the mean delta.
- **PingReportFormatter.java** — Formats sample counts, central tendency, percentiles, spread and high-side flags with interpretation caveats.

## Example
```java
PingAwareDetection collector = new PingAwareDetection();
collector.record(48.0D);
collector.record(52.0D);
collector.record(180.0D);
PingAnalysisResult result = collector.analyze();
String report = new PingReportFormatter().format(result);
```

## Interpretation boundaries
- The source calls values ping but does not define unit, measurement endpoint, clock, sampling interval, transport, smoothing or whether values represent round-trip time.
- The prototype does not estimate latency from packet timestamps, correct movement thresholds or change another detector's behavior.
- High-side statistical flags can be caused by ordinary network variation and are not proof of cheating.
- The original collector remains unsynchronized and unbounded. The analysis cap applies only when creating an analysis result.
- No live network sampling, Minecraft/Forge hooks, packet interception, movement compensation, GUI/HUD, persistence, Supabase, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank or permission integration is included.

## Verification status
Source and documentation are committed on `mod-ideas`. Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, concurrency and in-game behavior have not been verified.
