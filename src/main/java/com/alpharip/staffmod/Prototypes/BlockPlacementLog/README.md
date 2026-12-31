# Block Placement Log Prototype

## Purpose

Standalone audit/history module for recording observed block placements and searching retained records. It is not a block-placement restriction engine or anticheat verdict system.

## Java file inventory

Contains 16 Java files: the original idea source plus 15 supporting files.

- `BlockPlacementLog.java` — Original source preserved byte-for-byte, including original package and state fields.
- `PlacementPosition.java` — Stores world, dimension and integer block coordinates.
- `PlacementActor.java` — Stores player identity and display name supplied by an adapter.
- `PlacementRecord.java` — Immutable audit record with player, block, position, time and source.
- `PlacementObservation.java` — Normalized placement input before validation.
- `PlacementValidator.java` — Checks required event, actor, block, position and timestamp fields.
- `PlacementFilter.java` — Defines optional player, block, world, dimension, time and text filters.
- `PlacementRepository.java` — Defines append, snapshot and clear storage operations.
- `InMemoryPlacementRepository.java` — Provides bounded synchronized history and duplicate event-ID rejection.
- `PlacementHistoryService.java` — Applies filters and returns newest-first history results.
- `PlacementLogService.java` — Validates observations, creates records and stores accepted events.
- `PlacementEventData.java` — Neutral event DTO for future Minecraft adapters.
- `PlacementEventAdapter.java` — Converts event DTOs into normalized observations.
- `PlacementEventBridge.java` — Forwards adapted observations; it does not register Forge hooks.
- `PlacementExportFormatter.java` — Formats records as correctly escaped CSV.
- `PlacementLogModule.java` — Wires repository, validation, history and event adapter.

## Processing flow

A future game adapter supplies `PlacementEventData`. `PlacementEventAdapter` creates a normalized observation, `PlacementValidator` checks required fields, and `PlacementLogService` creates and stores a record. `PlacementHistoryService` filters retained records newest-first. `PlacementExportFormatter` produces CSV output.

## Example

```java
PlacementLogModule module = new PlacementLogModule(5000);
PlacementObservation event = new PlacementObservation(
    "event-001", new PlacementActor("player-uuid", "PlayerName"),
    "minecraft:stone", "Stone", "0",
    new PlacementPosition("world-main", 0, 120, 64, -35),
    System.currentTimeMillis(), "PLAYER");
PlacementRecord record = module.getService().record(event);
List<PlacementRecord> recent = module.getHistory().query(
    new PlacementFilter("player-uuid", null, null, null, null, null, null), 50);
```

## Boundaries

- Original `BlockPlacementLog.java` is preserved byte-for-byte in its original package.
- No Forge event registration, Mixin, concrete Minecraft adapter, GUI, HUD, keybind or lifecycle hook is included.
- Storage is process-local; durable persistence is not implemented.
- Identity must come from a trusted adapter. No permission provider or staff GUI is connected.
- No Supabase, AlphaClient Core, `development`, AlphaLauncher, rank or existing staff-permission integration was changed.
- No automatic punishment, rollback, block protection or cheat detection is performed.
- Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.

## Related ideas

`BlockPlacing` is a separate restriction foundation. `anticheat-clientside/BlockPlacementAnalyzer` analyzes observations, while `Timing/Block placement timing` focuses on timing metrics. This prototype provides the staff audit/history view.
