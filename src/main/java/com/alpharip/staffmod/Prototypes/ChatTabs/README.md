# ChatTabs Prototype

## Purpose
A configurable, UI-neutral model for chat tabs. Callers supply messages; the service routes them, retains bounded per-tab history, tracks unread counts and searches one or all tabs.

## Defaults and routing
- Creates an `all` tab on startup.
- Maximum 32 tabs; names up to 32 characters.
- Default history capacity: 1,000 messages per tab.
- Maximum message length: 12,000 characters.
- Rules support ANY, CONTAINS, EXACT, PREFIX and REGEX.
- Rules sort by descending priority and then rule ID. First matching rule wins by default.
- Tabs can be enabled/disabled and their display order can be updated through the controller.
- Search across multiple tabs sorts all matches globally by newest timestamp, then message ID.
- When no rule matches, the message goes to `all`.
- Multiple destination routing is configurable through `ChatTabSettings`.
- Storage is in-memory only.

## Example
```java
ChatTabService service = new ChatTabService();
ChatTabController tabs = new ChatTabController(service);
tabs.create("staff", "Staff", 10);
tabs.addRule(new ChatTabRoutingRule("staff-prefix", "staff", "STAFF",
    ChatTabMatchMode.PREFIX, 100, true, false));
tabs.receive(new ChatTabMessage(1L, "STAFF hello", "Moderator", "CHAT",
    System.currentTimeMillis()));
```

## Java file inventory
- **ChatTab.java** — Immutable tab metadata, ordering, enablement, unread policy and bounded capacity.
- **ChatTabController.java** — UI-neutral facade for tab, rule, receive, history and search operations.
- **ChatTabMatchMode.java** — Supported ANY, CONTAINS, EXACT, PREFIX and REGEX matching strategies.
- **ChatTabMessage.java** — Immutable caller-supplied chat message with ID, sender, channel and timestamp.
- **ChatTabMessageRepository.java** — Per-tab message storage contract.
- **ChatTabRepository.java** — Tab storage contract for insertion, lookup, removal and snapshots.
- **ChatTabResult.java** — Immutable status and diagnostic message.
- **ChatTabRouteResult.java** — Immutable routing result containing destination IDs and matched rule ID.
- **ChatTabRouter.java** — Evaluates rules deterministically and supports first-match or multiple destinations.
- **ChatTabRoutingRule.java** — Immutable prioritized rule mapping a message pattern to a destination tab.
- **ChatTabRuleRepository.java** — Routing-rule storage contract.
- **ChatTabSearchMatch.java** — Search hit associated with its owning tab.
- **ChatTabSearchQuery.java** — Text, optional tab scope, case handling and result limit.
- **ChatTabSearchService.java** — Newest-first search within one or all tab histories.
- **ChatTabService.java** — Coordinates lifecycle, routing, history, unread state, search and snapshots.
- **ChatTabSettings.java** — Immutable global limits, default capacity and routing options.
- **ChatTabSnapshot.java** — Immutable tabs, unread counts and active-tab snapshot.
- **ChatTabStatus.java** — Stable operation outcome identifiers.
- **ChatTabUnreadTracker.java** — Per-tab unread counters and immutable snapshots.
- **ChatTabs.java** — Preserves the original facade API and forwards legacy records into the local all tab.
- **InMemoryChatTabMessageRepository.java** — Bounded synchronized per-tab queues with oldest-message eviction.
- **InMemoryChatTabRepository.java** — Synchronized insertion-ordered tab repository.
- **InMemoryChatTabRuleRepository.java** — Synchronized insertion-ordered rule repository.

## Integration boundaries
Caller-driven only. No Forge listener, Mixin, event-bus registration, live chat UI, renderer, keybind, automatic interception, disk persistence, Supabase, telemetry, rank/permission changes, AlphaClient Core integration or AlphaLauncher changes. Existing chat prototypes remain separate and unchanged. The compatibility facade preserves its original methods and keeps its legacy record list separate while forwarding records to the local all-tab history.

## Verification
Compilation, automated tests, Java 8 / Forge compatibility, routing edge cases and in-game behavior have not been verified.
