# BlockItemUse — CoreGuard Item Use Policy Prototype

## Purpose

Expanded the original record-only CoreGuard item-use foundation into a standalone rule-driven policy prototype. The original `BlockItemUse.java` is preserved byte-for-byte in its original package. Supporting implementation classes use `com.alpharip.staffmod.prototypes.blockitemuse`.

This module evaluates whether an actor may use an item in a particular context. It is separate from item-drop restrictions, block-breaking restrictions, and cheat-detection analysis.

## Policy scope

Rules can match actor ID, externally supplied group, item registry ID/category, world, dimension, region, target ID/type, game mode, action, hand, use phase, and inclusive stack amount range. Every configured criterion must match. Rules are processed by descending priority and then rule ID; the first matching rule decides ALLOW or DENY. A configurable fallback applies when no rule matches.

Actions distinguish clicks, block activation, entity interaction/attack, eating, drinking, bow draw, and release. Main hand and off hand are separate criteria. START, CONTINUE, COMPLETE, and CANCEL phases represent multi-stage use operations.

## Java file inventory

- `BlockItemUse.java` — Original source preserved byte-for-byte, including its original package and enable/record API.
- `DenyByDefaultUsePermission.java` — Denies management and bypass unless an external provider is supplied.
- `InMemoryUseAuditLog.java` — Provides bounded synchronized in-memory audit history.
- `InMemoryUseConfigStore.java` — Provides process-local configuration storage.
- `InMemoryUseStore.java` — Provides process-local snapshot storage.
- `UseAction.java` — Defines item-use and interaction actions.
- `UseActionClassifier.java` — Maps basic runtime observations to normalized actions.
- `UseActor.java` — Stores actor identity, external groups, display name, and game mode.
- `UseAdminService.java` — Permission-gates rule creation and removal.
- `UseAuditEntry.java` — Captures an item-use decision and event context for audit.
- `UseAuditExport.java` — Exports audit entries as CSV-style records.
- `UseAuditLog.java` — Defines audit history storage operations.
- `UseAuditQueryService.java` — Exposes history queries and aggregate statistics.
- `UseAuditRetention.java` — Filters audit records by retention cutoff.
- `UseConfig.java` — Holds the current validated settings reference.
- `UseConfigStore.java` — Defines a settings persistence contract.
- `UseContext.java` — Combines event details into a validated policy context.
- `UseContextValidator.java` — Provides detailed context validation errors.
- `UseController.java` — Provides a narrow entry point for normalized contexts.
- `UseCooldownKey.java` — Creates stable actor/item/action/hand cooldown keys.
- `UseCooldownRegistry.java` — Tracks cooldown timestamps independently.
- `UseDecision.java` — Defines policy outcomes.
- `UseDefaults.java` — Provides default settings with ALLOW fallback and bounded audit history.
- `UseDiagnostics.java` — Reports missing dependencies and fallback risks.
- `UseEvaluator.java` — Evaluates rules in deterministic priority order.
- `UseEventAdapter.java` — Converts event data into normalized policy context.
- `UseEventBridge.java` — Bridges normalized event data to policy evaluation.
- `UseEventData.java` — Defines runtime-neutral input data for item-use event adapters.
- `UseEventOutcome.java` — Exposes the policy result and future vanilla cancellation recommendation.
- `UseGameMode.java` — Defines game-mode criteria.
- `UseHand.java` — Distinguishes main-hand and off-hand use.
- `UseHistoryQuery.java` — Filters audit history by actor, item, decision, and action.
- `UseItem.java` — Captures item ID, category, stack count, metadata, durability, and state.
- `UseItemCategory.java` — Defines reusable item categories.
- `UseItemStatePolicy.java` — Validates reusable item-state conditions.
- `UseManagementFacade.java` — Combines permission-gated administration and audit queries.
- `UseModule.java` — Composition root wiring settings, rules, evaluator, audit, service, and event bridge.
- `UseModuleDiagnostics.java` — Provides diagnostics for the assembled module.
- `UsePermission.java` — Defines management and runtime bypass permission checks.
- `UsePersistenceService.java` — Coordinates snapshots and rule restoration.
- `UsePhase.java` — Models phases of multi-stage item use.
- `UseProfile.java` — Stores a named immutable rule collection.
- `UseProfileApplier.java` — Replaces active rules with a selected profile.
- `UseProfileManager.java` — Manages named policy profiles.
- `UseProfileService.java` — Validates profiles before activation.
- `UseProfileValidator.java` — Validates profile identity, nested rules, and duplicate IDs.
- `UseRateLimiter.java` — Limits repeated item-use attempts per actor, item, action, and hand.
- `UseReason.java` — Defines machine-readable decision reasons.
- `UseReportFormatter.java` — Formats staff-readable reports and audit entries.
- `UseRequest.java` — Represents a pending item-use policy request.
- `UseRequestService.java` — Tracks requests and permission-gates staff removal.
- `UseResult.java` — Carries policy decision, reason, matched rule, and explanation.
- `UseRule.java` — Immutable rule model covering actor, item, target, action, hand, phase, location, and amount.
- `UseRuleBuilder.java` — Readable fluent builder for immutable item-use rules, covering every supported actor, item, target, action, hand, phase, amount, priority, and decision field.
- `UseRuleConflictResolver.java` — Resolves conflicts using priority and rule ID ordering.
- `UseRuleExplanation.java` — Creates readable explanations of configured rules.
- `UseRuleFactory.java` — Creates common deny-item, deny-action, and allow-item rules.
- `UseRuleImportService.java` — Validates the registry dependency and applies a rule set only after full validation.
- `UseRuleMatcher.java` — Evaluates each populated criterion explicitly and conjunctively, including amount bounds.
- `UseRuleRegistry.java` — Validates, stores, replaces, and priority-sorts rules.
- `UseRuleSet.java` — Stores an immutable named rule collection and validates its required constructor inputs.
- `UseRuleSetValidator.java` — Validates complete rule sets before import.
- `UseRuleValidation.java` — Immutable rule validation result that rejects a null error collection.
- `UseRuleValidator.java` — Validates rule identity, decision, amount bounds, and match criteria.
- `UseService.java` — Coordinates module state, bypass, rate limiting, evaluation, and auditing.
- `UseSettings.java` — Stores validated enablement, audit, fallback, history, and cooldown settings.
- `UseSnapshot.java` — Captures immutable settings, rules, and audit history.
- `UseStatistics.java` — Aggregates allow/deny totals and counts by item and action.
- `UseStatusService.java` — Provides a null-safe operational status summary and diagnostics.
- `UseStore.java` — Defines snapshot persistence boundary.
- `UseTarget.java` — Captures target and location context.
- `UseTargetPolicy.java` — Provides explicit optional target type and identifier matching.
- `UseTargetType.java` — Classifies the item-use target.

