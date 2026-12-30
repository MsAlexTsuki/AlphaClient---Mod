# DectectionCenter — Expanded Combined Detection Center

**Branch:** `mod-ideas`
**Feature prototypes:** 54
**Java files after expansion:** 444
**Feature Java files:** 432 (eight per feature)
**Shared Core Java files:** 12

## Architecture

Each of the 54 ideas remains in its own folder. Every feature now contains:
1. The original Java class with its existing public API and behavior.
2. A feature module adapter that owns a feature service and publishes accepted records.
3. A feature-specific event validator.
4. An immutable typed record model.
5. A filter query supporting kind, text and timestamp ranges.
6. A bounded, synchronized repository with lookup, removal and defensive snapshots.
7. A feature analytics class with totals, per-kind counts, critical markers, timestamps, payload statistics and numeric averages.
8. A feature service that creates records, exposes the feature-specific operation, supports querying and generates analytics.
9. A README documenting the feature and every Java file.

## All 54 feature areas

- **DetectionAlertCenter** (`alerts`) — Collects and queries alert records from detection components.
- **DetectionAlertComparison** (`alerts`) — Compares alert records against reference labels and stores comparison outcomes.
- **DetectionAlertEscalation** (`alerts`) — Tracks escalation counts and escalation events by alert identifier.
- **DetectionAlertHistory** (`alerts`) — Maintains alert history entries and timestamped history queries.
- **DetectionAlertLevels** (`alerts`) — Defines ordered alert severity and records severity decisions for reporting.
- **DetectionAlertRouting** (`alerts`) — Maps alert levels to destinations and records routing decisions.
- **DetectionAlertSearch** (`alerts`) — Indexes alert text and supports filtered searches over stored alert records.
- **DetectionAlertSuppression** (`alerts`) — Tracks suppressed alert keys and records why an alert was suppressed.
- **DetectionBenchmarkSuite** (`performance`) — Stores benchmark measurements and calculates aggregate and percentile statistics.
- **DetectionBlacklist** (`policy`) — Maintains configured identifiers requiring special review and records policy changes.
- **DetectionContextWindow** (`context`) — Maintains bounded contextual records with searchable time and source filters.
- **DetectionCooldown** (`alerts`) — Tracks keyed cooldown decisions using caller-provided timestamps rather than a hidden clock.
- **DetectionCPUProfiler** (`performance`) — Stores CPU measurements and derives average, peak and trend summaries.
- **DetectionDebugConsole** (`debugging`) — Stores structured diagnostic messages with severity and searchable text.
- **DetectionDebugger** (`debugging`) — Organizes debug sessions, trace records and diagnostic state without attaching live game hooks.
- **DetectionDebugGraph** (`debugging`) — Stores named numeric debug series and supports graph-ready snapshots.
- **DetectionDebugOverlay** (`debugging`) — Stores overlay sections and key/value display entries for a future UI renderer.
- **DetectionDebugTimeline** (`debugging`) — Stores timestamped diagnostic markers and returns chronological debug traces.
- **DetectionEventAggregator** (`events`) — Aggregates event counts by category and exposes timestamped aggregate inputs.
- **DetectionEventCapture** (`events`) — Captures typed event records and maintains a bounded searchable capture history.
- **DetectionEventDeduplicator** (`events`) — Tracks event fingerprints and records accepted or duplicate decisions.
- **DetectionEventLogger** (`events`) — Stores structured event log entries with level-aware filtering and query support.
- **DetectionEventProfiler** (`performance`) — Aggregates event counters and event-rate measurements by event name.
- **DetectionEvidenceAutoLinker** (`evidence`) — Associates detection cases with evidence references and records link provenance.
- **DetectionExporter** (`data-transfer`) — Builds export-ready records and manifests without writing files or transmitting data.
- **DetectionGraph** (`visualization`) — Stores directed detection relationships and exposes graph-ready node and edge snapshots.
- **DetectionHeatmap** (`visualization`) — Aggregates event intensity by caller-defined heatmap cell and timestamp.
- **DetectionIgnoreList** (`policy`) — Maintains ignored identifiers and records explicit ignore-list changes.
- **DetectionImporter** (`data-transfer`) — Stages import records, validates them and exposes a reviewable import preview.
- **DetectionInvestigationAssistant** (`investigation`) — Tracks investigation cases, ordered steps and completion summaries for manual review.
- **DetectionMemoryProfiler** (`performance`) — Stores memory measurements and calculates averages, peaks and sample trends.
- **DetectionPerformanceMonitor** (`performance`) — Tracks operation durations and exposes rolling latency, peak and percentile summaries.
- **DetectionPerformanceProfiler** (`performance`) — Profiles named operations independently and compares accumulated duration samples.
- **DetectionPermissionGuard** (`policy`) — Evaluates caller-supplied permission decisions and audits allowed or denied outcomes.
- **DetectionPrivacyFilter** (`privacy`) — Applies configurable redaction rules to supplied text and records redaction outcomes.
- **DetectionProfiles** (`configuration`) — Stores named configuration profiles and produces immutable snapshots and profile diffs.
- **DetectionReplayLinker** (`replay`) — Associates detection IDs with replay references and maintains a searchable link history.
- **DetectionReplaySimulator** (`replay`) — Stores replay samples and supports deterministic sequence summaries and playback planning.
- **DetectionReviewMode** (`review`) — Tracks review mode, review sessions and explicit human review decisions.
- **DetectionRuleEditor** (`rules`) — Maintains rule drafts, validates draft metadata and records draft revisions.
- **DetectionRuleExporter** (`rules`) — Serializes caller-supplied rule definitions into export documents and manifests.
- **DetectionRuleImporter** (`rules`) — Parses and stages caller-supplied rule definitions for validation and preview.
- **DetectionRulePreview** (`rules`) — Creates read-only rule previews and compares draft text with a supplied baseline.
- **DetectionRuleProfiles** (`rules`) — Groups rules into named profiles and produces profile-level rule snapshots.
- **DetectionRuleRollback** (`rules`) — Stores historical rule snapshots and records explicit rollback selections.
- **DetectionRuleTester** (`rules`) — Evaluates rule test cases and records pass/fail results with diagnostic details.
- **DetectionRuleVersioning** (`rules`) — Tracks rule versions and supports version history, comparison and rollback planning.
- **DetectionScenarioSimulator** (`simulation`) — Stores scenario inputs and outcomes and provides deterministic scenario-run summaries.
- **DetectionScreenshotCapture** (`evidence`) — Manages screenshot capture requests and references returned by an external capture provider.
- **DetectionSimulationMode** (`simulation`) — Maintains isolated simulation sessions and records simulated events without affecting live gameplay.
- **DetectionThresholdSimulator** (`simulation`) — Sweeps candidate thresholds against supplied scores and summarizes pass/fail distributions.
- **DetectionTimeline** (`visualization`) — Stores timestamped detection events and provides chronological filtering and summaries.
- **DetectionTrainingMode** (`training`) — Tracks training sessions, attempts and progress without modifying live detection decisions.
- **DetectionWhitelist** (`policy`) — Maintains trusted identifiers and records explicit whitelist changes and decisions.

