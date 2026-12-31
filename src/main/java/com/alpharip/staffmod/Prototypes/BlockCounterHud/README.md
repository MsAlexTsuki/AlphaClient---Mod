# BlockCounterHud — Inventory Block Counter Prototype

## Purpose

This prototype expands the original block-counter idea into an inventory aggregation and HUD presentation model. It separates inventory capture, item-section filtering, aggregation, display formatting, visibility, layout, alerts, history, settings and local snapshots.

The original `BlockCounterHud.java` is preserved byte-for-byte with its original package and Forge overlay handler. It currently counts block items in the player's main inventory and draws a basic total. The expanded service pipeline is not connected to that original Forge class: it uses the neutral `BlockCounterEventAdapter` boundary, and a concrete adapter/registration is still required.

## Inventory sections and filtering

Each `BlockCounterItem` can identify its source section as HOTBAR, MAIN, ARMOR, OFFHAND or OTHER. The original six-argument constructor remains available and treats legacy items as MAIN. The section-aware constructor allows a future inventory adapter to provide exact source information.

`BlockCounterFilter` applies item include/exclude IDs, category selection, block-only mode and the hotbar/main/armor/offhand flags. OTHER is excluded because there is no corresponding inclusion setting.

## Java file inventory

- `BlockCounterAggregate.java` — Immutable total item count, unique item types, full-stack count and per-item/per-category totals.
- `BlockCounterAggregator.java` — Aggregates a captured inventory snapshot, applies the optional filter and uses saturated integer addition to avoid overflow.
- `BlockCounterAlert.java` — Immutable warning containing item ID, message, current count and timestamp.
- `BlockCounterAlertService.java` — Creates alerts when an item's count moves from above the configured threshold to at or below it.
- `BlockCounterCategory.java` — Enumerates high-level block display categories.
- `BlockCounterColor.java` — Stores an ARGB color and supplies white and warning presets.
- `BlockCounterDefaults.java` — Supplies standard, compact and category-focused settings presets.
- `BlockCounterDiagnostics.java` — Captures enablement, visibility, total count, unique types and history size for diagnostics.
- `BlockCounterDisplayMode.java` — Selects total, unique types, full stacks, combined totals or category breakdown.
- `BlockCounterEventAdapter.java` — Defines the external boundary for inventory capture, visibility context, screen metrics, text measurement and drawing.
- `BlockCounterEventHandler.java` — Uses the adapter and refresh controller to update the service on client ticks and request a render model for overlay drawing.
- `BlockCounterFilter.java` — Filters item IDs, categories, block-only entries and inventory sections.
- `BlockCounterFormatter.java` — Converts aggregate data into display rows for the selected display mode and sort order.
- `BlockCounterHistory.java` — Maintains a synchronized bounded list of inventory aggregate history entries and supports validated replacement on restore.
- `BlockCounterHistoryEntry.java` — Immutable summary of one refresh, including timestamp, totals, player and world.
- `BlockCounterHud.java` — Preserved original Forge overlay class; counts block stacks in main inventory and draws a basic total, independently of the expanded service pipeline.
- `BlockCounterHudRenderer.java` — Applies the visibility policy and returns a render model, including an explicit invisible model when rendering is disallowed.
- `BlockCounterInventorySection.java` — Defines HOTBAR, MAIN, ARMOR, OFFHAND and OTHER inventory origins.
- `BlockCounterInventorySnapshot.java` — Captures player/world identity, capture timestamp, client tick and immutable item entries.
- `BlockCounterInventorySource.java` — Defines a minimal inventory snapshot provider contract.
- `BlockCounterItem.java` — Stores item ID, display name, category, count, maximum stack size, block classification and inventory section; retains the original constructor with MAIN as its default section.
- `BlockCounterLine.java` — Immutable key/label/count row used by display formatting.
- `BlockCounterModule.java` — Composes settings, service, event handler and process-local snapshot storage.
- `BlockCounterPosition.java` — Defines supported HUD anchor positions.
- `BlockCounterRefreshController.java` — Enforces a minimum tick interval and resets when ticks move backwards.
- `BlockCounterRenderModel.java` — Immutable positioned collection of render rows and visibility/dimension state.
- `BlockCounterRenderModelFactory.java` — Builds display rows, applies line limits and warning colors, and calculates the selected screen position.
- `BlockCounterRenderRow.java` — Immutable rendered text, ARGB color and warning flag.
- `BlockCounterReportFormatter.java` — Formats current settings, aggregate totals and history size for diagnostics.
- `BlockCounterService.java` — Coordinates aggregation, settings, bounded history, retained alerts, and immutable snapshots/restoration.
- `BlockCounterSettings.java` — Immutable enablement, visibility, display, layout, refresh, threshold, color and filter settings.
- `BlockCounterSettingsBuilder.java` — Fluent builder for all HUD settings.
- `BlockCounterSettingsService.java` — Validates settings and stores only valid replacements through the settings-store contract.
- `BlockCounterSettingsStore.java` — Defines settings load/save operations.
- `BlockCounterSettingsValidator.java` — Checks line/refresh/threshold ranges and required settings, returning errors separately from layout warnings.
- `BlockCounterSnapshot.java` — Immutable settings, inventory, aggregate, sequence, history and alert snapshot; retains the earlier constructor for compatibility.
- `BlockCounterSortMode.java` — Defines count, name and category sorting modes.
- `BlockCounterSorter.java` — Sorts display rows deterministically and returns an immutable result.
- `BlockCounterStore.java` — Defines snapshot load/save/clear operations.
- `BlockCounterValidation.java` — Immutable validation result with separate error and warning lists.
- `BlockCounterVisibilityContext.java` — Supplies player/world/debug/screen/module/unlock facts to the visibility policy.
- `BlockCounterVisibilityPolicy.java` — Determines whether the HUD may render from settings and visibility context.
- `InMemoryBlockCounterSettingsStore.java` — Process-local settings store for development and tests.
- `InMemoryBlockCounterStore.java` — Process-local snapshot store; data is lost when the process ends.

