# DetectionConfidenceCalibration

**Location:** `Prototypes/anticheat-clientside/DetectionConfidenceCalibration/`  
**Branch:** `mod-ideas`

## Preserved source API
- `record(double)`: accepts finite values and silently ignores NaN and infinity.
- `snapshot()`: returns an unmodifiable defensive copy.
- `size()`: returns the accepted sample count.
- `average()`: returns zero when empty, otherwise the arithmetic mean.
- `clear()`: clears the collection.

The facade preserves these method names and behaviors. Collection methods are synchronized and the mean is maintained incrementally.

## Analysis
The source does not define a score range, unit, probability interpretation, or labelled detector outcome. The prototype therefore treats inputs as generic numeric observations. It reports count, minimum, maximum, mean, median, range, sample variance and sample standard deviation. An optional caller-supplied deviation limit classifies dispersion as STABLE or VARIABLE; without it, sufficient samples produce CALIBRATED. These labels do not establish probability calibration or detection accuracy.

## Java files
| File | Responsibility |
|---|---|
| `DetectionConfidenceCalibration.java` | Preserves the five-method collector API and input behavior; adds synchronization and analysis entry point. |
| `DetectionConfidenceCalibrationSettings.java` | Minimum/maximum sample limits and optional deviation threshold. |
| `DetectionConfidenceCalibrationValidation.java` | Immutable validation diagnostics. |
| `DetectionConfidenceCalibrationValidator.java` | Validates settings, collection size and invalid entries. |
| `DetectionConfidenceCalibrationStatistics.java` | Descriptive distribution statistics. |
| `DetectionConfidenceCalibrationStatus.java` | Explicit analysis status values. |
| `DetectionConfidenceCalibrationResult.java` | Immutable validation/statistics/status aggregate. |
| `DetectionConfidenceCalibrationEngine.java` | Computes statistics and evaluates sample sufficiency and optional stability. |
| `DetectionConfidenceCalibrationService.java` | Service-level analysis entry point. |
| `DetectionConfidenceCalibrationReportFormatter.java` | Readable report output and interpretation boundary. |

## Example
```java
DetectionConfidenceCalibration c = new DetectionConfidenceCalibration();
c.record(0.72D); c.record(0.75D); c.record(0.73D);
DetectionConfidenceCalibrationSettings s = new DetectionConfidenceCalibrationSettings(3, 500, 0.02D);
DetectionConfidenceCalibrationResult result = c.analyze(s);
String report = new DetectionConfidenceCalibrationReportFormatter().format(result);
```

## Limitations and verification
No probability semantics or expected score range is defined by the source. This prototype does not implement reliability diagrams, Brier score, expected calibration error, labelled-outcome comparisons, learned thresholds, false-positive/false-negative evaluation, live Minecraft/Forge collection, or cheat verdicts. The deviation threshold is caller-defined. No persistence, Supabase, GUI, runtime/Core, Alpha Launcher, rank or permission integration was added. Compilation, tests, Java 8/Forge compatibility, numerical edge cases, concurrency stress testing and in-game behavior are unverified.
