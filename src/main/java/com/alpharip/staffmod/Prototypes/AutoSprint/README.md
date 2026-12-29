# Auto Sprint Prototype

## Purpose
A local, engine-neutral decomposition of the existing Minecraft 1.8.9 Auto Sprint tick-handler idea. It preserves the source's decision gates while separating inputs, validation, decision logic, history and formatting.

## Java files
- `AutoSprintMod.java` — Compatibility facade with the enabled flag, evaluation entry point and service access.
- `AutoSprintInput.java` — Immutable caller-supplied snapshot of tick, client, module, screen and movement state.
- `AutoSprintDecision.java` — Immutable timestamped result and convenience eligibility check.
- `AutoSprintDecisionCode.java` — Explicit reason codes for accepted and blocked decisions.
- `AutoSprintValidator.java` — Rejects null input, non-finite forward movement and food values outside 0–20.
- `AutoSprintDecisionEngine.java` — Applies the original tick, client, module, screen, riding, sneaking, item-use, collision, forward-input and food-above-six gates in order.
- `AutoSprintSettings.java` — Represents the source food threshold and validates its range.
- `AutoSprintService.java` — Coordinates validation, decision evaluation and bounded history.
- `AutoSprintClock.java` — Injectable time-source contract for future deterministic tests.
- `SystemAutoSprintClock.java` — System clock implementation.
- `AutoSprintHistory.java` — Decision-history storage contract.
- `InMemoryAutoSprintHistory.java` — Synchronized bounded in-memory history with defensive snapshots.
- `AutoSprintSnapshot.java` — Immutable enabled-state and decision-history view.
- `AutoSprintFormatter.java` — Plain-text diagnostic formatter.
- `AutoSprintQuery.java` — Optional decision-code filter.
- `AutoSprintHistoryFilter.java` — Returns immutable filtered history.
- `AutoSprintEvent.java` — Local event wrapper around one decision.
- `AutoSprintEventType.java` — Local decision/history event categories.
- `AutoSprintResult.java` — Typed acceptance result carrying the decision code.
- `AutoSprintModuleState.java` — Host-supplied module found/enabled/unlocked flags; no registry lookup.
- `AutoSprintMovementState.java` — Host-supplied movement and food facts.
- `AutoSprintTickContext.java` — Groups state required by a future host adapter.

## Preserved decision rules
- Evaluate only the END tick phase.
- Require client/player/settings availability.
- Require the module to exist, be enabled and be unlocked.
- Block while a screen is open, riding, sneaking, using an item, colliding horizontally, or not moving forward.
- Require food level greater than 6.

## Integration boundary
No Forge event registration, Minecraft access, AlphaModuleRegistry lookup or call to `setSprinting(true)` is included. This code only decides from caller-supplied state. A future adapter must capture actual state and apply the result through the existing module lifecycle. No GUI, persistent settings, Supabase, network activity, telemetry, production registration, Core/development, Alpha Launcher or rank/permission changes are included.

## Verification
Compilation, automated tests, Forge compatibility, live tick integration and in-game behavior have not been verified.
