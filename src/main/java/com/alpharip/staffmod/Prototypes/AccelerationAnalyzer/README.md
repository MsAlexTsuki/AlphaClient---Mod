# Acceleration Analyzer Prototype

## Purpose
Expands the original `AccelerationAnalyzer` list of finite numeric observations into an explicit-input acceleration analysis component. Callers provide values, source identifiers, and timestamps. The prototype does not collect player movement or derive acceleration from Minecraft physics.

## Java files
- **AccelerationAnalyzer.java** — Compatibility facade preserving `addObservation`, `getObservations`, `getObservationCount`, `getAverage`, and `clear`.
- **AccelerationSample.java / AccelerationSampleResult.java** — Immutable timestamped observations and explicit record outcomes.
- **AccelerationUnit.java** — Deliberately unspecified unit marker; the source idea does not define measurement units.
- **AccelerationSettings.java / AccelerationClock.java** — Enablement, bounded capacity/window settings, anomaly threshold, and injectable time source.
- **AccelerationValidator.java** — Rejects non-finite values, invalid timestamps, and overlong source identifiers.
- **AccelerationRepository.java / InMemoryAccelerationRepository.java** — Repository contract and synchronized process-local sample/anomaly storage.
- **AccelerationAnalyzerService.java** — Sample ingestion, bounded-window analysis, trend estimation, sudden-change detection, summaries, and clearing.
- **AccelerationWindow.java / AccelerationFilter.java** — Latest-N sample windows and source/time-range filtering.
- **AccelerationStatistics.java / AccelerationAnalysisResult.java / AccelerationTrend.java** — Count, minimum, maximum, mean, sample variance, standard deviation, and coarse trend result.
- **AccelerationAnomaly.java / AccelerationAnomalyType.java / AccelerationEvent.java** — Sudden-change metadata and explicit observation event model.
- **AccelerationSummary.java** — Aggregate sample and anomaly counts.
- **AccelerationFormatter.java** — Compact text representation for a future staff-facing panel or export adapter.

## Analysis behavior
- Values are treated as unitless numbers until a real observation source defines their meaning.
- Samples carry caller-provided timestamps and source IDs.
- The latest configured window is used for descriptive statistics and a coarse first-to-last trend.
- Sudden increases/decreases are recorded when the absolute delta between consecutive samples reaches the configured threshold.
- Timestamp monotonicity can be required; equal timestamps are accepted.
- Capacity and window sizes are bounded by settings.

## Boundaries and verification
- No Minecraft movement hooks, packet listeners, player tracking, physics conversion, or automatic observation collection are connected.
- No cheat verdict, ban, punishment, or player flag is produced. An anomaly is only a numerical threshold event and is not proof of cheating.
- The default repository is in-memory; data is lost when the process exits.
- The compatibility facade preserves the original raw-observation API. Its structured service is an additional separate analysis surface.
- No GUI, Forge registration, persistent storage, Supabase, network calls, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included.
- Compilation, automated tests, and in-game behavior have not been verified.
