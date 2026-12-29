# Alpha Combat Core Prototype

## Purpose

The original `AlphaCombatCore.java` provides a feature name and description, an enabled flag, configurable string options, a list of text records, case-insensitive text search and record clearing. It explicitly describes itself as a client-side foundation whose Minecraft event hooks, rendering and network integration are separate work.

This prototype preserves the original public facade and expands the local data model without inventing live combat measurements or game integration.

## Preserved API

- `isEnabled()` and `setEnabled(boolean)`
- `setOption(String, String)`, `getOption(String, String)`, and `getOptions()`
- `record(String)`, `getRecords()`, `searchRecords(String)`, and `clearRecords()`
- `FEATURE_NAME` and `DESCRIPTION` constants

## Java file inventory

- **AlphaCombatCore.java** — Compatibility facade preserving the original feature constants, enabled toggle, string options, record(), getRecords(), searchRecords() and clearRecords() methods.
- **CombatCoreSettings.java** — Thread-safe local enabled state and key/value preferences with defensive option-map snapshots.
- **CombatRecord.java** — Immutable caller-supplied text record with identifier, category, source label and timestamp.
- **CombatRecordStore.java** — Storage contract for adding, listing, clearing and counting combat records.
- **InMemoryCombatRecordStore.java** — Synchronized bounded in-memory record store with configurable capacity and defensive list snapshots.
- **CombatRecordValidator.java** — Rejects null and blank text records.
- **CombatRecordCategory.java** — Defines broad record categories for callers that choose to classify entries.
- **CombatRecordQuery.java** — Carries optional text, category, timestamp range and result-limit criteria.
- **CombatRecordFilter.java** — Filters supplied records by category, timestamp range, case-insensitive text and optional latest-result limit.
- **CombatStatistic.java** — Immutable named numeric metric with caller-defined unit and timestamp.
- **CombatStatisticValidator.java** — Validates non-empty metric names and finite numeric values.
- **CombatStatisticStore.java** — Storage contract for caller-supplied numeric metrics.
- **InMemoryCombatStatisticStore.java** — Synchronized process-local statistic store with defensive snapshots.
- **CombatStatisticSummary.java** — Immutable aggregate containing sample count, average, minimum and maximum for a name/unit group.
- **CombatStatisticAggregator.java** — Groups supplied metrics by name and unit and calculates descriptive summaries without interpreting their meaning.
- **CombatSession.java** — Immutable manually managed session metadata with start/end timestamps and a close operation.
- **CombatSessionManager.java** — Starts and stops caller-managed sessions and exposes defensive session-list snapshots.
- **CombatCoreEvent.java** — Timestamped local diagnostic event model.
- **CombatCoreEventLog.java** — Maintains a bounded in-memory diagnostic event list.
- **CombatCoreSnapshot.java** — Immutable combined snapshot of enabled state, options, records, metrics and sessions.
- **CombatCoreService.java** — Coordinates local settings, text records, caller-provided metrics, filtering, sessions, snapshots and diagnostic events.
- **CombatCoreFormatter.java** — Formats metric summaries and session metadata as plain text.

## Data flow

1. A caller configures the local enabled flag and string options.
2. A caller submits text records; blank values are rejected.
3. Accepted records are timestamped and stored in a bounded in-memory store.
4. Callers may submit named finite numeric metrics with caller-defined units.
5. The aggregator groups metrics by name and unit and calculates descriptive summaries.
6. Callers can filter records by text, category and timestamp range.
7. A caller may manually start and stop metadata-only combat sessions.
8. Snapshots and formatters expose the stored data; bounded diagnostic events record local operations.

## Interpretation and integration boundaries

- Numeric metric names and units are caller-defined. No metric is automatically collected or interpreted as CPS, reach, aim, hit rate or another gameplay measurement.
- No Minecraft combat events, player state, packets or input are read.
- No HUD, GUI, rendering or Forge event hooks are implemented.
- No anti-cheat detection, suspicion score, punishment or automated staff action is implemented.
- Stores are in-memory only; no file or database persistence is included.
- No network activity, Supabase, telemetry or production registration.
- No AlphaClient Core or `development` changes.
- No Alpha Launcher changes.
- No rank or permission changes.

## Verification status

The original source and repository structure were inspected. Prototype files and documentation were added to the `mod-ideas` branch. Compilation, automated tests, Forge compatibility and in-game behavior have not been verified.
