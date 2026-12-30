# KnockbackAnalyzer — descriptive response analysis prototype

## Purpose
This standalone prototype expands the original caller-driven knockback response collector. It analyzes only measurements explicitly supplied by a caller. It does not observe combat, apply knockback, read player motion, or classify a player.

## Preserved original API and behavior
The original package and public final `KnockbackAnalyzer` class are retained. The nested public static final `Response` class retains its three-argument constructor and all four getters: `getTimestampMillis()`, `getExpectedDistance()`, `getObservedDistance()`, and `getDifference()`. The difference remains exactly `observedDistance - expectedDistance`.

The synchronized `add(Response)`, `getResponses()`, and `clear()` methods are retained. Null responses are ignored, accepted records retain insertion order, and `getResponses()` returns an unmodifiable defensive list copy. Added snapshot and analysis entry points do not change these collector semantics.

## Java files
- **KnockbackAnalyzer.java** — Preserves the original class, nested response model, constructor, getters, exact difference calculation, synchronized collector methods, null rejection, insertion order, and unmodifiable defensive-copy retrieval. Adds snapshot and default analysis entry points.
- **KnockbackSnapshot.java** — Adds an immutable defensive copy of response records in insertion order.
- **KnockbackAnalysisSettings.java** — Adds an analysis-only maximum response count, defaulting to 10,000; it does not limit collection.
- **KnockbackValidation.java** — Stores immutable validation state and diagnostics.
- **KnockbackValidator.java** — Checks missing inputs, invalid analysis limits, oversized snapshots, and null records in externally constructed snapshots.
- **KnockbackStatistics.java** — Stores record totals, finite/non-finite expected-observed pairs, negative expected/observed counts, signed difference direction counts, out-of-order timestamp transitions, expected/observed averages, signed and absolute difference averages, and difference minimum/maximum.
- **KnockbackAnalysisResult.java** — Combines validation with optional descriptive statistics.
- **KnockbackAnalysisEngine.java** — Calculates metrics from finite expected/observed pairs, uses the original difference getter, and retains input order for timestamp-order observations. Non-finite pairs are counted separately and excluded from arithmetic.
- **KnockbackAnalysisService.java** — Coordinates validation and analysis with default or injected dependencies.
- **KnockbackQuery.java** — Defines optional inclusive timestamp, expected-distance, and observed-distance ranges.
- **KnockbackFilter.java** — Filters snapshots using the supplied ranges and returns an unmodifiable list without changing source records.
- **KnockbackReportFormatter.java** — Produces readable reports and explicitly states that no distance units, knockback model, context, acceptable thresholds, or cheat verdict are defined.

## Example
```java
KnockbackAnalyzer analyzer = new KnockbackAnalyzer();
analyzer.add(new KnockbackAnalyzer.Response(1000L, 2.0D, 1.5D));
KnockbackAnalysisResult result = analyzer.analyze();
String report = new KnockbackReportFormatter().format(result);
```

## Interpretation boundaries
The timestamp field is named in milliseconds. The source does not define the distance unit or coordinate system, how expected distance is calculated, how observed distance is measured, the applied impulse, player state, collision/environment context, potion/effect modifiers, server corrections, latency handling, or acceptable deviation thresholds. No assumptions or cheat classifications were added. Negative values and non-finite doubles remain accepted by the original response constructor; analysis counts non-finite pairs separately and reports negative finite values descriptively.

No Minecraft/Forge hooks, live combat or movement capture, packet interception, persistence, networking, Supabase, GUI/HUD, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank, or permission integration was added.

Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, and in-game behavior have not been verified.
