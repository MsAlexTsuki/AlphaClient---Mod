# ChatSearch Prototype

## Purpose

ChatSearch provides a bounded, in-memory search engine for chat entries supplied by a caller. It supports quick multi-term search, field filters, quoted phrases, negation, match modes, result ranking, pagination helpers, suggestions, recent-query history, and readable result formatting.

This prototype is separate from ChatHistorySearch: ChatSearch owns a small searchable entry repository, while ChatHistorySearch searches projections supplied by an existing transcript owner. No existing ChatHistory or ChatHistorySearch implementation is replaced.

## Query syntax

- Plain words search text, sender, and channel fields.
- Quoted phrases are kept as one term: `"joined the server"`.
- Field filters: `text:warning`, `sender:Alex`, `channel:Global`.
- Exact field value: `sender:=Alex`.
- Prefix field value: `sender:^Al`.
- Negation: `-sender:Bot`.
- Terms are combined with AND semantics.
- Unknown fields and unclosed quotes are rejected.

## Defaults

- Search enabled.
- Up to 5,000 indexed entries.
- Query length up to 512 characters.
- Up to 16 terms per query.
- Up to 250 results per query.
- Case-insensitive matching by default.
- Recent-query history retains up to 20 unique queries, newest first.

## Java file inventory

- **ChatSearch.java** — Compatibility facade in the original idea package; preserves enabled state and legacy record methods while exposing the expanded controller.
- **ChatSearchController.java** — Exposes UI-neutral entry management, searching, snapshots and diagnostics.
- **ChatSearchEntry.java** — Immutable searchable chat entry with stable ID, text, sender, channel and timestamp.
- **ChatSearchExportFormatter.java** — Formats search matches as plain text with optional timestamps and sender labels.
- **ChatSearchField.java** — Defines ANY, TEXT, SENDER and CHANNEL query scopes.
- **ChatSearchHighlight.java** — Represents a half-open character range for highlighting within the original chat text.
- **ChatSearchHistory.java** — Maintains bounded unique recent queries in newest-first order.
- **ChatSearchMatch.java** — Combines a matched entry, relevance score and immutable text highlight ranges.
- **ChatSearchMatchMode.java** — Defines contains, exact and prefix matching semantics.
- **ChatSearchMatcher.java** — Evaluates all query terms with AND semantics, field scoping, negation and offset-preserving matches.
- **ChatSearchPaginator.java** — Creates immutable zero-based pages from an already ordered result list.
- **ChatSearchParseResult.java** — Carries either a parsed query or a stable parser failure with a diagnostic message.
- **ChatSearchQuery.java** — Stores validated terms, inclusive time bounds, result limit and sort order.
- **ChatSearchQueryParser.java** — Tokenizes quoted phrases and parses field prefixes, exact/prefix modifiers and negation.
- **ChatSearchRepository.java** — Defines add, remove, clear and defensive snapshot operations for searchable entries.
- **ChatSearchResult.java** — Carries immutable matches, total match count, status and optional diagnostic text.
- **ChatSearchService.java** — Coordinates parsing, repository access, matching, sorting, limits, query history and statistics.
- **ChatSearchSettings.java** — Defines global enablement and bounds for entries, query length, term count and result count.
- **ChatSearchSettingsValidation.java** — Returns an immutable collection of settings validation errors.
- **ChatSearchSettingsValidator.java** — Validates all supported settings ranges before service construction.
- **ChatSearchSnapshot.java** — Provides an immutable view of settings, index size and recent query history.
- **ChatSearchSortOrder.java** — Defines newest, oldest and relevance result ordering.
- **ChatSearchSorter.java** — Orders matches by relevance or timestamp with stable ID tie-breaking.
- **ChatSearchStatistics.java** — Reports indexed count, returned count, total matches and elapsed search time.
- **ChatSearchStatus.java** — Defines stable search outcomes including invalid, disabled and empty results.
- **ChatSearchSuggestionService.java** — Suggests sender and channel filters based on a caller-supplied prefix.
- **ChatSearchTerm.java** — Stores one immutable field-scoped term with matching mode, negation and case policy.
- **InMemoryChatSearchRepository.java** — Implements synchronized bounded insertion-ordered storage with oldest-entry eviction.

## Example

```java
ChatSearchSettings settings = ChatSearchSettings.defaults();
ChatSearchRepository repository = new InMemoryChatSearchRepository(settings.getMaxEntries());
ChatSearchController controller = new ChatSearchController(new ChatSearchService(repository, settings));

controller.add(new ChatSearchEntry(1L, "Alex joined the server", "Alex", "Global", System.currentTimeMillis()));
ChatSearchResult result = controller.search('sender:Alex "joined the server"');
```

## Integration boundaries

- Entries must be supplied by a caller; no automatic chat capture is installed.
- No Forge listener, event-bus registration, Mixin, GUI, HUD or keybind is included.
- The repository and recent-query history are process-local and are lost on restart.
- No disk export, clipboard access, Supabase, network transport or telemetry is included.
- No rank or permission changes, AlphaClient Core integration or AlphaLauncher changes are included.
- Existing ChatHistory, ChatHistorySearch, ChatFilter, ChatManager and ChatKeywordAlerts prototypes are not modified.

## Verification

The source and documentation were reviewed for structural consistency. Compilation, automated tests, Java 8 / Forge 1.8.9 compatibility and in-game behavior have not been verified.
