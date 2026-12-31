# Aim Change Analyzer Prototype

## Purpose
This prototype expands the original scalar observation store into a structured aim-change analysis component. It accepts finite numeric change values supplied by a caller; it does not calculate aim changes from live Minecraft input.

## Included files
- **AimChangeAnalyzer.java** — Compatibility facade preserving the original `record`, `size`, `snapshot`, `mean`, and `reset` methods; forwards accepted legacy values to the structured service.
- **AimChangeSample.java / AimChangeSampleResult.java** — Immutable source-tagged, timestamped scalar observation and typed ingestion result.
- **AimChangeSettings.java** — Enablement, bounded retention/window sizes, neutral band, and optional spike threshold.
- **AimChangeClock.java / SystemAimChangeClock.java** — Injectable timestamp source and system-clock implementation.
- **AimChangeValidator.java** — Validates source IDs, timestamps, and finite numeric values.
- **AimChangeRepository.java / InMemoryAimChangeRepository.java** — Replaceable storage contract and synchronized bounded in-memory implementation.
- **AimChangeQuery.java / AimChangeFilter.java** — Optional source/time filtering and chronological ordering.
- **AimChangeWindow.java** — Selects the newest configured number of observations.
- **AimChangeDirection.java / AimChangeClassification.java / AimChangeObservation.java** — Signed direction, neutral-band classification, and absolute magnitude.
- **AimChangeStatistics.java** — Count, positive/negative/zero counts, minimum, maximum, mean, median, sample standard deviation, and mean absolute magnitude.
- **AimChangeTrend.java** — Coarse first-to-last scalar trend.
- **AimChangeAnomaly.java** — Configurable absolute-value threshold crossing; not a cheat verdict.
- **AimChangeAnalysisResult.java** — Immutable filtered observations, classifications, anomalies, statistics, and trend.
- **AimChangeEventType.java / AimChangeEvent.java** — Local record/analyze/reset event records; no event bus or external delivery.
- **AimChangeFormatter.java** — Locale-neutral diagnostic summary.
- **AimChangeService.java** — Coordinates explicit ingestion, filtering, bounded analysis, classification, statistics, threshold observations, and bounded event history.

## Behavior
- The original `record(double)` ignores NaN and infinite values, matching the source idea. The other original methods retain their roles.
- Accepted values are stored in the legacy snapshot list and also forwarded to the structured service under source ID `legacy`.
- Structured callers can supply their own source ID and timestamp.
- The neutral threshold classifies values whose absolute magnitude is at or below the configured band as neutral.
- A spike is recorded only when the configured threshold is greater than zero and the absolute value exceeds it.
- Positive/negative counts are based on the sign of the raw value, independent of neutral classification.
- The trend compares the first and last values in the filtered chronological window; it is descriptive, not a predictive model.
- The in-memory repository evicts its oldest sample when capacity is reached.
- The legacy snapshot list is separate from the service repository. The legacy facade forwards writes to both, but a direct service reset or write does not rewrite the facade's legacy list.

## Integration boundaries and status
- **Present:** compatibility facade, explicit sample ingestion, validation, bounded in-memory storage, source/time filtering, windowing, sign/neutral classification, descriptive statistics, trend, configurable spike observations, formatter, and local event history.
- **Not connected:** Minecraft yaw/pitch capture, player tracking, packet/event listeners, Forge registration, StaffMods GUI/menu, automatic aim-change calculation, persistent storage, or production anti-cheat decisions.
- No Supabase, network calls, telemetry, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included.
- Compilation, automated tests, and in-game behavior have not been verified.

## Suggested verification before integration
1. Compile with the project's Java 8 / ForgeGradle toolchain.
2. Test NaN/infinity rejection, empty mean, immutable snapshots, and reset behavior.
3. Test positive, negative, zero, and neutral-band boundary classifications.
4. Test median and sample standard deviation for odd/even sample counts.
5. Test source/time filtering, chronological ordering, bounded eviction, and window limits.
6. Test spike threshold boundaries and event history limits.
7. Connect live input or a GUI only in a separately approved integration task.
