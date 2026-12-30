# CombatPatternAnalyzer — Combat Event Pattern Prototype

**Location:** `Prototypes/anticheat-clientside/CombatPatternAnalyzer/`  
**Branch:** `mod-ideas`

## Source idea and purpose
The original class stores manually supplied combat event labels and timestamps for later review. This prototype preserves its public event model and collector methods, then adds a caller-defined pattern-analysis pipeline. It does not collect live combat activity or contain predefined cheat signatures.

## Java file inventory
- **CombatPatternAnalyzer.java** — Preserves the original Event constructor and add/getEvents/clear collector API; adds an analysis entry point.
- **CombatPatternStep.java** — Defines one required event type and an optional case-insensitive detail substring.
- **CombatPatternMode.java** — Defines contiguous ordered, ordered-with-gaps and unordered matching modes.
- **CombatPatternDefinition.java** — Stores a named pattern, description, mode and immutable step list.
- **CombatPatternSettings.java** — Defines event/pattern count limits and maximum timing bounds, with default settings.
- **CombatPatternValidationResult.java** — Carries immutable validation diagnostics and an explicit validity flag.
- **CombatPatternValidator.java** — Checks missing inputs, size limits, null records, negative timestamps, empty types, event ordering, duplicate IDs, missing modes and invalid steps.
- **CombatPatternMatch.java** — Stores each pattern outcome, supporting event indexes, time bounds and diagnostic.
- **CombatPatternMatcher.java** — Matches supplied events using the selected sequence mode and configured total-duration limit.
- **CombatPatternStatistics.java** — Summarizes event/pattern counts, matched/unmatched totals and observed time span.
- **CombatPatternAnalysis.java** — Combines validation, per-pattern outcomes and aggregate statistics.
- **CombatPatternService.java** — Coordinates validation and runs matching only when all input is valid.
- **CombatPatternReportFormatter.java** — Formats validation findings, matched event references and summary statistics.

## Matching modes
- **ORDERED_CONTIGUOUS:** all steps must match adjacent event records in the configured order.
- **ORDERED_WITH_GAPS:** all steps must match in order; unrelated events may occur between them.
- **UNORDERED:** all required steps must be present in any order, using distinct event records.

All modes enforce the configured maximum total duration. Pattern definitions specify event types and may optionally require a detail substring. Matching is case-insensitive for event types and detail substrings.

## Example
```java
CombatPatternAnalyzer analyzer = new CombatPatternAnalyzer();
analyzer.add(new CombatPatternAnalyzer.Event(1000L, "ATTACK", "target=player-7"));
analyzer.add(new CombatPatternAnalyzer.Event(1180L, "HIT", "target=player-7"));
List<CombatPatternStep> steps = Arrays.asList(
    new CombatPatternStep("ATTACK", "target=player-7"),
    new CombatPatternStep("HIT", "target=player-7"));
CombatPatternDefinition definition = new CombatPatternDefinition(
    "attack-hit", "Attack followed by hit", CombatPatternMode.ORDERED_WITH_GAPS, steps);
CombatPatternAnalysis analysis = analyzer.analyze(
    Collections.singletonList(definition), CombatPatternSettings.defaults());
String report = new CombatPatternReportFormatter().format(analysis);
```

## Validation and limits
The validator checks missing inputs, event and pattern limits, negative timestamps, empty event types, event ordering, null pattern definitions, duplicate/empty pattern IDs, missing modes and invalid/empty steps. The service does not run matching if validation fails. Defaults are 10,000 events, 100 patterns and a 10,000 ms maximum total match duration. A maximum-gap setting is exposed for future per-step gap enforcement; current matching enforces total duration only.

## Boundaries
- Every event is manually supplied by the caller. There is no live Minecraft combat event hook, packet listener, entity tracking or telemetry capture.
- Pattern definitions are caller-provided generic sequences, not built-in cheat signatures. A match is only a descriptive correlation of labels and timestamps, not proof of cheating.
- No confidence score, automatic ban, punishment, staff alert, persistence, network service, Supabase or GUI is included.
- This is a standalone prototype and is not registered in AlphaClient Core or the development branch.

## Verification
Repository paths and source conversion are checked. Compilation, automated tests, Java 8/Forge compatibility, algorithmic edge cases and in-game behavior have not been verified.
