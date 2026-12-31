# BestMomentMarker Prototype

## Purpose
A standalone, caller-driven foundation for recording, managing, reviewing, and exporting user-marked timestamps for notable moments. The prototype does not record gameplay or detect highlights automatically.

## Preserved original
- `BestMomentMarker.java` is preserved byte-for-byte, including its original `com.alpharip.staffmod.staffops.ideas` package and public API.
- Existing behavior remains intact: markers are appended in insertion order; null or blank labels become `Best moment`; marker lists are returned as unmodifiable copies; removal by index returns false for invalid indexes; clear empties the list.
- The original timestamp value is stored without range restrictions.

## Java files
- **BestMomentMarker.java** — Original compatibility class, unchanged.
- **MomentMarkerEntry.java** — Immutable marker record with a prototype-local ID, timestamp, normalized label, and insertion sequence.
- **MomentMarkerSnapshot.java** — Immutable collection snapshot with a validated non-negative revision number.
- **MomentMarkerIssue.java** — Stable validation issue code and readable message.
- **MomentMarkerValidation.java** — Immutable validation result and issue list.
- **MomentMarkerValidator.java** — Validates required entry, positive ID/sequence, and non-empty normalized label without imposing timestamp/gameplay assumptions.
- **MomentMarkerStore.java** — Storage interface for saving, loading the latest snapshot, and clearing storage.
- **InMemoryMomentMarkerStore.java** — Synchronized process-local latest-snapshot implementation.
- **MomentMarkerResult.java** — Consistent result object for successful and rejected operations.
- **MomentMarkerService.java** — Restores and validates an existing stored snapshot at construction, maintains unique IDs/revisions, rejects revision overflow, and persists candidate snapshots before publishing mark/remove/clear changes to live state. It also provides inclusive timestamp-range lookup.
- **MomentMarkerViewModel.java** — Renderer-neutral row containing marker ID, timestamp, label, and display text.
- **MomentMarkerViewModelFactory.java** — Converts snapshots to immutable presentation rows.
- **MomentMarkerExportFormatter.java** — Produces escaped tab-separated text for manual export; it does not write files or send data.

## Data flow
1. A caller supplies a timestamp and optional label to the service.
2. The service normalizes the label, validates the marker, assigns an ID, and stores a new snapshot.
3. Callers can retrieve snapshots, remove markers, clear the collection, or query an inclusive timestamp range.
4. A view-model factory prepares display rows, while the export formatter creates text for a caller to save or use.

## Example
```java
MomentMarkerService service = new MomentMarkerService(new InMemoryMomentMarkerStore());
service.mark(System.currentTimeMillis(), "Clutch round");
MomentMarkerSnapshot snapshot = service.snapshot();
String exportText = new MomentMarkerExportFormatter().format(snapshot);
```

## Boundaries and verification
No automatic highlight detection, gameplay event observation, replay/recorder integration, clip capture, screenshot capture, Forge listener, Mixin, HUD/GUI, keybind, file persistence, Supabase, network service, AlphaClient Core, `development`, Alpha Launcher, rank, or permission integration is included. The included store is in-memory only; the service can restore from a store that supplies a prior snapshot. Compilation, automated tests, Java 8 compatibility, and integration behavior have not been verified.
