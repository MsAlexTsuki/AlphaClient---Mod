# Alpha Detection Laboratory — Prototype

## Purpose
The original `AlphaDetectionLaboratory` only retained free-form text records and an enabled flag. This prototype preserves that API and adds a standalone, local experiment-management framework.

The laboratory lets a caller define experiments, submit explicitly supplied observations, invoke an explicitly supplied evaluator, retain structured results, compare run history, inspect statistics, and review bounded diagnostics. It does **not** collect live Minecraft data or implement cheat detection.

## Capabilities
- Preserve the original `addRecord(String)`, `getRecords()`, `isEnabled()`, `setEnabled(boolean)`, and `clear()` methods.
- Create named experiment definitions with stable IDs and descriptions.
- Supply timestamped numeric observations through a caller-controlled boundary.
- Run a supplied `ExperimentEvaluator` against an immutable observation list.
- Validate definitions, observation counts, finite values, timestamps, summaries, and metrics.
- Store experiment definitions and run history in synchronized in-memory repositories.
- Enable or disable individual experiments and the overall laboratory.
- Filter experiments by name/ID and enabled state.
- Retain bounded event history and create immutable snapshots.
- Calculate run counts, successful/failed counts, total observations, and success ratio.
- Format run results for diagnostics.

## Example
```java
AlphaDetectionLaboratory laboratory = new AlphaDetectionLaboratory();
ExperimentDefinition definition = new ExperimentDefinition("movement-baseline",
    "Movement baseline", "Manual sample evaluation", System.currentTimeMillis(), true);
String error = laboratory.getService().create(definition);
List<ExperimentObservation> samples = new ArrayList<ExperimentObservation>();
samples.add(new ExperimentObservation("horizontal_delta", 0.21D, "sample A", System.currentTimeMillis()));
ExperimentRunResult result = laboratory.getService().run("movement-baseline", samples,
    new ExperimentEvaluator() {
        @Override public ExperimentEvaluation evaluate(ExperimentDefinition experiment,
                List<ExperimentObservation> observations) {
            List<ExperimentMetric> metrics = new ArrayList<ExperimentMetric>();
            metrics.add(new ExperimentMetric("sample_count", observations.size(), "samples"));
            return new ExperimentEvaluation(true, "Caller-defined evaluation completed", metrics);
        }
    });
```

## Java file inventory
- **ExperimentStatus.java** — Defines draft, ready, running, completed, failed, and disabled lifecycle vocabulary.
- **ExperimentSettings.java** — Stores the laboratory enable flag, record and observation limits, and local string options with synchronized access.
- **ExperimentDefinition.java** — Immutable experiment identity, name, description, creation timestamp, and enabled state.
- **ExperimentObservation.java** — Immutable caller-supplied named numeric observation with optional label and timestamp.
- **ExperimentMetric.java** — Immutable named numeric result metric with an optional unit.
- **ExperimentEvaluation.java** — Carries evaluator success, human-readable summary, and an immutable metric list.
- **ExperimentValidator.java** — Validates definitions, observation limits and values, timestamps, summaries, and evaluator metrics.
- **ExperimentEvaluator.java** — Defines the explicit pluggable evaluator boundary; no detector or game telemetry is implicitly invoked.
- **ExperimentRepository.java** — Defines local storage operations for experiment definitions and run history.
- **InMemoryExperimentRepository.java** — Provides synchronized process-local definition and run storage with defensive list snapshots.
- **ExperimentQuery.java** — Carries optional text, enabled/disabled status, and result-limit criteria.
- **ExperimentFilter.java** — Filters experiment definitions by ID/name text and enabled state and applies a result limit.
- **ExperimentRun.java** — Immutable record of one evaluator invocation, including timing, result, summary, metrics, and observation count.
- **ExperimentRunResult.java** — Returns structured acceptance, result code, message, and optional completed run.
- **ExperimentStatistics.java** — Aggregates run totals, successful/failed counts, total observations, and success ratio.
- **ExperimentSnapshot.java** — Combines immutable definition/run snapshots and calculated run statistics.
- **ExperimentEvent.java** — Immutable timestamped event for experiment creation, state changes, and evaluation outcomes.
- **ExperimentEventLog.java** — Maintains a synchronized bounded in-memory event history.
- **ExperimentFormatter.java** — Formats experiment runs and timestamps into readable diagnostic text.
- **ExperimentService.java** — Coordinates definition creation, validation, explicit evaluator execution, run storage, filtering, state changes, snapshots, and diagnostics.
- **AlphaDetectionLaboratory.java** — Compatibility facade preserving addRecord, getRecords, isEnabled, setEnabled, and clear while exposing the local experiment service, settings, and event log.

## Data flow
1. The caller creates an `ExperimentDefinition` and submits it to `ExperimentService`.
2. The caller supplies observations; the laboratory does not read player, world, packet, or combat state.
3. The caller supplies an `ExperimentEvaluator` implementation for a run.
4. The service validates inputs, passes an immutable observation snapshot to the evaluator, validates the returned evaluation, and stores an `ExperimentRun`.
5. The caller can query definitions, inspect run history, obtain statistics/snapshots, or format a result.

## Boundaries
- No automatic cheat detection, rule engine, scoring policy, or verdict about a player is implemented.
- No Minecraft/Forge event hooks, packet capture, client telemetry, GUI, command, keybind, or production module registration is included.
- No file/database persistence, Supabase, network calls, telemetry, AlphaClient Core integration, or Alpha Launcher changes are included.
- Evaluation behavior is entirely defined by the evaluator supplied by the caller. A successful evaluation means only that the supplied evaluator returned a successful result.
- Repository and event history are process-local and are lost when the process ends.
- The prototype does not connect to `AlphaDetectionCore`; the two prototypes remain independently inspectable.

## Verification status
Source files and repository structure were checked after creation. Compilation, automated tests, Java 8/Forge compatibility, evaluator failure handling, and in-game integration have not been verified.
