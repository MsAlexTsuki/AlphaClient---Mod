# NoFallAnalyzer — Fall and landing observation review prototype

## Preserved source API and behavior

The original final public `NoFallAnalyzer` class and nested `FallObservation` type are preserved. The nested type retains its constructor and getters for timestamp (milliseconds), fall distance, landed state and damage-reported state. The original synchronized `add`, `getObservations` and `clear` methods are retained. Null observations are ignored; accepted observations remain in insertion order; retrieval returns an unmodifiable defensive copy. The collector remains unbounded.

## Java files

- **NoFallAnalyzer.java** — Preserves the original final public class, nested FallObservation constructor and four getters, synchronized add/getObservations/clear methods, null-item rejection, insertion order and unmodifiable defensive-copy retrieval. Adds snapshot and analysis entry points.
- **NoFallSnapshot.java** — Adds an immutable defensive copy of observation references while preserving insertion order; the nested observations themselves are immutable.
- **NoFallSettings.java** — Adds an analysis-only maximum observation count (default 10,000) and an option to include finite-distance summaries; it does not cap original collection.
- **NoFallValidation.java** — Represents immutable validation status and diagnostic messages.
- **NoFallValidator.java** — Checks missing inputs, invalid analysis limits, oversized snapshots, null observations and non-finite fall-distance values.
- **NoFallStatistics.java** — Stores observation totals, landed/not-landed counts, damage/no-damage counts, both mismatched flag combinations, and optional finite-distance count, sum, average, minimum and maximum.
- **NoFallAnalysisResult.java** — Combines validation output with optional aggregate statistics.
- **NoFallAnalysisEngine.java** — Calculates literal boolean combinations and finite-distance summaries without inferring a NoFall violation.
- **NoFallAnalysisService.java** — Coordinates validation and analysis with default or injected collaborators.
- **NoFallQuery.java** — Defines validated optional inclusive timestamp and fall-distance bounds plus landed and damage-reported selectors.
- **NoFallFilter.java** — Filters observations by supplied timestamp, distance and boolean criteria while preserving insertion order.
- **NoFallTimelineEntry.java** — Provides an immutable indexed view of one supplied observation.
- **NoFallTimelineBuilder.java** — Builds an insertion-order timeline without sorting timestamps or modifying observations.
- **NoFallTimeWindow.java** — Defines a validated inclusive timestamp interval.
- **NoFallWindowSelector.java** — Selects observations in an inclusive timestamp interval, preserving insertion order.
- **NoFallReportFormatter.java** — Formats validation and aggregate summaries and explicitly states that raw combinations are not a cheat verdict.

## Example

```java
NoFallAnalyzer analyzer = new NoFallAnalyzer();
analyzer.add(new NoFallAnalyzer.FallObservation(1000L, 3.5D, true, false));
NoFallAnalysisResult result = analyzer.analyze();
String report = new NoFallReportFormatter().format(result);
```

## Interpretation boundaries

The source stores supplied timestamps, scalar fall distances and two boolean flags. It does not define the timestamp clock/source, distance units, how landing is established, how damage is reported, expected damage rules, server authority, latency, game mode, blocks/liquids/effects, or legitimate exceptions. A landed observation without reported damage is only a literal combination of supplied fields. It is not proof of NoFall cheating. The prototype does not calculate expected damage or decide whether a player violated a rule.

No Minecraft/Forge event hooks, live fall capture, packet interception, player identity, persistence, networking, Supabase, GUI/HUD, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank or permission integration is included.

## Verification

The source and repository structure were inspected. Compilation, automated tests, Java 8/Forge compatibility, timestamp edge cases, concurrency behavior beyond the preserved synchronized collector, and in-game behavior have not been verified.
