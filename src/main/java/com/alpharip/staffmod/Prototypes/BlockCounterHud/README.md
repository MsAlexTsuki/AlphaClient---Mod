# BlockCounterHud — Inventory Block Counter Prototype

## Purpose
A configurable HUD and inventory-counting pipeline based on the original idea: count block items in the player's inventory and display the total. The prototype separates inventory capture, normalization, filtering, aggregation, formatting, visibility, layout, rendering, settings, history, alerts, and persistence contracts.

## Java file inventory

- **BlockCounterAggregate.java** — Immutable aggregate containing total item count, unique item types, full-stack count, and per-category/per-item totals.
- **BlockCounterAggregator.java** — Applies the selected filter to an inventory snapshot and calculates saturated totals so integer overflow cannot wrap counts negative.
- **BlockCounterAlert.java** — Immutable alert value containing the item ID, message, count, and capture timestamp.
- **BlockCounterAlertService.java** — Detects when a per-item count crosses downward from above the configured warning threshold to at-or-below it.
- **BlockCounterCategory.java** — Defines the supported high-level inventory categories.
- **BlockCounterColor.java** — Stores an ARGB color and supplies the standard white and warning colors.
- **BlockCounterDefaults.java** — Supplies standard, compact, and category-breakdown settings presets.
- **BlockCounterDiagnostics.java** — Captures a small read-only diagnostic summary of enabled/visible state, total count, unique types, and history size.
- **BlockCounterDisplayMode.java** — Defines total-items, unique-types, full-stacks, combined, and category-breakdown display modes.
- **BlockCounterEventAdapter.java** — Declares the client integration boundary for inventory capture, visibility, screen measurements, text sizing, and drawing.
- **BlockCounterEventHandler.java** — Coordinates tick-based refresh and overlay rendering through the supplied adapter; it does not register itself with Forge.
- **BlockCounterFilter.java** — Filters by included/excluded item IDs, categories, block-only mode, and selected inventory sections.
- **BlockCounterFormatter.java** — Converts aggregate data into display lines according to the selected display mode.
- **BlockCounterHistory.java** — Maintains a synchronized, bounded history of aggregate inventory summaries.
- **BlockCounterHistoryEntry.java** — Stores one refresh's timestamp, totals, unique-type count, player, and world.
- **BlockCounterHud.java** — Original compatibility class, preserved byte-for-byte in its original `com.alpharip.staffmod.hud` package; retains its existing Forge overlay subscriber and direct main-inventory block count.
- **BlockCounterHudRenderer.java** — Applies visibility policy and delegates render-model construction.
- **BlockCounterInventorySnapshot.java** — Immutable capture of player/world identity, capture time, client tick, and copied inventory-item entries.
- **BlockCounterInventorySource.java** — Minimal interface for a caller that can capture an inventory snapshot.
- **BlockCounterItem.java** — Immutable normalized item-stack record, including ID, display name, category, count, max stack size, block flag, and inventory section.
- **BlockCounterLine.java** — Immutable key/label/count value used by the formatter and sorter.
- **BlockCounterModule.java** — Composition root wiring settings, service, event handler, and in-memory snapshot storage.
- **BlockCounterPosition.java** — Defines the supported HUD anchor positions, including custom coordinates.
- **BlockCounterRefreshController.java** — Limits refresh frequency by tick and resets its cadence when the tick counter rolls backward.
- **BlockCounterRenderModel.java** — Immutable positioned render payload containing rows, bounds, and visibility.
- **BlockCounterRenderModelFactory.java** — Builds display rows, applies line limits and warning styling, and calculates screen-relative position and dimensions.
- **BlockCounterRenderRow.java** — Immutable rendered text, color, and warning-state value.
- **BlockCounterReportFormatter.java** — Produces a plain-text report of current settings, aggregate counts, and retained history size.
- **BlockCounterService.java** — Coordinates settings, inventory aggregation, bounded history, threshold alerts, snapshots, and validated restoration.
- **BlockCounterSettings.java** — Immutable configuration for enablement, debug visibility, zero-count display, icons, breakdowns, alerts, position, layout, refresh interval, threshold, color, and filter.
- **BlockCounterSettingsBuilder.java** — Fluent builder for constructing immutable settings with standard defaults.
- **BlockCounterSettingsService.java** — Validates settings and stores accepted replacements through the settings-store contract.
- **BlockCounterSettingsStore.java** — Load/save contract for settings persistence.
- **BlockCounterSettingsValidator.java** — Validates numeric and required settings and reports non-fatal layout warnings separately.
- **BlockCounterSnapshot.java** — Immutable persistence snapshot containing settings, inventory, aggregate, sequence, history, and alerts.
- **BlockCounterSortMode.java** — Defines count-descending, count-ascending, name, and category/name sorting modes.
- **BlockCounterSorter.java** — Sorts display lines deterministically using the selected mode and stable tie-breakers.
- **BlockCounterStore.java** — Load/save/clear contract for complete block-counter snapshots.
- **BlockCounterValidation.java** — Immutable validation result with separate error and warning collections.
- **BlockCounterVisibilityContext.java** — Supplies player/world presence, debug state, screen state, and module enabled/unlocked facts to visibility policy.
- **BlockCounterVisibilityPolicy.java** — Decides whether the HUD may render from settings and runtime visibility facts.
- **InMemoryBlockCounterSettingsStore.java** — Synchronized process-local settings store initialized with default settings.
- **InMemoryBlockCounterStore.java** — Synchronized process-local snapshot store; data is lost when the process ends.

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
- The adapter is an integration boundary. No concrete Forge adapter or event registration for the new pipeline, Mixin, config GUI, keybind, or live AlphaModule adapter is added here. The original compatibility class retains its existing event-handler method but is not registered by BlockCounterModule.
- The normalized snapshot currently models captured items as block/non-block entries; a real adapter must correctly extract hotbar/main inventory and optional equipment/offhand sections from Minecraft 1.8.9.
- The alert service returns threshold events but does not yet play sounds, send chat messages, or display notifications.
- History and stores are in-memory only; data is not durable across restarts.
- Existing ArrowCounter is an arrow/ammunition counter. This prototype counts block items and does not modify or replace it.
- No Supabase, AlphaClient Core, development branch, AlphaLauncher, rank, or permission changes are included.
- Compilation and automated tests have not been performed. Java 8 / Forge 1.8.9 integration and in-game rendering remain unverified.
