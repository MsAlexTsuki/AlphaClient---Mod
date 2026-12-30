# SpeedAnalyzer prototype

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/SpeedAnalyzer/`  
**Branch:** `mod-ideas`

## Purpose
Expands the original two-position speed calculation into a caller-driven sequence analysis prototype. It calculates three-dimensional Euclidean displacement divided by elapsed milliseconds and converts the result to blocks per second.

## Preserved source API
The original public final `SpeedAnalyzer` class and `blocksPerSecond(double x1, double y1, double z1, double x2, double y2, double z2, long elapsedMillis)` method are preserved. For elapsed times less than or equal to zero it returns `0.0D`. Otherwise it calculates the same raw three-dimensional Euclidean distance and returns `distance * 1000.0D / elapsedMillis`. The original method does not validate coordinate finiteness; consequently NaN/infinite coordinates retain their original arithmetic behavior. The new sequence-analysis API is additive.

## Java files
- **SpeedAnalyzer.java** — Preserves the original scalar API and exact calculation; adds a sequence-analysis entry point.
- **SpeedPositionSample.java** — Immutable timestamp and X/Y/Z observation with a finite-coordinate check for the new analysis pipeline.
- **SpeedPositionSnapshot.java** — Immutable defensive list copy preserving caller-supplied order.
- **SpeedAnalysisSettings.java** — Sets the maximum number of samples accepted by sequence analysis; defines no speed threshold.
- **SpeedValidation.java** — Immutable validation outcome and indexed issue diagnostics.
- **SpeedPositionValidator.java** — Checks required inputs, positive sample limit, sample cap, null samples and finite coordinates.
- **SpeedMeasurement.java** — Stores interval indexes, elapsed milliseconds, 3D displacement in blocks and calculated blocks per second.
- **SpeedStatistics.java** — Calculates interval count, minimum, maximum, mean, median and range.
- **SpeedAnalysisResult.java** — Bundles validation, immutable interval measurements and descriptive statistics.
- **SpeedAnalysisService.java** — Validates and analyzes consecutive samples and formats a readable report.

## Example
```java
SpeedAnalyzer analyzer = new SpeedAnalyzer();
double speed = analyzer.blocksPerSecond(0, 64, 0, 3, 64, 4, 1000L); // 5 blocks/second
List<SpeedPositionSample> samples = new ArrayList<SpeedPositionSample>();
samples.add(new SpeedPositionSample(1000L, 0, 64, 0));
samples.add(new SpeedPositionSample(2000L, 3, 64, 4));
SpeedAnalysisResult result = analyzer.analyze(new SpeedPositionSnapshot(samples), new SpeedAnalysisSettings(500));
```

## Interpretation boundaries
- The source accepts two arbitrary positions and a caller-supplied elapsed duration; it does not read player coordinates or clocks itself.
- The calculation uses full 3D Euclidean distance, including vertical displacement.
- Sequence analysis preserves insertion order and uses adjacent observations. It does not sort timestamps or reject zero/negative elapsed intervals; the preserved scalar method reports those intervals as zero speed.
- No game-mode, potion, sprint, knockback, collision, liquid, ladder, vehicle, teleport or server movement context is modeled.
- No legitimate speed range, threshold, anomaly verdict or cheat classification is defined.
- No live Minecraft/Forge hooks, packet interception, GUI/HUD, persistence, Supabase, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank or permission integration was added.

## Verification
Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, timestamp overflow, concurrency and in-game behavior have not been verified.
