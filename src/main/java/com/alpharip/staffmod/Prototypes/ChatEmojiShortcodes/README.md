# ChatEmojiShortcodes Prototype

## Purpose

This prototype provides a local shortcode catalogue and deterministic text parser. Definitions map tokens such as `:heart:` to replacement text such as a Unicode emoji. Parsing is explicit: a caller supplies a string and receives a result object. The prototype does not modify a Minecraft chat field, send messages, or register a chat listener.

## Preserved original behavior

- The feature remains disabled by default through `isEnabled()` and `setEnabled(boolean)`.
- `addRecord(String)` ignores null and blank input but stores the exact supplied string for accepted records.
- `getRecords()` returns an unmodifiable live view of the original record list.
- `clearRecords()` clears that list.
- Legacy records remain separate from the new shortcode catalogue; no format is assumed for existing records.

## Java file inventory

- **ChatEmojiShortcodes.java** — Compatibility facade preserving the original disabled-by-default state, exact nonblank record storage, live unmodifiable record view, and clear operation; exposes the new service and controller separately.
- **EmojiShortcode.java** — Immutable shortcode definition with normalized key, token formatting, replacement value, description and category metadata.
- **EmojiShortcodeCategory.java** — Stable category enum for faces, people, nature, food, activities, travel, objects, symbols and custom definitions.
- **EmojiShortcodeRepository.java** — Storage contract for adding, retrieving, removing, clearing and snapshotting shortcode definitions.
- **InMemoryEmojiShortcodeRepository.java** — Synchronized insertion-ordered repository that normalizes keys, replaces duplicate definitions by key and returns immutable snapshots.
- **EmojiShortcodeSettings.java** — Immutable parsing settings for enable state, case sensitivity, unknown-code preservation, token boundaries and maximum input length.
- **EmojiShortcodeResultCode.java** — Stable parser/import outcome codes covering disabled, invalid, oversized, unchanged and successful operations.
- **EmojiShortcodeMatch.java** — Immutable match metadata recording the matched definition and original input start/end offsets.
- **EmojiShortcodeParseResult.java** — Immutable parse result containing original text, converted text, replacement metadata, status and a diagnostic message.
- **EmojiShortcodeValidator.java** — Validates shortcode keys, replacement values and bounded parser input before service operations.
- **EmojiShortcodeParser.java** — Single-pass token parser supporting configurable case sensitivity, boundary checks and unknown-token preservation without recursively parsing replacement values.
- **EmojiShortcodeService.java** — Coordinates definition management, settings, repository snapshots and parsing; provides dependency injection for future storage or parser implementations.
- **EmojiShortcodeController.java** — UI-neutral facade for catalogue changes, preview parsing, clearing and snapshot retrieval.
- **EmojiShortcodeSnapshot.java** — Immutable catalogue/settings snapshot intended for a future configuration screen.
- **EmojiShortcodeImportResult.java** — Immutable import summary containing imported-entry count and per-line validation errors.
- **EmojiShortcodeImportService.java** — Imports simple key=value lines, skips blank/comment lines and reports malformed or invalid definitions without aborting the entire import.
- **EmojiShortcodeExportFormatter.java** — Exports definitions into a stable key=value text format without file-system access.
- **EmojiShortcodeCatalogSearch.java** — Performs deterministic case-insensitive substring search across shortcode keys, replacement values and descriptions.
- **EmojiShortcodeTextPreview.java** — Provides a read-only before/after preview and replacement count without mutating or sending chat text.

## Parsing behavior

- Keys are normalized to lowercase with `Locale.ROOT`; valid keys contain letters, digits, underscore, hyphen or plus.
- Tokens use the `:key:` form and are scanned once from left to right.
- Matching is case-insensitive by default. Case-sensitive mode requires the exact normalized lowercase key.
- Token boundary checks are enabled by default to avoid matching inside larger words.
- Unknown tokens are preserved by default. If preservation is disabled, unknown well-formed tokens are omitted.
- Replacement values are appended as literal data and are never recursively parsed.
- Input is limited to 12,000 characters by default; settings can select another positive limit.
- Repeated tokens are replaced independently. Results include original input offsets and replacement counts.
- Empty input is rejected; an empty catalogue or no match returns unchanged text with a distinct status.

## Example

```java
ChatEmojiShortcodes shortcodes = new ChatEmojiShortcodes();
shortcodes.setEnabled(true);
shortcodes.getService().add("heart", "❤️", "A heart", EmojiShortcodeCategory.SYMBOLS);
shortcodes.getService().add("smile", "😊", "Smiling face", EmojiShortcodeCategory.FACES);
EmojiShortcodeParseResult result = shortcodes.parse("Hello :smile: :heart:");
String preview = result.getOutputText();
int replacements = result.getReplacementCount();
```

This is an explicit parse call. It does not insert the result into the active chat input or send it.

## Import and export

The import helper accepts caller-provided `key=value` lines. Blank lines and lines beginning with `#` are ignored. Invalid lines are reported individually while valid lines can still be imported. The export formatter produces the same simple line format. These helpers do not read or write files.

## Boundaries

**Present:** in-memory catalogue, definition validation, token parsing, settings, explicit preview, search, import/export formatting and immutable result/snapshot models.

**Not included:** Minecraft/Forge chat listener, keybind, GUI, live typing interception, automatic input replacement, chat sending, permissions, built-in server mappings, disk persistence, Supabase, telemetry, AlphaClient Core integration or AlphaLauncher changes.

The default settings are disabled and preserve unknown tokens. No default emoji dictionary is installed; callers add definitions explicitly.

## Verification

The original source and current repository inventory were inspected before implementation. Source structure and package declarations are checked during handoff. Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.
