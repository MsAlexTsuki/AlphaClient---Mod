# InventoryInteractionAnalyzer

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/InventoryInteractionAnalyzer/`  
**Branch:** `mod-ideas`

## Purpose

This standalone prototype expands the original caller-driven inventory interaction record collector into a validated analysis pipeline. It stores and examines records supplied by another component. It does not inspect the Minecraft inventory, observe clicks, read packets, modify slots, or decide that a player is cheating.

## Preserved source API and behavior

The original public final class remains `com.alpharip.staffmod.staffops.ideas.InventoryInteractionAnalyzer`. Its nested public `Action` class, four-argument constructor, and getters are preserved. The collector retains the original public methods `add(Action)`, `getActions()`, and `clear()`.

- An action stores timestamp milliseconds, action type, slot and item description.
- Null action types and item descriptions become empty strings; non-null values are trimmed.
- `add(null)` is ignored. Every non-null action is retained, including negative timestamps and slot values.
- `getActions()` returns an unmodifiable defensive list copy. Action instances themselves are immutable.
- `clear()` removes all stored actions.
- Synchronized access is retained. The new snapshot and analysis methods are additive.

## Java file inventory

- **InventoryInteractionAnalyzer.java** — Preserves the original final class, nested Action constructor/getters, null normalization, trimming, null-add rejection, insertion order, defensive unmodifiable list retrieval and clear behavior. Adds snapshot and default analysis entry points.
- **InventoryInteractionSnapshot.java** — Creates an immutable defensive list copy for stable analysis.
- **InventoryInteractionSettings.java** — Defines an analysis-only maximum action count, defaulting to 10,000; it does not limit recording.
- **InventoryInteractionValidation.java** — Carries immutable validation messages and a validity flag.
- **InventoryInteractionValidator.java** — Checks missing snapshot/settings, invalid limits, excessive snapshot size and null records in externally constructed snapshots. It does not reject negative timestamps or slots because the source collector accepted them.
- **InventoryInteractionStatistics.java** — Exposes total actions, distinct action types and slots, blank fields, timestamp-order regressions, adjacent duplicate records, first/last and minimum/maximum timestamps, and immutable type/slot frequency maps.
- **InventoryInteractionAnalysisResult.java** — Combines validation and optional statistics.
- **InventoryInteractionAnalysisEngine.java** — Calculates descriptive counts and timestamp observations in original insertion order; it does not reorder or mutate the source records.
- **InventoryInteractionAnalysisService.java** — Coordinates validation and analysis with default or injected dependencies.
- **InventoryInteractionQuery.java** — Defines optional exact action-type, slot and inclusive timestamp-range filters.
- **InventoryInteractionFilter.java** — Returns an immutable filtered list without modifying the source snapshot.
- **InventoryInteractionReportFormatter.java** — Formats validation diagnostics or descriptive statistics and explicitly states the absence of cheat verdicts.

## Example

```java
InventoryInteractionAnalyzer analyzer = new InventoryInteractionAnalyzer();
analyzer.add(new InventoryInteractionAnalyzer.Action(
        1000L, "click", 5, "diamond sword"));

InventoryInteractionSnapshot snapshot = analyzer.snapshot();
InventoryInteractionAnalysisResult result =
        new InventoryInteractionAnalysisService().analyze(snapshot);
String report = new InventoryInteractionReportFormatter().format(result);
```

## Interpretation and boundaries

Timestamps are treated as caller-supplied milliseconds because that is the original field name. No server tick alignment, expected slot range, action taxonomy, suspicious threshold, inventory state, packet semantics or cheat classification is defined. Repeated adjacent records are exact field-for-field repeats, not proof of automation. Out-of-order transitions are descriptive only.

No Forge event hooks, inventory GUI hooks, packet interception, live input capture, player identity, persistence, networking, Supabase, staff alerts, punishments, AlphaClient Core, `development`, Alpha Launcher, rank or permission integration was added.

## Verification status

Repository contents and source API were inspected. Compilation, automated tests, Java 8/Forge compatibility, live inventory event wiring, statistical edge cases and in-game behavior have not been verified.