## Data flow

1. A concrete adapter captures inventory entries and assigns each entry an inventory section.
2. `BlockCounterInventorySnapshot` stores the capture identity, timestamp, tick and item entries.
3. `BlockCounterService` passes the snapshot and current filter to `BlockCounterAggregator`.
4. The aggregate is converted into display rows by `BlockCounterFormatter` and sorted by `BlockCounterSorter`.
5. `BlockCounterVisibilityPolicy` checks player/world/module/unlock/debug/screen state before `BlockCounterHudRenderer` creates a render model.
6. The service stores bounded history and threshold-crossing alerts. Both are included in snapshots and restored with settings and inventory state.
7. Settings changes pass through `BlockCounterSettingsValidator`; only valid settings are stored and applied.

## Example

```java
BlockCounterModule module = new BlockCounterModule(adapter);

BlockCounterSettings compact = BlockCounterDefaults.compact();
BlockCounterValidation validation = module.updateSettings(compact);

if (validation.isValid()) {
    module.save();
}
```

## Boundaries and verification

- The six-argument `BlockCounterItem` constructor remains source-compatible; entries created through it are treated as MAIN inventory entries. A future adapter must use the section-aware constructor to make hotbar/armor/offhand filtering meaningful.
- `BlockCounterHud.java` remains the original simple Forge overlay. The expanded pipeline has not been wired into it.
- The supplied settings and snapshot stores are process-local only.
- No new Forge event registration, concrete expanded-pipeline Minecraft adapter, custom GUI, keybind, durable persistence, Supabase, AlphaClient Core, `development`, or AlphaLauncher integration was added.
- Compilation, automated tests, Java 8/Forge compatibility and in-game behavior remain unverified.
