# Date and Time HUD

## Purpose
A standalone Minecraft 1.8.9 prototype that formats a configurable date-and-clock display for the HUD. It expands the original idea scaffold while retaining its enabled state, key/value option access, record history, search, and clear behavior.

## Included behavior
- Date and time display with independent date/time visibility and optional seconds.
- 12-hour and 24-hour clock formats.
- ISO, numeric, long, US, and custom date patterns.
- System, UTC, and custom timezone modes.
- Optional weekday and timezone label.
- Four HUD corner positions, scale, offsets, text color, and optional background.
- Injectable clock, immutable display snapshots, formatter service, and configuration validation.
- In-memory option store and searchable record history preserving the original API behavior.
- Minecraft 1.8.9 HUD renderer and Forge overlay event adapter.
- Demonstration settings screen for core display options.

## Defaults
- Enabled by default, preserving the original idea's `enabled=true`.
- Both date and time are visible; seconds and 24-hour mode are enabled.
- System timezone is used by default.
- No external clock service is used.

## Scope and limitations
- All settings and records are in-memory only; no file persistence is implemented.
- No Supabase, network calls, remote services, or server support.
- Forge event handler registration, module registry registration, and live menu integration are not performed.
- The GUI and renderer are standalone prototype adapters; production integration requires separate approval.
- The prototype does not modify existing HUD modules or AlphaClient Core.

## Java file inventory
- `DateTimeHud.java` — feature facade retaining the original options and record APIs.
- `DateTimeConfig.java` — immutable display configuration.
- `DateTimeConfigBuilder.java` — settings builder.
- `DateTimeFormat.java` — date format presets.
- `DateTimePosition.java` — HUD corner anchors.
- `DateTimeColor.java` — text color options.
- `DateTimeZoneMode.java` — system, UTC, and custom timezone modes.
- `DateTimeClock.java` — injectable clock interface.
- `SystemDateTimeClock.java` — system clock implementation.
- `DateTimeFormatterService.java` — date/time formatting and timezone resolution.
- `DateTimeDisplaySnapshot.java` — immutable display payload.
- `DateTimeDisplayService.java` — clock and formatting coordinator.
- `DateTimeConfigValidator.java` — configuration validation.
- `DateTimeSettingsStore.java` — in-memory configuration and option storage.
- `DateTimeRecordStore.java` — thread-safe searchable record history.
- `DateTimeRenderLayout.java` — HUD position calculation.
- `DateTimeHudRenderer.java` — Minecraft HUD drawing adapter.
- `DateTimeHudEventHandler.java` — Forge overlay event adapter.
- `DateTimeSettingsGuiModel.java` — demonstration settings model.
- `DateTimeSettingsGui.java` — standalone settings GUI.

## Verification boundary
Source and documentation are created as a standalone prototype. Compilation, Forge event registration, timezone behavior in-game, and rendering across GUI scales/resolutions have not been verified. No production integration is implied.
