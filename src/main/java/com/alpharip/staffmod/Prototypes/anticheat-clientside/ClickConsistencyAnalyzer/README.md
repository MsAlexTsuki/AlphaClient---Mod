# ClickConsistencyAnalyzer Prototype

## Purpose

This prototype expands the original ClickConsistencyAnalyzer data holder into a modular, caller-driven timing-consistency analysis pipeline. It accepts explicit click timestamps in milliseconds, validates the session, calculates interval distribution metrics, compares consecutive timing windows and creates a readable report.

## Preserved original API

The compatibility facade `ClickConsistencyAnalyzer` retains the original public methods and behavior:

- `record(long sample)` stores only non-negative generic values.
- `getCount()` returns the number of stored values.
- `getSamples()` returns an immutable defensive copy.
- `getAverage()` returns the arithmetic mean, or zero when empty.
- `clear()` removes all stored values.

The original source does not define the unit or meaning of `sample`. The facade therefore does not reinterpret legacy samples as click timestamps. The new analysis pipeline receives timestamps only through `ClickConsistencySession`.

## Java file inventory

- **ClickConsistencyAnalyzer.java** — Preserves the original generic non-negative sample collector and all five public methods; the original sample unit remains unspecified.
- **ClickConsistencySettings.java** — Defines immutable session-size, history-retention, rolling-window and change-threshold settings with bounded values.
- **ClickConsistencySession.java** — Carries an immutable session identifier, caller-supplied millisecond timestamps and capture timestamp.
- **ClickConsistencyValidationIssue.java** — Identifies one invalid session field or timestamp index with an explanatory message.
- **ClickConsistencyValidationResult.java** — Exposes immutable validation issues and a validity check.
- **ClickConsistencyValidator.java** — Validates required IDs, configured sample limits, non-negative non-null timestamps, non-decreasing timestamp order and capture time.
- **ClickIntervalSample.java** — Represents the elapsed duration and source indexes of one adjacent-click interval.
- **ClickConsistencyBand.java** — Defines neutral variability bands, including an insufficient-data state; these do not classify player intent.
- **ClickConsistencyStatistics.java** — Stores session click count, interval count, elapsed time and whole-session average CPS.
- **ClickIntervalStatistics.java** — Stores interval minimum, maximum, mean, median, standard deviation, coefficient of variation, median absolute deviation and interval-derived CPS.
- **ClickConsistencyScore.java** — Provides a bounded descriptive regularity index derived from interval variability and its neutral variability band.
- **ClickConsistencyWindow.java** — Stores interval count, time boundaries, mean interval and coefficient of variation for one rolling window.
- **ClickConsistencyChange.java** — Describes the absolute variability change between adjacent rolling windows.
- **ClickConsistencyChangeDetector.java** — Finds adjacent rolling windows whose coefficient-of-variation difference meets the configured threshold.
- **ClickIntervalDistributionBucket.java** — Represents the number of intervals in one duration range.
- **ClickIntervalDistribution.java** — Exposes an immutable interval histogram.
- **ClickConsistencyAnalysis.java** — Combines session totals, interval statistics, descriptive score, rolling windows, change markers and histogram.
- **ClickConsistencyAnalyzerEngine.java** — Builds adjacent intervals and calculates aggregate metrics, median absolute deviation, variability, rolling windows, change markers and interval distribution.
- **ClickConsistencyResultCode.java** — Defines typed accepted and rejected analysis/session operation outcomes.
- **ClickConsistencyResult.java** — Returns a typed operation code, explanation and optional analysis payload.
- **ClickConsistencyRepository.java** — Defines the replaceable save/find/list/remove/clear session-storage contract.
- **InMemoryClickConsistencyRepository.java** — Implements synchronized insertion-ordered process-local session storage and defensive list snapshots.
- **ClickConsistencyQuery.java** — Carries an optional normalized session-ID substring.
- **ClickConsistencyFilter.java** — Filters session snapshots case-insensitively without mutating repository contents.
- **ClickConsistencyHistoryEntry.java** — Associates an analysis with the caller-supplied analysis timestamp.
- **ClickConsistencyHistory.java** — Defines add/list/clear operations for analysis history.
- **InMemoryClickConsistencyHistory.java** — Maintains synchronized newest-first analysis history with a configured retention limit.
- **ClickConsistencyEventType.java** — Defines local accepted, rejected and history-cleared diagnostic event categories.
- **ClickConsistencyEvent.java** — Stores one immutable local diagnostic event with session ID, message and timestamp.
- **ClickConsistencyEventLog.java** — Maintains a synchronized bounded process-local diagnostic log.
- **ClickConsistencyReportFormatter.java** — Formats session totals, interval variability, score, rolling windows and detected changes into readable text.
- **ClickConsistencyService.java** — Coordinates validation, analysis, optional repository storage, filtering, bounded history, diagnostics and report formatting.

## Processing flow

1. A caller creates a `ClickConsistencySession` with an ID, ordered millisecond timestamps and a capture timestamp.
2. `ClickConsistencyValidator` rejects missing IDs, invalid timestamps, backwards time and sessions over the configured sample limit.
3. `ClickConsistencyAnalyzerEngine` derives adjacent intervals and calculates minimum, maximum, mean, median, standard deviation, coefficient of variation and median absolute deviation.
4. The engine creates a fixed-range interval histogram and non-overlapping rolling interval windows.
5. `ClickConsistencyChangeDetector` compares adjacent rolling windows and marks changes that meet the configured absolute coefficient-of-variation delta.
6. `ClickConsistencyService` returns a typed result and optionally retains the analysis in bounded local history.
7. `ClickConsistencyReportFormatter` creates a plain-text summary.

## Example

```java
ClickConsistencySettings settings = ClickConsistencySettings.defaults();
ClickConsistencyService service = new ClickConsistencyService(
    settings,
    new InMemoryClickConsistencyRepository(),
    new InMemoryClickConsistencyHistory(settings.getHistoryLimit())
);

List<Long> timestamps = new ArrayList<Long>();
timestamps.add(1000L);
timestamps.add(1100L);
timestamps.add(1200L);
timestamps.add(1300L);
timestamps.add(1400L);

ClickConsistencySession session =
    new ClickConsistencySession("session-1", timestamps, 1500L);
ClickConsistencyResult result = service.analyze(session, 1600L);
if (result.isAccepted()) {
    String report = service.format(result.getAnalysis());
}
```

## Metric interpretation

- **Coefficient of variation (CV):** population standard deviation divided by the mean interval. It describes relative interval spread.
- **Median absolute deviation (MAD):** robust summary of the absolute distance from the median interval.
- **Descriptive consistency index:** bounded transformation of CV, calculated as `100 / (1 + CV)`. It is a mathematical summary, not a probability, confidence level or cheat score.
- **Variability bands:** fixed descriptive ranges used to summarize CV. They are not calibrated against player populations and must not be interpreted as evidence of automation.
- **Window changes:** absolute CV differences between adjacent non-overlapping windows. A change can have many causes and does not identify a cause.

Repeated timestamps create zero-duration intervals. The calculations handle these as zero intervals; they are not silently discarded.

## Boundaries and verification

This prototype analyzes only timestamps explicitly supplied by a caller. It does not collect mouse input, subscribe to Minecraft/Forge events, inspect packets, identify players, issue staff alerts, make automated cheat verdicts or apply punishments. Repository, history and diagnostics are process-local. There is no GUI, persistent storage, Supabase, network activity, telemetry, production registration, Core/development integration, Alpha Launcher integration or rank/permission change.

Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.
