# BlockInteractions — CoreGuard Block Interaction Policy Prototype

## Purpose

Expanded the original `BlockInteractions.java` record foundation into a standalone rule-driven policy system. The original source is preserved byte-for-byte, in its original package, as `BlockInteractions.java`; the supporting implementation uses `com.alpharip.staffmod.prototypes.blockinteractions`.

## Action scope

The action model covers right-click, left-click, opening, toggling, using an item on a block, and generic block interaction. It does not replace `BlockBreaking` or `BlockContainerAccess`; those retain their dedicated responsibilities. Interaction analyzers remain observation tools, not policy enforcement.

Rules can match actor ID, externally supplied group, world, dimension, block registry ID, region ID, and action. Populated criteria are conjunctive. Rules are evaluated by descending priority, then rule ID. The first matching rule decides. If no rule matches, the configured fallback applies; default is ALLOW so ordinary interactions are not silently restricted.

## Java file inventory

- `BlockInteractions.java` — Original source preserved byte-for-byte, retaining its original package and enabled/record API.
- `DenyByDefaultInteractionPermission.java` — Grants neither management nor bypass permissions by default.
- `InMemoryInteractionAuditLog.java` — Implements the InMemoryInteractionAuditLog part of the standalone block-interaction policy system.
- `InMemoryInteractionConfigStore.java` — Implements the InMemoryInteractionConfigStore part of the standalone block-interaction policy system.
- `InMemoryInteractionStore.java` — Implements the InMemoryInteractionStore part of the standalone block-interaction policy system.
- `InteractionAction.java` — Defines right-click, left-click, open, toggle, item-on-block use, and generic interaction actions.
- `InteractionActor.java` — Implements the InteractionActor part of the standalone block-interaction policy system.
- `InteractionAdminService.java` — Requires the configured management permission before changing rules.
- `InteractionAuditEntry.java` — Captures actor, block, coordinates, action, decision, reason, and matched rule.
- `InteractionAuditExport.java` — Implements the InteractionAuditExport part of the standalone block-interaction policy system.
- `InteractionAuditLog.java` — Implements the InteractionAuditLog part of the standalone block-interaction policy system.
- `InteractionAuditQueryService.java` — Implements the InteractionAuditQueryService part of the standalone block-interaction policy system.
- `InteractionAuditRetention.java` — Implements the InteractionAuditRetention part of the standalone block-interaction policy system.
- `InteractionConfig.java` — Implements the InteractionConfig part of the standalone block-interaction policy system.
- `InteractionConfigStore.java` — Implements the InteractionConfigStore part of the standalone block-interaction policy system.
- `InteractionContext.java` — Implements the InteractionContext part of the standalone block-interaction policy system.
- `InteractionController.java` — Implements the InteractionController part of the standalone block-interaction policy system.
- `InteractionDecision.java` — Implements the InteractionDecision part of the standalone block-interaction policy system.
- `InteractionDefaults.java` — Implements the InteractionDefaults part of the standalone block-interaction policy system.
- `InteractionDiagnostics.java` — Implements the InteractionDiagnostics part of the standalone block-interaction policy system.
- `InteractionEvaluator.java` — Applies the first matching rule or the configured fallback decision.
- `InteractionEventAdapter.java` — Implements the InteractionEventAdapter part of the standalone block-interaction policy system.
- `InteractionEventBridge.java` — Adapts event DTOs and routes them into the policy service; no Forge hook is installed.
- `InteractionEventData.java` — Implements the InteractionEventData part of the standalone block-interaction policy system.
- `InteractionEventOutcome.java` — Implements the InteractionEventOutcome part of the standalone block-interaction policy system.
- `InteractionHistoryQuery.java` — Implements the InteractionHistoryQuery part of the standalone block-interaction policy system.
- `InteractionManagementFacade.java` — Implements the InteractionManagementFacade part of the standalone block-interaction policy system.
- `InteractionModule.java` — Wires the registry, evaluator, audit log, service, and event bridge.
- `InteractionOwnershipPolicy.java` — Implements the InteractionOwnershipPolicy part of the standalone block-interaction policy system.
- `InteractionPermission.java` — Implements the InteractionPermission part of the standalone block-interaction policy system.
- `InteractionPersistenceService.java` — Saves module snapshots and restores rule state through replaceable store contracts.
- `InteractionPolicyService.java` — Implements the InteractionPolicyService part of the standalone block-interaction policy system.
- `InteractionProfile.java` — Groups a reusable named collection of policy rules.
- `InteractionProfileApplier.java` — Implements the InteractionProfileApplier part of the standalone block-interaction policy system.
- `InteractionProfileManager.java` — Implements the InteractionProfileManager part of the standalone block-interaction policy system.
- `InteractionProfileValidator.java` — Implements the InteractionProfileValidator part of the standalone block-interaction policy system.
- `InteractionRateLimiter.java` — Implements the InteractionRateLimiter part of the standalone block-interaction policy system.
- `InteractionReason.java` — Implements the InteractionReason part of the standalone block-interaction policy system.
- `InteractionRegion.java` — Models world-bound cuboid containment for block coordinates.
- `InteractionRegionRegistry.java` — Implements the InteractionRegionRegistry part of the standalone block-interaction policy system.
`InteractionReportFormatter.java` — Formats statistics and individual audit entries into readable text and handles missing input safely.
- `InteractionRequest.java` — Implements the InteractionRequest part of the standalone block-interaction policy system.
- `InteractionRequestService.java` — Tracks pending manual requests and permission-gates review/removal.
- `InteractionResult.java` — Implements the InteractionResult part of the standalone block-interaction policy system.
- `InteractionRule.java` — Implements the InteractionRule part of the standalone block-interaction policy system.
- `InteractionRuleBuilder.java` — Implements the InteractionRuleBuilder part of the standalone block-interaction policy system.
- `InteractionRuleExplanation.java` — Implements the InteractionRuleExplanation part of the standalone block-interaction policy system.
- `InteractionRuleFactory.java` — Implements the InteractionRuleFactory part of the standalone block-interaction policy system.
- `InteractionRuleImportService.java` — Implements the InteractionRuleImportService part of the standalone block-interaction policy system.
- `InteractionRuleMatcher.java` — Matches all configured actor, group, world, dimension, block, region, and action criteria conjunctively.
- `InteractionRuleRegistry.java` — Validates unique rules and orders them by descending priority with deterministic ID tie-breaking.
- `InteractionRuleSet.java` — Implements the InteractionRuleSet part of the standalone block-interaction policy system.
- `InteractionRuleSetValidator.java` — Validates a complete rule set and rejects duplicate rule identifiers.
- `InteractionRuleValidation.java` — Implements the InteractionRuleValidation part of the standalone block-interaction policy system.
- `InteractionRuleValidator.java` — Implements the InteractionRuleValidator part of the standalone block-interaction policy system.
- `InteractionService.java` — Coordinates enablement, bypass, optional rate limiting, evaluation, and audit capture.
- `InteractionSettings.java` — Implements the InteractionSettings part of the standalone block-interaction policy system.
- `InteractionSnapshot.java` — Implements the InteractionSnapshot part of the standalone block-interaction policy system.
- `InteractionStatistics.java` — Implements the InteractionStatistics part of the standalone block-interaction policy system.
- `InteractionStatusService.java` — Implements the InteractionStatusService part of the standalone block-interaction policy system.
- `InteractionStore.java` — Implements the InteractionStore part of the standalone block-interaction policy system.
- `InteractionTarget.java` — Implements the InteractionTarget part of the standalone block-interaction policy system.

