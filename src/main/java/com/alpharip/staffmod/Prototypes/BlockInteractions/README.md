# BlockInteractions — CoreGuard Block Interaction Policy Prototype

## Purpose

Expanded the original `BlockInteractions.java` record foundation into a standalone, rule-driven policy system. The original source is preserved byte-for-byte, in its original package, as a compatibility facade. Supporting implementation classes use `com.alpharip.staffmod.prototypes.blockinteractions`.

This prototype governs block interaction actions. It remains separate from block-breaking policy, container-access policy and observation-only anticheat analyzers.

## Policy model

A rule can match actor ID, externally supplied group, world, dimension, block registry ID, region ID and action. All populated criteria must match. Rules are ordered by descending priority and then rule ID; the first matching rule decides ALLOW or DENY. When no rule matches, the configured fallback is used. The default fallback is ALLOW so ordinary interactions are not silently restricted.

Profile activation and rule administration require the supplied `InteractionPermission` provider. The included deny-by-default provider grants neither management nor bypass.

## Java file inventory

- `BlockInteractions.java` — Original source preserved byte-for-byte, retaining its original package, enabled flag and record-management API.
- `DenyByDefaultInteractionPermission.java` — Denies both management and runtime bypass until an external provider is supplied.
- `InMemoryInteractionAuditLog.java` — Stores newest-first audit entries in a bounded, synchronized in-memory log.
- `InMemoryInteractionConfigStore.java` — Stores immutable interaction settings in process-local memory.
- `InMemoryInteractionStore.java` — Stores immutable policy snapshots in process-local memory.
- `InteractionAction.java` — Defines the supported right-click, left-click, open, toggle, item-on-block and generic interaction actions.
- `InteractionActor.java` — Stores normalized actor identity, display name and immutable externally supplied groups.
- `InteractionAdminService.java` — Gates rule registration, bulk replacement and removal through management permission.
- `InteractionAuditEntry.java` — Captures event, actor, target, action, decision, reason, matched rule and timestamp facts.
- `InteractionAuditExport.java` — Exports audit entries as CSV-style rows.
- `InteractionAuditLog.java` — Defines append, immutable snapshot and clear operations for audit storage.
- `InteractionAuditQueryService.java` — Exposes filtered history and statistics from the configured audit log.
- `InteractionAuditRetention.java` — Applies a positive maximum-entry limit and returns an immutable retained list.
- `InteractionConfig.java` — Thread-safe holder for the current immutable interaction settings.
- `InteractionConfigStore.java` — Defines settings load/save operations.
- `InteractionContext.java` — Combines event ID, timestamp, actor, target and action, and validates required facts.
- `InteractionController.java` — Provides a direct service entry point for already-normalized interaction contexts.
- `InteractionDecision.java` — Defines ALLOW and DENY policy outcomes.
- `InteractionDefaults.java` — Supplies enabled settings, audit of both outcomes, ALLOW fallback, history capacity and zero cooldown.
- `InteractionDiagnostics.java` — Reports missing settings/registry/permission dependencies and warns when enabled policy has no rules.
- `InteractionEvaluator.java` — Evaluates ordered rules using first-match-wins semantics and applies the configured fallback.
- `InteractionEventAdapter.java` — Converts neutral event DTOs into validated internal contexts.
- `InteractionEventBridge.java` — Connects event adaptation to the service; it does not register Forge hooks.
- `InteractionEventData.java` — Defines the framework-neutral event input, including actor, target, action and timestamp data.
- `InteractionEventOutcome.java` — Exposes the result and whether a future adapter should cancel vanilla handling.
- `InteractionHistoryQuery.java` — Filters audit history by optional actor, block, decision and action.
- `InteractionManagementFacade.java` — Combines permission-gated rule administration with read-only audit queries and statistics.
- `InteractionModule.java` — Composition root for rules, permissions, service, event bridge, profiles, requests, audit, persistence and snapshot restore.
- `InteractionOwnershipPolicy.java` — Compares supplied actor and target owner IDs; it does not resolve ownership itself.
- `InteractionPermission.java` — Defines management and runtime bypass permission checks.
- `InteractionPersistenceService.java` — Saves and restores module snapshots through the configured store boundary.
- `InteractionPolicyService.java` — Requires management permission before activating a stored profile through validated atomic rule replacement.
- `InteractionProfile.java` — Stores a named immutable collection of interaction rules.
- `InteractionProfileApplier.java` — Applies a profile only when its complete rule collection validates.
- `InteractionProfileManager.java` — Registers, retrieves, removes and lists named profiles.
- `InteractionProfileValidator.java` — Validates profile metadata and every contained rule.
- `InteractionRateLimiter.java` — Applies a per-actor/world/block/action cooldown and rejects timestamp rollback.
- `InteractionReason.java` — Defines machine-readable reasons for disabled policy, invalid context, bypass, rate limiting, rule matches and fallback.
- `InteractionRegion.java` — Defines a normalized cuboid region in a named world and tests target containment.
- `InteractionRegionRegistry.java` — Registers, retrieves, removes and lists named regions.
- `InteractionReportFormatter.java` — Formats aggregate statistics and individual audit entries into readable text.
- `InteractionRequest.java` — Stores a staff request with requester, block, action, reason and creation time.
- `InteractionRequestService.java` — Maintains pending requests and gates reviewer removal through management permission.
- `InteractionResult.java` — Carries the final decision, reason, matched rule ID and explanation.
- `InteractionRule.java` — Immutable rule containing identity, actor/group/world/dimension/block/region/action scope, priority, enabled state and decision.
- `InteractionRuleBuilder.java` — Provides fluent construction of immutable interaction rules.
- `InteractionRuleExplanation.java` — Produces a readable summary of rule identity, priority, action, decision and reason.
- `InteractionRuleFactory.java` — Creates common allow and deny rules for a specified action.
- `InteractionRuleImportService.java` — Validates an entire rule set before replacing the active registry.
- `InteractionRuleMatcher.java` — Checks every populated rule criterion conjunctively against a validated context.
- `InteractionRuleRegistry.java` — Validates unique rules, supports removal, atomically replaces complete rule sets and orders by priority then ID.
- `InteractionRuleSet.java` — Stores a named immutable collection of rules for import/export.
- `InteractionRuleSetValidator.java` — Validates rule-set identity, nested rules and duplicate rule IDs.
- `InteractionRuleValidation.java` — Returns immutable validation errors and a validity flag.
- `InteractionRuleValidator.java` — Checks rule identity, action, decision, non-blank optional criteria and meaningful scope.
- `InteractionService.java` — Coordinates enablement, bypass permission, cooldown, ordered evaluation, settings updates and outcome-specific audit logging.
- `InteractionSettings.java` — Stores enablement, audit switches, fallback, history limit and cooldown duration.
- `InteractionSnapshot.java` — Captures immutable settings, rules and audit history.
- `InteractionStatistics.java` — Aggregates allowed/denied outcomes and counts by action.
- `InteractionStatusService.java` — Produces a null-safe operational status and diagnostics summary.
- `InteractionStore.java` — Defines policy snapshot load/save operations.
- `InteractionTarget.java` — Stores world, dimension, block ID, coordinates, owner ID and region ID.

