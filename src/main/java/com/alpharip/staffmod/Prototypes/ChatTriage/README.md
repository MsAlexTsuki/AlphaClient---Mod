# ChatTriage Prototype

## Purpose
ChatTriage organizes caller-supplied chat messages into five lanes: FACTION, SYSTEM, KILLS, STAFF and OTHER. It provides rule-based classification, bounded per-lane retention, optional multi-lane routing, unread counters, search, kill-event aggregation, statistics and immutable snapshots.

## Defaults
- Global triage enabled.
- All five built-in lanes enabled, each retaining up to 500 messages.
- Maximum message length: 12,000 characters.
- Rule routing uses the highest-priority matching enabled rule; ties retain repository insertion order.
- First matching destination only by default; optional multi-match routing can send one message to multiple lanes.
- Messages without a matching enabled rule go to OTHER.
- Kill aggregation groups events for the same player within 2,500 ms and retains at most 100 events per player when collapse is enabled; when disabled, each event is returned as a one-event group.
- Unread counters are incremented for destinations not considered active by the caller.

## Architecture
1. The caller supplies message identity, text, sender, source, timestamp and active-lane context.
2. TriageService validates the request and orders enabled classification rules by descending priority.
3. TriageRuleValidator checks rule identifiers, pattern length and regular-expression syntax before storage. TriageRuleValidator checks rule identifiers, pattern length and regular-expression syntax before storage. TriageRuleMatcher applies CONTAINS, EXACT, PREFIX or REGEX matching while preserving offsets into the original text.
4. Matching rules route the message to enabled lane definitions. The service uses OTHER as the fallback when no rule matches.
5. TriageMessageRepository retains bounded messages separately for each lane.
6. TriageUnreadTracker tracks unread counts; the caller explicitly marks a lane as read.
7. TriageSearchService searches supplied snapshots by text, sender, lane and inclusive time range.
8. TriageKillAggregator groups structured kill events by player and time window.
9. TriageController exposes UI-neutral routing, lane/rule management, search and statistics operations; TriageSnapshot provides immutable views.

## Important semantics
- Rules are evaluated by descending priority. Equal priorities preserve insertion order through stable list sorting.
- Multi-match routing is disabled by default. When enabled, matching enabled rules can route the same message to multiple unique lanes.
- If no rule matches, OTHER is selected as fallback.
- Disabled target lanes are skipped. If no enabled destination remains, routing returns LANE_DISABLED.
- A lane's history is bounded independently; oldest entries are evicted first. Duplicate message IDs are rejected across the retained message set.\n- Search sorts all matching results newest-first before applying the requested result limit.
- Kill aggregation accepts structured TriageKillEvent values; it does not parse kill messages or infer victims from arbitrary chat text. Disabling collapse returns each submitted event as a single-event group.
- The active-lane flag is supplied by the caller. There is no built-in GUI focus or active-tab detection.
- Search is case-insensitive and uses original-text offsets. Equal timestamps are ordered by message ID.
- The legacy facade stores its original Message objects in a compatibility list and separately forwards message text to the expanded service using its default rules (there are no default classification rules, so those forwarded messages route to OTHER).
- Kill aggregation accepts structured events only. It does not parse chat text or merge visible Minecraft chat lines.
- Regex rules are validated before they are stored; rule IDs are limited to 128 characters and patterns to 2,048 characters.

## Existing API compatibility
The original package and public shapes are preserved:
- `ChatTriage.Lane` with FACTION, SYSTEM, KILLS, STAFF and OTHER.
- `ChatTriage.Message(Lane, String)`.
- `add(Message)`.
- `getMessages(Lane)`, returning an unmodifiable defensive copy.
- `clear()`.

The expanded engine is available from `getController()`. The legacy facade's lane lists retain the original behavior; expanded routing and history are managed separately by the controller.

