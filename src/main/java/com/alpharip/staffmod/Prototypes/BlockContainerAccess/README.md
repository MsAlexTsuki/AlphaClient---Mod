# BlockContainerAccess — CoreGuard Container Access Prototype

## Purpose
A standalone rule-driven policy system for deciding whether a player may open, view, insert into, extract from, interact with, configure, or break a container. Rules can target player IDs, caller-supplied groups and roles, container types, worlds, dimensions, named regions, and ownership.

This is a policy prototype, not a production Forge event hook. It does not inspect Minecraft inventories or change container contents.

## Java files
- `BlockContainerAccess.java` — Exact unchanged copy of the original public class and record API.
- `ContainerAccessAction.java` — Enumerates OPEN, VIEW, INSERT, EXTRACT, INTERACT, CONFIGURE, and BREAK.
- `ContainerAccessAdminService.java` — Permission-gated rule registration and removal.
- `ContainerAccessAuditEntry.java` — Structured record of actor, container, coordinates, action, result, reason, and rule.
- `ContainerAccessAuditLog.java` — Append, snapshot, and clear contract for access history.
- `ContainerAccessContext.java` — Combines subject, target, action, timestamp, and server tick with structural validation.
- `ContainerAccessDecision.java` — Defines ALLOW, DENY, and evaluator-only ABSTAIN.
- `ContainerAccessDefaults.java` — Opt-in sample restrictions, not auto-registered.
- `ContainerAccessDiagnostics.java` — Policy state and rule, audit, and region counts.
- `ContainerAccessEvaluation.java` — Resolved decision, reason, matched rule ID, and explanation.
- `ContainerAccessEvaluator.java` — First-match-wins evaluation with a configurable fallback.
- `ContainerAccessEventAdapter.java` — Contract for converting a game event and cancelling it.
- `ContainerAccessEventBridge.java` — Connects an approved adapter to policy evaluation and denial cancellation.
- `ContainerAccessHistoryQuery.java` — Filters history by actor, container, action, decision, and time range.
- `ContainerAccessModule.java` — Composition root wiring the complete local prototype.
- `ContainerAccessPermission.java` — Separate rule-management and bypass authorization boundary.
- `ContainerAccessPersistenceService.java` — Save/load/clear orchestration through the store interface.
- `ContainerAccessPolicy.java` — Global enablement, fallback decision, audit switch, and history limit.
- `ContainerAccessProfile.java` — Named reusable collection of access rules.
- `ContainerAccessProfileManager.java` — Profile registration, lookup, listing, and removal.
- `ContainerAccessRateLimiter.java` — Optional per-actor/container/action minimum-interval guard.
- `ContainerAccessReason.java` — Stable decision reason codes for invalid input, disabled policy, bypass, rule, and fallback.
- `ContainerAccessRegion.java` — World- and dimension-bound cuboid containment model.
- `ContainerAccessRegionRegistry.java` — Registers, removes, lists, and resolves named cuboid regions.
`ContainerAccessReportFormatter.java` — Formats policy and rule information into a readable report and safely skips null rule entries.
- `ContainerAccessRequest.java` — Manual request for a specific container action.
- `ContainerAccessRequestService.java` — Unique request tracking and one-way pending-to-final state transitions.
- `ContainerAccessRequestStatus.java` — Pending, approved, and rejected request states.
- `ContainerAccessResult.java` — Combines the evaluation and optional audit record.
- `ContainerAccessRule.java` — Immutable prioritized access rule and all supported matching criteria.
- `ContainerAccessRuleBuilder.java` — Fluent construction API for rule scope and decision metadata.
- `ContainerAccessRuleMatcher.java` — Applies populated criteria conjunctively and group/role alternatives disjunctively.
- `ContainerAccessRuleRegistry.java` — Thread-safe registration, replacement, removal, duplicate protection, and deterministic priority ordering.
- `ContainerAccessRuleValidation.java` — Immutable rule validation result and error list.
- `ContainerAccessRuleValidator.java` — Rejects incomplete, ambiguous, or unrestricted rules.
- `ContainerAccessService.java` — Coordinates bypass, evaluation, auditing, snapshots, restoration, and statistics.
- `ContainerAccessSnapshot.java` — Captures policy, rules, audit records, and sequence state.
- `ContainerAccessStatistics.java` — Aggregates allowed/denied totals and counts per action.
- `ContainerAccessStore.java` — Replaceable snapshot storage contract.
- `ContainerAccessSubject.java` — Immutable actor identity and externally supplied groups and roles.
- `ContainerAccessTarget.java` — Immutable container identity, type, world, dimension, coordinates, owner, and region.
- `DenyByDefaultContainerAccessPermission.java` — Safe default that grants no management or bypass permissions.
- `InMemoryContainerAccessAuditLog.java` — Synchronized bounded process-local audit history.
- `InMemoryContainerAccessStore.java` — Process-local snapshot store; not durable across restarts.

