# Auto Hide HUD Prototype

## Purpose

This prototype expands the original `AutohideHud.java` scaffold. The source contained only three configuration fields and explicitly stated that runtime integration and behavior were not implemented.

## Preserved source defaults

- `enabled = false`
- `category = "HUD/accessibility"`
- `style = "default"`

## Design

The prototype models a configurable decision pipeline. A caller supplies a timestamp and boolean signals. Each configured rule identifies a signal key and the boolean state that should request HUD hiding. The engine returns a typed decision. It does not read Minecraft state or change HUD rendering.

No default rules are registered because the original idea does not specify any hide conditions. A missing match does not request hiding. A disabled feature returns `FEATURE_DISABLED` so a future renderer can preserve normal HUD visibility.

## Java file inventory

- **AutoHideHud.java** — Compatibility facade retaining the original disabled flag, HUD/accessibility category and default style; exposes rule management, snapshots and evaluation.
- **HudVisibilitySettings.java** — Immutable settings snapshot for enablement and the original category/style metadata.
- **HudVisibilityRule.java** — Immutable caller-defined rule mapping a signal key and expected boolean state to a hide-HUD decision.
- **HudVisibilityRuleValidator.java** — Rejects missing rules, blank IDs, blank signal keys and blank descriptions.
- **HudVisibilityRuleStore.java** — Storage contract for rule lookup, listing, insertion, update and removal.
- **InMemoryHudVisibilityRuleStore.java** — Synchronized process-local ordered store with defensive list snapshots; no disk or remote persistence.
- **HudVisibilitySignal.java** — Carries one externally supplied boolean condition signal without reading game state.
- **HudVisibilityContext.java** — Immutable evaluation input containing a timestamp and a defensive copy of caller-supplied signals.
- **HudVisibilityDecisionCode.java** — Defines distinct outcomes for hide, show/no-match, disabled feature and invalid input.
- **HudVisibilityDecision.java** — Immutable decision result with matched rule ID, timestamp and a convenience hide predicate.
- **HudVisibilityDecisionEngine.java** — Evaluates enabled configured rules against supplied signals; hides only on an explicit match and invents no default trigger.
- **HudVisibilityResultCode.java** — Enumerates rule-management outcomes.
- **HudVisibilityResult.java** — Carries typed rule-management status and explanatory text.
- **HudVisibilityEventType.java** — Defines local rule lifecycle, evaluation and rejection diagnostic categories.
- **HudVisibilityEvent.java** — Timestamped local diagnostic event model; it does not publish to an event bus.
- **HudVisibilityService.java** — Coordinates validation, rule CRUD, evaluation and a bounded in-memory diagnostic history.
- **HudVisibilitySnapshot.java** — Immutable snapshot of settings, configured rules and local events.
- **HudVisibilityQuery.java** — Represents optional text, signal-key and enabled-state filters.
- **HudVisibilityFilter.java** — Filters rule lists by enabled state, exact signal key and case-insensitive ID/description text.
- **HudVisibilityFormatter.java** — Formats decisions and rules as readable plain-text diagnostics.

## Data flow

1. A future approved adapter creates a `HudVisibilityContext` from externally observed conditions.
2. A caller explicitly configures `HudVisibilityRule` entries through `HudVisibilityService`.
3. The service validates and stores rules in the process-local store.
4. The decision engine compares enabled rules with supplied signals.
5. The caller receives a `HudVisibilityDecision` and may inspect it or format it.

## Boundaries

- No default hide conditions or trigger names are invented.
- No Minecraft/Forge state is read.
- No HUD is hidden, rendered or modified.
- No Forge listener, GUI, keybind or production registration is included.
- Rule storage and diagnostic events are process-local only.
- No file persistence, Supabase, network activity or telemetry.
- No AlphaClient Core or `development` changes.
- No Alpha Launcher changes.
- No rank or permission changes.

## Verification status

The repository tree and documentation are updated by this change. Compilation, automated tests, Forge compatibility and in-game behavior have not been verified.
