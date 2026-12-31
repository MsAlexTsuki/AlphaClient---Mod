# InventoryTimingAnalyzer

## Purpose
A standalone descriptive analysis pipeline for caller-supplied non-negative timing samples. It does not read inventory state, capture clicks, subscribe to Minecraft events, intercept packets or classify player behavior.

## Preserved source API
The original public non-final class and five methods are preserved:
- `record(long)`: accepts zero and positive values; ignores negatives.
- `getCount()`: returns retained sample count.
- `getSamples()`: returns an unmodifiable defensive copy in insertion order.
- `getAverage()`: returns `0.0D` when empty; otherwise sums in insertion order using double arithmetic and divides by count.
- `clear()`: removes all samples.
The collector remains unsynchronized, matching the original source. Snapshot and analysis methods are additive.

## Java files
- **InventoryTimingAnalyzer.java** — Preserves the original class and all five methods, including sample filtering, insertion order, defensive-copy retrieval and average semantics; adds snapshot and default analysis methods.
- **InventoryTimingSnapshot.java** — Stores an immutable defensive copy of samples.
- **InventoryTimingSettings.java** — Defines analysis-only maximum sample and histogram bucket limits (10,000 and 10 by default); does not restrict recording.
- **InventoryTimingValidation.java** — Holds immutable validation messages and validity state.
- **InventoryTimingValidator.java** — Checks missing inputs, invalid limits, excessive snapshots and null/negative values in externally created snapshots.
- **InventoryTimingStatistics.java** — Exposes count, zero/positive counts, min/max/mean/median, nearest-rank P90/P95, population standard deviation, adjacent rise/fall/equality counts, average absolute adjacent difference, histogram counts and a sorted defensive copy.
- **InventoryTimingAnalysisResult.java** — Combines validation and optional statistics.
- **InventoryTimingAnalysisEngine.java** — Computes descriptive distribution and sequence metrics; uses original order for mean and adjacent comparisons and a sorted copy for distribution metrics.
- **InventoryTimingAnalysisService.java** — Coordinates validation and analysis with default or injected dependencies.
- **InventoryTimingReportFormatter.java** — Formats diagnostics and statistics while stating that no units, baselines, suspicious thresholds or cheat verdicts are defined.

## Example
```java
InventoryTimingAnalyzer analyzer = new InventoryTimingAnalyzer();
analyzer.record(12L);
analyzer.record(18L);
InventoryTimingAnalysisResult result = new InventoryTimingAnalysisService().analyze(analyzer.snapshot());
String report = new InventoryTimingReportFormatter().format(result);
```

## Interpretation and boundaries
The source does not define whether samples represent milliseconds, ticks, frames, elapsed durations, click intervals, inventory-open durations or another quantity. No unit or event source is inferred. Percentiles, histograms and adjacent-value comparisons are descriptive only, not evidence of cheating.

No Forge hooks, inventory GUI hooks, packet interception, live input capture, player identity, persistence, networking, Supabase, staff alerts, punishments, AlphaClient Core, production development branch, Alpha Launcher, rank or permission integration was added.

## Verification
Source API and repository state were inspected. Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, concurrency and in-game integration have not been verified.
