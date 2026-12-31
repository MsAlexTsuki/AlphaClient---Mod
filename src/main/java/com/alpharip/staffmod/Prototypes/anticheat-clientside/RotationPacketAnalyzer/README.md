# RotationPacketAnalyzer prototype

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/RotationPacketAnalyzer/`  
**Branch:** `mod-ideas`

## Purpose
Expands the original timestamped yaw/pitch collector into a bounded, validation-gated descriptive analysis pipeline. It consumes only values supplied by its caller.

## Preserved source API
The original public `RotationPacketAnalyzer`, nested public `RotationSample`, public final fields (`timestampMillis`, `yaw`, `pitch`), constructor and methods (`recordRotation`, `getSamples`, `clear`) are preserved. Samples are still accepted unchanged, appended in insertion order, returned through an unmodifiable defensive copy, and cleared by `clear`. The collector remains unsynchronized. Snapshot and analysis methods are additive.

## Java files
- **RotationPacketAnalyzer.java** — Preserves the original collector and nested sample API; adds snapshot and analysis entry points.
- **RotationPacketSnapshot.java** — Immutable defensive copy retaining insertion order.
- **RotationPacketSettings.java** — Caller-defined maximum sample count for analysis only.
- **RotationPacketValidation.java** — Immutable validation result and indexed issue model.
- **RotationPacketValidator.java** — Validates required inputs, sample cap, null entries and finite yaw/pitch for analysis; does not change legacy collection behavior.
- **RotationPacketAnalysis.java** — Immutable indexed observations, raw adjacent deltas, timestamp differences, yaw/pitch/magnitude distributions and aggregate result.
- **RotationPacketWindow.java** — Validated half-open index range and order-preserving selector.
- **RotationPacketComparison.java** — Compares sample counts and yaw/pitch means between two analyses.
- **RotationPacketAnalysisService.java** — Coordinates validation and analysis and formats a readable report.

## Example
```java
RotationPacketAnalyzer collector = new RotationPacketAnalyzer();
collector.recordRotation(1000L, 15.0F, 4.0F);
collector.recordRotation(1016L, 18.0F, 5.0F);
RotationPacketAnalysis analysis = collector.analyze(new RotationPacketSettings(500));
String report = new RotationPacketAnalysisService().format(analysis);
```

## Interpretation boundaries
- The source does not define angle units, coordinate convention, sampling cadence or packet provenance.
- Adjacent differences are raw arithmetic differences; yaw wraparound is not normalized.
- Timestamp differences preserve insertion order and Java `long` subtraction semantics; out-of-order timestamps are not sorted or rejected.
- Statistics are descriptive and do not establish legitimate rotation ranges, aimbot behavior or cheating.
- No live packet interception, Minecraft/Forge hooks, mouse capture, GUI/HUD, persistence, Supabase, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank or permission integration was added.

## Verification
Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, concurrency and in-game behavior have not been verified.
