# ChatHistory Prototype

## Purpose

This prototype provides a bounded, local transcript model for chat lines explicitly supplied by a caller. It expands the original small record list into separate capture, retention, search, sorting, selection, statistics and export-formatting components.

## Package layout

- Main prototype package: `com.alpharip.staffmod.chathistory`
- Compatibility facade: `com.alpharip.staffmod.staffops.ideas.ChatHistory`

## Capture example

```java
ChatHistoryService history = new ChatHistoryService();

ChatHistoryResult result = history.capture(
    "A chat line supplied by an external adapter",
    "Local chat",
    System.currentTimeMillis()
);

if (result.getCode() == ChatHistoryResultCode.CAPTURED) {
    ChatHistoryEntry entry = result.getEntry();
    // A future view can display entry.getText() and entry.getTimestamp().
}
```

## Defaults

- Enabled by default.
- Maximum of 5,000 retained entries.
- Maximum message length of 12,000 characters.
- Source labels retained by default.
- Consecutive duplicate suppression disabled by default.
- Oldest entries are evicted when the configured capacity is exceeded.
- Search returns newest-first results and requires a positive result limit.

## Java file inventory

- **ChatHistoryEntry.java** — Immutable transcript entry with ID, text, source, timestamp and pin state.
- **ChatHistoryRepository.java** — Repository contract for transcript storage operations.
- **InMemoryChatHistoryRepository.java** — Synchronized insertion-ordered in-memory repository.
- **ChatHistorySettings.java** — Immutable capture, privacy and retention settings.
- **ChatHistorySettingsValidation.java** — Immutable settings validation report.
- **ChatHistorySettingsValidator.java** — Validates retention and message-length bounds.
- **ChatHistoryClock.java** — Injectable timestamp source.
- **SystemChatHistoryClock.java** — System-clock implementation.
- **ChatHistoryResultCode.java** — Stable operation outcome identifiers.
- **ChatHistoryResult.java** — Immutable operation result.
- **ChatHistoryQuery.java** — Immutable text, source, time and pinned-state search criteria.
- **ChatHistoryMatch.java** — Matched entry and matching-field metadata.
- **ChatHistorySearchService.java** — Bounded newest-first transcript search.
- **ChatHistorySortOrder.java** — Supported transcript sorting modes.
- **ChatHistorySorter.java** — Deterministic defensive-copy sorting.
- **ChatHistorySnapshot.java** — Immutable history state snapshot.
- **ChatHistorySelection.java** — Stable-ID selection result.
- **ChatHistoryTimeRange.java** — Validated inclusive time interval.
- **ChatHistoryStatistics.java** — Aggregate entry and source statistics.
- **ChatHistoryExportFormatter.java** — Plain-text export formatting.
- **ChatHistoryService.java** — Capture, retention, search and management orchestration.
- **ChatHistoryController.java** — UI-neutral operation facade.
- **ChatHistory.java** — Compatibility facade preserving the original package and record-management API.

## Existing related code

- `staffops/ideas/ChatHistorySearch.java` remains unchanged and continues to be a separate bounded search foundation.
- `Prototypes/ChatEvidenceSnippetCutter/` remains a separate evidence-snippet selection and formatting prototype.
- `Prototypes/ChatClipboardHistory/` remains a separate explicit copied-text history prototype.

## Integration boundaries

The service accepts caller-supplied text. It does not register Forge listeners, read Minecraft chat automatically, render a GUI/HUD, bind keys, write export files, access the operating-system clipboard, persist data to disk, call Supabase, change rank permissions, integrate with AlphaClient Core or modify AlphaLauncher.

## Verification status

Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified. This is a standalone logic prototype, not an integrated Minecraft feature.
