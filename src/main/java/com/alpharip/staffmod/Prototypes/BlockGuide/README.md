# Block Guide

## Purpose

Block Guide is a standalone Minecraft 1.8.9 / Forge prototype that displays a compact information panel for the block currently targeted by the player's crosshair. It follows the common WAILA-style block guide pattern: look at a block and read its name, hardness, required tool, harvest level, whether the local player can harvest it, and its possible drops.

The overlay is client-side and read-only. It does not change blocks, inventory, world data, or server state.

## Included parts

| File | Responsibility |
|---|---|
| BlockGuide.java | Module facade, explicit Forge event lifecycle, settings access, GUI entry point, and local persistence |
| BlockGuideSettings.java | Validated enablement, information visibility, drop limit, and HUD offsets |
| BlockGuideDataProvider.java | Reads the targeted block state, localized name, registry id, hardness, harvest tool/level, harvestability, and drops |
| BlockGuideSnapshot.java | Immutable information snapshot for the targeted block |
| BlockGuideDrop.java | Defensive copy of an item stack used by the drop display |
| BlockGuideDropResolver.java | Requests the block's Forge/vanilla drop list with fortune level 0 |
| BlockGuideFormatter.java | Formats hardness, harvest level, and tool labels |
| BlockGuideRenderer.java | Draws the dark HUD panel and item icons for possible drops |
| BlockGuideEventHandler.java | Receives the HUD overlay event and displays information for the crosshair target |
| BlockGuideOverlayHook.java | Explicit forwarding boundary for an owner that already receives overlay events |
| BlockGuideGui.java | In-game toggles for the module and each information row |
| BlockGuideStorage.java | Versioned local properties persistence |

## Displayed information

- Localized block name
- Registry ID (optional)
- Block hardness; negative hardness is displayed as unbreakable
- Required harvest tool, when the block defines one
- Harvest level, translated to the familiar wood/gold, stone, iron, and diamond tiers where applicable
- Whether the current player can harvest the block
- Possible drops, rendered as item icons with stack counts

Drop results are queried with fortune level 0. They are the block's returned drop list, not a probability table or guarantee that every listed item will drop on every break. Some modded blocks may require server-side context and may not expose useful client-side drop data; failures are ignored so the HUD remains available.

## Defaults and controls

- Enabled by default, preserving the original idea's `enabled = true` value.
- Block name, hardness, harvest tool, harvest level, harvestability, and possible drops are shown by default.
- Registry ID is hidden by default.
- Up to five drop stacks are displayed by default; the setting supports 1–12.
- HUD offsets default to 8 pixels from the top-left corner.

The settings screen can be opened through `BlockGuide.openSettings(parent)`. The module registers its Forge HUD listener only when `start()` is called and unregisters it when `stop()` is called.

Settings are stored locally at:

`config/alphaclient/block_guide.properties`

## Integration boundary

This is a standalone prototype folder. It is not automatically registered in AlphaClient Core, does not install a Mixin, and does not add a menu entry or keybind. The owning module lifecycle must call `start()`, and an approved UI route must call `openSettings(parent)`. No Supabase calls, remote persistence, Alpha Launcher changes, or AlphaClient Core/`development` changes are included.

## Current status

**Present in prototype:** targeted-block lookup; localized name and registry ID; hardness; harvest tool and level; local-player harvestability; Forge/vanilla drop-list lookup; HUD rendering; item icons; configurable information rows; settings GUI; local settings persistence; explicit event lifecycle.

**Missing / not integrated:** AlphaClient Core/module-menu registration and an approved route to open the settings GUI.

**Not verified:** compilation against the exact ForgeGradle dependency set; in-game HUD rendering and layout; modded-block compatibility; accuracy of client-side harvestability for server-specific rules; drop behavior for blocks requiring server context; and settings save/load recovery. Do not treat the prototype as tested until those checks are run.
