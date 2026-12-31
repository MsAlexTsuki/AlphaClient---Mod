# CombatAwareDetection — Combat Context Prototype

**Location:** `Prototypes/anticheat-clientside/CombatAwareDetection/`  
**Branch:** `mod-ideas`

## Purpose
The original idea stores arbitrary combat-context attributes supplied by a caller. This prototype preserves that map API and adds an optional generic rule-evaluation layer. It does not collect combat data itself and does not determine whether a player is cheating.

## Java file inventory
- **CombatAwareDetection.java** — Preserves the original put/get/snapshot/clear map API and adds optional rule evaluation.
- **CombatContext.java** — Provides an immutable normalized context map.
- **CombatContextBuilder.java** — Builds contexts through fluent insertion and removal.
- **CombatContextSnapshot.java** — Pairs an immutable context with a caller-provided timestamp.
- **CombatContextOperator.java** — Defines existence, string and numeric comparison operators.
- **CombatContextRule.java** — Defines a named comparison against one context key.
- **CombatContextMatch.java** — Stores the outcome and diagnostic for one rule.
- **CombatContextEvaluator.java** — Evaluates one rule against a supplied context.
- **CombatContextResult.java** — Aggregates immutable rule outcomes and match counts.
- **CombatContextService.java** — Coordinates evaluation of a supplied rule list.
- **CombatContextReportFormatter.java** — Formats outcomes and states that they are not cheat verdicts.

## Example
```java
CombatAwareDetection detector = new CombatAwareDetection();
detector.put("combat_mode", "sword");
detector.put("target_distance", "3.2");
List<CombatContextRule> rules = Arrays.asList(
    new CombatContextRule("mode-present", "combat_mode", CombatContextOperator.EXISTS, null),
    new CombatContextRule("near-target", "target_distance", CombatContextOperator.NUMBER_LESS_THAN, "4.0")
);
CombatContextResult result = detector.evaluate(rules);
String report = new CombatContextReportFormatter().format(result);
```

## Boundaries
- Context values are caller-supplied. No live Minecraft combat events, entity state, packet stream or telemetry are collected.
- Rules perform generic field comparisons only. A match is not evidence of cheating and does not create alerts, punishments or staff actions.
- Snapshots and evaluations are in-memory; no persistence, networking, Supabase, GUI or production registration.
- No changes to AlphaClient development, AlphaLauncher, ranks or permissions.

## Verification
Compilation, automated tests, Java 8/Forge compatibility, detection accuracy and in-game behavior have not been verified.
