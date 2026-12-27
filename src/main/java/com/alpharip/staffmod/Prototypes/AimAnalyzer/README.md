# Aim Analyzer Prototype

## Purpose
This prototype expands the original `AimAnalyzer` idea, which stores caller-supplied timestamped yaw/pitch samples, into a structured rotation-analysis layer. It does not collect live player rotations.

## Included files
- **AimAnalyzer.java** — Preserves the original nested `Sample`, `add`, `getSamples`, and `clear` API; exposes the separate structured service.
- **AimSample.java / AimSampleResult.java** — Immutable source-tagged yaw/pitch input and typed ingestion result.
- **AimAnalysisSettings.java** — Enablement, bounded sample/window sizes, and optional angular-speed/acceleration thresholds.
- **AimClock.java / SystemAimClock.java** — Injectable timestamp source and system-clock implementation.
- **AimValidator.java** — Validates source IDs, non-negative timestamps, and finite yaw/pitch values.
- **AimRepository.java / InMemoryAimRepository.java** — Replaceable storage contract and synchronized bounded process-local implementation.
- **AimQuery.java / AimFilter.java** — Optional source/time filtering and chronological ordering.
- **AimWindow.java** — Selects the latest configured number of samples.
- **AimRotationDelta.java** — Calculates shortest-path yaw changes, pitch changes, elapsed time, per-axis angular rates, and combined angular speed.
- **AimStatistics.java / AimTrend.java** — Descriptive angular-speed statistics and a coarse first-to-last trend.
- **AimAnomalyType.java / AimAnomaly.java** — Configurable numerical threshold observations for angular speed and angular acceleration.
- **AimAnalysisResult.java / AimSummary.java** — Immutable analysis output and aggregate counts.
- **AimEventType.java / AimEvent.java** — Local sample/analysis/clear event records; no event bus or external delivery.
- **AimFormatter.java** — Compact locale-neutral diagnostic summary.
- **AimAnalyzerService.java** — Coordinates explicit ingestion, filtering, rolling-window analysis, statistics, threshold observations, and bounded local event history.

## Behavior
- Samples are supplied explicitly by a caller and tagged with a source ID.
- Yaw deltas use the shortest wrap-around path across the 180/-180 degree boundary; pitch deltas are direct differences.
- Angular speed is calculated from yaw/pitch change over elapsed seconds.
- Angular acceleration is a coarse change in combined angular speed over elapsed time.
- A threshold of zero disables the corresponding anomaly check. Threshold crossings are numerical observations only, not cheat detections or verdicts.
- Out-of-order or same-timestamp sample pairs are retained as input but skipped when calculating a rotation interval.
- The default service factory sizes its in-memory repository from `AimAnalysisSettings.maxSamples`; callers supplying a custom repository are responsible for configuring its capacity.
- The in-memory repository drops its oldest entry when its configured capacity is reached.
- The compatibility facade's original sample list and the structured repository are separate data paths; calls to the legacy `add` method do not populate the service repository.

## Integration boundaries and status
- **Present:** models, validation, bounded in-memory storage, filtering, rotation calculations, descriptive statistics, threshold observations, formatter, and compatibility facade.
- **Not connected:** Minecraft player rotation hooks, packet/event listeners, player tracking, Forge registration, StaffMods menu/GUI, automatic sample collection, persistent storage, or production anti-cheat decisions.
- No Supabase, network calls, telemetry, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included.
- Compilation, automated tests, and in-game behavior have not been verified.

## Suggested verification before integration
1. Compile against the project's Java 8 / ForgeGradle configuration.
2. Test yaw wrap-around (179 to -179 degrees), pitch changes, zero/negative elapsed intervals, and source changes.
3. Test repository capacity, chronological filtering, window boundaries, and empty/single-sample analysis.
4. Test threshold disabled/enabled boundaries and angular-acceleration calculations.
5. Connect live data or a GUI only through a separately approved integration task.
