# Block State Viewer — Inspection Prototype

## Purpose

This prototype expands the original configuration-only idea into a runtime-neutral block-state inspection model. It captures the data a Minecraft adapter supplies, presents and searches state properties, compares captures, records local history and exports snapshots.

## Java file inventory

Contains 22 Java files: the original idea source plus 21 supporting files.

- **BlockStateViewer.java** — Exact copy of the original idea class, retaining its original package, public fields and defaults.
- **BlockStateProperty.java** — Immutable name/value pair with validation, equality, hashing and readable output.
- **BlockStateSnapshot.java** — Immutable capture of registry ID, display name, world/dimension, coordinates, metadata, hardness, light, timestamp and sorted properties.
- **BlockStateSelection.java** — Represents the selected block ID and world coordinates.
- **BlockStateQuery.java** — Performs case-insensitive free-text matching against block IDs, display names and property names/values.
- **BlockStateFilter.java** — Applies optional exact registry-ID, world and dimension filters.
- **BlockStateComparison.java** — Compares two snapshots and reports changed block IDs, metadata and property values, including added or removed properties.
- **BlockStateHistoryEntry.java** — Associates a monotonically increasing sequence with a captured snapshot.
- **BlockStateHistoryStore.java** — Defines the history storage contract.
- **InMemoryBlockStateHistoryStore.java** — Provides bounded, synchronized, newest-first process-local history.
- **BlockStateSettings.java** — Holds viewer enablement, display toggles, history recording and property/history limits; includes explicit defaults.
- **BlockStateValidation.java** — Returns immutable validation errors.
- **BlockStateValidator.java** — Validates required inputs and maximum property count before inspection.
- **BlockStateSearchService.java** — Searches a caller-provided snapshot collection with text and exact filters.
- **BlockStateFormatter.java** — Formats a snapshot as readable multi-line output according to display settings.
- **BlockStateDiffFormatter.java** — Formats comparison results for staff-facing inspection.
- **BlockStateExporter.java** — Exports snapshot data and properties to CSV with quoted/escaped text cells.
- **BlockStateViewerService.java** — Coordinates validation, enabled-state checks, current snapshot, history and comparisons.
- **BlockStateViewerModule.java** — Composition root wiring the default settings, in-memory history and formatter/search/export services.
- **BlockStateCapture.java** — Runtime-neutral data-transfer object for primitive block capture information.
- **BlockStatePropertyReader.java** — Adapter contract for extracting properties from a runtime-specific block-state object.
- **BlockStateAdapter.java** — Combines capture data with a property reader to create a domain snapshot.

## Data flow

1. A future Minecraft adapter identifies the targeted block and creates a `BlockStateCapture`.
2. Its `BlockStatePropertyReader` implementation extracts the block state's supported properties.
3. `BlockStateAdapter` combines both sources into an immutable `BlockStateSnapshot`.
4. `BlockStateViewerService.inspect` validates the snapshot, checks viewer enablement, updates the current snapshot and optionally records history.
5. `BlockStateSearchService` searches a supplied snapshot collection; `BlockStateComparison` compares two captures.
6. `BlockStateFormatter`, `BlockStateDiffFormatter` and `BlockStateExporter` produce readable text, differences and CSV.

## Example

```java
BlockStateViewerModule viewer = new BlockStateViewerModule();

BlockStateSnapshot snapshot = new BlockStateSnapshot(
    "minecraft:oak_stairs", "Oak Stairs", "overworld", "0",
    12, 64, -8, 0, 2.0F, 10, System.currentTimeMillis(),
    java.util.Arrays.asList(
        new BlockStateProperty("facing", "north"),
        new BlockStateProperty("half", "bottom"),
        new BlockStateProperty("shape", "straight")
    )
);

BlockStateValidation result = viewer.getService().inspect(snapshot);
if (result.isValid()) {
    System.out.println(viewer.getFormatter().format(snapshot, viewer.getService().getSettings()));
}
```

The example uses supplied data. It does not read the Minecraft world or crosshair.

## Search and comparison semantics

- Search is case-insensitive and matches registry ID, display name, property names and values.
- Exact filters can independently constrain registry ID, world and dimension.
- Properties are sorted by name when a snapshot is created.
- Comparison reports registry ID and metadata changes and differences in the union of both property-name sets.
- The default history capacity is 100 snapshots; history is newest-first and process-local.
- The default display shows position, metadata, hardness, light and properties, with a maximum of 64 properties.

## Boundaries and verification

- The original `BlockStateViewer.java` is preserved byte-for-byte, including its original package and three public fields.
- No concrete Forge/Minecraft adapter, crosshair targeting, event registration, GUI, HUD or keybind is included.
- Block-specific state properties depend on a future `BlockStatePropertyReader` implementation.
- No disk persistence, Supabase, AlphaClient Core, `development`, AlphaLauncher or rank/staff permission integration was changed.
- Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.
