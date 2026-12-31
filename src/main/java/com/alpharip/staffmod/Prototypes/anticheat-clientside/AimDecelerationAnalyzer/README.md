# Aim Deceleration Analyzer Prototype

## Purpose
This prototype expands the original scalar observation store into a structured analysis of changes in absolute angular speed. The source idea only stores caller-supplied finite numbers; this prototype explicitly interprets those values as signed angular-velocity samples when using its structured service. It does not derive velocity from Minecraft input.

## Included files
- **AimDecelerationAnalyzer.java** — Compatibility facade preserving the original `record`, `size`, `snapshot`, `mean`, and `reset` methods; forwards accepted legacy values to the structured service.
- **AimVelocitySample.java / AimVelocitySampleResult.java** — Immutable source-tagged, timestamped signed velocity sample and typed ingestion result.
- **AimDecelerationSettings.java** — Enablement, bounded retention/window sizes, steady-change tolerance, and minimum deceleration-rate threshold.
- **AimVelocityClock.java / SystemAimVelocityClock.java** — Injectable timestamp source and system-clock implementation.
- **AimVelocityValidator.java** — Validates source IDs, timestamps, and finite velocity values.
- **AimVelocityRepository.java / InMemoryAimVelocityRepository.java** — Replaceable storage contract and synchronized bounded in-memory implementation.
- **AimVelocityQuery.java / AimVelocityFilter.java** — Optional source/time filtering and chronological ordering.
- **AimVelocityWindow.java** — Selects the newest configured number of samples.
- **AimDecelerationType.java / AimDecelerationObservation.java** — Classifies adjacent same-source samples as decelerating, accelerating, or steady based on change in absolute speed; calculates speed-loss rate per second.
- **AimDecelerationStatistics.java** — Count, type counts, minimum, maximum, mean, median, and sample standard deviation of pairwise deceleration rates.
- **AimDecelerationAnomaly.java** — Records positive deceleration rates exceeding the configured threshold.
- **AimDecelerationTrend.java** — Coarse first-to-last trend of pairwise deceleration rates.
- **AimDecelerationAnalysisResult.java** — Immutable sample, pairwise observation, anomaly, statistics, and trend output.
- **AimDecelerationEventType.java / AimDecelerationEvent.java** — Local record/analyze/reset event records; no event bus or external delivery.
- **AimDecelerationFormatter.java** — Locale-neutral diagnostic summary.
- **AimDecelerationService.java** — Coordinates explicit ingestion, filtering, bounded windows, pairwise speed-change calculations, statistics, threshold observations, and bounded event history.

## Behavior
- The original `record(double)` ignores NaN and infinite values. The other original methods retain their roles.
- Accepted legacy values are stored in the facade snapshot list and forwarded to the structured service as signed velocity samples under source ID `legacy`.
- Structured callers can supply source IDs and timestamps explicitly.
- Deceleration is calculated from the decrease in absolute speed between two consecutive same-source samples divided by elapsed seconds. A positive rate therefore means speed was lost; a negative rate means speed increased.
- Samples with equal or decreasing timestamps are skipped for pairwise calculations. Pairs from different sources are never compared.
- The steady tolerance classifies small absolute-speed changes as steady. The optional anomaly threshold records only positive deceleration rates strictly greater than the configured value; zero disables anomaly records.
- The service stores samples in a bounded in-memory repository and evicts the oldest sample when capacity is reached.
- The legacy facade list and structured repository are separate data paths. Direct service writes/reset do not rewrite the facade's legacy list.

## Integration boundaries and status
- **Present:** compatibility facade, explicit sample ingestion, validation, bounded in-memory storage, source/time filtering, windowing, pairwise speed-loss calculations, acceleration/deceleration/steady classification, descriptive statistics, coarse trend, threshold observations, formatter, and local event history.
- **Not connected:** Minecraft yaw/pitch capture, player tracking, packet/event listeners, Forge registration, StaffMods GUI/menu, automatic velocity calculation, persistent storage, or production anti-cheat decisions.
- No Supabase, network calls, telemetry, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included.
- Compilation, automated tests, and in-game behavior have not been verified.

## Suggested verification before integration
1. Compile with the project's Java 8 / ForgeGradle toolchain.
2. Test NaN/infinity rejection, empty mean, immutable snapshots, and reset behavior.
3. Test positive and negative signed velocities, including direction reversal where absolute speed changes.
4. Test pairwise deceleration rate calculations over different elapsed intervals.
5. Test same-source pairing, cross-source exclusion, and equal/out-of-order timestamp skipping.
6. Test steady tolerance, anomaly threshold boundaries, and trend calculations.
7. Test filtering, chronological ordering, bounded eviction, window limits, and event history limits.
8. Connect live input or a GUI only in a separately approved integration task.
