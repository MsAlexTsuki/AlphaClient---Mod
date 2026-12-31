# DetectionSensitivity — Normalized Sensitivity Configuration Prototype

**Package:** `com.alpharip.staffmod.prototypes.anticheatclientside.detectionsensitivity`  
**Branch:** `mod-ideas`

## Original behavior preserved

The original class stores one normalized double value, initially `0.5D`. The no-argument constructor retains that default. The value constructor delegates to `setValue`. `getValue()` returns the current value. `setValue(double)` rejects NaN and infinity with `IllegalArgumentException("value must be finite")`, and clamps finite values to the inclusive range [0.0, 1.0].

The prototype preserves both constructors, `getValue()`, and `setValue(double)`. The original public behavior of finite clamping and non-finite rejection is unchanged. Access is synchronized as an additive concurrency measure.

## Java files

- **DetectionSensitivity.java** — Preserves the original mutable normalized-value API and default of 0.5; adds a point-in-time snapshot method.
- **DetectionSensitivitySnapshot.java** — Provides an immutable validated copy of a normalized sensitivity value.
- **DetectionSensitivityValidation.java** — Holds the result of raw-input validation, including validity, normalized value and a diagnostic message.
- **DetectionSensitivityValidator.java** — Distinguishes non-finite invalid inputs from finite inputs and reports whether clamping would occur.
- **DetectionSensitivityRange.java** — Defines a finite, ordered, immutable numeric range for mapping.
- **DetectionSensitivityThresholdMapper.java** — Linearly maps a normalized value into an explicitly supplied range. It does not prescribe what a threshold means.
- **DetectionSensitivityProfile.java** — Groups a caller-named sensitivity snapshot with its explicitly configured threshold range and resolved mapped value.
- **DetectionSensitivityProfileSet.java** — Provides an insertion-ordered, in-memory registry with unique profile names, lookup, replacement, removal and listing.
- **DetectionSensitivityReportFormatter.java** — Produces readable reports and explicitly states that sensitivity is not a probability or cheat score.

## Example

```java
DetectionSensitivity sensitivity = new DetectionSensitivity(0.75D);
DetectionSensitivitySnapshot snapshot = sensitivity.snapshot();
DetectionSensitivityRange range = new DetectionSensitivityRange(2.0D, 10.0D);
DetectionSensitivityProfile profile =
        new DetectionSensitivityProfile("example", snapshot, range);
double configuredThreshold = profile.resolveThreshold(); // 8.0
```

The example range is caller-defined. It is not a recommended anticheat threshold.

## Boundaries

The original source defines only a normalized scalar setting. It does not define low/medium/high presets, detection algorithms, threshold direction, probability semantics, detector-specific configuration, or server policy. The prototype therefore does not assign gameplay meaning to sensitivity or infer cheating.

The profile set is in-memory only. No persistence, Supabase, GUI, live Minecraft/Forge hooks, packet inspection, production Core, Alpha Launcher, rank or permission integration was added.

Compilation, automated tests, Java 8/Forge compatibility, concurrency stress testing and in-game behavior have not been verified.
