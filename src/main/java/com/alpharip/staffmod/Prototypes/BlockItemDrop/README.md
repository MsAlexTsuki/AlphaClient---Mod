# BlockItemDrop — CoreGuard Item Drop Policy Prototype

## Purpose

Expanded the original record-only CoreGuard item-drop foundation into a standalone, rule-driven item-drop policy prototype. The original `BlockItemDrop.java` is retained byte-for-byte in its original package. Supporting implementation classes use `com.alpharip.staffmod.prototypes.blockitemdrop`.

This module governs dropping items from a player's inventory or another identified actor. It is not a block-breaking policy and does not analyze suspicious interaction behavior.

## Supported policy dimensions

Rules can target actor ID, externally supplied group, world, dimension, item registry ID, item category, region ID, game mode, drop action, drop cause, and inclusive minimum/maximum stack amount. All populated criteria must match. Rules are processed by descending priority, with rule ID as deterministic tie-breaker. The first matching rule decides ALLOW or DENY.

Drop actions distinguish manual drops, throw actions, Q-drop, command drops, death drops, and plugin-originated drops. Causes are separately modeled so an adapter can describe why an item is being dropped.

## Java file inventory

- `BlockItemDrop.java` — Original source preserved byte-for-byte, including its original package, enable flag, and record API.
- `DenyByDefaultDropPermission.java` — Denies management and bypass unless a trusted permission provider replaces it.
- `DropAction.java` — Defines manual drop, throw, Q-drop, command, death, and plugin-originated drop actions.
- `DropActor.java` — Stores validated actor identity, display name, immutable external group membership, and game mode.
- `DropAdminService.java` — Validates its permission and registry dependencies, and requires management permission before registering, replacing, or removing drop rules.
- `DropAmountPolicy.java` — Provides reusable positive-stack and inclusive amount-range validation.
- `DropAuditEntry.java` — Captures event identity, actor, item and amount, world/region/coordinates, action/cause, decision, reason, and rule ID.
- `DropAuditExport.java` — Exports audit entries as CSV rows with quoted and escaped field values, skipping null entries.
- `DropAuditLog.java` — Defines append, snapshot, and clear operations for drop audit storage.
- `DropAuditQueryService.java` — Validates the audit dependency and exposes filtered history and aggregate statistics from the audit log.
- `DropCause.java` — Separates the cause of a drop from the action used to initiate it.
- `DropConfig.java` — Holds the current settings object and rejects null replacements.
- `DropConfigStore.java` — Defines a replaceable settings load/save contract.
- `DropContext.java` — Normalizes the event ID and validates timestamp, actor, positive item amount, world, location, and action.
- `DropController.java` — Validates the service dependency and provides a narrow entry point for callers with a normalized drop context.
- `DropDecision.java` — Implements the DropDecision component of the item-drop policy system.
- `DropDefaults.java` — Provides enabled defaults, audit enabled for both outcomes, ALLOW fallback, 1,500-entry history, and zero cooldown.
- `DropDiagnostics.java` — Reports missing policy dependencies and warns when enabled policy has no configured rules.
- `DropEvaluator.java` — Evaluates ordered rules and returns the first match or configured fallback.
- `DropEventAdapter.java` — Rejects null or incomplete event DTOs, including missing world and invalid timestamps, before converting them into internal models.
- `DropEventBridge.java` — Validates its dependencies and forwards only successfully adapted contexts to the policy service; it does not register Forge hooks.
- `DropEventData.java` — Defines the Minecraft-independent event adapter input, including player, item, amount, location, game mode, action, and cause.
- `DropEventOutcome.java` — Exposes the policy result and whether a future event adapter should cancel vanilla drop handling.
- `DropGameMode.java` — Defines the game modes available as optional rule criteria.
- `DropHistoryQuery.java` — Filters audit history by optional actor, item, decision, and action.
- `DropItem.java` — Models item registry ID, display name, category, stack amount, and metadata.
- `DropItemCategory.java` — Defines item categories that rules can target without requiring a specific item registry ID.
- `DropItemClassifier.java` — Offers a simple registry-ID heuristic for categorization; production classification must come from the Minecraft item adapter.
- `DropLocation.java` — Stores world, dimension, coordinates, and externally resolved region ID for the drop location.
- `DropManagementFacade.java` — Combines permission-gated rule administration with audit history and statistics.
- `DropModule.java` — Composes rule evaluation, permission-gated management, audit queries, request queue, profile activation, event bridge, snapshot persistence, and validated snapshot restoration.
- `DropPermission.java` — Defines separate management and runtime bypass permission checks.
- `DropPersistenceService.java` — Validates its store/module dependencies and saves or restores complete validated module snapshots through the storage abstraction.
- `DropProfile.java` — Stores a named immutable collection of item-drop rules.
- `DropProfileApplier.java` — Replaces active rules with the selected profile's rule set.
- `DropProfileManager.java` — Registers unique profiles and provides synchronized retrieval, removal, and immutable listing.
- `DropProfileService.java` — Requires the supplied management permission, validates stored profiles, and activates them only through the registry's atomic replacement path.
- `DropProfileValidator.java` — Validates profile identity, contained rules, and duplicate rule IDs.
- `DropRateLimiter.java` — Applies a configurable per-actor/item/action interval, rejects timestamp rollback, and clears cooldown state when the interval changes.
- `DropReason.java` — Implements the DropReason component of the item-drop policy system.
- `DropReportFormatter.java` — Formats summary statistics and individual drop audit entries for staff-readable reports.
- `DropRequest.java` — Represents a pending staff review request for an item-drop restriction.
- `DropRequestService.java` — Tracks unique pending requests and permission-gates staff review/removal.
- `DropResult.java` — Carries the final allow/deny decision, reason code, matched rule, and explanation.
- `DropRule.java` — Immutable policy definition with actor/group/world/dimension/item/region/category/game-mode/action/cause and amount-range criteria.
- `DropRuleBuilder.java` — Provides fluent construction for immutable item-drop rules.
- `DropRuleConflictResolver.java` — Resolves a supplied rule collection using the same priority and ID ordering as the registry.
- `DropRuleExplanation.java` — Produces a readable summary of rule scope, amount range, priority, decision, and reason.
- `DropRuleFactory.java` — Creates common deny-all-action, deny-category, and allow-specific-item rule templates with explicit category validation.
- `DropRuleImportService.java` — Replaces the active registry only after the entire imported rule set validates.
- `DropRuleMatcher.java` — Matches every configured criterion conjunctively against a validated drop context, including inclusive amount bounds.
- `DropRuleRegistry.java` — Validates unique rules, supports removal, atomically validates complete replacement sets, and orders rules by descending priority then ID.
- `DropRuleSet.java` — Stores an immutable named rule collection and validates its required constructor inputs.
- `DropRuleSetValidator.java` — Validates a complete rule set and rejects duplicate rule IDs before import.
- `DropRuleValidation.java` — Returns immutable validation errors and a validity flag, rejecting a null error collection.
- `DropRuleValidator.java` — Checks rule identity, decision, amount bounds, non-blank optional text criteria, and at least one meaningful match condition.
- `DropService.java` — Validates its dependencies and coordinates module state, bypass permissions, cooldown/rate limiting, rule evaluation, and outcome-specific audit logging, including bypass and rate-limit outcomes.
- `DropSettings.java` — Stores enablement, audit switches, fallback decision, audit capacity, and cooldown duration.
- `DropSnapshot.java` — Captures settings, rules, and audit history in immutable snapshot lists.
- `DropStatistics.java` — Aggregates allowed and denied outcomes and counts audit events by item ID.
- `DropStatusService.java` — Reports enablement, rule count, audit count, and diagnostics, including a safe missing-dependency result.
- `DropStore.java` — Defines the persistence boundary for complete policy snapshots.
- `InMemoryDropAuditLog.java` — Implements bounded, synchronized, newest-first audit history in memory.
- `InMemoryDropConfigStore.java` — Implements process-local settings storage for development and tests.
- `InMemoryDropStore.java` — Provides validated process-local snapshot save/load behavior only.

