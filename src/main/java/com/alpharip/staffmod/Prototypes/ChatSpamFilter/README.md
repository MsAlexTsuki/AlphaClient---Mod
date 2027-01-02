# ChatSpamFilter Prototype

## Purpose

ChatSpamFilter is a caller-driven, in-memory spam analysis engine for chat messages. It evaluates each supplied message against multiple independent signals, applies configurable category rules, combines weighted scores, and records detections with per-player cooldowns.

It is a detection and decision prototype. A returned spam decision does not itself hide, delete, mute, kick, punish or report a player.

## Detection categories

- **Duplicate:** normalized message equals the player's previous message within the duplicate window.
- **Flood:** the player's message count in the rolling time window exceeds the configured limit.
- **Similarity:** token-set Jaccard similarity with the previous message reaches the configured ratio.
- **Repeated characters:** a consecutive repeated-character run reaches the configured length.
- **Excessive caps:** a message contains enough letters and its uppercase-letter ratio reaches the configured threshold.
- **Link flood:** the number of detected HTTP(S) or www links exceeds the configured limit.

Every category has an independently configurable rule with enabled state, minimum raw signal threshold and score weight. Accepted and detected decisions are returned with findings; only detections that pass the aggregate score threshold are retained in alert history.

## Default settings

- Enabled: `true`
- Aggregate detection score: `60`
- Maximum message length: `12,000` characters
- Maximum tracked players: `2,048`
- Alert history capacity: `2,000`
- Flood window: `5,000 ms`
- Flood message limit: `6` messages (detection begins when the next message exceeds this count)
- Duplicate window: `10,000 ms`
- Similarity threshold: `0.88`
- Repeated-character limit: `8`
- Caps minimum letters: `12`
- Caps ratio threshold: `0.80`
- Link limit: `2`
- Per-player alert cooldown: `3,000 ms`

All settings are validated before the service is created. Category rules default to enabled with threshold 55 and weight 100.

## Architecture and Java inventory

- **ChatSpamFilter.java** — Compatibility facade in the original idea package; preserves enabled and record methods and exposes the expanded spam controller.
- **InMemorySpamHistoryRepository.java** — Implements synchronized bounded history with oldest-entry eviction and defensive snapshots.
- **InMemorySpamRuleRepository.java** — Provides synchronized process-local rule storage and initializes a default rule for every category.
- **SpamCategory.java** — Defines duplicate, flood, similarity, repeated-character, excessive-caps and link-flood detection categories.
- **SpamController.java** — Exposes UI-neutral message processing, rule management, history search/clear, player reset and snapshots.
- **SpamCooldownTracker.java** — Tracks per-player alert cooldown timestamps and supports targeted or global clearing.
- **SpamDecision.java** — Returns an immutable per-message decision, score, findings and diagnostic message.
- **SpamDetector.java** — Evaluates duplicate, near-duplicate, flood, repeated-character, caps and link-flood signals from caller-supplied messages and player state.
- **SpamFinding.java** — Stores a final category, severity, weighted score and human-readable detection detail.
- **SpamHistoryEntry.java** — Stores immutable alert history with player, original message, timestamp, score and findings.
- **SpamHistoryFormatter.java** — Formats alert entries and individual findings as readable timestamped plain text.
- **SpamHistoryQuery.java** — Defines optional player and inclusive timestamp filters plus a result limit.
- **SpamHistoryRepository.java** — Defines append, snapshot, clear and count operations for alert history.
- **SpamHistorySearchService.java** — Searches retained alert history newest-first by player and time range.
- **SpamPlayerState.java** — Tracks a player's rolling message timestamps, previous message and aggregate message/detection counters.
- **SpamPlayerTracker.java** — Maintains bounded per-player states and evicts the oldest tracked player when capacity is reached.
- **SpamRequest.java** — Validates and carries a caller-supplied player ID, chat message and timestamp.
- **SpamResultCode.java** — Defines stable processing outcomes for accepted, detected, disabled, invalid, cooldown and limit cases.
- **SpamRule.java** — Defines per-category enablement, minimum raw signal threshold and score weight.
- **SpamRuleRepository.java** — Defines storage operations for category-specific spam rules.
- **SpamService.java** — Coordinates validation, per-player state, detection, rule thresholds/weights, cooldowns, history and aggregate statistics.
- **SpamSettings.java** — Defines global enablement and bounds for score, message length, players, history, flood window, duplicate window, similarity, caps, links and cooldown.
- **SpamSettingsValidation.java** — Carries an immutable list of settings validation errors.
- **SpamSettingsValidator.java** — Validates numeric ranges and rejects NaN or infinite similarity/caps ratios.
- **SpamSeverity.java** — Defines LOW, MEDIUM, HIGH and CRITICAL severity levels.
- **SpamSignal.java** — Represents a raw detector signal before configurable rule threshold and weight are applied.
- **SpamSimilarity.java** — Calculates token-set Jaccard similarity to detect near-duplicate messages without external libraries.
- **SpamSnapshot.java** — Combines settings, rule definitions, alert history and statistics in an immutable snapshot.
- **SpamStatistics.java** — Reports tracked players, retained alerts, processed messages and detected messages.
- **SpamTextAnalyzer.java** — Counts links, finds repeated character runs, calculates uppercase ratio and normalizes message text.

## Example

```java
SpamSettings settings = SpamSettings.defaults();
SpamService service = new SpamService(
    settings,
    new InMemorySpamRuleRepository(),
    new InMemorySpamHistoryRepository(settings.getHistoryCapacity())
);
SpamController controller = new SpamController(service);

SpamDecision decision = controller.process(
    new SpamRequest("Player123", "SAME MESSAGE SAME MESSAGE", System.currentTimeMillis())
);
if (decision.isSpam()) {
    // A separately approved chat adapter may interpret this decision.
}
```

## Important behavior and limitations

- Callers must supply the player ID, message and timestamp. There is no automatic Minecraft chat capture.
- Flood tracking uses a rolling timestamp deque per player. Out-of-order timestamps are not treated as a supported event-stream ordering guarantee.
- Similarity compares the current message only with the immediately previous message for that player; it is not a full transcript similarity index.
- Link detection is a simple URL-pattern count, not URL reputation or safety analysis.
- Repeated-character and caps checks are heuristic signals and can produce false positives. Thresholds require server-specific tuning.
- Per-player state is bounded; when capacity is reached, the oldest tracked player state is evicted.
- A per-player cooldown suppresses additional history entries during the cooldown; it does not change the message's content or apply a punishment.
- Rules, player state, cooldowns and alert history are process-local and are lost on restart.

## Integration boundaries

- No Forge listener, event-bus registration, Mixin, GUI, HUD or keybind is included.
- No automatic hiding, message cancellation, muting, kicking, banning or staff notification is performed.
- No disk persistence, Supabase, network calls, telemetry or server-side enforcement is included.
- No rank or permission changes, AlphaClient Core integration or AlphaLauncher changes are included.
- Existing ChatFilter, ChatKeywordAlerts, ChatManager, ChatHistory and ChatSearch prototypes are left unchanged.

## Verification

The source and documentation were reviewed for structural consistency. Compilation, automated tests, Java 8 / Forge 1.8.9 compatibility, server-specific threshold suitability and in-game behavior have not been verified.
