# SlimeMovementAnalyzer prototype

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/SlimeMovementAnalyzer/`  
**Branch:** `mod-ideas`

## Purpose
Expands the original finite-double observation collector into a bounded, validation-gated descriptive analysis pipeline. Despite the class name, the original source defines no slime-block event model, movement units, expected behavior or detection formula. The implementation therefore treats each value as an opaque numeric observation and does not invent slime-specific physics.

## Preserved source API and behavior
The original public `SlimeMovementAnalyzer` methods `record(double)`, `size()`, `snapshot()`, `mean()` and `reset()` are retained. `record` continues to ignore NaN and infinite values and append finite values in insertion order. `snapshot` remains an unmodifiable defensive copy. `mean` returns 0.0 for an empty collector and otherwise uses the original sum-then-divide calculation. `reset` clears the values. The collector remains unsynchronized. The new snapshot and analysis entry points are additive.

## Java files
- **SlimeMovementAnalyzer.java** — Preserves the five-method collector API and finite-value behavior; adds snapshot and analysis entry points.
- **SlimeMovementSnapshot.java** — Creates an immutable defensive copy of the observation list.
- **SlimeMovementSettings.java** — Defines a caller-selected maximum sample count for analysis only.
- **SlimeMovementValidation.java** — Holds immutable validation diagnostics with stable codes, messages and indexes.
- **SlimeMovementValidator.java** — Checks required inputs, positive sample limit, limit overflow, null values in externally constructed snapshots and non-finite values. It does not change legacy collector behavior.
- **SlimeMovementSample.java** — Represents one numeric observation with its insertion index.
- **SlimeMovementStatistics.java** — Calculates count, minimum, maximum, mean, median, population variance, population standard deviation and range.
- **SlimeMovementDelta.java** — Stores the raw arithmetic difference between consecutive samples and their indexes.
- **SlimeMovementResult.java** — Bundles validation, indexed samples, adjacent differences and descriptive statistics in immutable collections.
- **SlimeMovementAnalysisService.java** — Coordinates validation and analysis and formats a readable report with explicit interpretation limits.

## Example
```java
SlimeMovementAnalyzer collector = new SlimeMovementAnalyzer();
collector.record(0.42D);
collector.record(0.57D);
SlimeMovementResult result = collector.analyze(new SlimeMovementSettings(1000));
String report = new SlimeMovementAnalysisService().format(result);
```

## Interpretation boundaries
- The source does not identify what the recorded double represents.
- No slime-block contact, player position, velocity, acceleration, friction, bounce, collision, tick timing or world state is collected.
- Adjacent differences are per-observation arithmetic differences, not physical velocity or acceleration.
- No expected range, threshold, anomaly verdict or cheating classification is defined.
- No live Minecraft/Forge hooks, packet interception, GUI/HUD, persistence, Supabase, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank or permission integration was added.

## Verification
Repository structure and documentation updates are verifiable. Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, concurrency and in-game behavior have not been verified.
