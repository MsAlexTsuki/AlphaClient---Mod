# VelocityAnalyzer prototype

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/VelocityAnalyzer/`  
**Branch:** `mod-ideas`

## Purpose

This prototype expands the original timestamped three-dimensional velocity observation store into a validation-gated analysis pipeline. It processes only observations supplied by its caller. It does not subscribe to Minecraft movement events or intercept network packets.

## Preserved original API

The original final class, nested `Observation` type, constructor, getters and methods are retained:

- `Observation(long timestampMillis, double x, double y, double z)`
- `getTimestampMillis()`, `getX()`, `getY()`, `getZ()`, `magnitude()`
- `add(Observation)` — synchronized; ignores null and appends all non-null observations.
- `getObservations()` — synchronized; returns an unmodifiable defensive copy in insertion order.
- `clear()` — synchronized; clears the collection.

The original observation constructor accepts any timestamp and any coordinate values. The collector does not silently reject NaN, infinity, negative timestamps or out-of-order timestamps. This behavior is preserved. The analysis pipeline applies stricter validation separately.

## Java files

- **VelocityAnalyzer.java** — Preserves the original public final class, nested `Observation` API, constructor/getters, Euclidean magnitude calculation and synchronized `add`, `getObservations` and `clear` methods. Adds snapshot and analysis entry points without changing original collection semantics.
- **VelocityObservationSnapshot.java** — Holds an immutable defensive copy of the observation references in original insertion order. Observation objects themselves are immutable.
- **VelocityAnalysisSettings.java** — Defines a configurable maximum observation count per analysis run. No legitimate velocity ceiling is assumed.
- **VelocityAnalysisIssue.java** — Represents one validation diagnostic with a stable code, readable message and optional observation index.
- **VelocityAnalysisValidation.java** — Stores immutable validation diagnostics and exposes overall validity.
- **VelocityObservationValidator.java** — Checks required inputs, positive sample limit, configured count, null entries, finite X/Y/Z components and strictly increasing timestamps for interval calculations. These checks affect only analysis, not the legacy collector.
- **VelocityObservationSample.java** — Creates an indexed immutable view of each observation, retaining timestamp, vector components and the source `magnitude()` calculation.
- **VelocityInterval.java** — Describes adjacent observations using elapsed milliseconds, component-wise vector changes, magnitude change and the Euclidean magnitude of the vector change. It does not infer a cheat or claim the change is acceleration without a verified sampling/model context.
- **VelocityAnalysisStatistics.java** — Stores observation count and descriptive minimum, maximum, mean, median and population standard deviation of vector magnitudes.
- **VelocityAnalysisResult.java** — Bundles validation, indexed observations, interval changes and descriptive statistics in immutable collections. Invalid input produces no analysis payload.
- **VelocityAnalysisService.java** — Coordinates validation-gated analysis, builds indexed samples and adjacent intervals, calculates descriptive magnitude statistics and formats a readable report with an explicit non-verdict boundary.

## Example

```java
VelocityAnalyzer analyzer = new VelocityAnalyzer();
analyzer.add(new VelocityAnalyzer.Observation(1000L, 0.2D, 0.0D, 0.1D));
analyzer.add(new VelocityAnalyzer.Observation(1050L, 0.4D, 0.0D, 0.1D));

VelocityAnalysisResult result =
        analyzer.analyze(new VelocityAnalysisSettings(500));
String report = new VelocityAnalysisService().format(result);
```

## Interpretation boundaries

- The source calls the three components velocity but does not define their units, coordinate frame, source, tick rate or server/client provenance.
- `magnitude()` remains the original Euclidean calculation `sqrt(x*x + y*y + z*z)`; it is not replaced with a numerically different implementation.
- Interval records calculate component changes and elapsed timestamp milliseconds only. They do not assume a valid physical acceleration model.
- The analysis requires strictly increasing timestamps, finite vector components and a caller-configured sample bound. The legacy collector continues to accept its original broader input set.
- No expected velocity range, game-mode allowances, potion/effect handling, knockback model, collision model, vehicle state, teleport handling, anomaly threshold or cheat verdict is invented.
- No live Minecraft/Forge hooks, packet interception, GUI/HUD, persistence, Supabase, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank or permission integration was added.

## Verification

Repository structure and documentation can be checked on GitHub. Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, timestamp boundary behavior, concurrency and in-game behavior have not been verified.
