# RotationAnalyzer Prototype

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/RotationAnalyzer/`  
**Package:** `com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationAnalyzer`

## Purpose

This standalone prototype expands the original caller-fed yaw/pitch delta collector into a bounded, inspectable analysis pipeline. It preserves the original public collector API and does not capture mouse input, player rotations, packets or Minecraft events.

## Java files

- `RotationAnalyzer.java` — Preserves the original public final class, nested `Delta` type, constructor/getters, synchronized `add`, `getDeltas` and `clear` methods, null filtering, insertion order and unmodifiable defensive-copy retrieval. Adds snapshot and analysis entry points.
- `RotationSnapshot.java` — Creates an immutable defensive list snapshot while retaining the original delta objects and ordering.
- `RotationAnalysisSettings.java` — Holds an explicit positive analysis sample cap and caller-defined maximum combined delta magnitude. These settings affect analysis only, not collection.
- `RotationValidationIssue.java` — Represents a stable validation code, explanatory message and optional sample index.
- `RotationValidationResult.java` — Exposes immutable validation diagnostics and an overall validity flag.
- `RotationValidator.java` — Checks required inputs, positive sample cap, finite non-negative magnitude limit, sample cap and finite yaw/pitch values. Invalid input is reported rather than silently interpreted.
- `RotationSample.java` — Adds the source index and timestamp to each observation and calculates the Euclidean magnitude of its yaw/pitch pair.
- `RotationStatistics.java` — Stores sample count, minimum, maximum, mean, median and P95 magnitude.
- `RotationStatisticsCalculator.java` — Calculates descriptive statistics from a sorted copy and uses linear interpolation for median and P95 without changing source order.
- `RotationAssessment.java` — Compares one sample's combined magnitude with the caller-configured limit; it does not label a player or action as cheating.
- `RotationAnalysisResult.java` — Combines validation, indexed samples, individual assessments, descriptive statistics and the count above the configured limit.
- `RotationAnalysisEngine.java` — Builds samples and assessments only after successful validation; returns an empty analysis payload when validation fails.
- `RotationAnalysisService.java` — Coordinates validation and analysis and supports injected validator/engine collaborators.
- `RotationTimeWindow.java` — Defines an inclusive timestamp interval and rejects reversed bounds.
- `RotationWindowSelector.java` — Selects samples inside a timestamp window while retaining their original order.
- `RotationComparison.java` — Compares sample counts and mean magnitudes between two statistics results.
- `RotationReportFormatter.java` — Produces a readable report with validation issues, distribution statistics and configured-limit counts, including an explicit interpretation warning.

## Example

```java
RotationAnalyzer collector = new RotationAnalyzer();
collector.add(new RotationAnalyzer.Delta(1000L, 2.0F, -1.0F));
collector.add(new RotationAnalyzer.Delta(1016L, 3.0F, 0.5F));

RotationAnalysisSettings settings = new RotationAnalysisSettings(500, 8.0D);
RotationAnalysisResult result = collector.analyze(settings);
String report = new RotationReportFormatter().format(result);
```

The example values and limit are caller-supplied demonstration inputs, not recommended game thresholds.

## Interpretation boundaries

The original source does not define angle units, input sampling cadence, mouse sensitivity, camera interpolation, legitimate rotation envelopes, packet provenance or a cheat-detection rule. The prototype therefore reports the combined magnitude of the supplied yaw/pitch deltas and optionally compares it with a caller-provided limit. It does not normalize yaw wraparound, infer aim snapping, infer aimbot behavior, calculate angular velocity, or declare cheating. A value above a configured limit is only a numerical comparison.

No live Minecraft/Forge hooks, packet interception, input capture, GUI/HUD, persistence, Supabase, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank or permission integration was added.

## Verification status

The source and prototype structure were inspected and repository changes were committed. Compilation, automated tests, Java/Forge compatibility, numerical edge cases, concurrency beyond the preserved synchronized collector, and in-game behavior have not been verified.
