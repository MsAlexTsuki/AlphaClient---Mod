# ChatHistorySearch Prototype

## Purpose

Expanded search over transcript projections supplied by a caller. The module does not own or duplicate the main ChatHistory transcript repository.

The compatibility facade is located at `com.alpharip.staffmod.staffops.ideas.ChatHistorySearch`; the expanded classes use `com.alpharip.staffmod.chathistorysearch`.

## Query syntax

- Plain terms use case-insensitive substring matching by default.
- Quoted phrases: `"joined the server"`.
- Field prefixes: `text:warning`, `source:server`, `sender:Alex`.
- Exact matching: `=Disconnected`.
- Prefix matching: `^joined`.
- Regex matching: `~warn(ing)?`.
- Negation: `-sender:Bot`.
- AND is the default; explicit OR: `sender:Alex OR sender:Steve`.

A field prefix can be combined with a modifier, such as `sender:^Alex`. Unknown fields and unclosed quotes are rejected.

## Example

```java
ChatHistorySearchController controller = new ChatHistorySearchController(
    new InMemoryChatSavedSearchRepository(),
    ChatSearchSettings.defaults()
);
List<ChatSearchEntry> transcript = new ArrayList<ChatSearchEntry>();
transcript.add(new ChatSearchEntry(
    1L, "Alex joined the server", "Global", "Alex",
    System.currentTimeMillis(), false
));
ChatSearchResult result = controller.search(
    transcript, "sender:Alex OR text:\"joined the server\""
);
```

## Java file inventory

- **ChatHistorySearch.java** — Compatibility facade preserving the original 5,000-line bounded add/search/getAll API, case-insensitive substring matching and immutable snapshots; synchronized accessors are added.
- **ChatHistorySearchController.java** — Coordinates advanced query parsing, execution, recent-query history, saved searches and immutable snapshots without owning transcript storage.
- **ChatHistorySearchService.java** — Executes bounded Boolean searches over caller-supplied transcript projections and applies time, pin, term and result limits.
- **ChatSavedSearch.java** — Immutable named query definition with stable ID and update timestamp.
- **ChatSavedSearchRepository.java** — Defines saved-query persistence operations.
- **ChatSearchContext.java** — Combines one search hit with immutable neighboring transcript entries.
- **ChatSearchContextBuilder.java** — Builds bounded context windows around a matched stable entry ID.
- **ChatSearchEntry.java** — Immutable searchable projection containing ID, message, source, sender, timestamp and pin state.
- **ChatSearchField.java** — Defines ANY, TEXT, SOURCE and SENDER search scopes.
- **ChatSearchHighlight.java** — Represents a half-open character range in the matched entry.
- **ChatSearchHistory.java** — Maintains bounded recent query history in newest-first order.
- **ChatSearchJoin.java** — Defines AND and OR Boolean joins.
- **ChatSearchMatch.java** — Stores an immutable hit, relevance score and highlight positions.
- **ChatSearchMatcher.java** — Evaluates scoped terms, negation, Boolean joins and matching modes while returning highlight offsets.
- **ChatSearchMode.java** — Defines substring, exact, prefix and regular-expression term modes.
- **ChatSearchPage.java** — Carries one immutable page and navigation metadata.
- **ChatSearchPaginator.java** — Slices result lists into bounded zero-based pages.
- **ChatSearchQuery.java** — Stores immutable terms, inclusive time bounds, pinned-only filtering and result limit.
- **ChatSearchQueryParser.java** — Parses quoted phrases, field prefixes, exact/prefix/regex modifiers, negation and OR joins.
- **ChatSearchResult.java** — Carries stable status, diagnostic text, bounded hits and total count.
- **ChatSearchResultFormatter.java** — Formats result hits as plain text with optional timestamps and sender labels.
- **ChatSearchSettings.java** — Defines enable state and limits for query length, terms, results and saved queries.
- **ChatSearchSettingsValidator.java** — Validates supported settings ranges and returns immutable error messages.
- **ChatSearchSnapshot.java** — Provides immutable settings and saved-query state.
- **ChatSearchSorter.java** — Sorts defensive copies by time, relevance or sender with timestamp tie-breaking.
- **ChatSearchStatus.java** — Defines stable search and validation outcomes.
- **ChatSearchTerm.java** — Represents one immutable field-scoped term with mode, Boolean join, negation and case policy.
- **InMemoryChatSavedSearchRepository.java** — Provides synchronized insertion-ordered process-local saved-query storage.

## Integration boundaries

- No Forge listener, Mixin, event registration, automatic chat capture, GUI, HUD or keybind.
- No disk persistence, Supabase, network transport, telemetry, clipboard or file export.
- No rank/permission changes, AlphaClient Core integration or AlphaLauncher changes.
- A future adapter must map the existing ChatHistory snapshot into ChatSearchEntry objects.
- Saved searches and recent queries are in-memory only.

## Verification

Compilation and automated tests were not run. Java 8 / Forge 1.8.9 compatibility, Boolean-query edge cases, regex performance and in-game behavior remain unverified.
