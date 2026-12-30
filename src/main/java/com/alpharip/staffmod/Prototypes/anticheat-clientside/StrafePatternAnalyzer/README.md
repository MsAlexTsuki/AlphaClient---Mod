# StrafePatternAnalyzer prototype

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/StrafePatternAnalyzer/`  
**Branch:** `mod-ideas`

## Purpose
Expands the original finite-double observation collector into a standalone, caller-driven sequence-analysis prototype. The original source does not identify what the values represent, their units, how strafe movement should be modeled, or what constitutes suspicious behavior. Therefore this prototype treats each value as an opaque scalar observation and reports only descriptive statistics and adjacent differences.

## Preserved source API and behavior
The original public `StrafePatternAnalyzer` class and all five methods are preserved:
- `addObservation(double)` accepts finite values and silently ignores NaN and positive/negative infinity.
- `getObservations()` returns an unmodifiable defensive copy in insertion order.
- `getObservationCount()` returns the number of accepted observations.
- `getAverage()` returns `0.0D` for an empty collection; otherwise it returns the arithmetic mean.
- `clear()` removes all stored observations.

The original collector remains unsynchronized. The new analysis API is additive and does not change the original methods' behavior.

## Java files
- **StrafePatternAnalyzer.java** — Preserves the original public collector API and finite-value filtering; adds an optional analysis entry point.
- **StrafePatternSnapshot.java** — Provides an immutable defensive copy of the ordered scalar observations.
- **StrafePatternSettings.java** — Configures the maximum number of observations accepted by one analysis; no movement threshold is defined.
- **StrafePatternValidation.java** — Holds immutable validation issues with stable codes, messages and indexes.
- **StrafePatternValidator.java** — Validates required inputs, positive analysis limit, sample count, null entries and non-finite values in externally constructed snapshots.
- **StrafePatternSample.java** — Represents one scalar observation and its original sequence index.
- **StrafePatternDelta.java** — Stores the raw difference between adjacent values without assigning units or interpreting direction as a cheat signal.
- **StrafePatternStatistics.java** — Calculates count, minimum, maximum, mean, median, population variance, population standard deviation and range.
- **StrafePatternResult.java** — Bundles validation, indexed samples, adjacent deltas and descriptive statistics in immutable collections.
- **StrafePatternService.java** — Coordinates validation and analysis, and formats a readable report.

## Example
```java
StrafePatternAnalyzer analyzer = new StrafePatternAnalyzer();
analyzer.addObservation(1.2D);
analyzer.addObservation(1.5D);
analyzer.addObservation(1.1D);
StrafePatternResult result = analyzer.analyze(new StrafePatternSettings(500));
String report = new StrafePatternService().format(result);
```

## Interpretation boundaries
- The source provides scalar values only; no timestamp, axis, velocity, yaw, friction, acceleration or player context is present.
- Adjacent differences are sequence-index differences, not physical strafe acceleration.
- No strafe physics, movement formula, expected range, threshold, pattern label, anomaly verdict or cheat classification is invented.
- No live Minecraft/Forge collection, packet interception, player hooks, GUI/HUD, persistence, Supabase, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank or permission integration is included.

## Verification
Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, concurrency and in-game behavior have not been verified.
