# ChatTimestampMod Prototype

## Purpose
Adds configurable local timestamps to received chat through a pure transformation service and a Forge event adapter. The timestamp feature remains separate from ChatHistory, ChatHistorySearch and ChatTabs: those modules own history, search and routing, while this prototype decorates the visible incoming message.

## Defaults
- Enabled in the prototype configuration.
- 24-hour `HH:mm:ss` format.
- System default local time zone; callers may override it with a validated zone ID.
- Dark gray color, square brackets and a trailing space.
- Duplicate timestamp detection enabled.
- Player and system chat enabled; action-bar messages excluded.
- Existing AlphaModule `chat-timestamp` enabled/unlocked check is retained by the Forge adapter.

## Architecture
1. The event adapter receives a Forge chat event and applies the original module gate.
2. The adapter creates a `ChatTimestampRequest` with formatted text, message type and receipt time.
3. `ChatTimestampService` checks enablement, message-type inclusion and duplicate prefixes.
4. `ChatTimestampFormatter` creates the timestamp with the configured pattern and time zone.
5. The adapter replaces the chat component only when the service returns PREFIXED.
6. The controller exposes configuration updates, validation and snapshots without requiring a GUI.

## Supported formats
- `HH:mm:ss` — 24-hour clock with seconds.
- `HH:mm` — 24-hour clock without seconds.
- `hh:mm:ss a` — 12-hour clock with seconds and AM/PM.
- `hh:mm a` — 12-hour clock without seconds.
- `RELATIVE` — currently emits the literal label `now`; elapsed-relative labels such as “5s ago” are not implemented.

## Integration notes
- Register `ChatTimestampEventAdapter` with the Forge event bus in a separately reviewed integration step.
- The adapter preserves the original AlphaModuleRegistry lookup and enabled/unlocked checks.
- Message type mapping uses the Forge event's type value; action-bar type 2 is excluded by default.
- The adapter uses the event receipt time as the timestamp source. Forge message type 1 is classified as system chat, type 2 as action bar, and other values as player chat. The pure service supports an injected clock for isolated use.
- The original-package `ChatTimestampMod` compatibility class exposes the service and adapter; it is not itself annotated as an event subscriber.

## Java file inventory
- **ChatTimestampClock.java** — Defines an injectable millisecond clock for deterministic timestamp formatting and snapshots.
- **ChatTimestampConfig.java** — Provides immutable enablement, format, time-zone, visual-style, duplicate-protection and message-type settings.
- **ChatTimestampController.java** — Exposes configuration reads, updates, validation and immutable state snapshots.
- **ChatTimestampDuplicateDetector.java** — Recognizes supported timestamp prefixes at the beginning of formatted chat text to avoid repeated decoration.
- **ChatTimestampEventAdapter.java** — Bridges Forge ClientChatReceivedEvent to the pure service while preserving the original AlphaModule enabled/unlocked gate.
- **ChatTimestampFormat.java** — Defines 24-hour, 12-hour and relative timestamp format choices.
- **ChatTimestampFormatter.java** — Formats a timestamp using the selected pattern and validated time zone, without sharing mutable SimpleDateFormat instances.
- **ChatTimestampMessageType.java** — Classifies player, system and action-bar messages for independent inclusion settings.
- **ChatTimestampMod.java** — Provides a compatibility entry point in the original package and exposes the expanded service and event adapter.
- **ChatTimestampModuleGate.java** — Defines a small module-availability contract for alternate integrations and isolated tests.
- **ChatTimestampRequest.java** — Carries original formatted text, message classification and receipt time into the transformation service.
- **ChatTimestampResult.java** — Returns a typed transformation outcome and either the original or timestamp-prefixed message.
- **ChatTimestampResultCode.java** — Defines prefixed, duplicate, disabled, excluded-message and invalid-request outcomes.
- **ChatTimestampService.java** — Applies configuration, duplicate detection, type filtering and timestamp decoration without depending on Forge.
- **ChatTimestampSettingsValidation.java** — Stores immutable validation errors for timestamp settings.
- **ChatTimestampSettingsValidator.java** — Validates that timestamp configuration and its required format, zone and style are present.
- **ChatTimestampSnapshot.java** — Captures immutable configuration and capture time for settings screens or diagnostics.
- **ChatTimestampStyle.java** — Defines Minecraft color code and prefix/suffix delimiters with length and format validation.
- **ChatTimestampZone.java** — Validates a Java time-zone identifier and provides a fresh TimeZone instance.
- **SystemChatTimestampClock.java** — Supplies the system wall clock through the injectable clock interface.

## Boundaries and verification
- No changes were made to ChatHistory, ChatHistorySearch or ChatTabs.
- No chat history storage, search, tab routing, persistence, Supabase, telemetry, rank changes, AlphaClient Core or AlphaLauncher changes.
- No settings GUI or runtime event-bus registration is included.
- Compilation, automated tests, Java 8 / Forge compatibility and in-game formatting have not been verified.
