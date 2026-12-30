# ClickRhythmAnalyzer Prototype

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/ClickRhythmAnalyzer/`  
**Package:** `com.alpharip.staffmod.clickrhythmanalyzer`  
**Branch:** `mod-ideas`

## Purpose

This prototype expands the original idea into a caller-driven click-timing and rhythm-analysis pipeline. The original source collected non-negative `long` samples but did not define whether a sample represented a timestamp, interval, duration or another quantity. The compatibility facade preserves those samples as opaque values. Rhythm calculations use a separate API that explicitly accepts timestamps in milliseconds.

The prototype describes timing regularity and changes within a supplied sequence. It does **not** decide whether a player is cheating. A steady or repeating rhythm can have many causes and is not proof of automation.

## Preserved original API

- `record(long sample)` — retains non-negative values and ignores negative values.
- `getCount()` — returns the number of retained values.
- `getSamples()` — returns an immutable defensive copy.
- `getAverage()` — returns the arithmetic mean, or `0.0D` when empty.
- `clear()` — clears the raw sample list.

Existing raw samples are never silently reinterpreted as timestamps.

## Analysis pipeline

1. An approved caller supplies a session ID and ordered millisecond timestamps.
2. `RhythmValidator` checks the session, timestamp count, null/negative values and strict ordering.
3. `RhythmAnalyzerEngine` derives adjacent intervals and calculates descriptive statistics.
4. Intervals are grouped relative to the session median as SHORT, ON_BEAT or LONG using a configurable relative tolerance.
5. The engine creates a histogram and consecutive-window summaries, then compares early and late window means.
6. `RhythmService` optionally stores the analysis, adds bounded history and local diagnostic events, and can format a report.

### Metrics and interpretation

- **Mean / median / min / max:** interval duration in milliseconds.
- **Population standard deviation:** spread of the full supplied interval set.
- **Coefficient of variation (CV):** population standard deviation divided by the mean.
- **Median absolute deviation (MAD):** robust spread around the median.
- **Quartiles / IQR:** interpolated distribution landmarks.
- **Histogram:** configurable equal-width interval-duration buckets.
- **Pattern classes:** each interval is classified relative to the session median and configured tolerance. The adjacent repeated-class count measures runs in that coarse label sequence, not exact repeated timing.
- **Window trend:** compares average interval duration in early and late groups. SLOWING means later intervals are longer; SPEEDING means they are shorter. This is descriptive, not causal.
- **Rate:** 1,000 divided by mean interval milliseconds, reported as descriptive intervals per second.

No statistical threshold is a cheat verdict. Do not use these outputs alone for enforcement or staff punishment.

## Example usage

```java
import java.util.Arrays;
import java.util.List;
List<Long> timestamps = Arrays.asList(
    Long.valueOf(1000L), Long.valueOf(1120L), Long.valueOf(1241L),
    Long.valueOf(1360L), Long.valueOf(1482L), Long.valueOf(1600L)
);
ClickRhythmAnalyzer facade = new ClickRhythmAnalyzer();
RhythmResult result = facade.analyzeTimestamps(
    "session-example", timestamps, 1600L, 1605L, RhythmSettings.defaults()
);
String report = new RhythmReportFormatter().format(result);
```

All timestamps and supplied capture/analysis times are milliseconds. The caller must provide timestamps from an appropriate source.

## Java files created

- **ClickRhythmAnalyzer.java** — Preserves record/getCount/getSamples/getAverage/clear and non-negative sample acceptance; adds a separate explicit millisecond-timestamp analysis entry point without reinterpreting legacy samples.
- **RhythmSettings.java** — Defines bounded timestamp, histogram, history and window limits plus configurable CV bands and relative pattern tolerance.
- **RhythmSession.java** — Stores an immutable defensive copy of caller-supplied timestamps, session ID and capture timestamp.
- **RhythmValidationIssue.java** — Represents one validation finding with field, optional timestamp index and readable explanation.
- **RhythmValidationResult.java** — Exposes immutable validation findings and an overall validity check.
- **RhythmValidator.java** — Validates session identity, capture time, timestamp count, null/negative values and strict chronological ordering.
- **RhythmInterval.java** — Represents elapsed milliseconds between adjacent timestamp samples and retains the source interval index.
- **RhythmStatistics.java** — Stores count, minimum, maximum, mean, median, population standard deviation, coefficient of variation, median absolute deviation and descriptive rate.
- **RhythmQuantiles.java** — Stores interpolated minimum, first quartile, median, third quartile, maximum and IQR.
- **RhythmBucket.java** — Represents one histogram range, count and upper-edge inclusion.
- **RhythmHistogram.java** — Wraps ordered histogram buckets in an immutable collection.
- **RhythmWindow.java** — Stores one consecutive interval window's start index, count, mean and population standard deviation.
- **RhythmTrend.java** — Describes early-versus-late window behavior as insufficient, stable, slowing or speeding.
- **RhythmPatternClass.java** — Defines SHORT, ON_BEAT and LONG relative interval categories; descriptive labels only.
- **RhythmPatternPoint.java** — Associates an interval with its relative deviation from the session median and its pattern category.
- **RhythmPatternSummary.java** — Aggregates the immutable interval classification sequence, category totals and adjacent repeated-category count.
- **RhythmAnalysis.java** — Combines session totals, interval samples, statistics, quantiles, histogram, pattern summary, windows and trend.
- **RhythmAnalyzerEngine.java** — Derives adjacent intervals and calculates population spread, CV, MAD, interpolated quantiles, histogram, relative pattern labels, window summaries and coarse trend.
- **RhythmResultCode.java** — Defines accepted, invalid, duplicate, not-found, removed and cleared operation statuses.
- **RhythmResult.java** — Carries a typed operation status, readable message, optional analysis and validation result.
- **RhythmRepository.java** — Defines a replaceable save/find/list/remove/clear contract for analyzed sessions.
- **InMemoryRhythmRepository.java** — Implements synchronized insertion-ordered process-local storage with immutable list snapshots and duplicate-ID rejection.
- **RhythmHistoryEntry.java** — Associates an immutable analysis with the caller-supplied history timestamp.
- **RhythmHistory.java** — Defines add/list-newest-first/clear operations for replaceable analysis history.
- **InMemoryRhythmHistory.java** — Maintains synchronized newest-first in-memory history with bounded retention.
- **RhythmEventType.java** — Defines local accepted, rejected, removed and history-cleared diagnostic categories.
- **RhythmEvent.java** — Stores one immutable local diagnostic event with type, optional session ID, message and timestamp.
- **RhythmEventLog.java** — Maintains a synchronized bounded newest-first process-local event log with defensive snapshots.
- **RhythmQuery.java** — Normalizes an optional session-ID substring filter using Locale.ROOT.
- **RhythmFilter.java** — Filters analysis snapshots by case-insensitive session ID without mutating repository contents.
- **RhythmReportFormatter.java** — Formats validation findings and analysis metrics into readable plain text and explicitly disclaims cheat verdicts.
- **RhythmService.java** — Coordinates validation, analysis, duplicate checks, optional repository/history storage, local events, filtering, removal and report formatting.

## Integration boundaries and verification

- No live mouse input, Minecraft/Forge event listener, packet inspection, player identity lookup or production hook is included.
- No automatic cheat classification, alert, kick, ban or punishment is included.
- Repository, history and diagnostic events are process-local in-memory structures; there is no disk or database persistence.
- No GUI, Supabase, network activity, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, rank or permission changes are included.
- The source uses Java 8-compatible constructs and standard-library APIs, but Java 8/Forge compatibility has **not** been established by a build.
- Compilation, automated tests, numerical edge cases and in-game behavior have **not** been verified.

This is a standalone prototype and documentation record, not a production-ready anti-cheat module.
