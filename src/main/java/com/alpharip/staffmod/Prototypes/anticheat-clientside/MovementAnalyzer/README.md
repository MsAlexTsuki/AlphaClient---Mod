# MovementAnalyzer — standalone movement-sequence prototype

## Preserved source API
The original final public class and nested `Sample` class remain in package `com.alpharip.staffmod.staffops.ideas`. The following synchronized methods and behavior are preserved:
- `addSample(Sample)`: ignores null samples and appends non-null samples.
- `getSamples()`: returns an unmodifiable defensive copy preserving insertion order.
- `clear()`: removes all stored samples.
- `Sample(long timestampMillis, double x, double y, double z)` and its four getters remain unchanged.

The collector remains synchronized. The original source does not validate timestamps or coordinate finiteness at insertion time; that behavior is preserved.

## Java files
- **MovementAnalyzer.java** — Preserves the original synchronized collector and nested Sample API; adds snapshot and analysis entry points.
- **MovementSnapshot.java** — Immutable defensive copy of sample references, preserving order.
- **MovementSettings.java** — Analysis-only sample limit and optional monotonic timestamp validation.
- **MovementValidation.java** — Immutable validation outcome and diagnostics.
- **MovementValidator.java** — Checks missing inputs, configured size, null samples, finite coordinates and optionally timestamp ordering.
- **MovementVector.java** — Immutable displacement vector with horizontal and 3D magnitude calculations.
- **MovementTransition.java** — Immutable pairwise movement result with elapsed time, displacement, distance, vertical delta and speed per second.
- **MovementStatistics.java** — Aggregates sample/transition counts, invalid intervals, vertical direction counts, distances and speed distribution.
- **MovementAnalysisResult.java** — Combines validation, statistics and immutable transition results.
- **MovementAnalysisEngine.java** — Computes adjacent sample displacement and speed, skipping non-positive time intervals and preserving source sequence.
- **MovementAnalysisService.java** — Coordinates validation and analysis with injectable dependencies.
- **MovementQuery.java** — Defines optional minimum/maximum speed filters.
- **MovementTransitionFilter.java** — Filters calculated transitions without modifying source data.
- **MovementReportFormatter.java** — Formats statistics and validation diagnostics while documenting interpretation limits.
- **MovementSampleWindow.java** — Selects samples inside an inclusive timestamp window.

## Example
```java
MovementAnalyzer analyzer = new MovementAnalyzer();
analyzer.addSample(new MovementAnalyzer.Sample(1000L, 0.0D, 64.0D, 0.0D));
analyzer.addSample(new MovementAnalyzer.Sample(1100L, 0.2D, 64.1D, 0.0D));
MovementAnalysisResult result = analyzer.analyze();
String report = new MovementReportFormatter().format(result);
```

## Interpretation boundaries
The source supplies only timestamps and X/Y/Z coordinates. It does not specify coordinate units, timestamp origin/clock, sampling guarantees, world/dimension, collision state, ground/liquid/ladder state, movement mode, velocity modifiers, teleport/correction semantics or legitimate movement limits. Calculated distances and speeds are therefore expressed in caller-provided coordinate units and per second, not asserted to be Minecraft blocks or authoritative server movement. No cheat score or classification is produced.

No Minecraft/Forge hooks, live movement capture, packet interception, physics model, persistence, networking, Supabase, GUI/HUD, alerts, punishments, AlphaClient Core, Alpha Launcher, rank or permission integration is included.

## Verification status
Created on `mod-ideas`. Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases and in-game behavior have not been verified.
