# Date Display HUD

## Purpose
A standalone Minecraft 1.8.9 prototype for displaying the current calendar date on the in-game HUD. It expands the original idea scaffold, which only declared an enabled flag, the `HUD/time` category, and a `date` style.

## Included prototype components
- Date-only formatter with ISO, numeric, long, and custom pattern presets.
- Date presentation styles: date, weekday plus date, and compact.
- Four screen-corner anchors, configurable scale, offsets, text color, and optional background.
- Injectable clock boundary and immutable display snapshots.
- Configuration builder and validation for scale, offsets, and custom date patterns.
- Separate HUD layout, font measurement, rendering, and Forge overlay event adapter.
- Demonstration settings screen with enabled, format, style, position, color, and background controls.
- Deterministic preview date for the settings screen.

## Defaults and behavior
- The feature is disabled by default, matching the original idea file.
- The default category remains `HUD/time`; the default style remains date-only.
- No time-of-day, countdown, calendar, or reminder features are included.
- The clock uses the system's local date and locale when producing a live snapshot.

## Scope and limitations
- Local presentation only; no Supabase, network calls, server support, or remote persistence.
- No automatic event-bus registration, module registry entry, or live settings-menu integration.
- The event handler and GUI are prototype adapters and require an approved integration point before appearing in the client.
- The prototype does not alter existing HUD modules or AlphaClient Core.

## Java file inventory
- `DateDisplayHud.java` — feature facade and disabled-by-default configuration owner.
- `DateDisplayConfig.java` — immutable display settings.
- `DateDisplayConfigBuilder.java` — validated settings builder.
- `DateDisplayFormat.java` — date format presets.
- `DateDisplayStyle.java` — date-only presentation styles.
- `DateDisplayPosition.java` — screen-corner anchors.
- `DateDisplayColor.java` — supported text colors.
- `DateDisplayClock.java` — injectable local clock interface.
- `SystemDateDisplayClock.java` — system local-date implementation.
- `DateDisplayFormatter.java` — locale-aware date formatting.
- `DateDisplaySnapshot.java` — immutable formatted display payload.
- `DateDisplayService.java` — clock and formatter coordination.
- `DateDisplayValidator.java` — settings and custom-pattern validation.
- `DateDisplayRenderLayout.java` — screen position calculation.
- `DateDisplayTextMetrics.java` — scaled font measurements.
- `DateDisplayRenderAdapter.java` — Minecraft HUD drawing adapter.
- `DateDisplayHudEventHandler.java` — Forge overlay event adapter.
- `DateDisplayGuiModel.java` — settings-screen edit model.
- `DateDisplayPreview.java` — deterministic GUI preview.
- `DateDisplaySettingsGui.java` — standalone demonstration settings screen.

## Verification boundary
The source files and documentation are intended as a standalone prototype. Compilation, Forge event registration, visual positioning at all resolutions, and in-game behavior have not been verified. No production integration is implied.
