# BlockCounterHud — Inventory Block Counter Prototype

## Purpose
A configurable HUD and inventory-counting pipeline based on the original idea: count block items in the player's inventory and display the total. The prototype separates inventory capture, normalization, filtering, aggregation, formatting, visibility, layout, rendering, settings, history, alerts, and persistence contracts.

## Java file inventory
- `BlockCounterAggregate` — undefined
- `BlockCounterAggregator` — undefined
- `BlockCounterAlert` — undefined
- `BlockCounterAlertService` — undefined
- `BlockCounterCategory` — undefined
- `BlockCounterColor` — undefined
- `BlockCounterDefaults` — undefined
- `BlockCounterDiagnostics` — undefined
- `BlockCounterDisplayMode` — undefined
- `BlockCounterEventAdapter` — undefined
- `BlockCounterEventHandler` — undefined
- `BlockCounterFilter` — undefined
- `BlockCounterFormatter` — undefined
- `BlockCounterHistory` — undefined
- `BlockCounterHistoryEntry` — undefined
- `BlockCounterHud` — undefined
- `BlockCounterHudRenderer` — undefined
- `BlockCounterInventorySnapshot` — undefined
- `BlockCounterInventorySource` — undefined
- `BlockCounterItem` — undefined
- `BlockCounterLine` — undefined
- `BlockCounterModule` — undefined
- `BlockCounterPosition` — undefined
- `BlockCounterRefreshController` — undefined
- `BlockCounterRenderModel` — undefined
- `BlockCounterRenderModelFactory` — undefined
- `BlockCounterRenderRow` — undefined
- `BlockCounterReportFormatter` — undefined
- `BlockCounterService` — undefined
- `BlockCounterSettings` — undefined
- `BlockCounterSettingsBuilder` — undefined
- `BlockCounterSettingsService` — undefined
- `BlockCounterSettingsStore` — undefined
- `BlockCounterSettingsValidator` — undefined
- `BlockCounterSnapshot` — undefined
- `BlockCounterSortMode` — undefined
- `BlockCounterSorter` — undefined
- `BlockCounterStore` — undefined
- `BlockCounterValidation` — undefined
- `BlockCounterVisibilityContext` — undefined
- `BlockCounterVisibilityPolicy` — undefined
- `InMemoryBlockCounterSettingsStore` — undefined
- `InMemoryBlockCounterStore` — undefined

## Data flow
1. A client adapter captures the relevant inventory sections and normalizes stacks into BlockCounterItem entries.
2. BlockCounterInventorySnapshot records the player, world, timestamp, and tick.
3. BlockCounterService applies BlockCounterFilter through BlockCounterAggregator.
4. The aggregate contains total quantity, distinct item types, full stacks, and per-category/item totals.
5. BlockCounterFormatter converts the aggregate into display rows; BlockCounterSorter applies the configured order.
6. BlockCounterRenderModelFactory applies the line limit, threshold styling, screen anchor, and debug visibility.
7. BlockCounterVisibilityPolicy checks player/world availability, module state, screen state, and debug settings before the adapter draws.
8. Refresh is throttled by client ticks. History and snapshot APIs support diagnostics and future persistence adapters.

## Example configuration
```java
BlockCounterSettings settings = new BlockCounterSettingsBuilder()
    .enabled(true)
    .mode(BlockCounterDisplayMode.TOTAL_AND_TYPES)
    .sort(BlockCounterSortMode.COUNT_DESCENDING)
    .maxLines(6)
    .refreshTicks(10)
    .position(BlockCounterPosition.TOP_LEFT)
    .filter(BlockCounterFilter.defaults())
    .build();

BlockCounterModule module = new BlockCounterModule(clientAdapter);
module.getService().setSettings(settings);
```

## Scope and compatibility notes
- The original BlockCounterHud.java is copied byte-for-byte, retaining its original package, imports, Forge event annotation, AlphaModule checks, inventory scan, and drawing behavior.
- The prototype's supporting classes use a separate package and renderer-independent data model so the counting and display pipeline can be inspected without Minecraft classes.
- The adapter is an integration boundary. No concrete Forge adapter, event registration, Mixin, config GUI, keybind, or live AlphaModule adapter is added here.
- The normalized snapshot currently models captured items as block/non-block entries; a real adapter must correctly extract hotbar/main inventory and optional equipment/offhand sections from Minecraft 1.8.9.
- The alert service returns threshold events but does not yet play sounds, send chat messages, or display notifications.
- History and stores are in-memory only; data is not durable across restarts.
- Existing ArrowCounter is an arrow/ammunition counter. This prototype counts block items and does not modify or replace it.
- No Supabase, AlphaClient Core, development branch, AlphaLauncher, rank, or permission changes are included.
- Compilation and automated tests have not been performed. Java 8 / Forge 1.8.9 integration and in-game rendering remain unverified.
