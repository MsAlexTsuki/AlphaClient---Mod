# InvestigationDetectionRules — investigation rule-definition review

## Purpose
This standalone prototype expands the original local rule-definition collection. It stores and reviews caller-defined rule labels and response descriptions. It does **not** execute rules, observe Minecraft activity, detect cheating, or trigger staff actions.

## Preserved source API and behavior
The original package and public final class `InvestigationDetectionRules` are retained. The nested public final `Rule` type keeps its three-string constructor and `getName()`, `getSignal()`, and `getResponse()` getters. Constructor inputs are still trimmed; null strings still become empty strings. The collector retains synchronized `add`, `removeAt`, `getRules`, and `clear` methods. Null additions are ignored, removal returns false for invalid indexes, and retrieval returns an unmodifiable defensive list copy in insertion order. Duplicate rules remain allowed.

Two additive methods provide a stable `snapshot()` and a default `analyze()` review path. The default analysis does not alter collection semantics.

## Java files
- **InvestigationDetectionRules.java** — Preserves the original class, nested Rule model, constructor/getters and four collector methods. Adds snapshot and analysis entry points.
- **InvestigationRuleSnapshot.java** — Creates an immutable defensive copy while retaining insertion order.
- **InvestigationRuleSettings.java** — Defines an analysis-only maximum rule count (10,000 by default); it does not cap collection.
- **InvestigationRuleValidation.java** — Holds immutable validity state and diagnostic messages.
- **InvestigationRuleValidator.java** — Checks missing inputs, invalid limits, excessive snapshot size and null entries in externally constructed snapshots. Empty rule fields remain valid because the original constructor permits them.
- **InvestigationRuleStatistics.java** — Stores total count, blank-field counts, exact duplicate count and insertion-ordered frequency maps for names, signals and responses.
- **InvestigationRuleAnalysisResult.java** — Combines validation with optional descriptive statistics.
- **InvestigationRuleAnalysisEngine.java** — Calculates label frequencies and repeated exact triples without executing the definitions or changing source order.
- **InvestigationRuleAnalysisService.java** — Coordinates validation and analysis with default or injected dependencies.
- **InvestigationRuleQuery.java** — Defines optional exact-match name, signal and response filters.
- **InvestigationRuleFilter.java** — Applies the query and returns an unmodifiable selected list without mutating the snapshot.
- **InvestigationRuleReportFormatter.java** — Produces readable validation and statistics output, explicitly distinguishing stored definitions from executed detection rules.

## Example
```java
InvestigationDetectionRules rules = new InvestigationDetectionRules();
rules.add(new InvestigationDetectionRules.Rule(
    "Movement review", "caller supplied movement signal", "manual staff review"));
InvestigationRuleAnalysisResult result = rules.analyze();
String report = new InvestigationRuleReportFormatter().format(result);
```

## Boundaries and verification
The source defines only three text fields per rule. It does not define a rule language, operators, thresholds, event sources, player identity, evaluation semantics, confidence, or enforcement. The prototype does not invent these. No Minecraft/Forge hooks, packet interception, persistence, networking, Supabase, GUI/HUD, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank or permission integration was added.

Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.
