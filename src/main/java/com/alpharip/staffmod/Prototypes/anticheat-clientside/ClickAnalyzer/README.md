# ClickAnalyzer Prototype

## Purpose

This prototype expands the original timestamp collector into a modular, caller-driven click analysis component. It accepts timestamp samples explicitly supplied by another component and calculates descriptive timing statistics.

## Preserved original API

`ClickAnalyzer` retains `addClick(long)`, `getClickTimestamps()`, `averageClicksPerSecond()` and `clear()`. The average continues to use the first and last timestamp in insertion order, returns zero for fewer than two samples or a non-positive elapsed duration, and counts intervals (`sample count - 1`). The timestamp getter returns an immutable defensive copy. The class does not listen for mouse input.

## Java file responsibilities

- **ClickAnalyzer.java** — Maintains the original public facade: addClick, getClickTimestamps, averageClicksPerSecond and clear. It retains insertion-order averaging, returns immutable defensive snapshots and does not collect mouse input.
- **ClickSample.java** — Represents one timestamped click and its sequence index for downstream processing.
- **ClickSession.java** — Groups explicitly supplied click timestamps under a session identifier and exposes an immutable copy of the input list.
- **ClickSettings.java** — Defines maximum session size, retained history size, distribution bucket width, burst-window width and burst threshold, with bounded minimums and defaults.
- **ClickValidationIssue.java** — Identifies an invalid session property or timestamp index and explains the validation problem.
- **ClickValidationResult.java** — Provides an immutable collection of validation issues and a single validity check.
- **ClickValidator.java** — Checks session identity, configured click limits, null or negative timestamps and timestamps that move backwards in the supplied sequence.
- **ClickInterval.java** — Models the elapsed milliseconds between two adjacent clicks and exposes the corresponding interval CPS.
- **ClickIntervalStatistics.java** — Stores interval count, minimum, maximum, arithmetic mean, median, standard deviation and interval-derived average CPS.
- **ClickDistributionBucket.java** — Represents one time bucket and its number of click events.
- **ClickDistribution.java** — Wraps the ordered click-distribution buckets in an immutable collection.
- **ClickBurst.java** — Describes a detected high-rate click window, including sample indexes, count, timestamps and calculated CPS.
- **ClickBurstDetector.java** — Scans timestamp windows and reports windows meeting the configured minimum sample count and CPS threshold; these are descriptive signals, not cheat verdicts.
- **ClickRhythm.java** — Stores the interval coefficient of variation and a neutral human-readable timing description.
- **ClickRhythmAnalyzer.java** — Calculates interval variability and labels the observed timing as very consistent, moderately consistent or variable without attributing intent.
- **ClickStatistics.java** — Stores session-level click count, interval count, elapsed duration and average CPS.
- **ClickAnalysis.java** — Combines session statistics, interval statistics, time distribution, burst windows and rhythm description into one immutable analysis result.
- **ClickAnalyzerEngine.java** — Builds intervals, calculates descriptive statistics, groups timestamps into time buckets and delegates burst and rhythm analysis.
- **ClickResultCode.java** — Defines typed outcomes for session storage operations.
- **ClickResult.java** — Returns an operation result code and explanatory message to callers.
- **ClickRepository.java** — Defines the storage contract for saving, finding, listing, removing and clearing click sessions.
- **InMemoryClickRepository.java** — Implements synchronized process-local session storage and returns immutable list snapshots.
- **ClickQuery.java** — Holds an optional case-insensitive session-ID search term.
- **ClickFilter.java** — Filters stored sessions by their identifier without modifying the source collection.
- **ClickHistoryEntry.java** — Associates an analysis result with its session identifier and caller-provided analysis timestamp.
- **ClickHistory.java** — Defines operations for adding, listing and clearing analysis history.
- **InMemoryClickHistory.java** — Stores newest-first analysis entries and enforces a configured in-memory retention limit.
- **ClickReportFormatter.java** — Creates a readable plain-text report containing click totals, average CPS, interval statistics, rhythm description and burst counts.
- **ClickAnalysisService.java** — Coordinates validation, session storage, analysis, filtering, bounded history and report generation behind one service API.

## Capabilities

- Validate click sessions and timestamp ordering.
- Calculate average CPS and interval mean, median, minimum, maximum and standard deviation.
- Build configurable time-distribution buckets.
- Describe interval rhythm using coefficient of variation.
- Identify high-rate timestamp windows using a configurable threshold.
- Store, search and remove sessions; retain a bounded in-memory analysis history.
- Produce readable text reports.

## Interpretation and boundaries

All results are descriptive statistics over caller-provided timestamps. Consistent timing or a detected burst is not proof of cheating and is not a probability or automated verdict. The prototype does not hook mouse events, inspect Minecraft/Forge input, capture packets, identify players, issue staff alerts, punish players or determine legitimate input. Repository and history are process-local. There is no GUI, persistent storage, Supabase, telemetry, production registration, Core/development integration, launcher integration or rank/permission change.

## Verification

Repository structure and documentation are included in the change. Compilation, automated tests and in-game behavior have not been verified.
