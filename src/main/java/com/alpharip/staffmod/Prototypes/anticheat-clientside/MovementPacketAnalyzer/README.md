# MovementPacketAnalyzer — Client-side anti-cheat analysis prototype

## Source preserved

The original source stored caller-supplied `timestampMillis`, `x`, `y`, and `z` values in insertion order. It exposed the public nested `PositionSample` type, `recordPosition(long,double,double,double)`, `getSamples()`, and `clear()`. The prototype preserves that public API and its behavior: samples are accepted without normalization or validation, retrieval is an unmodifiable defensive copy, and clear removes all samples. The collector remains unsynchronized and unbounded.

## Files

- **MovementPacketAnalyzer.java** — Preserves the original class and nested sample type and all original methods. Adds `createSnapshot()` and `analyze()`. It does not intercept or receive Minecraft packets.
- **MovementPacketSnapshot.java** — Immutable, insertion-ordered defensive copy with size and empty-state accessors.
- **MovementPacketSettings.java** — Configures an analysis-only sample ceiling (default 10,000) and optional monotonic timestamp validation. It does not cap collection.
- **MovementPacketValidation.java** — Immutable validation status and diagnostic list.
- **MovementPacketValidator.java** — Checks missing inputs, invalid limits, excessive snapshot size, null samples, non-finite coordinates, and optionally decreasing timestamps. It does not mutate or remove samples.
- **MovementPacketVector.java** — Represents XYZ displacement, 3D distance, horizontal distance, elapsed milliseconds, and distance-per-second derived from a positive interval.
- **MovementPacketTransition.java** — Associates a derived vector with its adjacent source indices and timestamps.
- **MovementPacketStatistics.java** — Immutable sample/transition totals, invalid interval and non-finite transition counts, total/mean/maximum displacement, mean horizontal displacement, and mean/maximum derived speed.
- **MovementPacketAnalysisResult.java** — Combines validation with optional statistics.
- **MovementPacketAnalysisEngine.java** — Derives adjacent transitions in source order. Non-positive elapsed intervals and invalid/non-finite derived values are counted and skipped; no source sample is rewritten.
- **MovementPacketAnalysisService.java** — Coordinates validation and analysis and supports dependency injection.
- **MovementPacketQuery.java** — Validates optional inclusive distance and elapsed-time bounds.
- **MovementPacketFilter.java** — Filters derived transitions without changing source samples or statistics.
- **MovementPacketReportFormatter.java** — Produces a readable validation and metrics report and states interpretation limits.

## Example

```java
MovementPacketAnalyzer analyzer = new MovementPacketAnalyzer();
analyzer.recordPosition(1000L, 0.0D, 64.0D, 0.0D);
analyzer.recordPosition(1050L, 0.5D, 64.0D, 0.0D);
MovementPacketAnalysisResult result = analyzer.analyze();
String report = new MovementPacketReportFormatter().format(result);
```

## Interpretation and integration boundaries

The source names the timestamp field in milliseconds but does not define its clock source, whether timestamps are monotonic, the coordinate unit/scale, whether coordinates are absolute or relative, sample delivery guarantees, packet types, movement mode, player/environment state, server corrections, latency effects, or legitimate movement limits. Derived distance and speed therefore describe only the supplied numbers. They are not authoritative movement physics and must not be used as a cheat verdict or punishment trigger without separately specified and validated context.

No Forge/Minecraft event hooks, packet interception, live capture, networking, persistence, Supabase, GUI/HUD, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank or permission integration is included. The original collector remains unsynchronized; callers must provide appropriate external thread coordination if needed.

## Verification

The source and repository structure were inspected. Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, concurrency behavior, and in-game behavior have not been verified.
