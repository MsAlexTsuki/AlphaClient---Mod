# ChatKeywordAlerts prototype

## Purpose

This prototype provides a caller-driven keyword alert engine for chat lines supplied by a future Minecraft/Forge adapter. It is intentionally UI-neutral and process-local. It does not install a listener, display notifications, play sounds, or communicate with Alpha Launcher.

## Architecture and Java file inventory

- **ChatKeywordAlerts.java** — Compatibility facade preserving the original enabled flag and record-list API; exposes the expanded controller.
- **ChatKeywordMatchMode.java** — Defines CONTAINS, EXACT, PREFIX, SUFFIX and REGEX matching modes.
- **ChatKeywordAlertAction.java** — Describes notification, sound, or combined presentation requested by a rule.
- **ChatKeywordRule.java** — Immutable rule containing ID, keyword, matching mode, case policy, enabled state, priority, cooldown and action.
- **ChatKeywordRuleRepository.java** — Defines rule save, lookup, removal, snapshot and clear operations.
- **InMemoryChatKeywordRuleRepository.java** — Provides synchronized insertion-ordered process-local rule storage with defensive snapshots.
- **ChatKeywordAlertRequest.java** — Carries caller-supplied message, sender, source and timestamp with basic validation.
- **ChatKeywordMatch.java** — Stores the matched rule and half-open character offsets in the original message.
- **ChatKeywordMatcher.java** — Implements five matching modes and returns the first matching range while handling invalid regular expressions safely.
- **ChatKeywordAlert.java** — Immutable generated alert containing rule identity, original message metadata, timestamp, match range and requested action.
- **ChatKeywordAlertStatus.java** — Defines stable processing and rule-management outcome codes.
- **ChatKeywordAlertResult.java** — Carries an immutable list of generated alerts with a status and diagnostic message.
- **ChatKeywordAlertSettings.java** — Defines global enable state and limits for rules, input length, alerts per message and history capacity.
- **ChatKeywordAlertSettingsValidation.java** — Provides an immutable settings validation report.
- **ChatKeywordAlertSettingsValidator.java** — Checks configured bounds before the service is constructed.
- **ChatKeywordAlertHistoryRepository.java** — Defines add, snapshot and clear operations for alert history.
- **InMemoryChatKeywordAlertHistoryRepository.java** — Stores a bounded, synchronized, process-local alert history.
- **ChatKeywordAlertClock.java** — Defines an injectable clock boundary for deterministic cooldown handling.
- **SystemChatKeywordAlertClock.java** — Provides the system millisecond clock implementation.
- **ChatKeywordCooldownTracker.java** — Tracks per-rule cooldown timestamps and supports clearing individual or all cooldowns.
- **ChatKeywordAlertService.java** — Coordinates ordered rule evaluation, cooldown checks, alert creation, rule management and history.
- **ChatKeywordAlertQuery.java** — Defines bounded text, rule-ID and inclusive timestamp filters for alert-history search.
- **ChatKeywordAlertSearchService.java** — Searches supplied alert snapshots newest-first without mutating stored history.
- **ChatKeywordAlertSnapshot.java** — Provides an immutable combined view of settings, rules and generated alerts.
- **ChatKeywordAlertFormatter.java** — Formats alert history as plain text without file or clipboard access.
- **ChatKeywordAlertController.java** — Exposes UI-neutral processing, rule management, history search, export and snapshot operations.
- **ChatKeywordAlertImportResult.java** — Carries imported rule count and per-line import errors.
- **ChatKeywordAlertImportService.java** — Imports pipe-delimited rule definitions and reports invalid lines independently.
- **ChatKeywordAlertExportFormatter.java** — Formats rules as a stable pipe-delimited text representation.
- **ChatKeywordAlertRuleSearch.java** — Searches rule IDs and keyword text using case-insensitive substring matching.

## Default behavior

- Alerts are enabled by default in the expanded service.
- Rules are evaluated by descending priority, then ascending rule ID for deterministic ordering.
- Matching is case-insensitive unless a rule opts into case sensitivity.
- Supported matching modes are contains, exact, prefix, suffix and regular expression.
- Each rule has an independent cooldown. A zero cooldown allows every matching message to create an alert.
- Processing is bounded by the maximum message length, rules count, alerts per message and retained history.
- Alert history and rule storage are in-memory only.
- Notification/sound values are intent metadata. No actual sound or desktop/game notification is delivered by this prototype.

## Example

```java
ChatKeywordAlertService service = new ChatKeywordAlertService(
    new InMemoryChatKeywordRuleRepository(),
    new InMemoryChatKeywordAlertHistoryRepository(),
    ChatKeywordAlertSettings.defaults()
);
ChatKeywordAlertController controller = new ChatKeywordAlertController(service);

controller.saveRule(new ChatKeywordRule(
    "staff-call", "help", ChatKeywordMatchMode.CONTAINS,
    false, true, 100, 5000L, ChatKeywordAlertAction.NOTIFICATION
));

ChatKeywordAlertResult result = controller.process(
    new ChatKeywordAlertRequest("Player needs help at spawn", "Player123", "GLOBAL", 1000L)
);
```

## Compatibility

The facade remains in `com.alpharip.staffmod.staffops.ideas.ChatKeywordAlerts` and preserves:
- `isEnabled()` and `setEnabled(boolean)`
- `addRecord(String)`
- `getRecords()` as an unmodifiable defensive snapshot
- `clearRecords()`

The legacy records list is retained independently from the new alert history.

## Related code and boundaries

- `Prototypes/ChatFilter/` was inspected for matching conventions and remains unchanged.
- `staffops/ideas/ChatMentionAlerts.java` was inspected and remains unchanged.
- `ChatHistory` remains the transcript prototype; this feature does not duplicate its storage.
- No Forge listener, event-bus registration, GUI, HUD, keybind, sound playback, notification renderer, disk persistence, Supabase, telemetry, rank/permission changes, AlphaClient Core integration or AlphaLauncher changes are included.
- Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.
