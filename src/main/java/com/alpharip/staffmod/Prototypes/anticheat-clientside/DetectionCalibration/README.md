# DetectionCalibration

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/DetectionCalibration/`  
**Branch:** `mod-ideas`

## Original source API
The source class maintained a sample count and running sum. Its public methods were:
- `addSample(double)` — accepts finite values and throws `IllegalArgumentException` for NaN or infinity.
- `getSampleCount()` — returns the number of samples.
- `getMean()` — returns zero for an empty calibration, otherwise the arithmetic mean.
- `isCalibrated(long)` — requires at least `max(1, minimumSamples)` observations.
- `reset()` — clears the accumulated calibration.

The prototype facade preserves these method names and return types. It synchronizes collector operations and uses an online mean/variance update to avoid relying on a potentially overflowing raw running sum. The new `snapshot()` and `analyze(...)` methods expose a defensive sample copy and optional extended analysis.

## Calibration model
The prototype separates two concepts:
1. **Sample sufficiency:** the configured minimum number of valid observations has been reached.
2. **Optional stability:** when a non-negative maximum sample standard deviation is configured, the observed sample standard deviation must not exceed it.

If no stability limit is configured (default `-1`), reaching the minimum sample count produces `CALIBRATED`; it does not claim statistical stability. With a configured limit, the result is `STABLE` or `UNSTABLE`. These states describe only the supplied numeric sample set.

## Java file inventory
| File | Responsibility |
|---|---|
| `DetectionCalibration.java` | Preserves the original five-method public API; adds synchronized collection, defensive snapshots and extended analysis. |
| `DetectionCalibrationSettings.java` | Configures minimum/maximum sample counts and optional maximum sample standard deviation. |
| `DetectionCalibrationValidation.java` | Immutable validation diagnostics and validity state. |
| `DetectionCalibrationValidator.java` | Validates settings, sample limits and finite sample values. |
| `DetectionCalibrationStatistics.java` | Stores count, minimum, maximum, mean, median, sample variance and sample standard deviation. |
| `DetectionCalibrationStatus.java` | Defines invalid, insufficient, calibrated, stable and unstable result states. |
| `DetectionCalibrationResult.java` | Combines validation, statistics, required sample count and calibration state. |
| `DetectionCalibrationEngine.java` | Computes descriptive statistics and evaluates configured sufficiency/stability requirements. |
| `DetectionCalibrationService.java` | Provides the service-level analysis entry point. |
| `DetectionCalibrationReportFormatter.java` | Formats calibration status, validation issues and statistics with explicit interpretation limits. |

## Example
```java
DetectionCalibration calibration = new DetectionCalibration();
calibration.addSample(0.42D);
calibration.addSample(0.45D);
calibration.addSample(0.43D);
DetectionCalibrationSettings settings = new DetectionCalibrationSettings(3L, 500, 0.02D);
DetectionCalibrationResult result = calibration.analyze(settings);
String report = new DetectionCalibrationReportFormatter().format(result);
```

## Boundaries and verification
This prototype calibrates only caller-supplied finite numeric observations. It does not know what a sample represents, collect Minecraft/Forge events, determine legitimate player behavior, learn per-player cheat thresholds, optimize detection sensitivity, measure false-positive rates, validate a detector against labelled datasets, or make cheat verdicts. The optional deviation limit is supplied by the caller and is not automatically learned or recommended. No persistence, Supabase, GUI, runtime/Core, Alpha Launcher, rank or permission integration is included.

Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, concurrency stress testing and in-game behavior have not been verified.
