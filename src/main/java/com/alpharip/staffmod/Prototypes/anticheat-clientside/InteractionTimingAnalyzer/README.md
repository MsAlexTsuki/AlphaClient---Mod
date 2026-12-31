# InteractionTimingAnalyzer — Timing Sample Review Prototype

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/InteractionTimingAnalyzer/`  
**Branch:** `mod-ideas`

## Purpose

This prototype expands a minimal non-negative `long` sample collector into a bounded, descriptive timing-analysis workflow. It analyzes values supplied by another component. The original source does not collect Minecraft interactions, define timing units, or specify what a sample measures.

## Preserved source API and behavior

The original fully qualified package remains `com.alpharip.staffmod.staffops.ideas`. The class remains public and non-final. These five public methods are preserved:

- `record(long sample)`
- `getCount()`
- `getSamples()`
- `getAverage()`
- `clear()`

Exact behavior retained:

- `record` accepts values greater than or equal to zero and ignores negative values.
- Accepted values are appended in insertion order, including duplicates and zero.
- `getCount` returns the number of retained samples.
- `getSamples` returns an unmodifiable defensive copy.
- `getAverage` returns `0.0D` for an empty collection; otherwise it sums samples as doubles in insertion order and divides by the sample count.
- `clear` removes all stored samples.

The prototype adds `snapshot()` and `analyze()`. Synchronization is added around collector operations; no original method is removed.

## Java file inventory

| File | Responsibility |
|---|---|
| `InteractionTimingAnalyzer.java` | Preserves the original five-method collector and filtering/average semantics; adds immutable snapshots and a default analysis entry point. |
| `InteractionTimingSnapshot.java` | Stores an immutable defensive copy in original insertion order. |
| `InteractionTimingAnalysisSettings.java` | Defines the analysis-only sample limit (10,000 by default) and histogram bucket count (10 by default). |
| `InteractionTimingValidation.java` | Holds immutable validation diagnostics and validity state. |
| `InteractionTimingValidator.java` | Checks missing inputs, invalid limits, over-limit snapshots, null entries, and negative values in externally constructed snapshots. |
| `InteractionTimingStatistics.java` | Stores count, minimum, maximum, average, median, nearest-rank P90/P95, population standard deviation, zero/positive counts, adjacent-order counts, average adjacent difference, histogram and sorted-copy values. |
| `InteractionTimingAnalysisResult.java` | Combines validation with optional statistics. |
| `InteractionTimingAnalysisEngine.java` | Calculates descriptive statistics, sorts a copy for distribution metrics, and calculates adjacent differences in original order. |
| `InteractionTimingAnalysisService.java` | Coordinates validation and analysis with default or custom settings. |
| `InteractionTimingReportFormatter.java` | Formats valid/invalid reports and states the interpretation limits explicitly. |

## Example

```java
InteractionTimingAnalyzer analyzer = new InteractionTimingAnalyzer();
analyzer.record(45L);
analyzer.record(52L);
analyzer.record(49L);

InteractionTimingAnalysisResult result = analyzer.analyze();
String report = new InteractionTimingReportFormatter().format(result);
```

Custom analysis bounds:

```java
InteractionTimingAnalysisService service = new InteractionTimingAnalysisService();
InteractionTimingAnalysisResult result = service.analyze(
        analyzer.snapshot(), new InteractionTimingAnalysisSettings(5000, 8));
```

## Interpretation boundaries

- Values are unit-agnostic. The prototype does not call them milliseconds, ticks, frames, or packets.
- Average and standard deviation are descriptive only.
- P90/P95 use the nearest-rank convention.
- Histogram buckets are evenly distributed across the observed minimum-to-maximum numeric range; when all values are equal, all observations are placed in bucket zero.
- Adjacent differences follow original insertion order and may be negative if a later sample is numerically smaller.
- No threshold, baseline, interaction classification, automation inference, or cheat verdict is defined.

No Minecraft/Forge hooks, live input capture, packet interception, player/world lookup, persistence, networking, Supabase, GUI/HUD, enforcement, AlphaClient Core, Alpha Launcher, rank, or permission integration is included.

## Verification status

The source contract and generated files were reviewed. Compilation, automated tests, Java 8/Forge compatibility, numerical edge-case tests, concurrency stress testing, and in-game behavior have not been verified.
