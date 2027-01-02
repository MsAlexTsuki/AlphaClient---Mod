# ChatWordFilter Prototype

## Purpose
This prototype expands the original caller-driven word filter into a configurable rule engine. It preserves the original facade and its word/options/record APIs while exposing categories, matching modes, actions, validation, bounded records, search, export formatting and immutable snapshots.

## Preserved compatibility API
The facade remains in `com.alpharip.staffmod.staffops.ideas.ChatWordFilter`. It preserves:
- `FEATURE_NAME` and `DESCRIPTION`
- `isEnabled()` / `setEnabled(boolean)`
- `setOption`, `getOption`, `getOptions`
- `record`, `getRecords`, `searchRecords`, `clearRecords`
- `addWord`, `containsBlockedWord`, `filter`

Legacy `addWord` and `containsBlockedWord` retain case-insensitive substring semantics. The expanded service is available through `getService()` and `getController()`.

## Features and semantics
- Categories: GENERAL, PROFANITY, SPAM, ADVERTISING, PERSONAL_INFORMATION and CUSTOM.
- Matching: SUBSTRING, WHOLE_WORD, PREFIX, EXACT and REGEX.
- Actions: BLOCK, REPLACE, FLAG and ALLOW.
- Rules are evaluated by descending priority; stable sorting preserves insertion order for equal priorities. The first matching enabled rule decides the result.
- Case sensitivity is configured per rule. Whole-word matching treats letters, digits and underscore as word characters.
- Regex syntax is validated before insertion. Input, rule and history capacities are bounded.
- Records are retained newest-last and searched newest-first by optional text, sender, source and inclusive timestamp range.
- Export formatting returns escaped TSV text only; it does not write files or access the clipboard.
- Repositories are synchronized, in-memory implementations. Data is lost when the process exits.

## Integration boundaries
Callers supply the message, sender, source and timestamp. The service returns a decision; it does not intercept Forge chat events, cancel messages, render highlights, send notifications, or apply server-side moderation. No disk persistence, Supabase, telemetry, rank/permission changes, AlphaClient Core integration or AlphaLauncher changes are included. Existing ChatFilter, StaffChatFilter and ChatTriage remain separate and unchanged.

## Java file inventory
- **ChatWordFilter.java** — Compatibility facade preserving FEATURE_NAME, DESCRIPTION, enablement, options, records, search, word registration, containsBlockedWord and filter; delegates expanded rule management through a controller while preserving legacy substring behavior.
- **ChatWordFilterSettings.java** — undefined
- **InMemoryWordFilterRecordRepository.java** — Implements synchronized bounded process-local record history with oldest-entry eviction.
- **InMemoryWordFilterRepository.java** — Implements synchronized insertion-ordered process-local rule storage with defensive snapshots.
- **WordFilterAction.java** — Defines BLOCK, REPLACE, FLAG and ALLOW outcomes interpreted by the caller; no automatic chat cancellation or UI rendering.
- **WordFilterCategory.java** — Groups rules into GENERAL, PROFANITY, SPAM, ADVERTISING, PERSONAL_INFORMATION and CUSTOM categories.
- **WordFilterController.java** — Provides a UI-neutral API for rule management, message processing, record search, clearing and snapshots.
- **WordFilterDecision.java** — Immutable result containing status, original/output text, displayability, diagnostic message and matched-rule offsets.
- **WordFilterExportFormatter.java** — Formats rule definitions as escaped tab-separated text without writing files or accessing the clipboard.
- **WordFilterMatch.java** — Stores the matched rule and half-open character offsets in the original message.
- **WordFilterMatchMode.java** — Defines SUBSTRING, WHOLE_WORD, PREFIX, EXACT and REGEX matching semantics.
- **WordFilterMatcher.java** — Implements all five matching modes and returns the first matching range, preserving original-text offsets.
- **WordFilterRecord.java** — Stores an immutable record of timestamp, sender, source, original text, matched rule ID and action.
- **WordFilterRecordQuery.java** — Defines optional text, sender, source, timestamp-range and result-limit filters for record search.
- **WordFilterRecordRepository.java** — Defines append, snapshot and clear operations for filter history.
- **WordFilterRecordSearchService.java** — Searches retained records newest-first by text, sender, source and inclusive timestamp range.
- **WordFilterRepository.java** — Defines insertion, lookup, removal, ordered snapshots, clear and count operations for word rules.
- **WordFilterRequest.java** — Carries caller-supplied message text, source, sender and receive timestamp into the service.
- **WordFilterResultCode.java** — Defines stable processing and rule-management outcomes including blocked, replaced, flagged, allowed and validation states.
- **WordFilterRule.java** — Defines immutable rule identity, term, category, matching mode, action, replacement, priority and case/enable flags.
- **WordFilterRuleValidator.java** — Validates rule identity, term bounds, required fields and regular-expression syntax before insertion.
- **WordFilterService.java** — Coordinates validation, deterministic priority ordering, first-match evaluation, action decisions, bounded history, search and snapshots.
- **WordFilterSettingsValidation.java** — Carries an immutable list of settings validation errors.
- **WordFilterSettingsValidator.java** — Checks configured rule, message and history limits against supported ranges.
- **WordFilterSnapshot.java** — Captures immutable settings, ordered rules and retained history for diagnostics or a future settings screen.

## Verification
Source structure and documentation inventory were checked. Compilation, automated tests, Java 8 / Forge 1.8.9 compatibility, adversarial regex performance and in-game behavior have not been verified.
