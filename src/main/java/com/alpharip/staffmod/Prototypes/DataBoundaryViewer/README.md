# Data Boundary Viewer

## Purpose

A standalone StaffOps prototype for cataloguing declared data boundaries. Each record describes a feature and its declared storage location, synchronization direction, sensitivity, retention policy, access scope, and evidence status.

## Included behavior

- In-memory registry with add, lookup, remove, clear, and immutable snapshots.
- Immutable entry model and builder with required-field validation.
- Explicit classifications for category, storage, synchronization, sensitivity, retention, access scope, and evidence.
- Search across record ID, feature name, description, and source note.
- Filtering by category, storage type, synchronization direction, sensitivity, and evidence status.
- Sorting by name, category, storage, or synchronization.
- Summary counts for storage, sync, and evidence classifications.
- Minecraft 1.8.9 demonstration GUI with text search, category/sync filters, paging, and synthetic records.

## Evidence and data accuracy

The bundled demo records are **illustrative only**. They are not verified descriptions of existing AlphaClient features, data stores, or network flows. Real entries must be added from inspected source code or approved technical documentation and marked with the appropriate evidence status:

- `VERIFIED`: confirmed directly from implementation or an authoritative runtime trace.
- `DECLARED`: explicitly documented by an approved design/source declaration, but not independently verified.
- `ILLUSTRATIVE`: sample data used only to demonstrate the viewer.
- `UNKNOWN`: the actual boundary has not been established.

The viewer is a manually populated catalogue. It does not scan Java source, inspect runtime storage, observe network traffic, or infer data flows automatically.

## Scope and limitations

- Local in-memory data only; records disappear when the prototype instance is discarded.
- No file persistence, Supabase, external service, network calls, or server integration.
- No automatic Forge event registration or StaffMods menu registration.
- The GUI is a demonstration screen and is not connected to the live client.
- No production permissions or rank decisions are made by this prototype.

## Java files

- `DataBoundaryViewer.java` — prototype facade and query access.
- `DataBoundaryViewerGui.java` — Minecraft 1.8.9 demonstration screen.
- `DataBoundaryRegistry.java` — thread-safe in-memory record registry.
- `DataBoundaryEntry.java` — immutable boundary record.
- `DataBoundaryEntryBuilder.java` — record construction API.
- `DataBoundaryCategory.java` — feature category.
- `DataStorageType.java` — storage classification.
- `DataSyncDirection.java` — synchronization direction.
- `DataSensitivity.java` — information sensitivity classification.
- `DataRetentionPolicy.java` — retention classification.
- `DataAccessScope.java` — client/server access classification.
- `DataBoundaryEvidence.java` — evidence confidence/status.
- `DataBoundarySortOrder.java` — supported sort modes.
- `DataBoundaryFilter.java` — immutable structured filters.
- `DataBoundaryQuery.java` — search, filtering, and sorting.
- `DataBoundarySnapshot.java` — immutable registry snapshot.
- `DataBoundarySummary.java` — aggregate counts.
- `DataBoundaryValidator.java` — record validation.
- `DataBoundaryFormatter.java` — human-readable record formatting.
- `DataBoundaryDemoData.java` — explicitly synthetic example records.

## Verification boundary

Source files are present for the standalone prototype. Compilation, Forge registration, and in-game behavior must be checked separately. No production integration is implied.
