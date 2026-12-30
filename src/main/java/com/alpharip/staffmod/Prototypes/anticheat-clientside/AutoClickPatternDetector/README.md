# AutoClickPatternDetector Prototype

## Purpose
This standalone prototype expands the original idea, which only calculated intervals between supplied timestamps and their arithmetic mean. It preserves those original methods and adds a caller-driven, descriptive timing-analysis pipeline.

It only processes timestamps explicitly supplied by a caller. It does not collect clicks, inspect packets, read Minecraft state, identify players or decide that anyone is cheating.

## Capabilities
- Original interval and average methods preserved.
- Input and settings validation, including chronological order and configurable sample limits.
- Minimum/maximum, mean, median, population standard deviation and coefficient of variation.
- Detection of contiguous short-interval runs (at least two intervals).
- Neutral classifications: insufficient, consistent, irregular and bursty timing.
- Factual evidence summary and a sample-sufficiency score (not a cheat probability).
- Bounded in-memory history, optional filtering and readable report formatting.

## Java files

| File | Responsibility |
|---|---|
| `AutoClickPatternDetector.java` | Compatibility facade retaining the two original public calculations and exposing the service. |
| `ClickPatternSettings.java` | Immutable analysis thresholds, sample bounds and history limit. |
| `ClickPatternValidator.java` | Validates nulls, settings, sample bounds and non-decreasing timestamp order. |
| `ClickPatternStatistics.java` | Stores interval count, min/max, mean, median, population deviation and coefficient of variation. |
| `ClickPatternClassification.java` | Neutral descriptive timing categories; no enforcement verdict. |
| `ClickBurst.java` | Immutable record of a contiguous short-interval run. |
| `ClickBurstDetector.java` | Finds runs of at least two intervals at or below the configured threshold. |
| `ClickPatternAnalysis.java` | Immutable aggregate of intervals, bursts, statistics and classification. |
| `ClickPatternAnalyzer.java` | Calculates timing statistics and applies transparent classification rules. |
| `ClickPatternEvidence.java` | Factual counts and a concise diagnostic summary. |
| `ClickPatternConfidence.java` | Measures sample sufficiency relative to the configured minimum, not cheating probability. |
| `ClickPatternResultCode.java` | Distinguishes success, insufficient data and invalid input. |
| `ClickPatternResult.java` | Typed result containing analysis/evidence/sufficiency or a rejection message. |
| `ClickPatternQuery.java` | Optional history classification and minimum-sample filters. |
| `ClickPatternHistoryEntry.java` | Timestamped record of one analysis. |
| `ClickPatternHistory.java` | Replaceable history storage contract. |
| `InMemoryClickPatternHistory.java` | Synchronized bounded newest-first local history with defensive snapshots. |
| `ClickPatternFilter.java` | Filters history without changing retained records. |
| `ClickPatternService.java` | Coordinates validation, analysis, evidence, sufficiency and history. |
| `ClickPatternFormatter.java` | Formats diagnostic results and explicitly states that no cheating determination is made. |

## Example

```java
List<Long> timestamps = Arrays.asList(1000L, 1120L, 1245L, 1370L, 1490L, 1615L);
AutoClickPatternDetector detector = new AutoClickPatternDetector();
ClickPatternResult result = detector.analyze(timestamps, ClickPatternSettings.defaults());
String report = new ClickPatternFormatter().format(result);
```

The values are illustrative caller-provided timestamps, not captured game data.

## Rules and boundaries
- Extended analysis accepts chronological non-decreasing timestamps; equal timestamps produce a zero interval. The compatibility methods retain their original less restrictive behavior.
- A burst requires at least two consecutive intervals no greater than the configured threshold.
- Consistency is based on coefficient of variation and a configurable threshold. A detected burst takes classification precedence.
- The sufficiency score compares sample count with the configured minimum. It is not statistical certainty, a model probability or a player-risk score.
- Timing can be affected by input devices, scheduling, latency, game conditions and timestamp quality. No universal legitimate/illegitimate threshold is claimed.

**Present:** local calculations, validation, statistics, burst grouping, neutral classifications, formatting and bounded process-local history.

**Integration required:** an approved caller must supply trustworthy timestamps and decide where reports are displayed. Any production use needs separate calibration, context, privacy and false-positive review.

**Not included:** Forge/Minecraft hooks, packet capture, automatic click collection, player identity, GUI, commands, keybinds, punishments, staff alerts, persistent storage, Supabase, telemetry, production registration, Core, `development`, Alpha Launcher or rank/permission changes.

## Verification
Source API and repository context were inspected. Compilation, automated tests and in-game behavior have not been verified.