## Processing pipeline

1. A future Minecraft/Forge adapter supplies `UseEventData` with actor, item, target, location, action, hand, and phase details.
2. `UseEventAdapter` normalizes the event into a `UseContext`.
3. `UseService` checks module enablement, external bypass permission, and rate limiting.
4. `UseEvaluator` visits rules in deterministic priority order; `UseRuleMatcher` checks all configured criteria.
5. The first matching rule returns ALLOW or DENY. If none matches, the configured fallback is used.
6. Configured outcomes are written to bounded in-memory audit history.
7. Admin, profile, query, report, export, diagnostic, and snapshot services expose management functionality.
8. `UseEventOutcome` indicates whether a future runtime adapter should cancel vanilla handling.

## Example

```java
UseModule module = new UseModule(UseDefaults.settings(), new DenyByDefaultUsePermission());
UseRule rule = new UseRuleBuilder("deny-ender-pearl", "Restrict ender pearl use")
    .item("minecraft:ender_pearl").decision(UseDecision.DENY).priority(100)
    .reason("Ender pearl use is restricted here").build();
UseRuleValidation validation = module.getRules().register(rule);
if (!validation.isValid()) throw new IllegalArgumentException(validation.getErrors().toString());
```

This registers an in-memory policy rule only. A trusted runtime adapter must supply real item-use events and apply the cancellation decision at the correct event phase.

## Boundaries and verification

- No Forge event registration, Mixin, Minecraft item/player/target adapter, GUI, keybind, or automatic lifecycle hookup is installed.
- Event DTOs, adapters, bridges, and cancellation outcomes are integration contracts, not live game hooks.
- Group membership, permissions, game mode, region, target identity, item state, and action classification must be supplied by trusted runtime adapters.
- The default permission provider grants neither management nor bypass. Default no-match behavior is ALLOW; production enforcement requires explicit rule configuration.
- Stores are in-memory only. No durable storage, Supabase, AlphaClient Core, `development`, or AlphaLauncher integration is included.
- Compilation, automated tests, Java 8/Forge compatibility, actual vanilla interaction cancellation, and in-game behavior have not been verified.
