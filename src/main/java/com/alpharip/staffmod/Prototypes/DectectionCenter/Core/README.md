# Detection Center Core

The Core is the shared infrastructure for all 54 feature prototypes.

## Existing Core Java files
- **DetectionCenter.java** — composition root; creates one bounded event bus, registers all feature modules, creates the cross-feature workspace and exposes the registry, bus, modules and recent events.
- **DetectionCenterBus.java** — bounded synchronized event history and listener fan-out.
- **DetectionCenterDescriptor.java** — immutable module ID and category metadata.
- **DetectionCenterEvent.java** — immutable event envelope with ID, module, type, caller timestamp and filtered payload.
- **DetectionCenterListener.java** — observer contract.
- **DetectionCenterModule.java** — common validation and event-publication base class.
- **DetectionCenterPrivacyFilter.java** — basic redaction of obvious secret-like key/value strings.
- **DetectionCenterRegistry.java** — ordered module registration, lookup and ID-based dispatch.
- **DetectionCenterValidationResult.java** — typed accepted/rejected result.
- **DetectionCenterValidator.java** — shared event-envelope validation.

## Expanded workspace Java files
- **DetectionCenterWorkspace.java** — subscribes to the shared bus, indexes accepted events from every feature, supports cross-module/type/text search, returns recent events, exposes registered modules and can detach from the bus.
- **DetectionCenterWorkspaceSnapshot.java** — immutable cross-feature totals, first/last timestamps and counts by module and event type.

## Cross-feature workflow
1. A feature module validates and stores its own typed record through its feature service.
2. The same accepted input is published as a shared immutable event.
3. The workspace receives the event through its listener subscription and indexes it.
4. Staff tooling can query one feature, search across modules or inspect aggregate workspace statistics.

The workspace indexes only events explicitly supplied by callers. It does not collect Minecraft events automatically or decide whether a player cheated. No Alpha rank/permission logic is changed. Storage is in-memory; privacy redaction is basic; no Supabase, network transport, GUI or production game hooks are included.
