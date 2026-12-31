# Block Placing — CoreGuard Policy Prototype

## Purpose

This prototype expands the original `BlockPlacing` idea into a standalone rule engine that decides whether a block-placement attempt should be allowed or denied. It is separate from placement logging, timing and anticheat pattern analysis.

## Java files

Contains 30 Java files: the original idea source plus 29 supporting files.

- `BlockPlacing.java` — Original idea source preserved byte-for-byte, including original package and enabled/record API.
- `PlacementAction.java` — Normalized placement operation types.
- `PlacementDecision.java` — ALLOW and DENY outcomes.
- `PlacementActor.java` — Actor identity, display name, game mode and externally resolved groups.
- `PlacementLocation.java` — World, dimension, coordinates and externally resolved region.
- `PlacementItem.java` — Block/item registry ID, category, metadata and amount.
- `PlacementContext.java` — Validated policy input combining actor, item, location, action, event ID and timestamp.
- `PlacementRule.java` — Immutable rule with actor/group/world/region/item/category/game-mode/dimension/height/action criteria, decision and priority.
- `PlacementRuleBuilder.java` — Fluent rule construction.
- `PlacementRuleMatcher.java` — Conjunctive matching of every configured criterion.
- `PlacementRuleRegistry.java` — Unique rule storage and deterministic priority ordering.
- `PlacementPermission.java` — External management and bypass permission contract.
- `DenyByDefaultPlacementPermission.java` — Denies management and bypass until an approved provider is connected.
- `PlacementSettings.java` — Enablement, audit switches, fallback, history capacity and cooldown.
- `PlacementResult.java` — Final decision, matched rule and reason.
- `PlacementEvaluator.java` — First-match evaluation and fallback handling.
- `PlacementAuditEntry.java` — Immutable context/result audit record.
- `PlacementAuditLog.java` — Audit storage contract.
- `InMemoryPlacementAuditLog.java` — Bounded synchronized newest-first audit history.
- `PlacementService.java` — Coordinates enablement, bypass, cooldown, evaluation and auditing.
- `PlacementEventData.java` — Runtime-neutral event DTO for a future game adapter.
- `PlacementEventAdapter.java` — Converts DTO fields into normalized context.
- `PlacementEventOutcome.java` — Result and future event-cancellation recommendation.
- `PlacementEventBridge.java` — Caller-driven event bridge; no listener registration.
- `PlacementManagementService.java` — Permission-gated rule administration.
- `PlacementHistoryService.java` — Filtered newest-first audit queries.
- `PlacementProfile.java` — Named immutable rule collection.
- `PlacementProfileManager.java` — Stores profiles without implicit activation.
- `PlacementStatistics.java` — ALLOW/DENY totals.
- `PlacementReportFormatter.java` — Human-readable audit report formatting.
- `PlacementCsvExporter.java` — Escaped CSV export.
- `PlacementDiagnostics.java` — Reports fallback, configuration and integration risks.
- `PlacementDefaults.java` — Explicit default settings.
- `BlockPlacingModule.java` — Composition root wiring the module.

## Processing flow

A future game adapter supplies `PlacementEventData`. The adapter converts it into `PlacementContext`; the service checks enablement, bypass and cooldown; the evaluator checks rules in descending priority order; and the first matching rule decides the outcome. If no rule matches, the configured fallback is used. The result can be retained in the audit log and queried or exported.

## Example

```java
BlockPlacingModule module = new BlockPlacingModule(
    PlacementDefaults.settings(),
    new DenyByDefaultPlacementPermission()
);
module.getRules().add(new PlacementRuleBuilder(
    "spawn-deny", "Block placement is disabled in spawn")
    .region("spawn")
    .decision(PlacementDecision.DENY)
    .priority(100)
    .build());
```

The example requires a trusted adapter to provide the region value. It does not install a Minecraft event hook.

## Policy semantics

- All configured criteria on a rule must match; omitted criteria are wildcards.
- Higher numeric priority is evaluated first. Equal priorities are ordered by rule ID.
- The first matching rule wins.
- Unmatched events use the configured fallback; the provided default is ALLOW.
- Management and bypass are denied by the supplied default permission provider.
- The cooldown uses caller-supplied timestamps; production integration must use a consistent monotonic time source.

## Boundaries

- Original `BlockPlacing.java` is preserved byte-for-byte in its original package.
- No Forge/Minecraft listener, Mixin, concrete player/world/block adapter, event cancellation hook, GUI, HUD, keybind or lifecycle registration is included.
- The bridge only returns a cancellation recommendation; it does not cancel a real event.
- Identity, groups, game mode and region are supplied by the caller. No production provider is included.
- Audit and storage are process-local. No durable file/database/Supabase persistence is included.
- No Alpha rank/staff permission integration, AlphaClient Core, `development` or AlphaLauncher was changed.
- Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.
