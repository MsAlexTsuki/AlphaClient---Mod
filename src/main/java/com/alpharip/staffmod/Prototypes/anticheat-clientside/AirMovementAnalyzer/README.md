# Air Movement Analyzer Prototype

## Purpose

This prototype expands the original `AirMovementAnalyzer.java` scaffold. The source accepted finite double values, returned a defensive list, exposed a count and arithmetic average, and allowed the observations to be cleared.

## Preserved API

- `addObservation(double value)`
- `getObservations()`
- `getObservationCount()`
- `getAverage()`
- `clear()`

NaN and infinite values remain rejected. Empty input continues to produce an average of `0.0D` through the compatibility facade.

## Interpretation boundary

The original source does not define what a number represents. It does not specify blocks per tick, velocity, acceleration, vertical displacement, packet timing, coordinate axes, or a sampling interval. The prototype therefore stores each value as an opaque finite number. It does not attach a physical unit or infer a movement metric.

## Java file inventory

- **AirMovementAnalyzer.java** — Compatibility facade preserving addObservation(double), getObservations(), getObservationCount(), getAverage() and clear(); delegates to the expanded service.
- **AirMovementObservation.java** — Immutable raw numeric sample with insertion sequence and timestamp; no unit or physical meaning is assigned.
- **AirMovementObservationValidator.java** — Rejects NaN and infinite values, matching the original finite-number acceptance rule.
- **AirMovementObservationStore.java** — Replaceable storage contract for append, list, clear and count operations.
- **InMemoryAirMovementObservationStore.java** — Synchronized bounded process-local store with defensive snapshots and configurable capacity; defaults to 10,000 retained observations.
- **AirMovementStatistics.java** — Immutable descriptive-statistics result containing count, average, minimum, maximum, variance and standard deviation.
- **AirMovementStatisticsCalculator.java** — Calculates descriptive statistics from supplied samples and reports an explicit unavailable state for empty input.
- **AirMovementDelta.java** — Represents a numeric difference between two observation sequence positions without assuming units.
- **AirMovementTrend.java** — Labels a simple first-to-last comparison as increasing, decreasing, flat or insufficient data.
- **AirMovementTrendAnalyzer.java** — Performs a caller-thresholded first-to-last comparison; it is not predictive and does not issue detection verdicts.
- **AirMovementWindow.java** — Immutable collection representing a selected subset of observations.
- **AirMovementWindowSelector.java** — Selects the latest N observations or observations within an inclusive timestamp interval.
- **AirMovementQuery.java** — Carries optional numeric bounds, timestamp bounds and result limit for querying samples.
- **AirMovementFilter.java** — Filters observations by numeric and timestamp bounds and optionally retains the latest requested number.
- **AirMovementResultCode.java** — Defines accepted, invalid-value rejection and clear operation result codes.
- **AirMovementResult.java** — Carries typed ingestion outcome and explanatory text.
- **AirMovementEventType.java** — Defines local accepted, rejected and cleared diagnostic event categories.
- **AirMovementEvent.java** — Timestamped local diagnostic event model with a concise message.
- **AirMovementAnalysisSnapshot.java** — Immutable combined view of observations, statistics, simple trend and recent diagnostic events.
- **AirMovementAnalysisService.java** — Coordinates finite-value validation, sequence assignment, storage, statistics, snapshots, trend calculation and bounded local diagnostics.
- **AirMovementFormatter.java** — Formats statistics and snapshots into readable plain-text summaries.

## Data flow

1. A caller submits a numeric observation through the compatibility facade or service.
2. The validator rejects non-finite values.
3. Accepted values receive an insertion sequence and local timestamp.
4. The replaceable store retains observations in a bounded in-memory collection.
5. The calculator derives count, average, minimum, maximum, variance and standard deviation.
6. Window selection and query filtering provide subsets for further inspection.
7. The trend analyzer performs only a first-to-last numeric comparison using an explicit epsilon.
8. The snapshot and formatter expose descriptive results; no anti-cheat conclusion is produced.

## Boundaries

- No default units, movement formulas, sampling cadence or detection thresholds are invented.
- No Minecraft player state, movement packets or Forge events are read.
- No cheat detection, suspicion score, punishment or automated staff action is implemented.
- Storage and diagnostics are process-local; there is no file persistence.
- No GUI/HUD, Forge registration, Supabase, network activity or telemetry.
- No AlphaClient Core or `development` changes.
- No Alpha Launcher changes.
- No rank or permission changes.

## Verification status

The source, repository tree and documentation were inspected. Repository files are updated by this change. Compilation, automated tests, Forge compatibility and in-game behavior have not been verified.
