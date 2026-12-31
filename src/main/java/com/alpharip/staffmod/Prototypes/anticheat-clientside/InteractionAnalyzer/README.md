# InteractionAnalyzer — Interaction Event Review Prototype

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/InteractionAnalyzer/`  
**Branch:** `mod-ideas`

## Purpose

This standalone prototype expands the original generic interaction-event collector into an immutable snapshot, structural validation, descriptive aggregation, and readable reporting workflow. It accepts events supplied by a caller; it does not capture Minecraft input or network traffic.

## Preserved source contract

The original fully qualified package remains `com.alpharip.staffmod.staffops.ideas`. The original `InteractionAnalyzer` class remains `final`, and its nested public `Interaction` type, constructor, and getters are retained:

- `Interaction(long timestampMillis, String actor, String target, String kind)`
- `getTimestampMillis()`
- `getActor()`
- `getTarget()`
- `getKind()`
- `add(Interaction)`
- `getInteractions()`
- `clear()`

The exact collection behavior is preserved:

- The constructor converts null actor, target, or kind values to an empty string; non-null values are trimmed.
- `add(null)` is ignored. Every non-null event is retained in insertion order.
- `getInteractions()` returns an unmodifiable defensive copy.
- `clear()` removes all currently stored events.
- Timestamps are retained as supplied, including negative or out-of-order values.

The prototype adds `snapshot()` and `analyze()` without changing the original methods.

## Java file inventory

| Java file | Responsibility |
|---|---|
| `InteractionAnalyzer.java` | Preserves the original nested event model and collector API; adds immutable snapshot creation and a default analysis entry point. |
| `InteractionSnapshot.java` | Holds an immutable defensive copy of the event sequence, retaining insertion order. |
| `InteractionAnalysisSettings.java` | Defines the analysis-only maximum event count (10,000 by default); does not cap collection. |
| `InteractionValidation.java` | Exposes immutable validation issues and a validity state. |
| `InteractionValidator.java` | Checks missing inputs, invalid limits, over-limit snapshots, and null events in externally constructed snapshots. |
| `InteractionStatistics.java` | Stores total events, blank-field counts, actor/target/kind frequency maps, timestamp range, and adjacent timestamp regressions. |
| `InteractionAnalysisResult.java` | Combines validation and optional descriptive statistics. |
| `InteractionAnalysisEngine.java` | Calculates exact-label frequencies, timestamp minimum/maximum, and insertion-order timestamp regressions without sorting or altering events. |
| `InteractionAnalysisService.java` | Coordinates validation and analysis with default or caller-supplied settings. |
| `InteractionReportFormatter.java` | Produces a readable report for valid or invalid analysis results. |

## Example

```java
InteractionAnalyzer collector = new InteractionAnalyzer();
collector.add(new InteractionAnalyzer.Interaction(
        1000L, "player-a", "chest-1", "open"));
collector.add(new InteractionAnalyzer.Interaction(
        1250L, "player-a", "chest-1", "click"));

InteractionAnalysisResult result = collector.analyze();
String report = new InteractionReportFormatter().format(result);
```

For custom analysis limits:

```java
InteractionAnalysisService service = new InteractionAnalysisService();
InteractionAnalysisResult result = service.analyze(
        collector.snapshot(), new InteractionAnalysisSettings(5000));
```

## Interpretation and boundaries

- Actor, target, and kind values are caller-defined labels. The prototype does not resolve identities or interpret event names.
- Frequency maps preserve first-seen key order and use exact stored strings.
- Timestamp regressions count adjacent entries where the later list entry has a smaller timestamp. The original event list is not reordered.
- Earliest/latest timestamps are numeric extrema, not proof of event chronology or elapsed time.
- A valid structural report does not mean that an interaction was legitimate or suspicious.

No Minecraft/Forge hooks, live input capture, packet interception, player/world lookup, persistence, networking, Supabase, GUI/HUD, enforcement, AlphaClient Core, Alpha Launcher, rank, or permission integration is included.

## Verification status

The source/API contract and generated file contents were reviewed. Compilation, automated tests, Java 8/Forge compatibility, concurrency stress testing, and in-game behavior have not been verified.
