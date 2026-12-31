# DetectionCorrelationEngine — Correlation Grouping Prototype

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/DetectionCorrelationEngine/`  
**Package:** `com.alpharip.staffmod.prototypes.anticheatclientside.detectioncorrelationengine`  
**Branch:** `mod-ideas`

## Purpose

This prototype expands the original caller-driven correlation-key collector. A caller supplies a key and a signal label; labels with the same trimmed key are stored together. The prototype adds immutable snapshots, bounded input validation, descriptive group statistics and plain-text reporting.

A shared key is only a grouping instruction supplied by the caller. It is not proof of causation, a statistical correlation coefficient, evidence of cheating, or a detection verdict.

## Preserved source API and behavior

`DetectionCorrelationEngine.java` retains `addSignal(String, String)`, `getSignals(String)`, and `clearKey(String)`. Null or whitespace-only keys and labels are rejected; accepted keys and labels are trimmed; duplicate labels are accepted; unknown keys return an empty list; and returned lists cannot be modified by the caller.

The prototype adds synchronized access and an immutable defensive `snapshot()`. The map snapshot uses insertion order for predictable reporting; the original source did not define an ordering guarantee for keys.

## Java files

- **DetectionCorrelationEngine.java** — Preserves the three original public operations and their normalization/duplicate behavior. Synchronizes collection access, returns immutable defensive snapshots and exposes optional analysis of the current snapshot.
- **DetectionCorrelationSettings.java** — Defines maximum accepted group and signal counts, with conservative defaults and explicit constructor configuration.
- **DetectionCorrelationValidation.java** — Stores immutable validation messages and exposes a single validity state.
- **DetectionCorrelationValidator.java** — Checks missing snapshots/settings, invalid configured limits, excessive group/signal counts, invalid keys, null group lists and blank/null labels.
- **DetectionCorrelationGroup.java** — Represents one immutable correlation key and its ordered signal-label list.
- **DetectionCorrelationStatistics.java** — Reports group count, total signal count, distinct labels across the complete snapshot, repeated label occurrences across that snapshot, and the largest group size.
- **DetectionCorrelationResult.java** — Bundles validation, immutable group results and aggregate statistics.
- **DetectionCorrelationAnalyzer.java** — Validates a supplied snapshot and calculates descriptive counts. Invalid input returns validation diagnostics and zeroed statistics instead of attempting analysis.
- **DetectionCorrelationService.java** — Provides a service-level entry point that takes a collector snapshot and delegates analysis.
- **DetectionCorrelationReportFormatter.java** — Produces readable text output and explicitly limits what grouping statistics establish.

## Example

```java
DetectionCorrelationEngine collector = new DetectionCorrelationEngine();
collector.addSignal("movement-session-7", "unexpected-horizontal-delta");
collector.addSignal("movement-session-7", "ground-transition-mismatch");
collector.addSignal("combat-session-2", "rapid-target-switch");

DetectionCorrelationResult result =
        collector.analyze(DetectionCorrelationSettings.defaults());

String report = new DetectionCorrelationReportFormatter().format(result);
```

The example only groups caller-provided labels. It does not collect game events or infer that the labels indicate a cheat.

## Boundaries and verification

- No Minecraft/Forge event listeners, packet hooks, player-state collection, detector integration or automatic signal generation.
- No correlation coefficient, temporal correlation, causal inference, threshold learning, cheat verdict, staff alert or punishment.
- No persistence, Supabase, GUI, AlphaClient Core/development integration, Alpha Launcher changes, rank changes or permission changes.
- Group/signal limits apply to the optional analysis snapshot; the original collector API itself remains an in-memory collection and does not enforce those limits.
- Compilation, automated tests, Java 8/Forge compatibility, concurrency stress testing, and in-game behavior have not been verified.
