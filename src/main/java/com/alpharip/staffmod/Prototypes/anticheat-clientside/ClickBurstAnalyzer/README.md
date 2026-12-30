# ClickBurstAnalyzer Prototype

## Purpose

This prototype expands the original sample collector into a modular click-burst analysis pipeline. It accepts an explicit session containing click timestamps in milliseconds, validates the input, calculates descriptive timing statistics, finds high-rate windows using configurable thresholds, and produces local reports and history.

## Preserved original API

`ClickBurstAnalyzer` retains the original public methods and behavior:

- `record(long sample)` stores only non-negative sample values.
- `getCount()` returns the number of stored values.
- `getSamples()` returns an immutable defensive copy.
- `getAverage()` returns the arithmetic mean, or zero when empty.
- `clear()` removes all stored values.

The source idea does not define the unit or meaning of its generic `sample` argument. The compatibility facade therefore does not reinterpret these values as timestamps. The new timestamp-based analysis uses the separate `ClickBurstSession` input model.

## Java file inventory

- **ClickBurstAnalyzer.java** — Preserves the original generic non-negative sample collector and all five public methods; legacy samples are not assumed to be timestamps.
- **ClickBurstSettings.java** — Stores the timestamp-window width, minimum click count, minimum CPS threshold, maximum session size and bounded history limit.
- **ClickBurstSession.java** — Carries an immutable session ID, ordered caller-supplied millisecond timestamps and capture timestamp.
- **ClickBurstValidationIssue.java** — Describes one invalid field or sample index with a readable explanation.
- **ClickBurstValidationResult.java** — Exposes an immutable issue list and a single validity check.
- **ClickBurstValidator.java** — Checks session identity, settings, sample limits, non-negative timestamps, null values, non-decreasing timestamp order and capture time.
- **ClickBurstIntervalStatistics.java** — Stores interval count, minimum, maximum, mean, median, standard deviation and interval-derived average CPS.
- **ClickBurstStatistics.java** — Stores total click count, interval count, elapsed duration and whole-session average CPS.
- **ClickBurstWindow.java** — Describes one qualifying high-rate window, including sample indexes, count, start/end timestamps and calculated CPS.
- **ClickBurstDetection.java** — Packages all detected windows together with the exact configured thresholds.
- **ClickBurstDetector.java** — Scans ordered timestamps with a sliding window and records windows meeting both configured count and CPS thresholds.
- **ClickBurstDistributionBucket.java** — Represents the click count in one half-open timeline bucket.
- **ClickBurstDistribution.java** — Provides an immutable ordered collection of timeline buckets.
- **ClickBurstAnalysis.java** — Combines session totals, interval statistics, burst detection and timeline distribution.
- **ClickBurstAnalyzerEngine.java** — Calculates interval statistics, whole-session CPS, timeline buckets and qualifying burst windows from a validated session.
- **ClickBurstResultCode.java** — Defines typed outcomes for successful and rejected analysis operations.
- **ClickBurstResult.java** — Returns the operation code, explanation and optional analysis payload.
- **ClickBurstRepository.java** — Defines the replaceable save/find/list/remove/clear session-storage contract.
- **InMemoryClickBurstRepository.java** — Implements synchronized, insertion-ordered process-local session storage with defensive list snapshots.
- **ClickBurstQuery.java** — Carries an optional normalized session-ID substring query.
- **ClickBurstFilter.java** — Filters session snapshots case-insensitively without mutating repository data.
- **ClickBurstHistoryEntry.java** — Associates an analysis result with the caller-supplied analysis timestamp.
- **ClickBurstHistory.java** — Defines the add/list/clear contract for analysis history.
- **InMemoryClickBurstHistory.java** — Maintains a synchronized, newest-first analysis history with a configured retention limit.
- **ClickBurstEventType.java** — Defines local analyzed, rejected and history-cleared diagnostic event categories.
- **ClickBurstEvent.java** — Stores one immutable local diagnostic event with session ID, message and timestamp.
- **ClickBurstEventLog.java** — Maintains a synchronized bounded in-memory diagnostic event list.
- **ClickBurstReportFormatter.java** — Formats session totals and each detected burst window into readable plain text.
- **ClickBurstService.java** — Coordinates validation, analysis, optional repository storage, history, diagnostics, filtering and report formatting.

## Analysis flow

1. A caller constructs a `ClickBurstSession` with an ID, an ordered list of millisecond timestamps and a capture timestamp.
2. `ClickBurstValidator` checks required values, the configured sample limit and timestamp ordering.
3. `ClickBurstAnalyzerEngine` calculates session CPS, interval mean/median/minimum/maximum/standard deviation and a timeline distribution.
4. `ClickBurstDetector` scans each timestamp window and records qualifying windows when both minimum-click and minimum-CPS thresholds are met.
5. `ClickBurstService` returns a typed result and can retain the analysis in bounded in-memory history and diagnostic events.
6. `ClickBurstReportFormatter` creates a readable plain-text report.

## Example

```java
ClickBurstSettings settings = ClickBurstSettings.defaults();
ClickBurstService service = new ClickBurstService(
    settings,
    new InMemoryClickBurstRepository(),
    new InMemoryClickBurstHistory(settings.getHistoryLimit())
);

List<Long> timestamps = new ArrayList<Long>();
timestamps.add(1000L);
timestamps.add(1080L);
timestamps.add(1160L);
timestamps.add(1240L);
timestamps.add(1320L);

ClickBurstSession session = new ClickBurstSession("session-1", timestamps, 1400L);
ClickBurstResult result = service.analyze(session, 1500L);
if (result.isAccepted()) {
    String report = service.format(result.getAnalysis());
}
```

## Interpretation and boundaries

A burst window means only that the supplied timestamps met the configured mathematical thresholds. It is not proof of cheating, an automated suspicion score, or a punishment recommendation. The output must be interpreted alongside legitimate context such as input devices, game conditions, server timing and other evidence by a separately authorized system.

This prototype does not collect mouse input, subscribe to Minecraft/Forge events, inspect packets, identify players, issue staff alerts, make automated cheat verdicts or apply punishments. The legacy facade remains a generic value collector. Timestamp analysis only runs when a caller explicitly supplies a session.

Repository, history and diagnostic events are process-local. There is no GUI, persistent storage, Supabase, network activity, telemetry, production registration, Core/development integration, Alpha Launcher integration or rank/permission change.

## Verification status

The repository tree and documentation are part of this change. Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.
