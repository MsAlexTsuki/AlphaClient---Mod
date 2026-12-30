# DetectionEvidenceAutoLinker

**Category:** `evidence`
**Domain purpose:** Case and time-window evidence candidate matching.

## Java files

- **DetectionEvidenceAutoLinker.java** — original idea class, retained in its own package with its original public API and behavior.
- **DetectionEvidenceAutoLinkerModule.java** — feature adapter. Exposes the feature service and domain engine. Accepted module publications are stored locally and sent to the shared event bus.
- **DetectionEvidenceAutoLinkerValidator.java** — validates non-empty event type, non-null payload and non-negative caller timestamp before storage/publication.
- **EvidenceAutoLinkerRecord.java** — immutable timestamped record with generated ID, kind and privacy-filtered payload.
- **EvidenceAutoLinkerQuery.java** — reusable kind, text and timestamp-range criteria.
- **EvidenceAutoLinkerRepository.java** — synchronized bounded repository with duplicate rejection, oldest-record eviction, lookup, removal, filtered query and defensive snapshots.
- **EvidenceAutoLinkerAnalytics.java** — calculates totals, critical markers, distinct kinds, first/last timestamps, average payload length, numeric-payload average and per-kind counts; also supports newest-first ordering.
- **EvidenceAutoLinkerService.java** — creates feature records, exposes the feature-specific operation and coordinates repository queries and analytics.
- **EvidenceAutoLinkerEngine.java** — implements the domain algorithm: case and time-window evidence candidate matching.

## Integration

Use the module through the shared registry. Its `getService()` method exposes record storage, queries and analytics; `getEngine()` exposes the feature-specific algorithm. Publishing through the module records the accepted input locally and broadcasts it to the shared Detection Center workspace.

## Scope and limitations

Inputs are caller-supplied. The original component's own storage behavior remains separate from the added structured record stream. No live Minecraft/Forge collection, packet inspection, player tracking, automatic cheat verdicts or punishments are implemented. External capture references are not actual screenshots; import/export helpers do not write files. Permission decisions remain caller-supplied and do not change Alpha rank or staff permission rules. Data is in-memory and bounded. Privacy redaction is basic. Compilation and runtime behavior have not been verified.
