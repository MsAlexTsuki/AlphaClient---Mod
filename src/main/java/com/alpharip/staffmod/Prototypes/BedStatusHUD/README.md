# BedStatusHUD Prototype

## Purpose
This prototype expands the original BedStatusHUD configuration stub into a renderer-neutral settings pipeline. It preserves the original public fields and defaults and adds immutable configuration snapshots, conservative validation, optional process-local settings management, renderer-neutral transfer data, and diagnostics.

## Original behavior and compatibility
The original class defines exactly three public fields:
- `enabled` — boolean, default `true`.
- `style` — String, default `"default"`.
- `targetId` — String, default `""`.

The compatibility class remains in the original `com.alpharip.staffmod.staffops.ideas` package and retains those fields as public mutable fields. Its added `snapshot()` method copies their current values without modifying them.

The source does not define bed-status detection, what a target ID identifies, permitted style names, HUD layout, colors, icons, update cadence, or rendering behavior. This prototype deliberately does not invent those contracts. In particular, `style` and `targetId` are carried through as opaque values.

## Java file inventory
- **BedStatusHUD.java** — Original-package compatibility facade; preserves the three public fields and defaults and adds a snapshot method.
- **BedStatusHUDConfiguration.java** — Immutable value object for enabled, style, and target ID.
- **BedStatusHUDSnapshot.java** — Immutable point-in-time settings copy with a revision number and conversion to configuration.
- **BedStatusHUDIssue.java** — Structured validation diagnostic with code and message.
- **BedStatusHUDValidation.java** — Immutable issue collection with aggregate validity.
- **BedStatusHUDValidator.java** — Checks only that a configuration object exists. It intentionally does not constrain style or target ID because the source defines no such rules.
- **BedStatusHUDResult.java** — Standard update result containing status, validation, and resulting snapshot.
- **BedStatusHUDSettingsService.java** — Optional synchronized, process-local settings owner with complete-configuration updates and revision tracking.
- **BedStatusHUDRenderData.java** — Renderer-neutral transfer object carrying the three original values without assigning extra meaning.
- **BedStatusHUDRenderDataFactory.java** — Converts a validated snapshot into renderer-neutral data; it does not draw the HUD.
- **BedStatusHUDReport.java** — Human-readable diagnostic output for settings and render data.

## Data flow
1. Existing callers can continue reading and writing the original public fields.
2. `snapshot()` copies the current facade fields into immutable data.
3. New integrations may use the optional settings service for synchronized configuration updates.
4. The validator rejects a missing configuration but leaves source-defined string values untouched.
5. The render-data factory exposes the settings to a future renderer without implementing rendering.

## Boundaries
- No bed detection or bed-state source is implemented.
- No interpretation of `targetId` or supported `style` values is assumed.
- No Minecraft/Forge event hooks, Mixin, HUD drawing, GUI, keybind, layout, colors, icons, or automatic registration is included.
- The settings service is process-local; there is no persistence, Supabase, network transport, or AlphaClient Core integration.
- No Alpha Launcher, rank, or permission integration was added.
- Compilation, automated tests, Java 8/Forge compatibility, and in-game HUD behavior have not been verified.
