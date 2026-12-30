# PacketTimingDistribution prototype

## Original behavior preserved
The original `com.alpharip.staffmod.staffops.ideas.PacketTimingDistribution` is a string collector, not a numeric timing analyzer. This prototype preserves its public API: `add(String)`, `snapshot()`, `size()`, and `clear()`. Null and whitespace-only inputs are ignored; accepted values are trimmed; insertion order and duplicates are retained; snapshots are unmodifiable defensive copies. Collection remains unsynchronized and unbounded. Analysis limits do not alter collector behavior.

## Expanded analysis
The optional analysis layer parses decimal strings as `BigDecimal`. Non-numeric strings remain in the raw snapshot and frequency analysis, but are reported as parse failures and excluded from numeric statistics. Numeric samples retain original source indices. Statistics include count, minimum, maximum, sum, mean, median, quartiles and range. IQR outliers are descriptive flags only.

## Java files
- **PacketTimingDistribution.java** — Preserves add(String), snapshot(), size() and clear() exactly; adds snapshot/analysis entry points.
- **PacketTimingSnapshot.java** — Immutable defensive copy of raw observation strings in original order.
- **PacketTimingSettings.java** — Analysis-only maximum sample count, decimal scale and rounding policy.
- **PacketTimingValidationIssue.java** — Immutable indexed validation diagnostic with stable code and message.
- **PacketTimingValidationResult.java** — Immutable validation issues and overall validity state.
- **PacketTimingValidator.java** — Validates inputs, analysis limits, decimal precision policy and externally supplied null/blank observations.
- **PacketTimingNumericSample.java** — Associates a parsed BigDecimal with its original string and source index.
- **PacketTimingParseResult.java** — Separates parsed numeric samples from unparseable source indices.
- **PacketTimingValueParser.java** — Parses decimal strings with BigDecimal without altering or reordering raw observations.
- **PacketTimingDistributionStatistics.java** — Stores numeric count, minimum, maximum, sum, mean, median, quartiles and range.
- **PacketTimingStatisticsCalculator.java** — Calculates descriptive statistics using BigDecimal, sorted copies and interpolated quartiles.
- **PacketTimingFrequency.java** — Immutable raw-string frequency entry.
- **PacketTimingFrequencyAnalyzer.java** — Counts repeated trimmed raw strings and orders by descending frequency then value.
- **PacketTimingOutlier.java** — Stores an outlier's source index, numeric value and calculated bounds.
- **PacketTimingOutlierDetector.java** — Detects IQR outliers using a non-negative multiplier; the service uses 1.5 as a descriptive convention.
- **PacketTimingAnalysisResult.java** — Combines validation, parse diagnostics, numeric statistics, raw frequencies and outliers.
- **PacketTimingAnalysisService.java** — Coordinates validation, parsing, statistics, frequency analysis and descriptive outlier detection.
- **PacketTimingReportFormatter.java** — Formats counts, numeric statistics, parse failures and outlier totals with interpretation caveats.

## Example
```java
PacketTimingDistribution collector = new PacketTimingDistribution();
collector.add("12.5");
collector.add("14.0");
collector.add("12.5");
collector.add("not-a-number");
PacketTimingAnalysisResult result = collector.analyze();
String report = new PacketTimingReportFormatter().format(result);
```

## Interpretation boundaries
- The original source stores strings and does not specify whether they represent milliseconds, ticks, durations, intervals, ping, packet arrival times or another measure.
- Numeric parsing is an optional analytical interpretation; it does not change stored values or infer units.
- Frequency analysis uses trimmed raw-string equality. Numeric equivalence is not used: `1.0` and `1.00` remain distinct raw values.
- Quartiles use linear interpolation over sorted numeric values. The IQR detector uses 1.5 × IQR as a descriptive convention, not a cheat-detection threshold.
- Outliers, repeated values and parse failures do not establish malicious behavior.
- No packet interception, clock source, Minecraft/Forge hooks, network protocol integration, latency/jitter inference, GUI/HUD, persistence, Supabase, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank or permission integration is included.

## Verification status
Files and documentation are committed on `mod-ideas`. Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases and in-game behavior have not been verified.
