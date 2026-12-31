# TeleportMovementAnalyzer prototype

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/TeleportMovementAnalyzer/`  
**Branch:** `mod-ideas`

## Purpose

This prototype expands the original finite-double observation collector into a bounded, validation-gated descriptive analysis pipeline. The source does not define what each number represents. The prototype therefore preserves values as opaque numeric observations and does not invent teleport distances, coordinate semantics, timing rules, thresholds or detection verdicts.

## Preserved source API and behavior

The original `TeleportMovementAnalyzer` public API is retained:

- `record(double)` — accepts finite values and ignores NaN and positive/negative infinity.
- `size()` — returns the number of accepted observations.
- `snapshot()` — returns an unmodifiable defensive copy in insertion order.
- `mean()` — returns `0.0D` when empty; otherwise uses the original sum-then-divide calculation.
- `reset()` — clears all collected observations.

The class remains non-final and keeps its original package and method signatures. The additional snapshot and analysis entry points are additive.

## Java files

- **TeleportMovementAnalyzer.java** — Preserves the original five-method collector contract and input behavior. Adds `createSnapshot()` and `analyze(settings)` as separate entry points without changing legacy collection semantics.
- **TeleportMovementSnapshot.java** — Makes a defensive, unmodifiable copy of the observation list so analysis is isolated from later collector changes.
- **TeleportMovementSettings.java** — Defines the maximum number of observations allowed in one analysis request. No teleport distance or speed threshold is introduced.
- **TeleportMovementIssue.java** — Represents one validation diagnostic with a stable code, readable message and optional sample index.
- **TeleportMovementValidation.java** — Holds the immutable validation outcome and exposes whether the analysis input is valid.
- **TeleportMovementValidator.java** — Checks required inputs, a positive sample limit, configured sample bounds, null entries and non-finite values in externally created snapshots. It does not change the original collector's filtering behavior.
- **TeleportMovementSample.java** — Associates each numeric observation with its original zero-based insertion index.
- **TeleportMovementDelta.java** — Stores the raw arithmetic difference between two adjacent observations, including their indexes and original values. It does not assign physical units or interpret the difference as teleport distance.
- **TeleportMovementStatistics.java** — Holds count, minimum, maximum, arithmetic mean, median, population variance, population standard deviation and range.
- **TeleportMovementResult.java** — Bundles validation, indexed observations, adjacent differences and descriptive statistics in immutable collections. Invalid input produces no analysis payload.
- **TeleportMovementAnalysisService.java** — Coordinates validation-gated analysis, computes descriptive statistics and adjacent scalar differences, and formats a readable report with validation diagnostics and an explicit non-verdict boundary.

## Example

```java
TeleportMovementAnalyzer collector = new TeleportMovementAnalyzer();
collector.record(0.42D);
collector.record(0.57D);

TeleportMovementResult result =
        collector.analyze(new TeleportMovementSettings(1000));

String report = new TeleportMovementAnalysisService().format(result);
```

## Interpretation boundaries

- The source contains only finite scalar observations; it provides no coordinates, timestamps, dimensions, world identifiers, entity identity or event provenance.
- Adjacent differences are arithmetic changes per observation index, not measured teleport distances, velocities or durations.
- No legitimate teleport mechanism, server correction, pearl/command teleport, dimension transition or vehicle behavior is modeled.
- No teleport threshold, suspiciousness score, anomaly verdict or cheating classification is defined.
- No live Minecraft/Forge hooks, packet interception, player tracking, GUI/HUD, persistence, Supabase, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank or permission integration was added.

## Verification

The GitHub repository structure and documentation changes can be inspected. Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, concurrency and in-game behavior have not been verified.
