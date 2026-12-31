# BlockBreaking — CoreGuard block-breaking restriction prototype

## Scope
A standalone policy prototype for controlling block-breaking attempts. It includes event-context modeling, prioritized rule evaluation, allow/block outcomes, region modeling, rate limiting, permission boundaries, audit history, filtering, statistics, profiles, snapshots, persistence abstraction, diagnostics, and an event bridge.

## Java files
- **BlockBreaking.java** — Preserves the original source byte-for-byte, including its original package and public API.
- **BlockBreakContext.java** — Immutable player, world, block, tool, dimension, coordinate, and event facts.
- **BlockBreakDecision.java** — Explicit ALLOW/BLOCK outcome.
- **BlockBreakReason.java** — Structured reason for a decision.
- **BlockBreakRule.java** — Contract for enabled, prioritized block-break rules.
- **BlockBreakRuleType.java** — Categories for player, block, tool, world, dimension, region, coordinate, rate, and custom rules.
- **BlockBreakRestriction.java** — Immutable rule with player/block/tool/world/dimension and Y-range filters.
- **BlockBreakRuleBuilder.java** — Fluent construction of restriction rules.
- **BlockBreakRuleValidation.java** — Validation outcome and errors.
- **BlockBreakRuleValidator.java** — Validates rule ID, decision, and reason.
- **BlockBreakRuleRegistry.java** — Thread-safe rule registration, removal, duplicate protection, and priority ordering.
- **BlockBreakSettings.java** — Global enablement, default decision, audit flags, and history limit.
- **BlockBreakResult.java** — Decision, reason, matched rule, explanation, and optional record.
- **BlockBreakRecord.java** — Structured audit record with player, block, tool, world, coordinates, and decision.
- **BlockBreakHistory.java** — Synchronized bounded history.
- **BlockBreakEvaluator.java** — Evaluates protected-region context and prioritized rules.
- **BlockBreakService.java** — Coordinates evaluation and audit recording.
- **BlockBreakPermission.java** — Management and bypass permission contract.
- **DefaultBlockBreakPermission.java** — Deny-by-default permission adapter.
- **BlockBreakAdminService.java** — Permission-gated rule administration.
- **BlockBreakEventAdapter.java** — Game-event translation and cancellation contract.
- **BlockBreakEventBridge.java** — Runs policy for incoming event objects and requests cancellation for BLOCK.
- **BlockBreakSnapshot.java** — Immutable configuration/rule/history snapshot.
- **BlockBreakStore.java** — Persistence boundary.
- **InMemoryBlockBreakStore.java** — Process-local snapshot storage.
- **BlockBreakPersistenceService.java** — Snapshot save/load orchestration.
- **BlockBreakStatistics.java** — Allowed/blocked totals and counts grouped by block identifier.
- **BlockBreakHistoryQuery.java** — Filters history by player, block, and decision.
- **BlockBreakReportFormatter.java** — Readable configuration and audit report.
- **BlockBreakRateLimiter.java** — Optional per-player minimum-interval limiter.
- **BlockBreakRegion.java** — Axis-aligned world region with coordinate containment checks.
- **BlockBreakRegionRegistry.java** — Manages named protected regions.
- **BlockBreakProfile.java** — Named reusable set of rules.
- **BlockBreakProfileManager.java** — Profile registration, lookup, and removal.
- **BlockBreakDiagnostics.java** — Reports service state and counts.
- **BlockBreakDefaults.java** — Opt-in example deny-all and height-based restrictions.
- **BlockBreakModule.java** — Composition root wiring service, profiles, regions, persistence, reports, and admin service.

## End-to-end flow
1. A concrete game adapter translates a block-break event into BlockBreakContext.
2. BlockBreakEventBridge submits the context to BlockBreakService.
3. BlockBreakEvaluator checks the supplied protected-region flag, then enabled rules ordered by descending priority.
4. The first matching rule decides ALLOW or BLOCK; otherwise the configured default applies.
5. The event bridge asks the adapter to cancel a blocked event.
6. BlockBreakService writes configured audit records into bounded history.
7. History can be filtered, summarized, reported, and captured in snapshots.
8. Profiles, region registries, rate limiter, permission checks, and persistence interfaces provide extension points for full game integration.

## Example
```java
BlockBreakModule module = new BlockBreakModule();
module.service().registry().add(BlockBreakDefaults.denyAll());
BlockBreakContext context = new BlockBreakContext(
    "player-1", "world", "minecraft:stone", "minecraft:diamond_pickaxe",
    "overworld", 12, 64, -8, System.currentTimeMillis(), true, false, false);
BlockBreakResult result = module.service().evaluate(context);
if (result.isBlocked()) {
    // The concrete game adapter cancels the corresponding Forge event.
}
String report = module.reports().format(module.service());
```

## Existing neighboring prototypes
The repository already contains BlockBreakAnalyzer, Block Break Ring, and block-break timing prototypes. This BlockBreaking prototype has a distinct CoreGuard restriction purpose: policy decisions and event cancellation contracts. It does not duplicate timing analysis, progress-ring rendering, or anticheat analysis.

## Integration boundaries
The event adapter and bridge are present as contracts, but no concrete Minecraft 1.8.9/Forge event adapter or event registration is supplied. Therefore actual in-game block cancellation is not connected. Region membership must be supplied by integration or represented in the context. The rate limiter is an optional component and is not automatically applied by the evaluator. Permission provider is deny-by-default. Persistence is process-local. No server-authoritative enforcement, AlphaPerms/rank mapping, GUI/HUD, Supabase, or AlphaClient Core integration is claimed. Compilation and automated tests have not been performed; Java 8 compatibility and runtime behavior remain unverified.
