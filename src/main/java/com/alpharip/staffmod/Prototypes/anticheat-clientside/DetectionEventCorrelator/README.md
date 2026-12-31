# DetectionEventCorrelator — Event Reference Collection Prototype

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/DetectionEventCorrelator/`  
**Package:** `com.alpharip.staffmod.prototypes.anticheatclientside.detectioneventcorrelator`  
**Branch:** `mod-ideas`

## Purpose

The original class is a small in-memory collector for opaque event-reference strings. It accepts non-null strings, preserves insertion order and returns immutable snapshots. Despite its name and comment, the source does not define an event schema, correlation key, timestamp, event type, or matching algorithm.

This expanded prototype preserves that collector and adds an optional descriptive analysis layer. The analysis reports collection size, distinct string count, duplicate occurrences and empty-string count. It deliberately does not infer that two strings represent related events.

## Preserved API and behavior

`DetectionEventCorrelator.java` preserves:

- `boolean add(String value)` — returns false only for null; all other strings, including the empty string, are accepted unchanged.
- `List<String> snapshot()` — returns an unmodifiable defensive copy in insertion order.
- `void clear()` — removes all collected entries.

The methods are synchronized in the expanded implementation. No trimming, normalization, deduplication, or interpretation is applied to stored values.

## Java files

- **DetectionEventCorrelator.java** — Preserves the original three public methods and exact null/empty-string acceptance behavior. Adds synchronized access and an optional analysis entry point.
- **DetectionEventCorrelationSettings.java** — Configures the maximum number of entries accepted by the optional analysis operation.
- **DetectionEventCorrelationValidation.java** — Holds immutable validation messages and the overall validity state.
- **DetectionEventCorrelationValidator.java** — Checks missing snapshots/settings, invalid configured limits, excessive entry counts and null elements in externally supplied snapshots.
- **DetectionEventCorrelationStatistics.java** — Stores total entries, distinct exact string values, duplicate occurrences and empty-string count.
- **DetectionEventCorrelationResult.java** — Bundles validation diagnostics and immutable aggregate statistics.
- **DetectionEventCorrelationAnalyzer.java** — Calculates descriptive counts over an input snapshot without changing its order or contents.
- **DetectionEventCorrelationService.java** — Provides a service facade that obtains a defensive snapshot from the collector and delegates analysis.
- **DetectionEventCorrelationReportFormatter.java** — Formats validation diagnostics and descriptive counts, including an explicit warning against interpreting counts as correlation evidence.

## Example

```java
DetectionEventCorrelator correlator = new DetectionEventCorrelator();
correlator.add("movement-event-reference-1");
correlator.add("combat-event-reference-2");
correlator.add("movement-event-reference-1");

DetectionEventCorrelationResult result =
        correlator.analyze(DetectionEventCorrelationSettings.defaults());

String report = new DetectionEventCorrelationReportFormatter().format(result);
```

The example illustrates exact-string counting only. The labels are illustrative caller data, not a defined AlphaClient event format.

## Boundaries and verification

- No event timestamps, IDs, event categories, correlation keys, causal relationships or event payload format are defined by the original source.
- No live Minecraft/Forge event listeners, packet hooks, automatic event capture, event joining, temporal windows, correlation coefficients, cheat detection, alerts or punishments.
- No persistence, Supabase, GUI, AlphaClient Core/development integration, Alpha Launcher changes, rank changes or permission changes.
- The configured entry limit applies to optional analysis; the preserved collector API remains an in-memory list without a configured capacity.
- Compilation, automated tests, Java 8/Forge compatibility, concurrency stress testing and in-game behavior have not been verified.
