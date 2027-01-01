# ChatAutocomplete Prototype

## Purpose

This prototype expands the original ChatAutocomplete scaffold into a local, deterministic suggestion engine. It stores raw candidate strings, matches the text before the chat cursor, ranks matches and exposes a UI-neutral selection model.

The existing AutoText prototype is a separate snippet-management system. This prototype does not duplicate its category/style catalogue, text editing, preview or usage-history features.

## Preserved original behavior

- The facade remains enabled by default.
- `isEnabled()` and `setEnabled(boolean)` remain available.
- `addRecord(String)` ignores null and preserves every other value exactly, including empty strings and duplicates.
- `getRecords()` returns an unmodifiable copy of the stored string values.
- `clearRecords()` clears all stored records.
- Records remain local to the current process.

## Features

- Prefix, word-prefix and substring matching.
- Optional case-sensitive matching.
- Configurable minimum query length and maximum suggestion count.
- Optional suppression of exact matches.
- Matching against text before the cursor; text after the cursor is not rewritten.
- Deterministic ranking by match quality, then insertion order.
- Explicit up/down navigation and selection state.
- Immutable result and snapshot objects for a future UI.
- Injectable repository boundary and an in-memory implementation.
- Duplicate candidate values are retained as separate records.

## Java file inventory

- **ChatAutocomplete.java** — Compatibility facade preserving the original enabled default and all four original record-management methods.
- **ChatAutocompleteRecord.java** — Immutable raw candidate with identity, exact value, creation time and insertion order.
- **ChatAutocompleteRepository.java** — Storage contract for adding, snapshotting and clearing candidate records.
- **InMemoryChatAutocompleteRepository.java** — Synchronized insertion-ordered storage that preserves duplicate values and returns immutable copies.
- **ChatAutocompleteMatchMode.java** — Enumerates prefix, word-prefix and contains matching.
- **ChatAutocompleteSettings.java** — Validates and stores maximum suggestions, minimum query length, case sensitivity, exact-match behavior and matching mode.
- **ChatAutocompleteQuery.java** — Stores the full input and cursor position, and exposes the prefix before the cursor.
- **ChatAutocompleteMatch.java** — Carries a matched record, match offset and relevance score.
- **ChatAutocompleteMatcher.java** — Applies the selected matching strategy without modifying candidate or query text.
- **ChatAutocompleteRanker.java** — Sorts by relevance score and stable insertion order, then applies the result limit.
- **ChatAutocompleteSuggestion.java** — Immutable UI-facing suggestion data containing record identity, value, match offset and score.
- **ChatAutocompleteResultCode.java** — Defines stable statuses for disabled, invalid, empty and successful searches.
- **ChatAutocompleteResult.java** — Packages a status, diagnostic message and immutable suggestion list.
- **ChatAutocompleteSnapshot.java** — Provides immutable enabled state, record count, suggestions and selected index for a future panel.
- **ChatAutocompleteSelection.java** — Represents an explicit candidate selection without sending or inserting a message.
- **ChatAutocompleteSession.java** — Tracks a suggestion list and wraps highlighted-index navigation at either end.
- **ChatAutocompleteController.java** — Coordinates opening, moving through, selecting and closing a suggestion session.
- **ChatAutocompleteValidator.java** — Provides explicit validation boundaries for records, queries and settings.
- **ChatAutocompleteService.java** — Coordinates record creation, matching, ranking, search outcomes and snapshot generation.

## Matching behavior

- `PREFIX`: candidate text must begin with the query prefix.
- `WORD_PREFIX`: the query must match the beginning of the candidate or a word following whitespace.
- `CONTAINS`: the query may occur anywhere in the candidate.
- Case-insensitive matching uses `Locale.ROOT`.
- Ranking favors matches at the beginning, then shorter candidates, then earlier insertion order.
- Search only examines the text before the cursor. The query object retains the full input so a future UI can decide how to replace text.

## Example

```java
ChatAutocomplete autocomplete = new ChatAutocomplete();
autocomplete.addRecord("/help");
autocomplete.addRecord("/home");
autocomplete.addRecord("/spawn");

ChatAutocompleteResult result = autocomplete.getService().search(
    new ChatAutocompleteQuery("/h", 2),
    autocomplete.isEnabled()
);

ChatAutocompleteController controller = new ChatAutocompleteController();
controller.open(result);
controller.moveDown();
ChatAutocompleteSelection selection = controller.select();
// The host UI may use selection.getValue() after its own explicit confirmation.
```

## Boundaries

**Present:** local candidate storage, matching, ranking, result limiting, explicit suggestion navigation and selection models.

**Not included:** Minecraft/Forge chat event registration, GUI rendering, keybind registration, automatic insertion, message sending, server command discovery, permissions, player lookup, persistent storage, Supabase, telemetry, AlphaClient Core integration or AlphaLauncher changes.

The prototype does not send chat messages and does not modify the input field. A future host integration must explicitly decide when and how a selected suggestion is inserted.

## Verification

The original source and existing AutoText prototype were inspected. The prototype source and documentation are committed on the `mod-ideas` branch. Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.