## Processing pipeline

1. A future adapter supplies `InteractionEventData`.
2. `InteractionEventAdapter` validates and creates an `InteractionContext`.
3. `InteractionService` checks module enablement and the externally supplied bypass permission.
4. The configured rate limiter checks repeated actor/world/block/action attempts.
5. `InteractionEvaluator` visits rules in deterministic priority order; `InteractionRuleMatcher` checks every populated criterion.
6. The first matching rule decides ALLOW or DENY. If none matches, the settings fallback applies.
7. Configured outcomes are written to bounded audit history.
8. Staff-facing services expose queries, statistics, reports, exports, profiles and permission-gated administration.
9. Snapshots can be saved/restored through the store abstraction. The included store is process-local.

## Example

```java
InteractionModule module = new InteractionModule(
    InteractionDefaults.settings(),
    new DenyByDefaultInteractionPermission());

InteractionRule rule = new InteractionRuleBuilder(
    "deny-chest-open", "Restrict chest opening")
    .block("minecraft:chest")
    .action(InteractionAction.OPEN)
    .decision(InteractionDecision.DENY)
    .priority(100)
    .reason("Chest access is restricted.")
    .build();

InteractionRuleValidation validation =
    module.getAdmin().register("staff-id", rule);
```

## Boundaries and verification

- The permission provider, actor groups, region IDs, owner IDs and event data are caller-supplied. The prototype does not resolve real staff ranks, ownership or region membership.
- The event adapter/bridge are neutral contracts; no concrete Forge/Minecraft event registration or Mixin is installed.
- Persistence is process-local; there is no durable file/database store.
- No GUI, keybind, Supabase, AlphaClient Core, `development`, AlphaLauncher or production rank/permission integration was added.
- Default no-match behavior is ALLOW.
- Compilation, automated tests, Java 8/Forge compatibility and in-game behavior remain unverified.
