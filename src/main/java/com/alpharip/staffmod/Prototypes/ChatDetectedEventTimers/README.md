# ChatDetectedEventTimers Prototype

## Purpose

This standalone prototype converts configured chat-message patterns into named countdown timers. A caller supplies each received chat message; matching rules create or refresh their associated timers. It does not assume any server-specific chat wording or event duration.

## Java file inventory

- **ChatDetectedEventTimers.java** — Compatibility facade preserving the original manual start, remaining-time, remove and end-time API while exposing caller-driven message processing.
- **ChatDetectedEventTimersService.java** — Coordinates ordered rule evaluation, timer upsert, message validation, timer capacity, expiry cleanup and immutable snapshots; deadline addition is overflow-guarded.
- **ChatEventRule.java** — Immutable rule containing ID, timer name, regular expression, positive duration, enabled state and case-sensitivity option; rejects malformed expressions.
- **ChatEventRuleMatch.java** — Immutable match metadata containing the matched rule ID, timer name and duration without retaining raw chat text.
- **ChatEventRuleMatcher.java** — Evaluates a rule expression against supplied text using the configured case-sensitivity behavior.
- **ChatEventRuleRepository.java** — Storage contract for ordered rule insertion, lookup, removal and snapshots.
- **InMemoryChatEventRuleRepository.java** — Synchronized insertion-ordered process-local rule repository with immutable defensive snapshots.
- **ChatEventTimer.java** — Immutable countdown record containing name, start time, duration, deadline and optional source-message text.
- **ChatEventTimerRepository.java** — Storage contract for timer upsert, case-insensitive lookup, existence, removal and snapshots.
- **InMemoryChatEventTimerRepository.java** — Synchronized insertion-ordered timer repository keyed by normalized case-insensitive names.
- **ChatEventDetectionRequest.java** — Immutable chat-message text and receive timestamp supplied by an external adapter.
- **ChatEventDetectionStatus.java** — Stable processing outcomes for match, no match, disabled state, invalid input and timer-capacity exhaustion.
- **ChatEventDetectionResult.java** — Immutable processing outcome, diagnostic message and defensive list of created or refreshed timers.
- **ChatEventTimerSettings.java** — Immutable validated settings for enable state, source-message retention, maximum timer count and message length.
- **ChatEventTimerSnapshot.java** — Immutable snapshot of rules, timers, enable state and capture timestamp, with a derived active-timer view.
- **ChatEventTimerController.java** — UI-neutral entry point for rule management, supplied message handling, timer removal and snapshot retrieval.
- **ChatEventTimerFormatter.java** — Formats countdowns as MM:SS or H:MM:SS without Minecraft renderer dependencies.
- **ChatEventTimerValidator.java** — Reusable validation for rule fields, regular-expression syntax and bounded chat input.
- **ChatEventTimerClock.java** — Injectable clock interface for deterministic tests and future integrations.
- **SystemChatEventTimerClock.java** — Default clock implementation backed by System.currentTimeMillis().

## Processing model

1. An approved adapter receives a chat message and creates a ChatEventDetectionRequest.
2. The service checks that the feature is enabled and that the supplied message is non-empty and within the configured length.
3. Enabled rules are evaluated in insertion order. Each matching rule creates or refreshes its named timer.
4. Timer names are case-insensitive in storage. A later matching event with the same name replaces its deadline.
5. Expired timers are removed before the configured capacity is checked. When the limit is reached, remaining rules are skipped and the result distinguishes a full rejection from a partial match.
6. Callers request snapshots using an explicit timestamp. Expired timers can be removed through the service.

## Example

    ChatDetectedEventTimers timers = new ChatDetectedEventTimers();
    ChatEventRule rule = new ChatEventRule(
            "supply-drop", "Supply Drop", "supply drop in 5 minutes",
            300000L, true, false);

    timers.getService().addRule(rule);
    ChatEventDetectionResult result =
            timers.onChatMessage("A supply drop in 5 minutes!", 100000L);

    long remaining = timers.getRemainingMillis("Supply Drop", 101000L);

The expression and duration above are illustrative only. They are not a verified Alpha server message format. Rules must be configured for the actual server.

## Compatibility and overlap

- The original facade methods remain available with their prior manual-map semantics: case-sensitive keys, start(String,long,long), getRemainingMillis(String,long), remove(String), and a live unmodifiable getEndTimes() view. Rule-generated timers are stored separately and accessed through the service.
- Existing staffops/ideas/ChatEventTimers.java is a separate manual named-timer foundation and was inspected but not changed.
- Existing staffops/ideas/ChatTimerHud.java is a separate HUD-oriented timer foundation and was inspected but not changed.
- This prototype does not replace either of those files or silently merge their APIs.

## Boundaries

- No Forge chat listener, event-bus registration, Minecraft GUI, HUD renderer, keybind or module lifecycle hook is installed.
- No server-specific regular expressions or durations are preconfigured.
- Rules and timers are held in memory only and are lost when the process exits.
- Source messages are not retained by default. If explicitly enabled, matching source text is stored in the timer record in memory.
- No Supabase, remote persistence, telemetry, rank/permission changes, AlphaClient Core integration or AlphaLauncher changes are included.

## Verification status

- Source files and package declarations were inspected after creation.
- Structural checks are part of the implementation handoff.
- Compilation, automated tests, Java 8/Forge compatibility, actual server message matching, timer behavior in Minecraft, GUI/HUD rendering and event-bus integration have not been verified.
