# Auto-Walk Prototype

## Purpose
This prototype expands the original AutoWalk configuration scaffold while preserving its existing API and defaults. It models caller-configured safe-stop conditions separately from movement input integration.

## Preserved source behavior
- `FEATURE_NAME = "Auto-Walk"`
- Original description retained.
- `enabled = true` remains the default.
- Preserves `isEnabled`, `setEnabled`, `setOption`, `getOption`, `getOptions`, `record`, `getRecords`, `searchRecords`, and `clearRecords`.
- Option storage preserves insertion order; a null option value removes the key, and null/blank keys are ignored.
- Null record values are ignored; record search is case-insensitive and blank search returns all records.

## Java file inventory
- **AutoWalk.java** — Compatibility facade preserving the original enabled=true default, feature metadata, option methods, record methods, search and clear API.
- **AutoWalkOption.java** — Immutable key/value representation for an individual option.
- **AutoWalkOptionStore.java** — Replaceable storage contract for option lookup, update/removal and snapshots.
- **InMemoryAutoWalkOptionStore.java** — Synchronized process-local option storage; null values remove keys and invalid keys are ignored as in the original.
- **AutoWalkRecord.java** — Immutable record value with an insertion sequence number.
- **AutoWalkRecordStore.java** — Storage contract for append, list, search and clear operations.
- **InMemoryAutoWalkRecordStore.java** — Synchronized process-local record store with insertion sequence and case-insensitive search.
- **AutoWalkResultCode.java** — Typed outcomes for stop-rule configuration operations.
- **AutoWalkResult.java** — Carries a typed operation result and explanatory message.
- **AutoWalkStopRule.java** — Caller-defined stop condition key, description and enabled state; it does not prescribe a Minecraft condition.
- **AutoWalkStopRuleValidator.java** — Validates required stop-rule ID, condition key and description.
- **AutoWalkStopRuleStore.java** — Storage contract for stop-rule lookup, listing, updates and removal.
- **InMemoryAutoWalkStopRuleStore.java** — Synchronized process-local stop-rule storage with defensive list snapshots.
- **AutoWalkStopSignal.java** — Represents a condition signal supplied by a future adapter or caller.
- **AutoWalkEvaluationContext.java** — Bundles caller-supplied condition signals and timestamp without reading Minecraft state.
- **AutoWalkDecisionCode.java** — Distinguishes continue-allowed, stop-requested, disabled and invalid-context decisions.
- **AutoWalkDecision.java** — Immutable decision with matched condition key and timestamp.
- **AutoWalkDecisionEngine.java** — Requests a stop only when an enabled configured rule matches an active supplied signal; otherwise reports no matching stop condition.
- **AutoWalkDecisionService.java** — Coordinates stop-rule validation, CRUD operations and decision evaluation.
- **AutoWalkSnapshot.java** — Immutable view of enablement, options, records and stop rules.
- **AutoWalkService.java** — Preserves option and record operations while coordinating replaceable local stores and snapshots.
- **AutoWalkQuery.java** — Carries optional condition-key and text filter criteria.
- **AutoWalkFilter.java** — Filters stop rules by exact condition key and case-insensitive ID/description text.
- **AutoWalkFormatter.java** — Formats a decision into a concise diagnostic string.

## Decision model
1. A future host adapter supplies condition signals and a timestamp in `AutoWalkEvaluationContext`.
2. Stop rules are explicitly configured with caller-defined condition keys. The source does not identify which events or player states must stop movement, so no default conditions are invented.
3. The decision engine returns `STOP_REQUESTED` only when an enabled rule matches an active supplied signal.
4. A disabled module returns `MODULE_DISABLED`; missing or invalid context returns `INVALID_CONTEXT`.
5. Other valid evaluations return `CONTINUE_ALLOWED`. This is a decision result only, not an instruction applied to Minecraft movement input.

## Integration boundaries
- The prototype does not press or hold forward, alter key bindings, modify player movement, or apply a decision to a Minecraft player.
- No Forge tick/input hooks, GUI, keybind, automatic stop-condition detectors, default stop rules, file persistence, Supabase, network activity, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included.
- Options, records and stop rules use in-memory stores and are lost on restart.
- Compilation, automated tests, Forge compatibility and in-game behavior have not been verified.
