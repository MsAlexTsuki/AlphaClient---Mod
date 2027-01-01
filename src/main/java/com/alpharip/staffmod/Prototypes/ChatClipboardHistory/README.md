# ChatClipboardHistory Prototype

## Purpose

This prototype models a local history of text explicitly supplied by a caller after a copy action. It deliberately does not read or monitor the operating-system clipboard.

## Package

`com.alpharip.staffmod.chatclipboardhistory`

## Capture contract

Create a `ChatClipboardHistoryService` and call `capture(new ClipboardCaptureRequest(text, sourceLabel, timestamp))` from an explicit caller action. The service does not register listeners or poll clipboard state.

## Example

```java
ChatClipboardHistoryService history = new ChatClipboardHistoryService();

ClipboardCaptureResult result = history.capture(
    new ClipboardCaptureRequest(
        "Copied text supplied by the caller",
        "Manual copy action",
        System.currentTimeMillis()
    )
);

if (result.isCaptured()) {
    ClipboardHistoryEntry entry = result.getEntry();
    // A future UI can display entry.getText().
}
```

## Defaults and limits

- Enabled by default.
- Trims surrounding whitespace.
- Suppresses consecutive duplicate text.
- Enables best-effort redaction of labelled secrets, email addresses and IPv4-looking values.
- Does not retain source labels by default.
- Retains up to 250 entries.
- Rejects individual entries longer than 12,000 characters.
- Limits search results to 100 by default.

All settings are validated before the service is created. The repository is in-memory only.

## Java file inventory

- `ClipboardHistoryEntry.java` — Immutable copied-text record with ID, source label and capture timestamp.
- `ClipboardCaptureRequest.java` — Explicit caller-supplied capture request; does not access the operating-system clipboard.
- `ClipboardCaptureStatus.java` — Stable result codes for disabled, invalid, duplicate, oversized and successful captures.
- `ClipboardCaptureResult.java` — Immutable capture status, diagnostic message and optional stored entry.
- `ClipboardHistorySettings.java` — Immutable enable, retention, entry-size, search-limit and privacy settings.
- `ClipboardHistorySettingsValidation.java` — Immutable settings validation report.
- `ClipboardHistorySettingsValidator.java` — Validates retention, entry-length and search-result bounds.
- `ClipboardHistoryRepository.java` — Storage contract for adding, looking up, listing, removing and clearing entries.
- `InMemoryClipboardHistoryRepository.java` — Synchronized insertion-ordered repository with defensive snapshots.
- `ClipboardContentSanitizer.java` — Pluggable text-sanitization contract.
- `DefaultClipboardContentSanitizer.java` — Best-effort redaction of labelled secrets, email addresses and IPv4-looking values.
- `ClipboardHistoryQuery.java` — Search criteria including case sensitivity, source-label search and result limit.
- `ClipboardHistoryMatch.java` — Matched entry plus an indicator of whether the source label matched.
- `ClipboardHistorySearchService.java` — Newest-first bounded text search that leaves stored values unchanged.
- `ClipboardHistorySortOrder.java` — Newest-first, oldest-first and alphabetical display-order options.
- `ClipboardHistorySorter.java` — Deterministic sorting of defensive list copies.
- `ClipboardHistorySnapshot.java` — Immutable UI-neutral snapshot with enabled state, count and entries.
- `ClipboardHistorySelection.java` — Explicit entry-selection result; does not write to the system clipboard.
- `ClipboardHistoryController.java` — UI-neutral index selection and wraparound navigation for a future history view.
- `ClipboardHistoryExportFormatter.java` — Formats selected entries as timestamped plain text for caller-controlled export.
- `ChatClipboardHistoryService.java` — Coordinates explicit capture, redaction, deduplication, bounded retention, search and entry management.
- `ChatClipboardHistory.java` — Compatibility facade in the original package, preserving the public `enabled` and `searchQuery` fields and defaults.

## Existing related code

- `staffops/ideas/ChatHistory.java` and `ChatHistorySearch.java` concern chat transcript records/search and remain unchanged.
- `staffops/ideas/ClipboardSanitizer.java` is an existing standalone sanitizer and remains unchanged. This prototype uses its own injectable sanitizer contract so its privacy behavior can be configured independently.

## Integration boundaries

Not implemented: operating-system clipboard access, automatic clipboard monitoring, automatic chat capture, Forge events, GUI, keybind, clipboard write-back, persistent storage, Supabase, telemetry, rank/permission integration or AlphaLauncher changes.

## Verification status

Compilation, automated tests, Java 8/Forge compatibility, sanitizer edge cases and in-game behavior have not been verified. This is a standalone logic prototype, not an integrated Minecraft feature.
