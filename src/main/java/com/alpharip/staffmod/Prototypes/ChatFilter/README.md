# ChatFilter Prototype

## Purpose

This prototype expands the original keyword-filter idea into a configurable, deterministic rule engine. A caller supplies each chat line; the service evaluates enabled rules and returns a display decision. The prototype does not register Minecraft events, hide messages in the live chat UI or send modified messages.

## Preserved original API

The compatibility facade remains at:

`com.alpharip.staffmod.staffops.ideas.ChatFilter`

The original public methods are preserved:

- `addKeyword(String)`
- `removeKeyword(String)`
- `matches(String)`
- `shouldDisplay(String)`
- `setHideNonMatches(boolean)`
- `getKeywords()`

Legacy keyword behavior remains case-insensitive substring matching. `getKeywords()` returns an unmodifiable defensive copy. The `hideNonMatches` flag only affects the legacy `shouldDisplay` method.

## Features

- Multiple named rules and optional rule groups.
- Exact, prefix, suffix, substring and regular-expression matching.
- Configurable case sensitivity per rule.
- Rule actions: SHOW (allow), HIDE, HIGHLIGHT and REPLACE.
- Deterministic priority ordering; the first matching enabled rule decides the result.
- Disabled rules and disabled or missing referenced groups are skipped.
- Bounded rule count, input length and pattern length.
- Regex syntax validation before a rule is stored.
- Immutable request, match, decision and snapshot models.
- Synchronized insertion-ordered in-memory repositories.
- Rule search by ID, pattern and group ID.
- Tab-separated escaped rule export formatting for caller-controlled use.

## Java file inventory

- **ChatFilter.java** — Compatibility facade preserving addKeyword, removeKeyword, matches, shouldDisplay, setHideNonMatches and getKeywords; legacy matching remains case-insensitive substring matching.
- **ChatFilterAction.java** — Defines SHOW, HIDE, HIGHLIGHT and REPLACE outcomes for a matching rule.
- **ChatFilterController.java** — Exposes UI-neutral rule/group management, evaluation and snapshot operations.
- **ChatFilterDecision.java** — Immutable result containing status, action, original/output text and matched-rule metadata; it does not dispatch chat.
- **ChatFilterExportFormatter.java** — Formats rules as escaped tab-separated text for caller-controlled export; it does not write files.
- **ChatFilterGroup.java** — Immutable named group that can enable or disable its associated rules as a unit.
- **ChatFilterGroupRepository.java** — Defines group insertion/replacement, lookup, removal and snapshot operations.
- **ChatFilterMatch.java** — Stores the matched rule and the start/end character offsets of its first match.
- **ChatFilterMatchMode.java** — Defines CONTAINS, EXACT, PREFIX, SUFFIX and REGEX matching strategies.
- **ChatFilterRequest.java** — Carries caller-supplied chat text, optional source label and receive timestamp.
- **ChatFilterResultCode.java** — Defines stable evaluation and management outcome codes.
- **ChatFilterRule.java** — Immutable rule definition containing identity, optional group, pattern, strategy, action, replacement, priority and enabled/case flags.
- **ChatFilterRuleMatcher.java** — Implements exact, prefix, suffix, substring and regular-expression matching and returns the first character range.
- **ChatFilterRuleRepository.java** — Defines rule insertion/replacement, lookup, removal, snapshot, count and clear operations.
- **ChatFilterRuleSearchQuery.java** — Defines bounded rule search text and case-sensitivity options.
- **ChatFilterRuleSearchService.java** — Searches rule IDs, patterns and group IDs without mutating repository state.
- **ChatFilterService.java** — Coordinates validation, rule/group management, priority ordering and first-match decisions; applies replacement to the supplied string only.
- **ChatFilterSettings.java** — Defines global enable state and limits for rule count, input length and pattern length.
- **ChatFilterSettingsValidation.java** — Returns an immutable list of configuration errors.
- **ChatFilterSettingsValidator.java** — Checks positive bounded rule, input and pattern limits before service creation.
- **ChatFilterSnapshot.java** — Provides an immutable view of current settings, rules and groups.
- **InMemoryChatFilterGroupRepository.java** — Implements synchronized insertion-ordered process-local group storage.
- **InMemoryChatFilterRuleRepository.java** — Implements synchronized insertion-ordered process-local rule storage with defensive snapshots.

## Evaluation semantics

1. A disabled service returns `DISABLED`.
2. Null, blank or oversized input returns a validation outcome without evaluating rules.
3. Enabled rules are evaluated by descending numeric priority. Equal-priority rules retain repository insertion order because Java's list sort is stable.
4. A rule assigned to a group is active only while that group exists and is enabled. Rules without a group are evaluated normally.
5. The first matching rule decides the outcome. SHOW and HIGHLIGHT preserve the original text; HIDE marks the line as not displayable; REPLACE substitutes only the matched range in the returned output text.
6. No match returns SHOW with the original text.

The engine deliberately does not combine multiple rule actions. A future UI or integration must decide how HIGHLIGHT is rendered.

## Example

```java
ChatFilterService service = new ChatFilterService();
service.addRule(new ChatFilterRule(
    "staff-warning", "moderation", "warning",
    ChatFilterMatchMode.CONTAINS, ChatFilterAction.HIGHLIGHT,
    "", 100, true, false
));
service.addGroup(new ChatFilterGroup("moderation", "Moderation", true));

ChatFilterDecision decision = service.evaluate(
    new ChatFilterRequest("A warning message", "server-chat", System.currentTimeMillis())
);
if (decision.isMatched()) {
    // A future chat adapter can interpret decision.getAction().
}
```

## Relationship to existing code

- `staffops/ideas/ChatWordFilter.java` remains unchanged. It has a separate options/record API and replacement helper.
- `hud/StaffChatFilter.java` remains unchanged. It already contains a Forge listener and local hide-term behavior.
- `hud/StaffChatSearch.java` remains unchanged. It provides separate chat search and overlay behavior.
- `staffops/ideas/ChatTriage.java` remains unchanged. It models chat lanes rather than rule evaluation.

This prototype does not replace or silently alter any of those modules.

## Storage and integration boundaries

The default repositories are in-memory only. Rules and groups are lost when the process exits. Export formatting returns text and does not access the file system or clipboard.

Not included:
- Forge event registration, Mixin hooks or live chat interception.
- Actual chat rendering, highlight colors or UI controls.
- Automatic server-message classification or server-specific patterns.
- Disk persistence, Supabase, telemetry or network transport.
- Rank/permission enforcement or AlphaClient Core integration.
- AlphaLauncher changes.

## Verification status

The original source and related chat-filter/search modules were inspected. Compilation, automated tests, Java 8/Forge compatibility, regex performance under adversarial input and in-game behavior have not been verified.
