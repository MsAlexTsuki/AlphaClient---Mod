# Automatic Session Journal — Prototype

## Purpose
A modular session journal based on the original idea's three public settings: `enabled`, `filter`, and `searchQuery`. The prototype exposes a caller-driven API for opening and closing sessions and recording events. It does not claim to observe Minecraft automatically.

## Included capabilities
- Compatibility facade preserving the original three public fields.
- Session start, event recording, and session end operations.
- Typed events for login/logout, server changes, kills/deaths, chat, staff actions, module events, notes, and custom records.
- Input validation and non-decreasing journal timestamp checks.
- Case-insensitive text search across event descriptions, session IDs, and event type names.
- Category filters: all, session, gameplay, staff, other, or a specific event enum.
- Structured filter model for event type, session ID, and inclusive timestamp range.
- Session duration summaries and event counts by type.
- Configurable bounded in-memory event retention.
- Readable plain-text export of current search results.

## Example
```java
AutomaticSessionJournal journal = new AutomaticSessionJournal();
journal.startSession("session-001", "Practice session", System.currentTimeMillis());
journal.record("session-001", JournalEventType.NOTE, "Started warm-up", System.currentTimeMillis());
journal.searchQuery = "warm-up";
java.util.List<JournalEntry> matches = journal.search();
String export = journal.export();
journal.endSession("session-001", "Session finished", System.currentTimeMillis());
```

## Boundaries
- A caller must supply events. No Forge/Minecraft listeners, login hooks, chat capture, kill/death detection, or staff-action detection are included.
- The repository is memory-only. Data is lost when the process exits; there is no disk, database, Supabase, or launcher integration.
- No GUI/timeline screen or scheduled export is included.
- INTERRUPTED is represented as a model state but automatic crash recovery is not implemented.
- The API accepts timestamps from its caller; it does not infer event times or activity context.

## Java file inventory
- `AutomaticSessionJournal.java`: Preserves enabled, filter, and searchQuery and exposes session lifecycle, event recording, snapshots, search, export, settings, and clearing.
- `JournalEventType.java`: Enumerates session, login/logout, server-change, gameplay, chat, staff, module, note, and custom events.
- `JournalSessionStatus.java`: Models active, completed, and interrupted session states.
- `JournalResultCode.java`: Defines structured success, disabled, invalid-input, session-state, and timestamp-order outcomes.
- `JournalResult.java`: Carries operation status and a human-readable detail message.
- `JournalSettings.java`: Stores original filter/search settings plus a bounded event-retention limit.
- `JournalEntry.java`: Immutable timestamped event with unique ID, session association, category, and description.
- `SessionRecord.java`: Tracks session identity, title, start/end timestamps, and lifecycle state.
- `JournalFilter.java`: Filters events by type, session ID, and inclusive timestamp range.
- `JournalQuery.java`: Combines free-text input, category filter, and structured filter constraints.
- `JournalSearchMatcher.java`: Matches case-insensitive text and supports all/session/gameplay/staff/other category aliases.
- `JournalValidator.java`: Validates identifiers, text length/content, and non-negative timestamps.
- `JournalRepository.java`: Defines the session/event storage contract, including bounded retention.
- `InMemoryJournalRepository.java`: Provides synchronized in-memory storage and removes oldest events when retention is exceeded.
- `JournalIdGenerator.java`: Creates unique event identifiers with UUIDs.
- `JournalStatistics.java`: Aggregates event totals by event type.
- `SessionSummary.java`: Combines a session record with event count and calculated duration.
- `JournalSnapshot.java`: Provides immutable list snapshots and aggregate statistics.
- `JournalExportFormatter.java`: Creates readable timestamped plain-text exports from matching events.
- `SessionJournalService.java`: Coordinates lifecycle, validation, chronological ordering, event retention, search, statistics, and export.

## Compatibility and verification
Uses Java 8-compatible constructs and standard-library APIs. Compilation, automated tests, Forge compatibility, and live Minecraft integration have not been verified.
