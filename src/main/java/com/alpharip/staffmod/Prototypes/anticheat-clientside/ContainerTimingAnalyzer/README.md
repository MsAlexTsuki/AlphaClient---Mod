# ContainerTimingAnalyzer — Container Timing Analysis Prototype

**Location:** `Prototypes/anticheat-clientside/ContainerTimingAnalyzer/`  
**Branch:** `mod-ideas`

## Source idea
The original class stores non-negative `long` timing samples and exposes `record`, `getCount`, `getSamples`, `getAverage` and `clear`. It does not specify a unit, sampling source or live event hook. The prototype preserves that collector API and treats every value as an opaque, unit-agnostic measurement.

## Java file inventory
- **ContainerTimingAnalyzer.java** — Preserves the original record/getCount/getSamples/getAverage/clear API and adds an optional analysis entry point.
- **ContainerTimingSample.java** — Represents one immutable sample with its sequence index and unit-agnostic numeric value.
- **ContainerTimingSettings.java** — Defines minimum/maximum sample counts, histogram bucket width and IQR outlier multiplier with validation and defaults.
- **ContainerTimingValidationResult.java** — Stores immutable validation issues and an explicit validity flag.
- **ContainerTimingValidator.java** — Checks missing input/settings, configured sample-count bounds, null samples and negative values.
- **ContainerTimingStatistics.java** — Calculates minimum, maximum, mean, median, population standard deviation, coefficient of variation, quartiles, interquartile range, P90, P95 and range.
- **ContainerTimingBucket.java** — Represents one histogram interval and its sample count.
- **ContainerTimingDistribution.java** — Groups samples into immutable, configurable-width histogram buckets.
- **ContainerTimingOutlier.java** — Stores the source index, value and reason for one IQR outlier candidate.
- **ContainerTimingOutlierDetector.java** — Identifies values outside configurable Tukey-style IQR fences; findings are statistical candidates, not cheat flags.
- **ContainerTimingTrend.java** — Represents a coarse first-half versus second-half trend and its direction.
- **ContainerTimingTrendAnalyzer.java** — Compares the average of the first and second halves of the supplied sequence.
- **ContainerTimingAnalysis.java** — Bundles validation, indexed samples, statistics, distribution, outlier candidates and trend.
- **ContainerTimingAnalyzerEngine.java** — Coordinates validation and computes the analysis result only for valid input.
- **ContainerTimingService.java** — Provides the service-level analysis entry point.
- **ContainerTimingReportFormatter.java** — Formats validation, statistical measures, outlier count, trend and distribution size into a readable report.

## Analysis capabilities
- Validate sample presence, null values, non-negative values and configured size limits.
- Calculate minimum, maximum, mean, median, standard deviation and coefficient of variation.
- Calculate quartiles, interquartile range, P90, P95 and total range.
- Build a configurable histogram distribution.
- Identify statistical outlier candidates using IQR fences.
- Compare first-half and second-half averages to provide a coarse sequence trend.
- Produce an immutable analysis result and readable report.

## Example
```java
ContainerTimingAnalyzer analyzer = new ContainerTimingAnalyzer();
analyzer.record(42L);
analyzer.record(45L);
analyzer.record(41L);
analyzer.record(110L);
ContainerTimingAnalysis analysis = analyzer.analyze(ContainerTimingSettings.defaults());
String report = new ContainerTimingReportFormatter().format(analysis);
```

## Interpretation limits
The source does not define whether a sample represents milliseconds, ticks, nanoseconds or another unit. The prototype therefore does not label values with a unit or convert them. IQR outliers and first-half/second-half trends are descriptive statistical indicators only. A high or unusual value is not proof of cheating. The trend calculation is intentionally coarse and is not a time-series model.

## Boundaries
- Samples are supplied by the caller; no Minecraft container, GUI, inventory or packet events are captured.
- No live container timing is measured, and no inventory action is modified.
- No predefined cheat thresholds, automatic verdicts, punishments, staff alerts, persistence, network service, Supabase or GUI are included.
- This is a standalone prototype and is not registered in AlphaClient Core or the `development` branch.

## Verification
The original source and repository paths were inspected. Repository write verification is performed after the commit. Compilation, automated tests, Java 8/Forge compatibility, statistical edge cases and in-game behavior have not been verified.
