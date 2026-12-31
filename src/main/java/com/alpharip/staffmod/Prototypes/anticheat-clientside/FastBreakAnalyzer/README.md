# FastBreakAnalyzer

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/FastBreakAnalyzer/`  
**Branch:** `mod-ideas`

## Purpose

This prototype expands the original list of supplied block-break durations into an immutable snapshot and descriptive statistical review pipeline. It does not collect block events, know the block type/tool/material, model vanilla break speed, or classify a player.

## Preserved source API and behavior

The original methods remain available:

- `recordBreakDuration(long durationMillis)`
- `getBreakDurationsMillis()`
- `getShortestBreakDurationMillis()`
- `clear()`

Behavior retained:
- Durations below zero are ignored.
- Zero and positive durations are stored in insertion order.
- The getter returns an unmodifiable defensive copy.
- The shortest duration returns `-1L` when no samples exist.
- `clear()` removes all stored samples.
- The collection remains unbounded, matching the original API; the optional analysis setting limits only a review snapshot.
- Access is synchronized so snapshots and reads are consistent.

## Java files

- **FastBreakAnalyzer.java** — Preserves the original four public methods and their behavior. Adds synchronized access, immutable snapshot creation, and an optional analysis entry point.
- **FastBreakSnapshot.java** — Adds an immutable defensive copy of duration samples.
- **FastBreakAnalysisSettings.java** — Defines a review-only maximum sample count; the default is 10,000. It does not cap the original recording method.
- **FastBreakValidation.java** — Stores immutable validation diagnostics and exposes validity.
- **FastBreakValidator.java** — Validates required inputs, positive analysis limits, sample count, and null/negative values in externally constructed snapshots.
- **FastBreakStatistics.java** — Holds sample count, zero-duration count, minimum, maximum, mean, median, nearest-rank 95th percentile, and population standard deviation, all in milliseconds.
- **FastBreakResult.java** — Combines validation and optional statistics in an immutable result.
- **FastBreakDistribution.java** — Provides a sorted immutable distribution, median calculation, and nearest-rank percentile lookup.
- **FastBreakAnalyzerEngine.java** — Validates samples and calculates descriptive statistics. Empty input is represented explicitly with count zero, minimum/maximum `-1`, and undefined distribution values as NaN.
- **FastBreakAnalysisService.java** — Provides a service facade for analysis.
- **FastBreakReportFormatter.java** — Produces readable reports and states that duration statistics are not proof of cheating.

## Example

```java
FastBreakAnalyzer analyzer = new FastBreakAnalyzer();
analyzer.recordBreakDuration(850L);
analyzer.recordBreakDuration(920L);
analyzer.recordBreakDuration(790L);

FastBreakResult result = analyzer.analyze(FastBreakAnalysisSettings.defaults());
String report = new FastBreakReportFormatter().format(result);
```

All durations in this example are supplied by the caller.

## Boundaries and verification

- No Minecraft/Forge event hooks, block/tool/material context, hardness calculations, server tick timing, ping compensation, packet inspection, GUI, HUD, persistence, networking, Supabase, or AlphaClient Core integration.
- No vanilla timing model, fast-break threshold, confidence score, alert, punishment, or cheat verdict is invented.
- No Alpha Launcher, rank, staff permission, or production `development` branch changes.
- Compilation, automated tests, Java 8/Forge compatibility, concurrency stress testing, and in-game behavior have not been verified.
