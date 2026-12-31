# Block Placing — CoreGuard Policy Prototype

## Purpose

This standalone prototype expands the original `BlockPlacing` idea into a rule engine that decides whether a block-placement attempt should be allowed or denied. It is separate from placement logging, timing and anticheat pattern analysis.

## Java file inventory

Contains 34 Java files: the original idea source plus 33 supporting files.

- **BlockPlacing.java** — Original source preserved byte-for-byte, including original package and enabled/record API.
- **BlockPlacingModule.java** — Composition root wiring the rule registry, evaluator, service, permission boundary, event bridge and history.
- **DenyByDefaultPlacementPermission.java** — Denies management and bypass until an approved external permission provider is connected.
- **InMemoryPlacementAuditLog.java** — Implements bounded synchronized newest-first process-local audit history.
- **PlacementAction.java** — Defines normalized placement operation types.
- **PlacementActor.java** — Carries actor identity, display name, game mode and externally resolved groups.
- **PlacementAuditEntry.java** — Pairs a normalized placement context with its policy result.
- **PlacementAuditLog.java** — Defines append and snapshot operations for audit storage.
- **PlacementContext.java** — Validates and combines actor, item, location, action, event ID and timestamp.
- **PlacementCsvExporter.java** — Exports audit entries as CSV with escaped fields.
- **PlacementDecision.java** — Defines ALLOW and DENY policy outcomes.
- **PlacementDefaults.java** — Provides explicit defaults with ALLOW fallback and bounded audit capacity.
- **PlacementDiagnostics.java** — Reports disabled state, empty rules, fallback behavior and missing runtime integration.
- **PlacementEvaluator.java** — Evaluates rules in priority order and applies the configured fallback when none match.
- **PlacementEventAdapter.java** — Converts runtime-neutral event DTO fields into normalized policy context.
- **PlacementEventBridge.java** — Provides caller-driven event processing without registering Forge listeners.
- **PlacementEventData.java** — Defines a runtime-neutral event DTO for a future Minecraft adapter.
- **PlacementEventOutcome.java** — Exposes the policy result and whether a future adapter should cancel placement.
- **PlacementHistoryService.java** — Queries newest-first audit history by actor, item and decision.
- **PlacementItem.java** — Carries block/item registry ID, category, metadata and amount.
- **PlacementLocation.java** — Carries world, dimension, block coordinates and externally resolved region.
- **PlacementManagementService.java** — Permission-gates rule creation and removal.
- **PlacementPermission.java** — Defines external management and runtime-bypass authorization boundaries.
- **PlacementProfile.java** — Groups an immutable collection of placement rules under a profile ID.
- **PlacementProfileManager.java** — Stores named profiles without activating them implicitly.
- **PlacementReportFormatter.java** — Formats readable staff-facing placement reports.
- **PlacementResult.java** — Carries the final decision, matched rule ID and explanation.
- **PlacementRule.java** — Defines immutable actor/group/world/region/item/category/game-mode/dimension/height/action criteria, decision and priority.
- **PlacementRuleBuilder.java** — Provides fluent construction of placement rules.
- **PlacementRuleMatcher.java** — Matches every configured criterion against one placement context.
- **PlacementRuleRegistry.java** — Stores unique rules and orders them by descending priority then stable ID.
- **PlacementService.java** — Coordinates module enablement, bypass checks, cooldown, evaluation and outcome-specific auditing.
- **PlacementSettings.java** — Stores enablement, audit switches, fallback decision, audit capacity and cooldown.

## Processing flow

1. A future Minecraft adapter supplies `PlacementEventData`.
2. `PlacementEventAdapter` converts the DTO into a validated `PlacementContext`.
3. `PlacementService` checks module enablement, externally supplied bypass permission and optional cooldown.
4. `PlacementEvaluator` checks rules in descending priority order; the first matching rule decides ALLOW or DENY.
5. If no rule matches, the configured fallback is applied. The supplied default is ALLOW.
6. Depending on audit settings, the decision is appended to bounded in-memory history.
7. Staff-facing callers can query history, calculate decision totals, generate text reports or export CSV.

## Example

```java
BlockPlacingModule module = new BlockPlacingModule(
    PlacementDefaults.settings(),
    new DenyByDefaultPlacementPermission()
);
module.getRules().add(new PlacementRuleBuilder(
    "spawn-deny", "Block placement is disabled in spawn")
    .region("spawn").decision(PlacementDecision.DENY).priority(100).build());
```

The example requires a trusted adapter to provide the region value `spawn`. It does not install a Minecraft event hook.

## Policy semantics

- Every specified criterion must match; omitted criteria are wildcards.
- Higher numeric priority is evaluated first. Equal priorities are ordered by rule ID.
- The first matching rule wins.
- Unmatched events follow the configured fallback. The provided default is ALLOW.
- Management and bypass are denied by the supplied default permission provider.
- Cooldown timestamps are caller-supplied; production integration must use a consistent monotonic time source.

## Boundaries and verification

- Original `BlockPlacing.java` is preserved byte-for-byte, including its original package and public API.
- No Forge/Minecraft listener, Mixin, concrete player/world/block adapter, event cancellation hook, GUI, HUD, keybind or automatic lifecycle registration is included.
- The event bridge returns a cancellation recommendation only; it does not cancel a real game event.
- Actor identity, groups, game mode and region are supplied by the caller. No production provider is included.
- Audit history is process-local. No durable storage or Supabase integration is included.
- No Alpha rank/staff permission integration, AlphaClient Core, `development` or AlphaLauncher was changed.
- Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.
