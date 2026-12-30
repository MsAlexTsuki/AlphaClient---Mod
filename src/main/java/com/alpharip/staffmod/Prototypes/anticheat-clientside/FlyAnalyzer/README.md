# FlyAnalyzer

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/FlyAnalyzer/`  
**Branch:** `mod-ideas`

## Purpose

This prototype expands the original observation list into a bounded, optional analysis pipeline. It stores caller-supplied timestamps, vertical deltas, and on-ground flags, then calculates descriptive summaries. It does not collect movement events, detect flight, or flag players.

## Preserved source API and behavior

The original class remains in package `com.alpharip.staffmod.staffops.ideas` and preserves:

- Nested public class `FlyAnalyzer.Observation`.
- Constructor `Observation(long timestampMillis, double verticalDelta, boolean onGround)`.
- Getters `getTimestampMillis()`, `getVerticalDelta()`, and `isOnGround()`.
- `add(Observation observation)`
- `getObservations()`
- `clear()`

Behavior preserved:
- The observation constructor stores all three supplied values verbatim.
- `add(null)` is ignored; every non-null observation is appended in insertion order.
- No timestamp, vertical-delta, or ground-state normalization is applied.
- `getObservations()` returns an unmodifiable defensive copy.
- `clear()` removes all stored observations.
- Recording is not capped. The optional maximum is applied only when running analysis.
- Access to the mutable collection is synchronized.

## Java files

- **FlyAnalyzer.java** — Preserves the original package, class, nested Observation type, constructor/getters, and three collection methods. Adds synchronized immutable snapshot creation and an optional analysis entry point.
- **FlyObservationSnapshot.java** — Copies observations into an immutable list while retaining insertion order.
- **FlyAnalysisSettings.java** — Defines an optional analysis-only observation limit, default 10,000; it does not limit recording.
- **FlyValidation.java** — Holds immutable structural validation issues and validity state.
- **FlyValidator.java** — Checks missing inputs, invalid limits, snapshots above the analysis limit, and null entries in externally created snapshots. It does not apply flight heuristics or reject unusual numeric values.
- **FlyMovementStatistics.java** — Stores observation, grounded, airborne, finite/non-finite delta counts, min/max/mean finite vertical delta, and descending adjacent timestamp-pair count.
- **FlyAnalysisResult.java** — Combines validation and optional statistics in an immutable result.
- **FlyAnalysisEngine.java** — Calculates descriptive metrics in snapshot insertion order. Non-finite vertical deltas are counted separately and excluded from finite min/max/mean calculations. A descending timestamp pair is counted when a timestamp is lower than its immediate predecessor.
- **FlyAnalysisService.java** — Provides default-settings and caller-configured analysis entry points.
- **FlyReportFormatter.java** — Formats valid/invalid reports and explicitly states that observations and descriptive metrics are not proof of flight cheating.

## Example

```java
FlyAnalyzer analyzer = new FlyAnalyzer();
analyzer.add(new FlyAnalyzer.Observation(1000L, 0.42d, false));
analyzer.add(new FlyAnalyzer.Observation(1020L, 0.31d, false));

FlyAnalysisResult result = analyzer.analyze();
String report = new FlyReportFormatter().format(result);
```

All example values are illustrative caller-supplied data. The prototype does not obtain them from Minecraft.

## Boundaries and verification

- No Minecraft/Forge movement hooks, packet capture, player/entity lookup, world-state access, or event subscription.
- No flight thresholds, physics model, vertical-motion envelope, potion/effect handling, knockback handling, ping compensation, confidence score, alert, punishment, or cheat verdict.
- No persistence, networking, Supabase, GUI, HUD, AlphaClient Core, Alpha Launcher, rank, or permission integration.
- Compilation, automated tests, Java 8/Forge compatibility, concurrency stress testing, and in-game behavior have not been verified.
