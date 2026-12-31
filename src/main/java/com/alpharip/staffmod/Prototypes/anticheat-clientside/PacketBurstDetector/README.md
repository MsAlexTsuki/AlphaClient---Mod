# PacketBurstDetector — Packet-count window analysis prototype

## Preserved source API and behavior

The original public `PacketBurstDetector` class and all four methods are preserved: `recordWindowPacketCount(int)`, `getObservedPacketCounts()`, `exceedsThreshold(int, int)`, and `clear()`. Non-negative counts are recorded; negative counts are ignored. Retrieval preserves insertion order and returns an unmodifiable defensive copy. Threshold comparison remains strictly `packetCount > threshold`, and negative arguments return false. The original collector remains unsynchronized and unbounded.

## Java files

- **PacketBurstDetector.java** — Preserves the original public class and all four methods: recordWindowPacketCount, getObservedPacketCounts, exceedsThreshold, and clear. Preserves acceptance of non-negative counts, ignored negative counts, insertion-order storage, unmodifiable defensive-copy retrieval, strict count > threshold comparison, and the original unsynchronized/unbounded collector. Adds snapshot and analysis entry points.
- **PacketBurstSnapshot.java** — Adds an immutable defensive copy of recorded packet counts while preserving insertion order.
- **PacketBurstSettings.java** — Adds caller-defined threshold, analysis-only maximum window count (default 10,000), and optional distribution metrics; does not cap collection.
- **PacketBurstValidation.java** — Represents immutable validation state and diagnostics.
- **PacketBurstValidator.java** — Checks missing inputs, negative threshold, invalid analysis limit, oversized snapshots and null/negative externally supplied counts.
- **PacketBurstWindowResult.java** — Represents one indexed count and its strict comparison against the configured threshold.
- **PacketBurstStatistics.java** — Stores total windows, exceedance count/rate, at-or-below count, min/max, long total, average, median and P90.
- **PacketBurstAnalysisResult.java** — Combines validation, optional aggregate statistics and immutable per-window outcomes.
- **PacketBurstAnalysisEngine.java** — Evaluates each count in source order and calculates distribution metrics using a separate sorted copy.
- **PacketBurstAnalysisService.java** — Coordinates validation and analysis with default or injected dependencies.
- **PacketBurstQuery.java** — Defines validated optional inclusive count bounds and an exceedance-state selector.
- **PacketBurstFilter.java** — Filters per-window outcomes without changing source order.
- **PacketBurstWindow.java** — Defines a validated half-open index range.
- **PacketBurstWindowSelector.java** — Selects an immutable count range without modifying the snapshot.
- **PacketBurstReportFormatter.java** — Formats threshold and distribution summaries and documents strict comparison semantics and interpretation limits.

## Example

```java
PacketBurstDetector detector = new PacketBurstDetector();
detector.recordWindowPacketCount(18);
detector.recordWindowPacketCount(42);
PacketBurstAnalysisResult result = detector.analyze(new PacketBurstSettings(30));
String report = new PacketBurstReportFormatter().format(result);
```

## Interpretation boundaries

The source accepts already aggregated integer packet counts. It does not define the duration or overlap of a window, packet types, direction, protocol, connection state, player identity, network conditions, server tick rate, client/server capture point, or legitimate burst criteria. Threshold is entirely caller-defined. A threshold exceedance is only the original strict numeric comparison; it is not evidence of cheating. No adaptive threshold, timing reconstruction, packet capture, or automated punishment is inferred.

No Minecraft/Forge hooks, live packet interception, networking, persistence, Supabase, GUI/HUD, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank or permission integration is included.

## Verification

The source and repository structure were inspected. Compilation, automated tests, Java 8/Forge compatibility, overflow edge cases in aggregate totals, concurrency behavior, and in-game behavior have not been verified.
