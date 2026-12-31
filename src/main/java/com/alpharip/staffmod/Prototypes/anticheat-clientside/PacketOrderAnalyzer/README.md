# PacketOrderAnalyzer — Sequence identifier ordering prototype

## Preserved source behavior

The original class stores caller-supplied `long` sequence identifiers. It exposes `recordSequence(long)`, `getSequenceNumbers()`, `isNonDecreasing()`, and `clear()`. Every long value, including negative values and duplicates, is accepted. Retrieval returns an unmodifiable defensive copy in insertion order. The order check returns false only when a value is strictly smaller than its immediately preceding value; equal adjacent values are allowed. The collector remains unsynchronized and unbounded.

## Interpretation boundary

The source does not capture packets, assign sequence identifiers, establish whether identifiers are authentic, define wraparound/reset behavior, or specify a protocol. The prototype analyzes only caller-provided long values. A decrease is an ordering observation, not proof of packet loss, tampering, or cheating. No protocol-specific wraparound rule is invented.

## Java files

- **PacketOrderAnalyzer.java** — Preserves the original public class and all four methods: recordSequence(long), getSequenceNumbers(), isNonDecreasing(), and clear(). Preserves acceptance of all long values, insertion order, unmodifiable defensive-copy retrieval, strict decrease detection and unsynchronized collection behavior. Adds snapshot and analysis entry points.
- **PacketOrderSnapshot.java** — Adds an immutable defensive copy of caller-supplied sequence identifiers.
- **PacketOrderSettings.java** — Adds an analysis-only maximum sequence count (default 10,000) and optional adjacent-transition details; it does not cap the original collector.
- **PacketOrderValidation.java** — Represents immutable validation status and diagnostics.
- **PacketOrderValidator.java** — Checks missing inputs, invalid analysis limits, oversized snapshots and null entries in externally constructed snapshots.
- **PacketOrderTransition.java** — Represents an adjacent pair with original indices and an exact BigInteger delta, avoiding overflow when subtracting extreme long values.
- **PacketOrderStatistics.java** — Stores sequence count, increasing/equal/decreasing transition counts, minimum and maximum identifiers, and exact total adjacent delta.
- **PacketOrderAnalysisResult.java** — Combines validation, optional statistics, immutable transition details and the non-decreasing result.
- **PacketOrderAnalysisEngine.java** — Evaluates adjacent identifiers in original order, preserving the original rule that only a strictly smaller next value breaks non-decreasing order.
- **PacketOrderAnalysisService.java** — Coordinates validation and analysis with default or injected collaborators.
- **PacketOrderWindow.java** — Defines a validated half-open index range.
- **PacketOrderWindowSelector.java** — Selects an immutable sub-sequence without modifying the source snapshot.
- **PacketOrderQuery.java** — Defines an increasing/equal/decreasing transition selector.
- **PacketOrderFilter.java** — Filters transition details by direction while preserving their order.
- **PacketOrderReportFormatter.java** — Formats ordering and transition statistics and explicitly states that disorder is not a cheat verdict.
- **PacketOrderComparison.java** — Stores a before/after comparison of sequence counts and non-decreasing status.
- **PacketOrderComparator.java** — Compares two snapshots without mutating either input.

## Example

```java
PacketOrderAnalyzer analyzer = new PacketOrderAnalyzer();
analyzer.recordSequence(10L);
analyzer.recordSequence(11L);
analyzer.recordSequence(11L);
analyzer.recordSequence(9L);
PacketOrderAnalysisResult result = analyzer.analyze();
String report = new PacketOrderReportFormatter().format(result);
```

## Integration exclusions

No Minecraft/Forge hooks, live packet interception, network protocol integration, persistence, Supabase, GUI/HUD, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank or permission integration.

## Verification

The source and repository structure were inspected. Compilation, automated tests, Java 8/Forge compatibility, concurrent access behavior and in-game behavior have not been verified.
