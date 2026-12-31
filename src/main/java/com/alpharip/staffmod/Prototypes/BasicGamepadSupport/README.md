# BasicGamepadSupport Prototype

## Purpose

This prototype expands the original two-field configuration stub into a standalone, backend-independent gamepad input-processing foundation. It models raw controller frames, explicit caller-defined control mappings, configurable axis processing, validation, logical input snapshots and diagnostic reporting.

It does **not** discover physical controllers, read operating-system input APIs, install Minecraft keybinds, or control the player.

## Preserved original fields

The compatibility facade remains in the original `com.alpharip.staffmod.staffops.ideas.BasicGamepadSupport` package and preserves the two public fields:

- `enabled` — remains public and defaults to `true`.
- `mode` — remains public and defaults to `"default"`.

The facade adds an explicit `configure(...)` method and `getService()` accessor. Existing callers can continue reading and writing the original fields. The new service is not automatically activated by changing those fields; the caller must configure and invoke it.

## Java file inventory

- **BasicGamepadSupport.java** — Compatibility facade in the original package. Retains the public `enabled` and `mode` fields and their original defaults. Adds explicit configuration of an input source, settings and mapping profile, plus access to the resulting service.
- **GamepadButton.java** — Defines semantic button labels that a caller may use in its own mapping conventions.
- **GamepadAxis.java** — Defines generic raw axis slots. No physical meaning is assumed for a slot.
- **GamepadControl.java** — Defines logical client actions such as movement, look, jump, attack, inventory and menu actions.
- **GamepadDeviceDescriptor.java** — Carries backend-supplied device ID, display name, button count and axis count. It does not enumerate hardware.
- **GamepadRawState.java** — Stores an immutable copy of raw button and axis values, device ID and timestamp. Array inputs are defensively copied.
- **GamepadMappingProfile.java** — Stores an immutable caller-defined mapping from logical controls to raw button or axis indexes, including axis direction.
- **GamepadSettings.java** — Holds processing enablement, per-axis deadzone, sensitivity, optional look-Y inversion and maximum accepted frame age.
- **GamepadIssue.java** — Represents one stable validation diagnostic code and readable message.
- **GamepadValidation.java** — Exposes an immutable issue list and aggregate validity state.
- **GamepadValidator.java** — Validates required objects, deadzone and sensitivity ranges, frame timestamp/device identity, finite axis values, mapping indexes and axis directions against the supplied raw frame.
- **GamepadInput.java** — Represents one mapped logical control with a normalized value and pressed state.
- **GamepadInputSnapshot.java** — Provides an immutable logical input snapshot for one device/profile frame.
- **GamepadAxisProcessor.java** — Clamps raw axis values to [-1, 1], applies a configurable per-axis deadzone and sensitivity, and supports inversion.
- **GamepadMapper.java** — Converts only explicitly mapped raw button/axis slots into logical control values. Unmapped controls remain absent rather than receiving guessed defaults.
- **GamepadInputSource.java** — Defines the adapter boundary for a future real gamepad backend.
- **InMemoryGamepadInputSource.java** — Supplies deterministic caller-provided frames for local development and tests; it does not read physical controllers.
- **GamepadServiceResult.java** — Carries success state, result code/message, validation diagnostics and an optional mapped snapshot.
- **GamepadSupportService.java** — Coordinates source availability, frame polling, validation, stale-frame rejection and mapping. The caller supplies the current time and invokes `poll`; no background polling thread is created.
- **GamepadSupportReport.java** — Formats mapped input snapshots as readable plain-text diagnostics.

## Processing flow

1. An external backend supplies a device descriptor and raw frame through `GamepadInputSource`.
2. The caller provides a `GamepadMappingProfile` for that device and `GamepadSettings`.
3. The service checks source availability, validates the frame and profile, and rejects stale frames when a positive age limit is configured.
4. The mapper translates only explicitly configured controls.
5. The caller consumes the immutable `GamepadInputSnapshot` and decides how, if at all, to connect it to game input.

## Important boundaries

- Physical button/axis numbering and semantic meaning are device/backend dependent. No universal layout is assumed.
- The deadzone is applied independently to each mapped axis; this is not a radial two-axis stick deadzone.
- `GamepadButton` is a semantic vocabulary, while `GamepadMappingProfile` currently maps raw indexes to logical `GamepadControl` values.
- The original `mode` string is preserved but has no invented mode semantics.
- The included input source is in-memory only. A real operating-system or controller-library adapter remains to be implemented.
- No Forge keybind registration, Minecraft input injection, player movement, GUI, settings screen, automatic device discovery, persistence, Supabase, AlphaClient Core, `development`, or Alpha Launcher integration is included.
- Production integration must respect existing client input handling and avoid overriding keyboard/mouse behavior unless that scope is separately designed and authorized.

## Verification status

The original source was inspected and the prototype files/documentation were added to the `mod-ideas` branch. Compilation, automated tests, Java 8/Forge compatibility, real controller support, device-specific mapping correctness, input latency, and in-game behavior have **not** been verified.
