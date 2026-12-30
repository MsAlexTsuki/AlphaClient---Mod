# ClickIntervalAnalyzer Prototype

## Purpose

This prototype expands the original ClickIntervalAnalyzer data holder into a modular, caller-driven interval analysis pipeline. It accepts explicit click timestamps in milliseconds and derives the elapsed time between adjacent timestamps. It does not collect mouse input itself.

## Preserved original API

The compatibility facade `ClickIntervalAnalyzer` preserves all five original public methods:

- `addValue(double value)` stores finite values and rejects NaN and positive/negative infinity.
- `getCount()` returns the number of stored values.
- `getValues()` returns an immutable defensive copy.
- `getMean()` returns the arithmetic mean, or `0.0D` when empty.
- `clear()` removes the stored values.

The original source did not define the meaning or unit of its doubles. The facade therefore keeps them generic. The new click interval pipeline receives timestamp data only through `ClickIntervalSession`.

## Java file inventory

- **ClickIntervalAnalyzer.java** — Preserves the original `addValue(double)`, `getCount()`, `getValues()`, `getMean()` and `clear()` API. It continues to accept finite doubles only, returns an immutable defensive copy, returns `0.0D` for an empty mean, and adds a separate timestamp-session analysis entry point without reinterpreting legacy values.
- **ClickIntervalSettings.java** — Defines immutable, bounded limits for timestamp count, histogram bucket count, retained history and interval-window size, with a default configuration.
- **ClickIntervalSession.java** — Holds a session identifier, a defensive immutable copy of caller-supplied millisecond timestamps, and the capture timestamp.
- **ClickIntervalValidationIssue.java** — Identifies a validation field, optional timestamp index and human-readable reason.
- **ClickIntervalValidationResult.java** — Exposes an immutable issue list and a single validity check.
- **ClickIntervalValidator.java** — Rejects missing sessions/IDs/timestamp lists, fewer than two timestamps, oversized sessions, null or negative timestamps, timestamps out of chronological order, and negative capture times.
- **ClickIntervalSample.java** — Represents one interval between adjacent timestamps, including source indexes, start/end timestamps and elapsed milliseconds.
- **ClickIntervalQuantiles.java** — Stores minimum, first quartile, median, third quartile, maximum and interquartile range.
- **ClickIntervalStatistics.java** — Stores interval count, minimum/maximum/mean/median duration, population standard deviation, coefficient of variation, median absolute deviation and the descriptive event rate per second.
- **ClickIntervalBucket.java** — Represents one histogram bucket with lower/upper millisecond boundaries, count and upper-bound inclusion metadata.
- **ClickIntervalHistogram.java** — Provides an immutable ordered list of histogram buckets.
- **ClickIntervalOutlier.java** — Records an interval index and duration flagged outside the statistical Tukey fences.
- **ClickIntervalOutlierAnalysis.java** — Stores the lower/upper 1.5-IQR fences and an immutable list of flagged interval observations.
- **ClickIntervalWindow.java** — Stores the starting interval index, interval count and average duration for one consecutive analysis window.
- **ClickIntervalTrend.java** — Represents the comparison between early and later window means as insufficient data, stable, increasing or decreasing, with both means and their difference.
- **ClickIntervalAnalysis.java** — Immutable aggregate containing session identity, timestamp/interval totals, elapsed time, individual intervals, statistics, quantiles, histogram, outlier analysis, windows and trend.
- **ClickIntervalAnalyzerEngine.java** — Converts adjacent timestamps into intervals and calculates interpolated quartiles, population spread, CV, MAD, event rate, equal-width histogram buckets, Tukey outliers, fixed-size windows and a descriptive first-half/second-half trend.
- **ClickIntervalResultCode.java** — Defines accepted, invalid-session, duplicate-session, not-found, removed and cleared operation outcomes.
- **ClickIntervalResult.java** — Carries a typed result code, explanation and optional analysis payload.
- **ClickIntervalRepository.java** — Defines the replaceable save/find/list/remove/clear contract for session records.
- **InMemoryClickIntervalRepository.java** — Implements synchronized insertion-ordered process-local session storage and immutable list snapshots; duplicate or blank IDs are rejected.
- **ClickIntervalQuery.java** — Normalizes an optional session-ID substring filter using `Locale.ROOT`.
- **ClickIntervalFilter.java** — Filters session snapshots by case-insensitive ID substring without mutating repository contents.
- **ClickIntervalHistoryEntry.java** — Wraps one immutable analysis as a history record.
- **ClickIntervalHistory.java** — Defines add/list-newest-first/clear operations for analysis history.
- **InMemoryClickIntervalHistory.java** — Implements synchronized newest-first in-memory analysis history with a configured retention cap and defensive snapshots.
- **ClickIntervalEventType.java** — Defines local analysis-accepted, analysis-rejected, session-removed and history-cleared diagnostic categories.
- **ClickIntervalEvent.java** — Stores one immutable local diagnostic event with type, optional session ID, message and caller-supplied timestamp.
- **ClickIntervalEventLog.java** — Maintains a synchronized, bounded, newest-first diagnostic log with immutable snapshots.
- **ClickIntervalReportFormatter.java** — Produces a readable text report containing session totals, elapsed time, interval statistics, variability, rate, outlier count, histogram size and trend direction.
- **ClickIntervalService.java** — Coordinates validation, analysis, optional repository storage, duplicate checks, history, local events, filtering, removal and report formatting.