## Shared cross-feature flow

The 12 Core Java files provide module registration, event validation, a bounded shared event bus, immutable event envelopes, listener contracts, privacy filtering and a workspace index. Every module's accepted publication is stored in its own feature repository and also sent to the common event bus. The workspace subscribes to that bus, so events from all 54 modules become searchable and countable in one cross-feature view.

## Feature-specific service entry points

Each feature service exposes a named operation documented in its own README, such as `addAlert`, `recordCpuSample`, `recordPermissionCheck`, `recordRuleDraft`, `recordScreenshotReference` or `recordTrainingAttempt`. The module also exposes `getService()` for direct access through the registry.

## Important boundaries

- Original classes and their public APIs are retained.
- New feature services add a structured record/query/repository/analytics workflow; they do not silently rewrite the original component's existing storage semantics.
- Events and records are caller-supplied. There are no live Minecraft/Forge hooks, packet inspection, player tracking or automated cheat verdicts.
- Screenshot capture is represented by external references only; no screen capture implementation is added.
- Import/export features prepare and track data in memory; no filesystem writes or network transfers are added.
- Permission decisions remain caller-supplied. Alpha rank, Founder/Owner and StaffMods permission rules are unchanged.
- Storage is process-local and bounded per feature. Restart persistence, Supabase, GUI and production registration are not included.
- The privacy filter is basic and is not a complete security boundary.
- Compilation, automated tests, Java 8 compatibility and in-game behavior have not been verified.

See each feature README and `Core/README.md` for implementation details.
