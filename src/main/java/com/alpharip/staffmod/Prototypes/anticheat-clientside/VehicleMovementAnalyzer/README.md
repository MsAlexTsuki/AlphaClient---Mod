# VehicleMovementAnalyzer prototype

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/VehicleMovementAnalyzer/`  
**Branch:** `mod-ideas`

## Purpose

This prototype expands the original finite-double observation store into a bounded, validation-gated descriptive analysis pipeline. Despite the class name, the original source records generic scalar values only. It does not define vehicle types, player or vehicle coordinates, timestamps, motion axes, velocity units, mounting state, packet data or a vehicle movement model. The implementation therefore does not invent vehicle physics or automatic cheat detection.

## Preserved source API and behavior

The original public class and five methods are retained:

- `record(double)` — accepts finite values and ignores NaN and positive/negative infinity.
- `size()` — returns the number of accepted observations.
- `snapshot()` — returns an unmodifiable defensive copy in insertion order.
- `mean()` — returns `0.0D` when empty; otherwise uses the original sum-then-divide calculation.
- `reset()` — clears all observations.

The original package and method signatures are preserved. Snapshot and analysis entry points are additive.

## Java files

- **VehicleMovementAnalyzer.java** — Preserves the original collector and all five public methods, including finite-value filtering, insertion order, defensive snapshot behavior, empty-mean handling and reset. Adds `createSnapshot()` and `analyze(settings)` without changing the legacy API behavior.
- **VehicleMovementSnapshot.java** — Creates an immutable defensive copy of the observation list so analysis is isolated from later collector changes.
- **VehicleMovementSettings.java** — Defines the maximum number of observations accepted in one analysis run. It introduces no vehicle speed or movement threshold.
- **VehicleMovementIssue.java** — Represents one validation diagnostic with a stable code, readable message and optional sample index.
- **VehicleMovementValidation.java** — Holds immutable validation diagnostics and exposes the overall validity state.
- **VehicleMovementValidator.java** — Checks required inputs, positive sample limits, sample-count bounds, null entries and non-finite values in externally supplied snapshots. It does not alter the legacy collector's input filtering.
- **VehicleMovementSample.java** — Associates each observation with its original zero-based insertion index.
- **VehicleMovementDelta.java** — Stores the raw arithmetic difference between adjacent values and retains both source indexes and values. It does not label the difference as speed, displacement or acceleration.
- **VehicleMovementStatistics.java** — Stores count, minimum, maximum, arithmetic mean, median, population variance, population standard deviation and range.
- **VehicleMovementResult.java** — Bundles validation, indexed observations, adjacent differences and descriptive statistics in immutable collections. Invalid input produces no analysis payload.
- **VehicleMovementAnalysisService.java** — Coordinates validation-gated analysis, computes adjacent scalar differences and descriptive statistics, and formats a readable report with diagnostics and an explicit non-verdict boundary.

## Example

```java
VehicleMovementAnalyzer collector = new VehicleMovementAnalyzer();
collector.record(0.35D);
collector.record(0.48D);

VehicleMovementResult result =
        collector.analyze(new VehicleMovementSettings(1000));

String report = new VehicleMovementAnalysisService().format(result);
```

## Interpretation boundaries

- The source does not identify what any recorded double represents.
- No vehicle entity, vehicle type, mount/dismount event, player/vehicle position, timestamp, world state, motion vector or packet event is collected.
- Adjacent differences are arithmetic changes per observation index, not measured vehicle displacement, speed or acceleration.
- No expected movement model, legal vehicle behavior, threshold, anomaly score or cheat verdict is defined.
- No live Minecraft/Forge hooks, packet interception, GUI/HUD, persistence, Supabase, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank or permission integration was added.

## Verification

The repository structure and documentation updates can be checked on GitHub. Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, concurrency and in-game behavior have not been verified.
