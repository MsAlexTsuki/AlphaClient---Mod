# ReachAnalyzer prototype

## Original source and behavior preserved
The original `com.alpharip.staffmod.staffops.ideas.ReachAnalyzer` exposes a public final class, nested public `Measurement` class, `distance(...)`, synchronized `add(Measurement)`, and synchronized `getMeasurements()`. This prototype preserves those names and signatures. The distance method calculates three-dimensional Euclidean distance from two caller-supplied coordinate triples. Measurement timestamps and distances are stored as supplied. Null measurements are ignored. Retrieval remains an unmodifiable defensive copy in insertion order. The original collector does not validate coordinate values or distances; that behavior is retained.

## Expanded analysis
The optional analysis layer requires an explicit caller-supplied maximum distance, tolerance and analysis sample cap. It validates measurements for analysis, retains source indices and timestamps, calculates count/minimum/maximum/mean/median/P95/range, classifies each sample against the configured effective limit, summarizes counts, selects inclusive timestamp windows, compares two distributions and formats a report.

No default reach threshold is provided. A value above the configured limit means only that the supplied distance exceeds the caller's configured comparison value. It is not proof of an invalid attack or cheating.

## Java files
- **ReachAnalyzer.java** — Preserves the original public final class, nested public Measurement type and constructor/getters, Euclidean distance method, synchronized add/getMeasurements methods, null filtering, insertion order and unmodifiable defensive-copy retrieval. Adds immutable snapshot creation and an explicitly configured analysis entry point.
- **ReachMeasurementSnapshot.java** — Adds an immutable defensive copy of measurement objects in insertion order.
- **ReachAnalysisSettings.java** — Requires an explicit caller-supplied maximum distance, non-negative tolerance and analysis-only sample cap; no universal Minecraft reach threshold is assumed.
- **ReachValidationIssue.java** — Adds an immutable indexed diagnostic with a stable code and explanation.
- **ReachValidationResult.java** — Adds an immutable validation issue collection and overall validity state.
- **ReachValidator.java** — Validates required inputs, finite positive distance limit, finite non-negative tolerance, positive sample cap, finite effective limit, sample cap and finite non-negative measurement distances. Legacy collector acceptance is unchanged.
- **ReachSample.java** — Adds an immutable indexed analysis sample retaining its original timestamp and distance.
- **ReachDistributionStatistics.java** — Stores count, minimum, maximum, mean, median, P95 and range.
- **ReachStatisticsCalculator.java** — Calculates descriptive statistics and interpolated median/P95 from a sorted copy without changing sample order.
- **ReachClassification.java** — Defines the two caller-configured outcomes: WITHIN_LIMIT and ABOVE_LIMIT.
- **ReachAssessment.java** — Stores one sample's comparison against the configured effective limit and the amount above that limit.
- **ReachAssessmentSummary.java** — Stores aggregate within-limit, above-limit and total assessment counts.
- **ReachAssessmentEngine.java** — Applies the explicit configured distance limit to samples and creates aggregate counts. Above-limit means only that a supplied value exceeds the configured comparison value.
- **ReachTimeWindow.java** — Defines an inclusive timestamp interval and validates its ordering.
- **ReachTimeWindowSelector.java** — Selects measurements inside an inclusive timestamp window while preserving source order.
- **ReachComparison.java** — Compares two distributions by sample count and mean, including their mean delta.
- **ReachAnalysisResult.java** — Combines validation, indexed samples, individual assessments, distribution statistics and aggregate counts.
- **ReachAnalysisService.java** — Coordinates validation, indexed sample creation, statistics and configured-limit assessment without collecting or intercepting game events.
- **ReachReportFormatter.java** — Formats descriptive statistics and configured-limit counts while stating that the result is not an attack-reach verdict.

## Example
```java
ReachAnalyzer analyzer = new ReachAnalyzer();
double distance = analyzer.distance(0, 0, 0, 2, 0, 0);
analyzer.add(new ReachAnalyzer.Measurement(System.currentTimeMillis(), distance));
ReachAnalysisSettings settings = new ReachAnalysisSettings(3.0D, 0.1D, 5000);
ReachAnalysisResult result = analyzer.analyze(settings);
String report = new ReachReportFormatter().format(result);
```
The example limit is illustrative only, not a universal Minecraft reach value.

## Interpretation boundaries
- The source accepts caller-supplied coordinates and measurements. It does not read player/entity positions, attack packets, hitboxes, eye height, bounding boxes, interpolation, ping, tick timing or server-side state.
- The source does not define coordinate units or timestamp semantics.
- The configured threshold and tolerance are analysis inputs, not anti-cheat policy or proof.
- No live Minecraft/Forge hooks, packet interception, attack validation, hitbox reconstruction, GUI/HUD, persistence, Supabase, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank or permission integration is included.

## Verification status
Source and documentation are committed on `mod-ideas`. Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, concurrency and in-game behavior have not been verified.
