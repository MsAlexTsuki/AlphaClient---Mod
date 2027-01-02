# ChatMentionAlerts Prototype

## Purpose

ChatMentionAlerts detects configured player names and aliases in chat text supplied by a caller. It turns successful rule matches into structured mention-alert records and provides rule management, cooldown handling, bounded history, searching, import/export helpers and statistics.

The prototype is deliberately separate from ChatKeywordAlerts. It focuses on identity/token mentions and retains the original ChatMentionAlerts facade API.

## Detection model

- Rules have stable IDs, tokens, optional owner labels, match modes, alert categories, priority, enabled state, case sensitivity and cooldown.
- Matching modes:
  - `EXACT_TOKEN`: token must have a non-token character or message boundary on both sides.
  - `PREFIX_TOKEN`: token must have a left boundary; trailing characters are allowed.
  - `CONTAINS`: any substring occurrence is accepted.
- Token characters are letters, digits, underscore and hyphen.
- Rules execute by descending priority, then ascending rule ID.
- Each rule can produce at most one match per message.
- Cooldowns are tracked per rule.
- Multiple alerts per message are enabled by default.
- Rule matching is case-insensitive by default through the default player and alias factories; each rule can override this.

## Defaults

- Enabled: `true`.
- Case-sensitive by default: `false`.
- Multiple alerts per message: `true`.
- Maximum rules: `256`.
- Maximum alert history: `2000`.
- Maximum message length: `12000`.
- Player-name and alias presets use exact-token matching, priority 100/50 and a 1500 ms cooldown.

## Example

```java
ChatMentionAlertService service = ChatMentionAlertService.createDefault(ChatMentionAlertSettings.defaults());
ChatMentionAlertController controller = new ChatMentionAlertController(service);

controller.saveRule(MentionRuleDefaults.playerName("player.me", "ExamplePlayer"));
MentionDetectionRequest request = new MentionDetectionRequest(
        "chat-1", "Hello ExamplePlayer!", "OtherPlayer", "CHAT", System.currentTimeMillis());
MentionDetectionResponse response = controller.process(request);
```

## Import/export format

Rule imports use six pipe-delimited fields:

`id|token|mode|type|priority|cooldownMillis`

Supported enum names are the exact Java enum constants. Blank lines and lines beginning with `#` are ignored. Invalid lines are reported independently. The export helper writes the same six-field representation.

## Java file inventory

- `ChatMentionAlerts.java` — Compatibility facade preserving the original enabled flag and record methods while exposing the new service and controller.
- `MentionMatchMode.java` — Defines exact-token, prefix-token and contains matching semantics.
- `MentionAlertType.java` — Classifies direct, alias and broadcast mention alerts.
- `MentionRule.java` — Immutable configurable mention rule with token, owner, priority, match mode, case sensitivity and cooldown.
- `MentionRuleRepository.java` — Defines rule persistence operations.
- `InMemoryMentionRuleRepository.java` — Provides synchronized insertion-ordered in-memory rule storage.
- `MentionRuleValidator.java` — Validates rule IDs, token lengths and cooldown bounds.
- `MentionDetectionRequest.java` — Carries explicit caller-supplied chat text and metadata.
- `MentionMatch.java` — Stores the matched token and its original message offsets.
- `MentionDetectionResult.java` — Returns matched mentions and rules suppressed by cooldown.
- `MentionTokenMatcher.java` — Finds token matches while applying configured boundaries and case handling.
- `MentionCooldownTracker.java` — Tracks per-rule alert cooldown timestamps.
- `MentionAlert.java` — Immutable alert record containing sender, source, rule and match location.
- `MentionAlertRepository.java` — Defines alert-history storage operations.
- `InMemoryMentionAlertRepository.java` — Implements synchronized bounded in-memory alert history.
- `ChatMentionAlertSettings.java` — Stores global enablement, multiple-alert behavior and capacity limits.
- `ChatMentionAlertSettingsValidator.java` — Validates global rule, alert and message-size limits.
- `MentionDetectionStatus.java` — Defines processed, disabled and invalid-input outcomes.
- `MentionDetectionResponse.java` — Combines detection status, matches and generated-alert count.
- `MentionAlertIdSequence.java` — Generates synchronized monotonic alert IDs.
- `MentionDetectionService.java` — Evaluates enabled rules in priority order and applies per-rule cooldowns.
- `MentionAlertSearchQuery.java` — Defines optional alert search filters.
- `MentionAlertSearchService.java` — Searches alerts by token, sender, rule, category and time range.
- `MentionAlertFormatter.java` — Formats alert records as plain text.
- `ChatMentionAlertService.java` — Coordinates rules, detection, cooldowns, settings and alert history.
- `ChatMentionAlertSnapshot.java` — Provides immutable snapshots of settings, rules and alert history.
- `ChatMentionAlertController.java` — Exposes UI-neutral rule management, detection, history search, export and snapshots.
- `MentionRuleImportResult.java` — Reports imported rule count and line-specific errors.
- `MentionRuleImportService.java` — Imports six-field pipe-delimited rule definitions with per-line validation.
- `MentionRuleExportFormatter.java` — Exports rule definitions to the documented text format.
- `MentionRuleSearchService.java` — Searches rule IDs, tokens and owner labels.
- `MentionRuleDefaults.java` — Creates explicit player-name and alias rule presets.
- `MentionAlertStatistics.java` — Stores immutable totals grouped by alert category.
- `MentionAlertStatisticsService.java` — Calculates alert counts by category.
- `MentionAlertDeduplicator.java` — Extracts unique rule IDs from one detection result.

## Boundaries and verification

- Processing is caller-driven. No Forge chat listener, event bus registration, Mixin or automatic chat interception is included.
- The prototype creates structured alert records only. No sound, toast, chat component, HUD, GUI, keybind or notification renderer is included.
- Player identity is not discovered automatically; names and aliases must be configured by a caller.
- Repositories are in-memory only. Rules, cooldowns and alert history do not survive process restarts.
- No Supabase, network synchronization, telemetry, rank/permission integration, AlphaClient Core integration or AlphaLauncher changes are included.
- Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.