## Decision pipeline

1. A future Minecraft/Forge adapter creates a `DropEventData` instance.
2. `DropEventAdapter` converts it to actor, item, location, and `DropContext` models.
3. `DropService` checks module enablement and the externally supplied bypass permission.
4. The configured cooldown/rate limiter checks repeated actor/item/action drops.
5. `DropEvaluator` walks the ordered registry and uses `DropRuleMatcher` to check every configured criterion.
6. The first matching rule returns ALLOW or DENY. If nothing matches, `DropSettings` controls the fallback.
7. Configured allowed/denied outcomes are written to bounded audit history.
8. Staff-facing services expose history filters, statistics, reports, exports, diagnostics, profiles, and permission-gated rule administration.
9. `DropEventOutcome` exposes whether a future event adapter should cancel vanilla handling.

## Example

```java
DropModule module = new DropModule(
    DropDefaults.settings(),
    new DenyByDefaultDropPermission());

DropRule rule = new DropRuleBuilder(
    "deny-diamond-drop", "Prevent dropping diamonds")
    .item("minecraft:diamond")
    .action(DropAction.DROP)
    .decision(DropDecision.DENY)
    .priority(100)
    .reason("Diamond drops are restricted")
    .build();

DropRuleValidation validation = module.getRules().register(rule);
if (!validation.isValid()) {
    throw new IllegalArgumentException(validation.getErrors().toString());
}
```

The example registers an in-memory policy rule only. A trusted adapter must provide the real player identity, item registry ID, stack count, game mode, location, region, action, and cause.

## Boundaries and verification

- No Forge event registration, Mixin, Minecraft player/inventory/item adapter, GUI, keybind, or automatic lifecycle hookup is installed.
- Event DTOs, adapters, bridges, and cancellation outcomes are integration contracts, not live game hooks.
- Group membership, bypass, management permission, game mode, region, and drop cause must be supplied by trusted runtime adapters. The default permission implementation grants neither management nor bypass.
- `DropItemClassifier` is a small ID heuristic only; production category resolution must use the actual Minecraft item registry.
- Stores are in-memory contracts and do not survive restart. No durable file/database storage, Supabase, AlphaClient Core, `development`, or AlphaLauncher integration is included.
- Default no-match behavior is ALLOW. Rules are opt-in; production enforcement requires explicit configuration and tests.
- This module is separate from `BlockBreaking`, `BlockInteractions`, and anticheat interaction analyzers.
- Compilation, automated tests, Java 8/Forge compatibility, actual vanilla drop cancellation, and in-game behavior have not been verified.
