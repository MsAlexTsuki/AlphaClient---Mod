# ClickDistributionAnalyzer Prototype

## Purpose

This prototype expands the original numeric-value collector into a modular descriptive distribution-analysis pipeline. A caller supplies a named dataset of finite numeric observations. The prototype validates it and calculates distribution statistics, quartiles, histogram buckets, exact-value frequencies, Tukey outlier flags and a readable report.

## Preserved original API

The compatibility facade `ClickDistributionAnalyzer` preserves the original public methods and behavior:

- `addValue(double value)` stores finite values and ignores NaN and positive/negative infinity.
- `getCount()` returns the number of accepted values.
- `getValues()` returns an immutable defensive copy.
- `getMean()` returns the arithmetic mean, or zero when empty.
- `clear()` removes all stored values.

The source does not define the unit, origin or interpretation of each double. This prototype therefore treats them as generic numeric observations. It does not assume CPS, milliseconds, click intervals, player input or any other unit.

## Java file inventory

- **ClickDistributionAnalyzer.java** — Compatibility facade preserving addValue, getCount, getValues, getMean and clear, including rejection of NaN and infinite inputs.
- **ClickDistributionSettings.java** — Immutable maximum dataset size, history limit, histogram bucket count and top-frequency limit, with bounded defaults.
- **ClickDistributionDataset.java** — Immutable named dataset containing a defensive copy of numeric observations and a caller-supplied capture timestamp.
- **ClickDistributionValidationIssue.java** — Identifies an invalid dataset field or observation index with an explanation.
- **ClickDistributionValidationResult.java** — Exposes an immutable collection of validation issues and a validity check.
- **ClickDistributionValidator.java** — Checks dataset identity, configuration, sample limits, capture time and each observation for null, NaN or infinity.
- **DistributionPercentile.java** — Small immutable percentile/value pair model for future percentile-specific presentation.
- **DistributionQuantiles.java** — Stores minimum, first quartile, median, third quartile, maximum and interquartile range.
- **DistributionStatistics.java** — Stores count, unique-value count, sum, mean, population variance and standard deviation, minimum, maximum, range, skewness and excess kurtosis.
- **DistributionBucket.java** — Represents one histogram interval, count and whether its upper edge is included.
- **DistributionHistogram.java** — Wraps ordered histogram buckets in an immutable collection.
- **DistributionFrequency.java** — Represents one exact numeric value and its occurrence count.
- **DistributionFrequencyTable.java** — Provides an immutable ranking of the most frequent exact values.
- **DistributionOutlier.java** — Identifies an observation outside a Tukey 1.5-IQR fence and retains its original source index.
- **DistributionOutlierAnalysis.java** — Stores lower/upper Tukey fences and an immutable list of statistical outlier flags.
- **DistributionShape.java** — Defines neutral distribution-shape labels based on skewness, including insufficient data.
- **DistributionAnalysis.java** — Combines dataset identity, aggregate statistics, quantiles, histogram, frequency ranking, outlier analysis and shape.
- **DistributionResultCode.java** — Defines typed accepted, invalid, duplicate and not-found operation outcomes.
- **DistributionResult.java** — Returns a typed result, explanatory message and optional analysis payload.
- **DistributionAnalyzerEngine.java** — Sorts observations and computes online population moments, interpolated quartiles, configurable histogram buckets, exact-value frequencies, Tukey outliers and a neutral skewness label.
- **DistributionRepository.java** — Defines a replaceable dataset save/find/list/remove/clear storage contract.
- **InMemoryDistributionRepository.java** — Implements synchronized insertion-ordered process-local dataset storage and immutable list snapshots.
- **DistributionQuery.java** — Carries an optional normalized dataset-ID substring.
- **DistributionFilter.java** — Filters dataset snapshots case-insensitively without mutating repository contents.
- **DistributionHistoryEntry.java** — Associates an analysis with the caller-supplied analysis timestamp.
- **DistributionHistory.java** — Defines add/list/clear operations for bounded analysis history.
- **InMemoryDistributionHistory.java** — Maintains synchronized newest-first process-local history with a configured retention limit.
- **DistributionEventType.java** — Defines local accepted, rejected and dataset-removed diagnostic categories.
- **DistributionEvent.java** — Stores one immutable diagnostic event with dataset ID, message and timestamp.
- **DistributionEventLog.java** — Maintains a synchronized bounded process-local diagnostic log and defensive snapshots.
- **DistributionReportFormatter.java** — Formats sample counts, central tendency, spread, quartiles, skewness, kurtosis, outlier count and histogram size into readable text.
- **DistributionService.java** — Coordinates validation, analysis, optional repository storage, filtering, bounded history, diagnostics and report formatting.

## Processing flow

1. A caller creates a `ClickDistributionDataset` with an ID, values and capture timestamp.
2. `ClickDistributionValidator` validates the ID, timestamp, configured size limit and finite values.
3. `DistributionAnalyzerEngine` calculates population moments using an online update, sorts values for interpolated quartiles, builds a configurable histogram, ranks exact numeric frequencies and applies Tukey 1.5-IQR fences.
4. `DistributionAnalysis` groups the immutable result models.
5. `DistributionService` coordinates validation, analysis, optional local dataset storage, filtering, history and diagnostics.
6. `DistributionReportFormatter` creates a readable plain-text summary.

## Example

```java
ClickDistributionSettings settings = ClickDistributionSettings.defaults();
DistributionService service = new DistributionService(
    settings,
    new InMemoryDistributionRepository(),
    new InMemoryDistributionHistory(settings.getHistoryLimit())
);

List<Double> values = new ArrayList<Double>();
values.add(1.0D);
values.add(1.5D);
values.add(1.5D);
values.add(2.0D);
values.add(8.0D);

ClickDistributionDataset dataset =
    new ClickDistributionDataset("sample-1", values, 1000L);
DistributionResult result = service.analyze(dataset, 1100L);
if (result.isAccepted()) {
    String report = service.format(result.getAnalysis());
}
```

## Metric interpretation

- **Population variance / standard deviation:** describe spread across the supplied dataset as a whole; they are not sample-estimator corrections.
- **Quartiles:** use linear interpolation at positions `p * (n - 1)`.
- **Histogram:** uses equal-width ranges between the observed minimum and maximum. The final bucket includes its upper edge. A constant-valued dataset uses one bucket.
- **Exact-value frequency:** ranks equal `Double` values by count, then by numeric value.
- **Tukey outliers:** values below `Q1 - 1.5 * IQR` or above `Q3 + 1.5 * IQR`. These are statistical flags, not invalid values or proof of suspicious behavior.
- **Skewness and excess kurtosis:** descriptive population-moment summaries. Small datasets or zero variance return zero for the unavailable shape moments.
- **Shape labels:** fixed descriptive skewness bands, not a statistical hypothesis test.

## Boundaries and verification

This prototype processes only finite numeric values explicitly supplied by a caller. It does not collect mouse input, subscribe to Minecraft/Forge events, inspect packets, infer CPS, identify players, issue automated cheat verdicts or apply punishments. It has no GUI, persistent storage, Supabase, network activity, telemetry, production registration, Core/development integration, Alpha Launcher integration or rank/permission changes. Repository and history implementations are process-local.

Compilation, automated tests, Java 8/Forge compatibility, numerical edge-case behavior and in-game behavior have not been verified.
