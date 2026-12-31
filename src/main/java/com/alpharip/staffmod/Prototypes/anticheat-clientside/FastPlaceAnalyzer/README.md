# FastPlaceAnalyzer

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/FastPlaceAnalyzer/`  
**Branch:** `mod-ideas`

## Purpose

This prototype expands the original placement timestamp holder into an immutable review and descriptive-statistics pipeline. The original source records timestamps supplied by its caller and calculates only the difference between the two most recently recorded timestamps.

## Preserved source API and behavior

The original public methods remain available in the original package, `com.alpharip.staffmod.staffops.ideas`:

- `recordPlacement(long timestampMillis)`
- `getPlacementTimestamps()`
- `getLastPlacementIntervalMillis()`
- `clear()`

Preserved behavior:
- Every supplied long timestamp is appended verbatim, including negative values and out-of-order timestamps.
- Insertion order is retained; timestamps are not sorted or normalized.
- The getter returns an unmodifiable defensive copy.
- Fewer than two timestamps produce `-1L` for the last interval.
- Otherwise, the last interval is the Java `long` subtraction of the newest timestamp minus the preceding timestamp. This includes the original overflow behavior.
- `clear()` removes all timestamps.
- Recording remains unbounded; the optional analysis sample limit does not alter the original recording API.
- Access is synchronized for consistent snapshots and reads.

## Java files

- **FastPlaceAnalyzer.java** — Preserves the original fully qualified class package and four public methods. Adds synchronized access, immutable snapshot creation, and optional analysis.
- **FastPlaceSnapshot.java** — Stores an immutable defensive copy of timestamps while retaining their original order.
- **FastPlaceAnalysisSettings.java** — Defines a review-only maximum timestamp count, defaulting to 10,000.
- **FastPlaceValidation.java** — Holds immutable structural diagnostics.
- **FastPlaceValidator.java** — Checks missing inputs, invalid analysis limits, excessive snapshot size, and null values in externally created snapshots. It deliberately accepts negative and out-of-order timestamps because the original accepted them.
- **FastPlaceIntervalDistribution.java** — Provides a sorted immutable view of adjacent intervals, median, and nearest-rank percentile calculations.
- **FastPlaceStatistics.java** — Holds timestamp/interval counts, negative and zero interval counts, minimum, maximum, mean, median, 95th percentile, and population standard deviation.
- **FastPlaceResult.java** — Combines validation and optional statistics.
- **FastPlaceAnalyzerEngine.java** — Derives intervals from adjacent timestamps in insertion order and calculates descriptive statistics. Subtraction deliberately uses Java long arithmetic to match the source's last-interval semantics.
- **FastPlaceAnalysisService.java** — Provides a service facade for immutable snapshot analysis.
- **FastPlaceReportFormatter.java** — Produces readable reports and explicitly avoids treating the measurements as proof of cheating.

## Example

```java
FastPlaceAnalyzer analyzer = new FastPlaceAnalyzer();
analyzer.recordPlacement(1000L);
analyzer.recordPlacement(1120L);
analyzer.recordPlacement(1250L);

FastPlaceResult result = analyzer.analyze(FastPlaceAnalysisSettings.defaults());
String report = new FastPlaceReportFormatter().format(result);
```

All timestamps in this example are supplied by the caller.

## Boundaries and verification

- No Minecraft/Forge block-placement event hooks, block/item context, placement legality checks, server tick assumptions, packet inspection, ping compensation, or live player monitoring.
- No fast-place threshold, rate limit, confidence score, alert, punishment, or cheat verdict is invented.
- No persistence, networking, Supabase, GUI, HUD, AlphaClient Core, Alpha Launcher, rank, or permission integration.
- Compilation, automated tests, Java 8/Forge compatibility, concurrency stress testing, and in-game behavior have not been verified.
