# BlockAttacks — CoreGuard attack restriction prototype

## Goal
This prototype expands the original BlockAttacks idea into a complete, standalone attack-policy pipeline: context modeling, configurable rules, priority evaluation, explicit allow/block decisions, permissions boundary, event bridge, bounded audit history, filtering, statistics, snapshots, persistence boundary, profiles, diagnostics, and report output.

## Java files
- **BlockAttacks.java** — Original source preserved byte-for-byte, including package and public API.\n- **AttackType.java** — Enumerates supported attack categories.\n- **AttackContext.java** — Immutable attacker, target, world, source, type, player flags, and timestamp.\n- **AttackDecision.java** — Allow/block result.\n- **AttackBlockReason.java** — Machine-readable decision reason.\n- **AttackRestrictionRule.java** — Rule contract.\n- **AttackRule.java** — Immutable filterable allow/block rule.\n- **AttackRuleBuilder.java** — Fluent rule construction.\n- **AttackRuleValidation.java** — Validation errors.\n- **AttackRuleValidator.java** — Checks rule identity, decision, and reason.\n- **AttackRestrictionRegistry.java** — Thread-safe registry ordered by descending priority.\n- **AttackRestrictionSettings.java** — Global enablement, default decision, audit toggles, and history cap.\n- **AttackRestrictionRecord.java** — Structured decision audit record.\n- **AttackRestrictionHistory.java** — Bounded synchronized history.\n- **AttackRestrictionResult.java** — Complete decision response.\n- **AttackRestrictionEvaluator.java** — First-match-wins rule evaluation and default behavior.\n- **AttackRestrictionService.java** — Coordinates evaluation, history, and snapshots.\n- **AttackRestrictionSnapshot.java** — Immutable rules/settings/history snapshot.\n- **AttackRestrictionStore.java** — Persistence contract.\n- **InMemoryAttackRestrictionStore.java** — Process-local snapshot storage.\n- **AttackRestrictionPersistenceService.java** — Storage orchestration.\n- **AttackRestrictionStatistics.java** — Allowed/blocked totals grouped by attack type.\n- **AttackRestrictionQuery.java** — History query filters.\n- **AttackRestrictionHistoryQuery.java** — Filters records by decision, type, and participant.\n- **AttackRestrictionReportFormatter.java** — Human-readable audit report.\n- **AttackPermission.java** — Management and bypass permission contract.\n- **DefaultAttackPermission.java** — Deny-by-default permission implementation.\n- **AttackRestrictionAdminService.java** — Permission-gated rule administration.\n- **AttackEventAdapter.java** — Game-event translation and cancellation contract.\n- **AttackEventBridge.java** — Connects an event adapter to the policy service.\n- **AttackCooldownTracker.java** — Optional per-attacker cooldown tracking.\n- **AttackRestrictionRuleSet.java** — Immutable grouped rules.\n- **AttackRestrictionProfile.java** — Named reusable rule profile.\n- **AttackRestrictionProfileManager.java** — Profile registration and retrieval.\n- **AttackRestrictionDiagnostics.java** — Runtime configuration diagnostics.\n- **AttackRestrictionDefaults.java** — Opt-in example rules; none installed automatically.\n- **AttackRestrictionModule.java** — Composition root wiring the prototype services.

## Processing flow
1. A game integration adapter converts an attack event into an immutable AttackContext.
2. AttackEventBridge submits it to AttackRestrictionService.
3. AttackRestrictionRegistry supplies enabled rules ordered by descending priority.
4. AttackRestrictionEvaluator applies first-match-wins semantics; if no rule matches, the configured default is used.
5. The bridge invokes adapter cancellation only for a BLOCK result.
6. The service records allowed/blocked outcomes according to settings and trims history to the configured cap.
7. History can be filtered, summarized, formatted, and snapshotted. An explicit store boundary supports later durable storage.

## Example
```java
AttackRestrictionModule module = new AttackRestrictionModule();
module.service().registry().register(AttackRestrictionDefaults.blockPlayerVsPlayer());
AttackContext attempt = new AttackContext("player-a", "player-b", "world", "sword",
    AttackType.MELEE, true, true, System.currentTimeMillis());
AttackRestrictionResult result = module.service().evaluate(attempt);
if (result.isBlocked()) {
    // The game adapter cancels the corresponding event.
}
String report = module.reports().format(module.service());
```

## Important integration boundary
The policy engine is functional with caller-supplied contexts. `AttackEventAdapter` and `AttackEventBridge` define the complete event integration contract, but this prototype does not contain a concrete Forge/Minecraft event adapter. A real adapter must be installed in the correct logical side and registered by the mod; server-authoritative enforcement cannot be guaranteed by client-only code. Permission checks require a real permission provider; the included default denies management and bypass. The in-memory store is not durable and profile management is process-local.

No production Forge hooks, actual game-event cancellation, server networking, rank mapping, AlphaPerms integration, persistent disk/database storage, Supabase, GUI/HUD, or AlphaClient Core integration is claimed. Compilation and automated tests have not been performed. Java 8 compatibility and runtime behavior remain unverified.