## Decision flow
1. A trusted game adapter converts a container event into ContainerAccessContext.
2. The service validates actor, target, and action.
3. A trusted permission provider may grant explicit bypass; the default provider grants none.
4. Enabled rules are evaluated in descending priority; equal priorities are ordered by rule ID.
5. The first matching rule returns ALLOW or DENY. With no match, the configured fallback is used. Default fallback is ALLOW to avoid silently changing existing gameplay.
6. If auditing is enabled, the result is appended to bounded in-memory history.
7. The event bridge asks the adapter to cancel denied events.
8. Rule administration is permission-gated.

## Matching semantics
- All populated criteria in a rule must match.
- Player IDs, groups, and roles are alternatives within their respective sets.
- Empty criteria are wildcards, but validation rejects a rule with no scope criteria.
- Owner-only compares the actor ID with the target owner ID.
- First matching rule wins. Sample rules are opt-in and are not registered automatically.

## Example
```java
ContainerAccessModule module =
    new ContainerAccessModule(new DenyByDefaultContainerAccessPermission());
ContainerAccessRule rule = new ContainerAccessRuleBuilder()
    .id("private-chest-open")
    .priority(100)
    .decision(ContainerAccessDecision.DENY)
    .action(ContainerAccessAction.OPEN)
    .type("minecraft:chest")
    .ownerOnly(true)
    .message("This chest is private.")
    .build();
ContainerAccessRuleValidation validation =
    module.getAdmin().register("operator-id", rule);
```

Registration remains denied until a real permission adapter authorizes the actor. For server enforcement, actor identity, ownership, groups, roles, region, and container metadata must come from trusted server-side facts, not client-supplied values.

## Related existing modules
- StaffContainerInspector displays container name, slot counts, and coordinates in a staff HUD; it is not access control.
- ContainerInteractionAnalyzer records caller-supplied actions for analysis.
- ContainerTimingAnalyzer analyzes caller-supplied timing samples.
- This prototype is separate from those inspection and analytics modules; they are not merged or modified.

## Boundaries and verification
- BlockContainerAccess.java is preserved byte-for-byte, including its original package and public API.
- No concrete Minecraft/Forge event adapter, event registration, Mixin, GUI, keybind, inventory inspection, server-authoritative ownership/group provider, or durable disk storage is included.
- The event adapter and bridge are contracts until a trusted integration implements and registers them.
- In-memory storage and audit history are lost when the process ends.
- Manual requests track request states only; decisions require the same explicit management permission boundary and do not automatically grant access or create a rule.
- The rate limiter is an independent utility and is not automatically applied by the evaluator.
- No Supabase, network calls, AlphaClient Core, development branch, Alpha Launcher, rank changes, or permission-system changes are included.
- Compilation and automated tests have not been performed. Java 8 / Forge 1.8.9 compatibility and in-game behavior remain unverified.
