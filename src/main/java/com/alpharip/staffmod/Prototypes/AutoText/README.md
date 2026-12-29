# AutoText Prototype

## Purpose
This prototype expands the original configuration-only scaffold into a local text-snippet catalogue. It preserves the original defaults: disabled, category `Chat/automation`, and style `default`.

## Java file inventory
- **AutoText.java** — Facade retaining the original enabled=false, category=Chat/automation and style=default settings.
- **AutoTextEntry.java** — Immutable user-defined text snippet with identifier, content, category, style and creation/update timestamps.
- **AutoTextCategory.java** — Validated value object for a snippet category label.
- **AutoTextStyle.java** — Validated value object for a snippet style label.
- **AutoTextValidator.java** — Validates required identifiers, content, category and style fields.
- **AutoTextRepository.java** — Storage contract for finding, listing, saving and removing snippets.
- **InMemoryAutoTextRepository.java** — Synchronized process-local repository that preserves insertion order and returns immutable list copies.
- **AutoTextResult.java** — Typed success/failure response for snippet management operations.
- **AutoTextService.java** — Coordinates validation and add/update/remove/list/snapshot operations while preserving creation timestamps on updates.
- **AutoTextSnapshot.java** — Immutable snapshot of the configured snippet collection.
- **AutoTextQuery.java** — Defines optional category, style and text-substring search criteria.
- **AutoTextFilter.java** — Filters snapshots by category, style and case-insensitive content substring.
- **AutoTextSelection.java** — Represents an explicit selection by snippet identifier.
- **AutoTextPreview.java** — Carries preview text for an explicitly selected snippet.
- **AutoTextFormatter.java** — Creates previews only when AutoText is enabled and formats snippet metadata.
- **AutoTextEventType.java** — Defines local entry lifecycle and preview event categories.
- **AutoTextEvent.java** — Timestamped local event data model without a remote event bus.
- **AutoTextUsageRecord.java** — Stores a local timestamped record of an explicitly selected snippet.
- **AutoTextHistory.java** — Defines the local usage-history recording and retrieval contract.
- **InMemoryAutoTextHistory.java** — Implements bounded, newest-first process-local usage history.

## Intended flow
1. The user explicitly creates or edits a snippet with an identifier, text, category and style.
2. The service validates required fields and stores the snippet in the local repository.
3. The user filters the catalogue and explicitly selects a snippet.
4. A preview is returned only while the global AutoText setting is enabled.
5. The host UI can later expose an approved insertion action. This prototype does not insert text into chat or send messages.

## Boundaries and preserved behavior
- Original defaults remain `enabled=false`, `category="Chat/automation"`, and `style="default"`.
- No default phrases, hotkeys, trigger syntax, chat channels or automatic-send rules are invented.
- Duplicate identifiers are rejected; updating an entry preserves its creation timestamp.
- Repository and usage history are in-memory only and do not survive process restart.
- Preview is not chat insertion or message transmission.
- No Forge event registration, Minecraft chat integration, GUI, keybind, automatic triggers, message sending, file persistence, Supabase, telemetry, production registration, Core/development, Alpha Launcher or rank/permission changes are included.

## Verification
Compilation, automated tests, Forge compatibility, actual chat insertion and in-game behavior have not been verified.
