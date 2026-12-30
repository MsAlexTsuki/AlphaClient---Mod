# ContainerInteractionAnalyzer — Container Interaction Analysis Prototype

**Location:** `Prototypes/anticheat-clientside/ContainerInteractionAnalyzer/`  
**Branch:** `mod-ideas`

## Source idea and purpose
The original source is a synchronized collector for caller-supplied container actions. Each action contains a timestamp, container type, action type and slot number. This prototype preserves that model and collector API, then adds filtering, validation, timeline selection and descriptive interaction statistics.

## Java file inventory
- **ContainerInteractionAnalyzer.java** — Preserves the original Action model, constructor, getters and synchronized add/getActions/clear collector API; adds an optional analysis entry point.
- **ContainerInteractionFilter.java** — Adds optional case-insensitive container/action filters, an optional slot filter and an inclusive timestamp range.
- **ContainerInteractionSettings.java** — Defines maximum input size, rapid-interval threshold and burst-window configuration with defaults.
- **ContainerInteractionValidationResult.java** — Stores immutable validation diagnostics and an explicit validity state.
- **ContainerInteractionValidator.java** — Checks missing settings or action lists, action-count limits, null records, negative timestamps, empty container/action labels and timestamp ordering.
- **ContainerInteractionStatistics.java** — Calculates recorded and selected action counts, unique container/action/slot counts, slot transitions, repeated-slot transitions, rapid intervals, bursts, largest burst, average interval and observed duration.
- **ContainerInteractionTimeline.java** — Provides an immutable list of actions selected by the filter.
- **ContainerInteractionAnalysis.java** — Combines validation, the filtered timeline and aggregate statistics.
- **ContainerInteractionAnalyzerEngine.java** — Validates the supplied records and builds a filtered timeline and statistics only for valid input.
- **ContainerInteractionService.java** — Provides the service entry point and coordinates the analysis engine.
- **ContainerInteractionReportFormatter.java** — Formats validation findings and interaction statistics into a readable text report.

## Analysis capabilities
- Filter by container type, action type, slot and inclusive timestamp range.
- Validate event ordering, timestamps, labels and configured input limits.
- Count unique container types, action types and slots.
- Count transitions between slots and repeated-slot transitions within the same container.
- Calculate average intervals, rapid intervals, activity bursts, largest burst and observed duration.
- Produce an immutable filtered timeline and a readable report.

## Example
```java
ContainerInteractionAnalyzer analyzer = new ContainerInteractionAnalyzer();
analyzer.add(new ContainerInteractionAnalyzer.Action(1000L, "CHEST", "PICKUP", 10));
analyzer.add(new ContainerInteractionAnalyzer.Action(1120L, "CHEST", "PICKUP", 11));
analyzer.add(new ContainerInteractionAnalyzer.Action(1250L, "CHEST", "QUICK_MOVE", 11));

ContainerInteractionAnalysis analysis = analyzer.analyze(
    ContainerInteractionFilter.all(),
    ContainerInteractionSettings.defaults());
String report = new ContainerInteractionReportFormatter().format(analysis);
```

## Interpretation and limits
Metrics describe the supplied action stream. Rapid intervals and bursts are descriptive signals only; legitimate inventory management, server latency, GUI behavior and different container layouts can produce similar patterns. The prototype does not set a cheat threshold or issue a cheat verdict. The burst-window setting is exposed for future window-specific analysis; the current statistics group consecutive rapid intervals using the rapid-interval threshold and do not apply a separate sliding-window burst calculation.

## Boundaries
- Actions are manually supplied. There is no Minecraft GUI/container event hook, inventory listener, packet interception or live slot capture.
- No container contents are read or modified. No click is simulated and no item is moved.
- No automatic punishment, staff alert, persistence, network service, Supabase or GUI is included.
- This is a standalone prototype and is not registered in AlphaClient Core or the `development` branch.

## Verification
The original source and repository paths were inspected. Repository write verification is performed after the commit. Compilation, automated tests, Java 8/Forge compatibility, detection accuracy, false-positive rates and in-game behavior have not been verified.
