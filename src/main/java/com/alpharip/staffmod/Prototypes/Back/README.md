# Back Prototype

## Purpose and interpretation
The original `Back.java` is only a generic enabled flag plus an in-memory list of strings. It does not explain what the records represent or define a gameplay action. This prototype therefore expands only the observable record-management foundation: add, list, search and clear text records. It does not assume that “Back” means a Minecraft teleport, undo, backup, return command or any other unspecified feature.

## Java file index
- **Back.java** — Compatibility copy in the original package, preserving `isEnabled()`, `setEnabled(boolean)`, `addRecord(String)`, `getRecords()` and `clearRecords()`.
- **BackPrototype.java** — Composition root wiring settings, repository, diagnostic log and service.
- **BackSettings.java** — Immutable record-count, text-length and search-result limits.
- **BackRecord.java** — Immutable record with generated identifier, text and creation timestamp.
- **BackResultCode.java / BackResult.java** — Typed outcomes and optional record payload.
- **BackValidator.java** — Rejects null, blank and over-limit text before storage.
- **BackRepository.java** — Storage contract for add/find/list/remove/clear.
- **InMemoryBackRepository.java** — Synchronized process-local implementation with defensive immutable list snapshots and capacity enforcement.
- **BackQuery.java** — Immutable normalized text query and result limit.
- **BackFilter.java** — Case-insensitive, non-mutating substring search.
- **BackStatistics.java** — Aggregate record count, character count and oldest/newest timestamps.
- **BackSnapshot.java** — Immutable combined record/statistics view.
- **BackEventType.java** — Diagnostic event categories for add, remove, clear, invalid input and capacity rejection.
- **BackEvent.java** — Immutable timestamped diagnostic event.
- **BackEventLog.java** — Bounded synchronized newest-first diagnostic history.
- **BackAnalytics.java** — Calculates aggregate statistics without interpreting record content.
- **BackFormatter.java** — Formats individual records and summary statistics for display by a future UI.
- **BackCsvExporter.java** — Produces escaped CSV text in memory; it does not write a file.
- **BackService.java** — Coordinates validation, record lifecycle, search, snapshots, statistics and diagnostics.

## Basic usage
```java
BackPrototype prototype = new BackPrototype();
BackService service = prototype.getService();
BackResult added = service.addRecord("Example note");
List<BackRecord> all = service.records();
List<BackRecord> matches = service.search("example");
BackStatistics stats = service.statistics();
```

## Behavior
- Records are accepted only when text is non-null, non-blank and within the configured maximum length.
- Each accepted record receives a UUID and a creation timestamp.
- Storage rejects additions after the configured capacity is reached.
- Search is case-insensitive and returns at most the configured search-result limit.
- The service supports explicit removal by record ID and clearing all records.
- Returned repository lists are immutable snapshots.
- Diagnostic history is bounded independently from the record store.

## Boundaries and verification
- The original idea does not define the meaning or domain of a “Back” record. The prototype intentionally keeps records generic.
- Storage is in memory only; records do not survive process restart.
- CSV export returns text only and performs no disk I/O.
- No GUI, Minecraft/Forge hooks, command, keybind, undo/restore operation, backup engine, teleport behavior, Supabase, network integration, production registration, rank or permission integration is included.
- Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.