## Processing flow

1. A caller creates a `ClickIntervalSession` with an ID, ordered millisecond timestamps and a capture timestamp.
2. `ClickIntervalValidator` checks the session ID, timestamp list, sample limit, non-negative values, chronological order and capture timestamp.
3. `ClickIntervalAnalyzerEngine` derives one `ClickIntervalSample` for each adjacent timestamp pair.
4. The engine calculates minimum, maximum, mean, median, interpolated quartiles, population standard deviation, coefficient of variation and median absolute deviation.
5. The engine creates a configurable equal-width histogram, Tukey 1.5-IQR outlier flags and consecutive fixed-size windows.
6. `ClickIntervalTrend` summarizes the difference between the average of earlier windows and later windows. It reports insufficient data if fewer than two windows exist.
7. `ClickIntervalService` returns a typed result and can retain the analysis in bounded local history; optional session storage is process-local.
8. `ClickIntervalReportFormatter` creates a readable plain-text report.

## Example

```java
List<Long> timestamps = new ArrayList<Long>();
timestamps.add(1000L);
timestamps.add(1120L);
timestamps.add(1250L);
timestamps.add(1390L);
timestamps.add(1510L);

ClickIntervalSettings settings = ClickIntervalSettings.defaults();
ClickIntervalService service = new ClickIntervalService(settings);
ClickIntervalSession session =
    new ClickIntervalSession("session-1", timestamps, 1600L);

ClickIntervalResult result = service.analyze(session, 1700L);
if (result.isAccepted()) {
    String report = service.format(result.getAnalysis());
}
```

## Metric interpretation

- **Interval duration:** the difference between two adjacent supplied timestamps, in milliseconds.
- **Mean and median:** arithmetic and middle interval duration, respectively.
- **Population standard deviation:** spread of the observed intervals around their mean.
- **Coefficient of variation (CV):** population standard deviation divided by the mean; it expresses relative interval spread. If the mean is zero, CV is reported as zero to avoid division by zero.
- **Median absolute deviation (MAD):** median absolute distance from the median interval.
- **Quartiles:** linearly interpolated 25th, 50th and 75th percentiles over sorted interval values.
- **Histogram:** configurable equal-width ranges spanning the observed minimum and maximum. If every interval is identical, all observations are placed in the first bucket.
- **Outliers:** values outside the Tukey 1.5-IQR fences. These are statistical flags only.
- **Window trend:** compares mean interval durations from earlier and later consecutive windows. The stable band is a simple 5% of the first-half mean, with a minimum tolerance of 1 ms. It is not a calibrated behavioral threshold.
- **Events per second:** 1,000 divided by mean interval milliseconds; zero when mean interval is zero. It is a descriptive rate, not a verdict.

Repeated timestamps produce zero-millisecond intervals; they are retained rather than silently discarded.

## Boundaries and verification

This prototype only analyzes timestamps explicitly supplied by a caller. It does not capture mouse input, register Forge events, inspect packets, identify players, issue staff alerts, make automated cheat verdicts or apply punishments. The repository, history and diagnostic log are process-local. There is no GUI, disk/database persistence, Supabase, network activity, telemetry, production registration, AlphaClient Core integration, `development` integration, Alpha Launcher integration or rank/permission change.

Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.