## Decision flow

1. A future game adapter maps a real event to `InteractionEventData`.
2. `InteractionEventAdapter` creates an `InteractionContext`.
3. `InteractionService` checks module enablement and the externally provided bypass permission.
4. The optional rate limiter checks repeated actor/block/action events.
5. `InteractionEvaluator` evaluates rules in priority order using `InteractionRuleMatcher`.
6. The first matching rule returns ALLOW or DENY; otherwise the configured fallback applies.
7. Configured results are recorded in the bounded audit log and exposed through queries, statistics, and export.
8. A future integration may use `InteractionEventOutcome` to decide whether to cancel the originating game event.

## Example

```java
InteractionModule module = new InteractionModule(
    InteractionDefaults.settings(),
    new DenyByDefaultInteractionPermission());

InteractionRule rule = new InteractionRuleBuilder(
    "spawn-chest-use", "Restrict spawn chest interaction")
    .world("world")
    .block("minecraft:chest")
    .action(InteractionAction.RIGHT_CLICK)
    .decision(InteractionDecision.DENY)
    .priority(100)
    .reason("Restricted by local policy")
    .build();

InteractionRuleValidation result = module.getRules().register(rule);
if (!result.isValid()) {
    throw new IllegalArgumentException(result.getErrors().toString());
}
```

The example configures a local rule only. A trusted adapter must provide real actor identity, groups, world, block ID, and region context.

## Boundaries and verification

- No Forge event registration, Mixin, Minecraft player/block adapter, GUI, keybind, or automatic lifecycle hookup is installed.
- The event DTO and bridge are integration contracts, not live game hooks.
- The permission adapter denies management and bypass by default. No Alpha rank mapping or staff permission rules are added or changed.
- Ownership and region data must come from a trusted external adapter; no claim provider is assumed.
- Stores are in-memory contracts, not durable disk or remote persistence. No Supabase, AlphaClient Core, `development`, or AlphaLauncher integration is included.
- Unmatched interactions default to ALLOW. Rules are opt-in; production enforcement requires explicit configuration and testing.
- Compilation, automated tests, Java 8/Forge compatibility, event cancellation behavior, and in-game behavior have not been verified.