# ContextAwareDetection

**Location:** `Prototypes/anticheat-clientside/ContextAwareDetection/`  
**Branch:** `mod-ideas`

## Purpose
Expands the original context attribute map into a caller-driven rule evaluation pipeline. It accepts key/value attributes supplied by another component, creates an immutable snapshot, validates named rules, evaluates supported comparisons, and formats the outcomes. It does not collect Minecraft events or infer hidden context.

## Java file inventory
| File | Responsibility |
|---|---|
| `ContextAwareDetection.java` | Compatibility facade; preserves `put`, `get`, `snapshot`, and `clear`; synchronizes map access and adds evaluation. |
| `ContextSnapshot.java` | Immutable normalized copy of supplied attributes. |
| `ContextRuleOperator.java` | Existence, missing-key, string, and numeric operators. |
| `ContextRule.java` | Named rule definition with key, operator, description, and expected value. |
| `ContextRuleValidation.java` | Immutable validation issues and validity state. |
| `ContextRuleValidator.java` | Checks missing inputs, rule limits, null rules, empty/duplicate IDs, keys, operators, required values, and numeric expected values. |
| `ContextRuleResult.java` | One rule outcome, observed value, and diagnostic. |
| `ContextEvaluation.java` | Aggregate validation, results, matched/unmatched counts, and all-matched query. |
| `ContextRuleEvaluator.java` | Applies one comparison to an immutable context snapshot. |
| `ContextAwareDetectionService.java` | Coordinates validation and evaluation; invalid rule collections do not run. |
| `ContextReportFormatter.java` | Readable diagnostics with explicit non-verdict interpretation. |

## Supported operators
`EXISTS`, `MISSING`, `EQUALS`, `NOT_EQUALS`, `CONTAINS`, `STARTS_WITH`, `ENDS_WITH`, and numeric greater/less-than comparisons (inclusive and exclusive). String comparisons are case-sensitive. Numeric values are parsed as Java doubles.

## Example
```java
ContextAwareDetection context = new ContextAwareDetection();
context.put("ping", "85");
List<ContextRule> rules = Arrays.asList(new ContextRule("ping-limit", "Ping limit", "ping",
    ContextRuleOperator.NUMERIC_LESS_THAN_OR_EQUAL, "120"));
ContextEvaluation result = context.evaluate(rules);
String report = new ContextReportFormatter().format(result);
```

## Boundaries and verification
All attributes and rules are caller-supplied. No Minecraft/Forge listener, player/world/packet reader, calibrated cheat thresholds, confidence score, alert, punishment, persistence, network service, Supabase, GUI, or Core integration is included. Rule matches are not cheat verdicts. Compilation, automated tests, Java 8/Forge compatibility, concurrency stress, numeric edge cases, and in-game behavior have not been verified.