## Java file inventory
- **ChatTriage.java** — Preserves the original Lane, Message, add, getMessages and clear facade while exposing the expanded controller.
- **InMemoryTriageLaneRepository.java** — Stores the five built-in lane definitions in a synchronized enum-keyed repository.
- **InMemoryTriageMessageRepository.java** — Stores bounded per-lane message lists and returns defensive, read-only snapshots.
- **InMemoryTriageRuleRepository.java** — Stores ordered classification rules with synchronized add, lookup, removal and snapshots.
- **SystemTriageClock.java** — Provides system wall-clock timestamps through the injectable clock contract.
- **TriageClock.java** — Defines the time source used by triage operations and deterministic integrations.
- **TriageController.java** — Provides UI-neutral routing, lane/rule management, search, validation, statistics, snapshots and clearing operations.
- **TriageFormatter.java** — Formats a triage message with local time, lane, optional sender and original text.
- **TriageKillAggregator.java** — Groups recent kill events by player within a configured time window and bounds retained events.
- **TriageKillEvent.java** — Represents a structured kill event with player, victim, optional weapon and timestamp.
- **TriageKillGroup.java** — Provides an immutable view of grouped kill events and their count/last timestamp.
- **TriageLane.java** — Defines FACTION, SYSTEM, KILLS, STAFF and OTHER destinations.
- **TriageLaneDefinition.java** — Defines a lane's display name, enabled state and message-retention capacity.
- **TriageLaneRepository.java** — Defines lane-definition lookup, update and snapshot operations.
- **TriageMatchMode.java** — Defines CONTAINS, EXACT, PREFIX and REGEX classification strategies.
- **TriageMessage.java** — Stores immutable message identity, text, sender, source, destination lane and timestamp.
- **TriageMessageRepository.java** — Defines per-lane message insertion, retrieval, global snapshots and clearing.
- **TriageResultCode.java** — Defines stable routing outcomes including disabled, invalid, routed and disabled-lane states.
- **TriageRouteResult.java** — Returns routing status, primary message, all selected destinations and explanatory detail.
- **TriageRule.java** — Defines an immutable classification rule with pattern, lane, matching mode, priority and flags.
- **TriageRuleValidation.java** — Carries immutable validation errors for one classification rule.
- **TriageRuleValidator.java** — Checks rule ID and pattern bounds and validates regular-expression syntax before a rule is stored.
- **TriageRuleValidation.java** — Carries immutable validation errors for one classification rule.
- **TriageRuleValidator.java** — Checks rule ID and pattern bounds and validates regular-expression syntax before a rule is stored.
- **TriageRuleMatch.java** — Stores the matched rule and the first matched character range.
- **TriageRuleMatcher.java** — Evaluates exact, prefix, substring and regular-expression rules with optional case sensitivity.
- **TriageRuleRepository.java** — Defines rule insertion, removal, lookup and ordered snapshot operations.
- **TriageSearchMatch.java** — Carries a matching message and the matching text range.
- **TriageSearchQuery.java** — Defines optional text, sender, lane, inclusive time range and result limit filters.
- **TriageSearchService.java** — Searches supplied triage messages by text, sender, lane and time, returning newest-first matches.
- **TriageService.java** — Coordinates classification, priority ordering, multi-lane routing, retention, unread counts, configurable kill aggregation, search and snapshots.
- **TriageSettings.java** — Defines global enablement, message bounds, lane capacity, multi-match routing and kill aggregation limits.
- **TriageSettingsValidation.java** — Carries an immutable list of triage settings validation errors.
- **TriageSettingsValidator.java** — Validates triage configuration and positive capacity/time-window limits.
- **TriageSnapshot.java** — Captures immutable settings, lane definitions, rules, messages and unread counters.
- **TriageStatistics.java** — Reports retained message counts per lane.
- **TriageUnreadTracker.java** — Tracks unread counts per lane and resets counts when a lane is marked read.

## Example
```java
TriageService service = TriageService.createDefault();
TriageController controller = new TriageController(service);
controller.addRule(new TriageRule(
    "staff-prefix", "[STAFF]", TriageLane.STAFF,
    TriageMatchMode.PREFIX, 100, true, false
));
TriageRouteResult result = controller.route(
    "msg-1", "[STAFF] Check this", "Moderator", "server",
    System.currentTimeMillis(), false
);
```

## Boundaries and verification
- Caller-supplied messages only; no Forge chat listener, Mixin, event-bus registration, live chat UI, lane rendering or keybind.
- No automatic server-specific faction/system/staff/kill patterns are shipped; rules must be supplied by a caller.
- Kill aggregation is a structured-event API, not automatic kill-feed parsing or kill-message collapsing in rendered chat.
- No persistent storage, Supabase, telemetry, network transport, rank/permission integration, AlphaClient Core or AlphaLauncher changes.
- Compilation, automated tests, Java 8 / Forge compatibility and in-game behavior have not been verified.
