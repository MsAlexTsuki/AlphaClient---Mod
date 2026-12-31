# PacketTimingAnalyzer prototype

## Purpose
Standalone analysis of caller-supplied timestamp observations. This prototype does not capture packets or attach to Minecraft/Forge events.

## Preserved API and behavior
`PacketTimingAnalyzer` retains `recordPacket(long)`, `getPacketTimestampsMillis()`, `getLastInterArrivalMillis()`, and `clear()`. It accepts every long value, including negative and out-of-order timestamps; preserves insertion order; returns an unmodifiable defensive copy; and remains unsynchronized and unbounded. The last interval returns `-1L` with fewer than two observations and otherwise uses the original Java long subtraction semantics, including overflow. No sorting, monotonic-clock enforcement, or duplicate suppression is introduced.

Expanded analysis uses exact BigInteger adjacent differences, separately from the legacy long-returning method.

## Java files
- **PacketTimingAnalyzer.java** — Preserves all four original collector methods and semantics; adds snapshot and analysis entry points.
- **PacketTimingSnapshot.java** — Immutable defensive copy preserving timestamp order.
- **PacketTimingSettings.java** — Analysis-only maximum of 10,000 observations by default and optional interval details.
- **PacketTimingValidation.java** — Immutable validation status and diagnostics.
- **PacketTimingValidator.java** — Checks required inputs, analysis limits, and null externally supplied values.
- **PacketTimingInterval.java** — Adjacent pair with indices, exact BigInteger delta, legacy long delta, and direction helpers.
- **PacketTimingStatistics.java** — Counts positive, zero and negative intervals and stores exact total/minimum/maximum deltas.
- **PacketTimingAnalysisResult.java** — Immutable validation, statistics and interval result.
- **PacketTimingAnalysisEngine.java** — Processes adjacent values in original order and calculates exact descriptive statistics.
- **PacketTimingAnalysisService.java** — Coordinates validation and analysis with injectable collaborators.
- **PacketTimingWindow.java** — Validated half-open interval-index range.
- **PacketTimingWindowSelector.java** — Selects immutable interval subranges without mutation.
- **PacketTimingQuery.java** — Increasing/equal/decreasing direction query.
- **PacketTimingFilter.java** — Filters intervals by direction while preserving order.
- **PacketTimingReportFormatter.java** — Formats results and explicitly avoids cheat verdicts.
- **PacketTimingComparison.java** — Stores before/after counts and exact total deltas.
- **PacketTimingComparator.java** — Compares two valid results without mutation.

## Example
```java
PacketTimingAnalyzer analyzer = new PacketTimingAnalyzer();
analyzer.recordPacket(1000L);
analyzer.recordPacket(1017L);
analyzer.recordPacket(1033L);
long lastInterval = analyzer.getLastInterArrivalMillis(); // 16
PacketTimingAnalysisResult result = analyzer.analyze();
String report = new PacketTimingReportFormatter().format(result);
```

## Interpretation and boundaries
- The original API labels values as milliseconds but does not define the clock, capture point, packet type/direction, protocol, tick rate, or sampling policy.
- A negative delta only means the next supplied value is smaller; it does not establish a clock fault or cheating. Zero deltas and duplicates are accepted.
- No packet frequency, latency, jitter, packet loss, or network-quality conclusion is inferred.
- No packet interception, Minecraft/Forge hooks, GUI/HUD, persistence, Supabase, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank, or permission integration is included.

## Verification status
Files and documentation are committed to `mod-ideas`. Compilation, automated tests, Java 8/Forge compatibility, overflow edge cases, concurrency behavior, and in-game behavior have not been verified.
