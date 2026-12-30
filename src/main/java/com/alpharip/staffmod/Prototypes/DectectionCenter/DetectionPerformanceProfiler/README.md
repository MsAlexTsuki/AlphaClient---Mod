# DetectionPerformanceProfiler

**Category:** `performance`
**Domain purpose:** Slowest-operation ranking.

## Java files

- **DetectionPerformanceProfiler.java** — original idea class, retained in its own package with its original public API and behavior.
- **DetectionPerformanceProfilerModule.java** — feature adapter. Exposes the feature service and domain engine. Accepted module publications are stored locally and sent to the shared event bus.
- **DetectionPerformanceProfilerValidator.java** — validates non-empty event type, non-null payload and non-negative caller timestamp before storage/publication.
- **PerformanceProfilerRecord.java** — immutable timestamped record with generated ID, kind and privacy-filtered payload.
- **PerformanceProfilerQuery.java** — reusable kind, text and timestamp-range criteria.
- **PerformanceProfilerRepository.java** — synchronized bounded repository with duplicate rejection, oldest-record eviction, lookup, removal, filtered query and defensive snapshots.
- **PerformanceProfilerAnalytics.java** — calculates totals, critical markers, distinct kinds, first/last timestamps, average payload length, numeric-payload average and per-kind counts; also supports newest-first ordering.
- **PerformanceProfilerService.java** — creates feature records, exposes the feature-specific operation and coordinates repository queries and analytics.
- **PerformanceProfilerEngine.java** — implements the domain algorithm: slowest-operation ranking.

## Integration

Use the module through the shared registry. Its `getService()` method exposes record storage, queries and analytics; `getEngine()` exposes the feature-specific algorithm. Publishing through the module records the accepted input locally and broadcasts it to the shared Detection Center workspace.

## Scope and limitations

Inputs are caller-supplied. The original component's own storage behavior remains separate from the added structured record stream. No live Minecraft/Forge collection, packet inspection, player tracking, automatic cheat verdicts or punishments are implemented. External capture references are not actual screenshots; import/export helpers do not write files. Permission decisions remain caller-supplied and do not change Alpha rank or staff permission rules. Data is in-memory and bounded. Privacy redaction is basic. Compilation and runtime behavior have not been verified.
