# Aim Sequence Analyzer Prototype

## Purpose
Expands the original `AimSequenceAnalyzer` source, which stores finite scalar values in arrival order and exposes `record(double)`, `size()`, `snapshot()`, `mean()`, and `reset()`. The prototype preserves that facade and adds sequence metadata and analysis utilities.

## Included Java files
- **AimSequenceAnalyzer.java** — Preserves the original five-method facade.
- **AimSequencePoint.java / AimSequence.java** — Immutable indexed observations and sequence snapshots.
- **AimSequenceSettings.java** — Local enablement, bounded sample/window sizes, and trend tolerance.
- **AimSequenceClock.java / SystemAimSequenceClock.java** — Injectable timestamp source and system-clock implementation.
- **AimSequenceValidator.java** — Rejects non-finite values and invalid timestamps.
- **AimSequenceRepository.java / InMemoryAimSequenceRepository.java** — Storage contract and synchronized bounded in-memory implementation.
- **AimSequenceSampleResult.java** — Typed ingestion outcomes.
- **AimSequenceQuery.java / AimSequenceFilter.java** — Inclusive timestamp filtering that retains arrival order.
- **AimSequenceWindow.java** — Selects the latest configured number of filtered observations.
- **AimSequenceStatistics.java** — Count, minimum, maximum, mean, median, population standard deviation, and range.
- **AimSequenceTrend.java / AimSequenceDelta.java** — First-to-last trend and adjacent differences.
- **AimSequenceAnalysisResult.java** — Immutable analysis output.
- **AimSequenceEventType.java / AimSequenceEvent.java** — Bounded local diagnostic event records.
- **AimSequenceFormatter.java / AimSequenceAnalyzerService.java** — Summary formatting and orchestration.

## Behavior
- Values remain in arrival order; timestamps are metadata and do not reorder the sequence.
- Non-finite values are ignored by the compatibility facade, matching the source behavior. The service reports them as invalid.
- The default facade uses bounded in-memory storage; the oldest point is evicted at capacity.
- Sequence indices follow the latest retained index. After eviction, indices continue from the latest retained point.
- Empty statistics are zero-valued, so empty `mean()` remains `0.0`.
- Trend is a coarse first-to-last comparison with configurable tolerance, not a prediction or detection verdict.
- Query time bounds are inclusive; windowing occurs after filtering.
- Events are process-local diagnostic records only.

## Related prototypes
The repository already contains related work such as `AimAnalyzer`, `AimAccelerationAnalyzer`, and `Aim Pattern Library`. This is an additive scalar-sequence layer based on the exact source API; it does not replace or modify those prototypes.

## Integration boundaries and status
- **Present:** compatibility facade, immutable models, validation, bounded in-memory storage, filtering, windowing, statistics, deltas, trend classification, formatter, and service.
- **Not connected:** live Minecraft aim collection, Forge hooks, packet listeners, StaffMods GUI/menu, persistent storage, or production anti-cheat decisions.
- No Supabase, network calls, telemetry, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included.
- Compilation, automated tests, and in-game behavior have not been verified.

## Suggested verification before integration
1. Compile against the project's Java 8 / ForgeGradle configuration.
2. Check the original facade behavior, including ignored NaN/infinite values and empty mean.
3. Test capacity eviction, index progression, timestamp filtering, and window boundaries.
4. Test empty/single-point statistics, median, standard deviation, and trend tolerance.
5. Connect live data or UI only through a separately approved integration task.
