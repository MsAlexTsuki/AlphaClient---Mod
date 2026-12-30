# CombatPacketAnalyzer — Combat Packet Summary Prototype

**Location:** `Prototypes/anticheat-clientside/CombatPacketAnalyzer/`  
**Branch:** `mod-ideas`

## Source idea and purpose
The source idea stores caller-supplied summaries containing a timestamp, event type and target ID. This prototype preserves its public recording API and adds validation, time-window filtering, descriptive statistics and text reporting. It does not receive or intercept actual network packets.

## Java file inventory
- **CombatPacketAnalyzer.java** — Preserves the original nested event type and recordEvent/getEvents/clear API; adds optional analysis.
- **CombatPacketEvent.java** — Provides a separate immutable normalized event-summary model.
- **PacketEventValidator.java** — Checks missing lists, null records, negative timestamps, empty event types and timestamp ordering.
- **PacketValidationResult.java** — Carries immutable validation diagnostics and a validity flag.
- **PacketEventFilter.java** — Matches optional event-type and target identifiers.
- **PacketEventQuery.java** — Defines an inclusive timestamp window with an optional filter.
- **PacketEventStatistics.java** — Summarizes recorded/matched counts, unique event types/targets and observed time span.
- **PacketEventWindow.java** — Represents a bounded time-window selection of supplied events.
- **PacketEventAnalysis.java** — Combines validation, selected events and descriptive statistics.
- **PacketEventAnalyzer.java** — Validates and filters supplied event summaries without interpreting packet payloads.
- **PacketEventService.java** — Coordinates the analysis pipeline.
- **PacketEventReportFormatter.java** — Formats validation findings and descriptive statistics into readable text.

## Example
```java
CombatPacketAnalyzer analyzer = new CombatPacketAnalyzer();
analyzer.recordEvent(1000L, "ATTACK", "entity-12");
analyzer.recordEvent(1120L, "INTERACT", "entity-12");
PacketEventQuery query = new PacketEventQuery(900L, 1500L,
    new PacketEventFilter(null, "entity-12"));
PacketEventAnalysis result = analyzer.analyze(query);
String report = new PacketEventReportFormatter().format(result);
```

## Analysis behavior
- Validation checks negative timestamps, empty event types, null records and timestamp ordering.
- Queries use inclusive timestamp bounds and optional event-type/target filtering.
- Statistics describe counts, distinct event types and targets, and the observed timestamp span.
- Original event records remain caller-supplied summaries; no packet payload decoding or protocol assumptions are made.

## Boundaries
No live network interception, Minecraft/Forge packet listener, event registration, packet classification, cheat verdict, punishment, staff alert, persistence, Supabase or GUI is included. This is an analysis component only.

## Verification
Repository presence and source conversion are checked. Compilation, automated tests, Java 8/Forge compatibility, protocol correctness and in-game behavior have not been verified.
