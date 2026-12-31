# BehaviorAnomalyDetector Prototype

## Purpose
This prototype expands the original expected-range checker. The original `BehaviorAnomalyDetector.Range` nested type, `setExpectedRange`, `isOutsideExpectedRange`, `getExpectedRanges` and `clear` methods are retained with their original semantics. The extended pipeline accepts numeric observations and metric definitions supplied explicitly by a caller.

## Java file inventory
| File | Responsibility |
|---|---|
| `BehaviorAnomalyDetector.java` | Preserves the original nested Range type and all four public methods; adds an entry point to the expanded caller-driven pipeline. |
| `AnomalyRange.java` | Provides a standalone immutable inclusive numeric interval with normalized endpoints and containment checks. |
| `AnomalyMetricDefinition.java` | Stores caller-authored metric identity, display label, expected interval, descriptive severity and enabled state. |
| `AnomalySeverity.java` | Defines configurable descriptive priority labels without assigning guilt or cheat probability. |
| `AnomalyObservation.java` | Stores one externally supplied metric value, timestamp and optional source label. |
| `AnomalyObservationBatch.java` | Groups observations under a caller-provided ID and protects its list with an immutable defensive copy. |
| `AnomalyDetectorSettings.java` | Configures unknown-metric handling, finite-number validation and local history capacity. |
| `AnomalyValidationIssue.java` | Represents a validation problem with stable code, message and observation index. |
| `AnomalyValidationResult.java` | Collects validation issues and exposes an overall validity flag. |
| `AnomalyDefinitionRegistry.java` | Maintains an ordered, synchronized in-memory registry of metric definitions. |
| `AnomalyObservationValidator.java` | Checks batch IDs, null observations, metric keys, timestamps, unknown metrics and optional finite-number requirements. |
| `AnomalyFinding.java` | Captures an observation outside its configured interval and its distance from the nearest boundary. |
| `AnomalyEvaluation.java` | Stores immutable findings plus examined and unconfigured observation counts. |
| `AnomalyEvaluator.java` | Compares observations with enabled expected ranges and reports only numeric deviations. |
| `AnomalyAnalysisStatus.java` | Distinguishes invalid input, absent configuration, empty input, in-range values and out-of-range values. |
| `AnomalyAnalysisResult.java` | Bundles status, validation outcome and optional evaluation. |
| `AnomalyHistoryEntry.java` | Adds a recording timestamp to a completed analysis. |
| `AnomalyAnalysisHistory.java` | Defines add, snapshot and clear operations for replaceable history storage. |
| `InMemoryAnomalyAnalysisHistory.java` | Implements synchronized, bounded, newest-first process-local history. |
| `AnomalyHistoryQuery.java` | Defines optional history filters for analysis status and minimum finding count. |
| `AnomalyHistoryFilter.java` | Filters history snapshots without mutating retained entries. |
| `AnomalySummary.java` | Calculates examined, unconfigured and finding counts plus largest absolute deviation. |
| `AnomalyAnalysisService.java` | Coordinates validation, evaluation and optional bounded history using injectable dependencies. |
| `AnomalyReportFormatter.java` | Formats validation diagnostics and numeric findings while explicitly avoiding cheating conclusions. |

## Example
```java
AnomalyAnalysisService service = new AnomalyAnalysisService();
service.getRegistry().register(new AnomalyMetricDefinition(
    "movement_speed", "Movement speed", new AnomalyRange(0.0D, 10.0D),
    AnomalySeverity.MEDIUM, true
));
List<AnomalyObservation> values = Arrays.asList(
    new AnomalyObservation("movement_speed", 12.5D, 1000L, "caller")
);
AnomalyAnalysisResult result = service.analyze(
    new AnomalyObservationBatch("sample-1", values),
    AnomalyDetectorSettings.defaults()
);
String report = new AnomalyReportFormatter().format(result);
```
All observations, ranges, timestamps and severity labels are caller-supplied.

## Evaluation semantics
- Range boundaries are inclusive. Values equal to a boundary are within range.
- The legacy nested Range normalizes reversed endpoints.
- Disabled or unregistered definitions are not evaluated.
- Severity is a configuration label, not a computed risk score.
- Findings indicate only deviations from configured numeric ranges. They do not establish intent, cheating or rule violations.
- History is bounded, in-memory and process-local.

## Scope boundaries
**Included:** expected-range definitions, numeric observations, validation, evaluation, severity metadata, findings, summaries, history, filtering and text reports.

**Not included:** Minecraft/Forge telemetry collection, movement/combat detection, packet inspection, player identity, automatic baselining, machine learning, GUI, commands, staff alerts, punishments, persistent storage, Supabase, telemetry upload, production registration, Core, the `development` branch, Alpha Launcher or rank/permission changes.

## Verification
The original source API and repository state were inspected. Repository files and documentation are checked after creation. Compilation, automated tests and in-game behavior have not been verified.
