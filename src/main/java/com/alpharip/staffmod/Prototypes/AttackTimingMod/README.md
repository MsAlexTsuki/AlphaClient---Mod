# Attack Timing HUD

## Purpose

This prototype expands the original `AttackTimingMod` HUD idea into a renderer-neutral, testable state/presentation model. It retains the original labels and the original visibility gates, while separating input, state transitions, bounded history, and HUD formatting.

The source code only reads Minecraft 1.8.9's local `isSwingInProgress` flag. The labels **READY** and **SWINGING** describe that local hand-swing flag only. They do not represent a weapon cooldown, a confirmed attack, a registered hit, server timing, click timing, or anti-cheat evidence.

## Source layout

- **AttackTimingMod.java** — Public facade for updating input, reading the current snapshot/render model, changing settings, and resetting local state.
- **AttackTimingService.java** — Coordinates visibility, status updates, snapshots, repository writes, and transition events.
- **AttackTimingInput.java** — Immutable adapter input for module availability/permission gates, player/world/screen state, and the local swing flag.
- **AttackTimingStatus.java / AttackTimingSnapshot.java** — HIDDEN, READY, and SWINGING states with sequence and capture timestamp.
- **AttackTimingSettings.java** — HUD position, ARGB colors, enablement, and bounded history size.
- **AttackTimingVisibilityPolicy.java** — Preserves the source's module-found, implemented, unlocked, enabled, player/world, and open-screen gates.
- **AttackTimingPresenter.java / AttackTimingRenderModel.java** — Renderer-neutral text, position, visibility, and color output; preserves the source labels and default coordinates/colors.
- **AttackTimingRepository.java / InMemoryAttackTimingRepository.java** — Replaceable snapshot storage and bounded process-local implementation.
- **AttackTimingEvent.java / AttackTimingEventType.java / AttackTimingHistory.java** — Bounded local records for status transitions.
- **AttackTimingClock.java / SystemAttackTimingClock.java** — Injectable timestamp source and system implementation.
- **AttackTimingValidator.java / AttackTimingResult.java** — Basic input validation and result vocabulary.

## Data flow

1. A future adapter supplies one `AttackTimingInput` for a HUD update.
2. `AttackTimingVisibilityPolicy` checks the same gates as the source implementation.
3. The service resolves the visible state to HIDDEN, READY, or SWINGING.
4. A snapshot is stored in the bounded in-memory repository.
5. State changes are added to the bounded diagnostic history.
6. `AttackTimingPresenter` returns a renderer-neutral HUD model.

## Integration boundary

This folder intentionally contains no Minecraft or Forge imports. The source idea's event subscriber and `RenderGameOverlayEvent.Text` drawing call are not copied into the standalone prototype. A future integration adapter would need to read the real module/player/world/screen/swing values and render the returned model on the Minecraft client thread.

No Forge event registration, module registry registration, live Minecraft capture, packet inspection, persistent storage, Supabase, network activity, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included. The earlier **Attack Timing Analyzer** prototype remains a separate numerical-analysis component; this HUD prototype focuses on local presentation/state and does not infer analyzer input from the swing flag.

## Verification status

The repository source was inspected and the prototype files were added. Compilation, automated tests, Forge compatibility, actual HUD rendering, and in-game behavior have not been verified.
