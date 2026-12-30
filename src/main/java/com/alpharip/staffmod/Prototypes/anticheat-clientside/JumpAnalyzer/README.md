# JumpAnalyzer — caller-driven jump analysis prototype

## Purpose
This prototype expands the original jump-record collector into a standalone descriptive analysis package. It processes only jump records explicitly supplied by a caller. It does not read player movement, subscribe to Minecraft events, or decide whether a jump is legitimate.

## Preserved API and behavior
The original package and public final `JumpAnalyzer` class are retained. The nested public final `Jump` class keeps its three-argument constructor and four getters: `getStartMillis()`, `getEndMillis()`, `getHeight()`, and `getDurationMillis()`. The duration getter preserves the original expression `Math.max(0L, endMillis - startMillis)`, including Java long subtraction behavior.

The original synchronized `add(Jump)`, `getJumps()`, and `clear()` methods are retained. Null records are ignored, accepted records remain in insertion order, and `getJumps()` returns an unmodifiable defensive list copy. The additive `snapshot()` and `analyze()` methods do not alter these collection semantics.

## Java files
- **JumpAnalyzer.java** — Preserves the original public class, nested Jump model, constructor/getters, duration calculation, synchronized collector methods, null rejection, insertion order, and defensive-copy behavior. Adds snapshot and analysis entry points.
- **JumpSnapshot.java** — Provides an immutable defensive copy of jump records in insertion order.
- **JumpAnalysisSettings.java** — Defines an analysis-only maximum record count, defaulting to 10,000; it does not cap collection.
- **JumpValidation.java** — Stores immutable validation state and diagnostic messages.
- **JumpValidator.java** — Checks missing inputs, invalid analysis limits, oversized snapshots, and null records in externally constructed snapshots. It does not impose gameplay thresholds.
- **JumpStatistics.java** — Stores record totals, reversed timestamp count, zero/positive duration counts, duration minimum/maximum/average, finite/non-finite height counts, negative finite-height count, and finite height minimum/maximum/average.
- **JumpAnalysisResult.java** — Combines validation with optional descriptive statistics.
- **JumpAnalysisEngine.java** — Calculates duration and finite-height summaries while preserving the original record order. Non-finite heights are counted separately and excluded from height arithmetic.
- **JumpAnalysisService.java** — Coordinates validation and analysis with default or injected dependencies.
- **JumpQuery.java** — Defines optional inclusive duration and height range criteria.
- **JumpFilter.java** — Filters snapshots using the supplied ranges and returns an unmodifiable list without changing source records.
- **JumpReportFormatter.java** — Formats validation, duration and height summaries, and explicitly states the limits of interpretation.

## Example
```java
JumpAnalyzer analyzer = new JumpAnalyzer();
analyzer.add(new JumpAnalyzer.Jump(1000L, 1250L, 1.2D));
JumpAnalysisResult result = analyzer.analyze();
String report = new JumpReportFormatter().format(result);
```

## Interpretation boundaries
The source names start/end values in milliseconds, so duration is reported in milliseconds. It does not define the unit, coordinate system, measurement method, or expected range for height. It also does not define jump initiation/landing events, player state, movement physics, potion/effect context, server corrections, or cheat thresholds. No such semantics were invented. Negative timestamps and non-finite heights are accepted by the original constructor; analysis reports them descriptively rather than changing the stored records.

No Minecraft/Forge hooks, live movement capture, packet interception, persistence, networking, Supabase, GUI/HUD, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank, or permission integration was added.

Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, and in-game behavior have not been verified.
