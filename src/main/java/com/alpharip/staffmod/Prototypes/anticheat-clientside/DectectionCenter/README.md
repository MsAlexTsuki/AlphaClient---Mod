# DectectionCenter — Expanded Combined Detection Center

**Feature prototypes:** 54
**Java files:** 504 (nine per feature + eighteen shared Core files)
**Per feature:** original class, module adapter, validator, record model, query, repository, analytics, service and domain engine.

Each feature is isolated in its own folder. The original class and public API remain available. The feature service provides bounded, timestamped records and filters; the domain engine adds algorithms specific to that feature rather than relying only on a generic adapter.

## Feature engines

### DetectionAlertCenter
- **AlertCenterEngine.java** — severity filtering and counts by level.
- **Module integration:** `DetectionAlertCenterModule` exposes both `AlertCenterService` and `AlertCenterEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionAlertComparison
- **AlertComparisonEngine.java** — expected-versus-actual comparison with agreement metrics.
- **Module integration:** `DetectionAlertComparisonModule` exposes both `AlertComparisonService` and `AlertComparisonEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionAlertEscalation
- **AlertEscalationEngine.java** — ordered escalation threshold resolution.
- **Module integration:** `DetectionAlertEscalationModule` exposes both `AlertEscalationService` and `AlertEscalationEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionAlertHistory
- **AlertHistoryEngine.java** — time-window retention filtering.
- **Module integration:** `DetectionAlertHistoryModule` exposes both `AlertHistoryService` and `AlertHistoryEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionAlertLevels
- **AlertLevelsEngine.java** — numeric score-to-severity resolution.
- **Module integration:** `DetectionAlertLevelsModule` exposes both `AlertLevelsService` and `AlertLevelsEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionAlertRouting
- **AlertRoutingEngine.java** — case-insensitive destination resolution.
- **Module integration:** `DetectionAlertRoutingModule` exposes both `AlertRoutingService` and `AlertRoutingEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionAlertSearch
- **AlertSearchEngine.java** — kind and text filtering.
- **Module integration:** `DetectionAlertSearchModule` exposes both `AlertSearchService` and `AlertSearchEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionAlertSuppression
- **AlertSuppressionEngine.java** — time-bounded suppression evaluation.
- **Module integration:** `DetectionAlertSuppressionModule` exposes both `AlertSuppressionService` and `AlertSuppressionEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionBenchmarkSuite
- **BenchmarkSuiteEngine.java** — minimum, maximum, mean, median and p95 statistics.
- **Module integration:** `DetectionBenchmarkSuiteModule` exposes both `BenchmarkSuiteService` and `BenchmarkSuiteEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionBlacklist
- **BlacklistEngine.java** — normalized identifier matching.
- **Module integration:** `DetectionBlacklistModule` exposes both `BlacklistService` and `BlacklistEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionCPUProfiler
- **CPUProfilerEngine.java** — average and peak CPU summaries.
- **Module integration:** `DetectionCPUProfilerModule` exposes both `CPUProfilerService` and `CPUProfilerEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionContextWindow
- **ContextWindowEngine.java** — time filtering and latest-N context selection.
- **Module integration:** `DetectionContextWindowModule` exposes both `ContextWindowService` and `ContextWindowEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionCooldown
- **CooldownEngine.java** — clock-aware cooldown readiness.
- **Module integration:** `DetectionCooldownModule` exposes both `CooldownService` and `CooldownEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionDebugConsole
- **DebugConsoleEngine.java** — severity and text filtering.
- **Module integration:** `DetectionDebugConsoleModule` exposes both `DebugConsoleService` and `DebugConsoleEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionDebugGraph
- **DebugGraphEngine.java** — timestamp-ordered numeric series extraction.
- **Module integration:** `DetectionDebugGraphModule` exposes both `DebugGraphService` and `DebugGraphEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionDebugOverlay
- **DebugOverlayEngine.java** — overlay grouping by section.
- **Module integration:** `DetectionDebugOverlayModule` exposes both `DebugOverlayService` and `DebugOverlayEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionDebugTimeline
- **DebugTimelineEngine.java** — diagnostic gap detection.
- **Module integration:** `DetectionDebugTimelineModule` exposes both `DebugTimelineService` and `DebugTimelineEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionDebugger
- **DebuggerEngine.java** — breakpoint matching and watch snapshots.
- **Module integration:** `DetectionDebuggerModule` exposes both `DebuggerService` and `DebuggerEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionEventAggregator
- **EventAggregatorEngine.java** — per-kind event counts.
- **Module integration:** `DetectionEventAggregatorModule` exposes both `EventAggregatorService` and `EventAggregatorEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionEventCapture
- **EventCaptureEngine.java** — include/exclude capture filtering.
- **Module integration:** `DetectionEventCaptureModule` exposes both `EventCaptureService` and `EventCaptureEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionEventDeduplicator
- **EventDeduplicatorEngine.java** — stable normalized event fingerprints.
- **Module integration:** `DetectionEventDeduplicatorModule` exposes both `EventDeduplicatorService` and `EventDeduplicatorEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionEventLogger
- **EventLoggerEngine.java** — log-level threshold comparison.
- **Module integration:** `DetectionEventLoggerModule` exposes both `EventLoggerService` and `EventLoggerEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionEventProfiler
- **EventProfilerEngine.java** — events-per-second calculation.
- **Module integration:** `DetectionEventProfilerModule` exposes both `EventProfilerService` and `EventProfilerEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionEvidenceAutoLinker
- **EvidenceAutoLinkerEngine.java** — case and time-window evidence candidate matching.
- **Module integration:** `DetectionEvidenceAutoLinkerModule` exposes both `EvidenceAutoLinkerService` and `EvidenceAutoLinkerEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionExporter
- **ExporterEngine.java** — CSV serialization with escaping.
- **Module integration:** `DetectionExporterModule` exposes both `ExporterService` and `ExporterEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionGraph
- **GraphEngine.java** — breadth-first graph reachability.
- **Module integration:** `DetectionGraphModule` exposes both `GraphService` and `GraphEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionHeatmap
- **HeatmapEngine.java** — normalized cell intensity.
- **Module integration:** `DetectionHeatmapModule` exposes both `HeatmapService` and `HeatmapEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionIgnoreList
- **IgnoreListEngine.java** — normalized ignore matching.
- **Module integration:** `DetectionIgnoreListModule` exposes both `IgnoreListService` and `IgnoreListEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionImporter
- **ImporterEngine.java** — line parsing and oversized-line reporting.
- **Module integration:** `DetectionImporterModule` exposes both `ImporterService` and `ImporterEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionInvestigationAssistant
- **InvestigationAssistantEngine.java** — investigation checklist completion ratio.
- **Module integration:** `DetectionInvestigationAssistantModule` exposes both `InvestigationAssistantService` and `InvestigationAssistantEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionMemoryProfiler
- **MemoryProfilerEngine.java** — average and peak memory summaries.
- **Module integration:** `DetectionMemoryProfilerModule` exposes both `MemoryProfilerService` and `MemoryProfilerEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionPerformanceMonitor
- **PerformanceMonitorEngine.java** — duration percentile and budget checks.
- **Module integration:** `DetectionPerformanceMonitorModule` exposes both `PerformanceMonitorService` and `PerformanceMonitorEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionPerformanceProfiler
- **PerformanceProfilerEngine.java** — slowest-operation ranking.
- **Module integration:** `DetectionPerformanceProfilerModule` exposes both `PerformanceProfilerService` and `PerformanceProfilerEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionPermissionGuard
- **PermissionGuardEngine.java** — all-of and any-of caller-supplied permission checks.
- **Module integration:** `DetectionPermissionGuardModule` exposes both `PermissionGuardService` and `PermissionGuardEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionPrivacyFilter
- **PrivacyFilterEngine.java** — configurable key-based text redaction.
- **Module integration:** `DetectionPrivacyFilterModule` exposes both `PrivacyFilterService` and `PrivacyFilterEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionProfiles
- **ProfilesEngine.java** — configuration profile diffing.
- **Module integration:** `DetectionProfilesModule` exposes both `ProfilesService` and `ProfilesEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionReplayLinker
- **ReplayLinkerEngine.java** — replay reference resolution.
- **Module integration:** `DetectionReplayLinkerModule` exposes both `ReplayLinkerService` and `ReplayLinkerEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionReplaySimulator
- **ReplaySimulatorEngine.java** — linear interpolation across replay samples.
- **Module integration:** `DetectionReplaySimulatorModule` exposes both `ReplaySimulatorService` and `ReplaySimulatorEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionReviewMode
- **ReviewModeEngine.java** — read-only and reviewer-confirmation gates.
- **Module integration:** `DetectionReviewModeModule` exposes both `ReviewModeService` and `ReviewModeEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionRuleEditor
- **RuleEditorEngine.java** — basic expression structure validation.
- **Module integration:** `DetectionRuleEditorModule` exposes both `RuleEditorService` and `RuleEditorEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionRuleExporter
- **RuleExporterEngine.java** — deterministic key/value serialization.
- **Module integration:** `DetectionRuleExporterModule` exposes both `RuleExporterService` and `RuleExporterEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionRuleImporter
- **RuleImporterEngine.java** — key/value rule parsing.
- **Module integration:** `DetectionRuleImporterModule` exposes both `RuleImporterService` and `RuleImporterEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionRulePreview
- **RulePreviewEngine.java** — added/removed line-set comparison.
- **Module integration:** `DetectionRulePreviewModule` exposes both `RulePreviewService` and `RulePreviewEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionRuleProfiles
- **RuleProfilesEngine.java** — ordered inherited/local rule merging.
- **Module integration:** `DetectionRuleProfilesModule` exposes both `RuleProfilesService` and `RuleProfilesEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionRuleRollback
- **RuleRollbackEngine.java** — safe historical version selection.
- **Module integration:** `DetectionRuleRollbackModule` exposes both `RuleRollbackService` and `RuleRollbackEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionRuleTester
- **RuleTesterEngine.java** — numeric operator evaluation.
- **Module integration:** `DetectionRuleTesterModule` exposes both `RuleTesterService` and `RuleTesterEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionRuleVersioning
- **RuleVersioningEngine.java** — latest version and index checks.
- **Module integration:** `DetectionRuleVersioningModule` exposes both `RuleVersioningService` and `RuleVersioningEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionScenarioSimulator
- **ScenarioSimulatorEngine.java** — threshold-based scenario result summaries.
- **Module integration:** `DetectionScenarioSimulatorModule` exposes both `ScenarioSimulatorService` and `ScenarioSimulatorEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionScreenshotCapture
- **ScreenshotCaptureEngine.java** — external screenshot-reference validation.
- **Module integration:** `DetectionScreenshotCaptureModule` exposes both `ScreenshotCaptureService` and `ScreenshotCaptureEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionSimulationMode
- **SimulationModeEngine.java** — simulation state-transition validation.
- **Module integration:** `DetectionSimulationModeModule` exposes both `SimulationModeService` and `SimulationModeEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionThresholdSimulator
- **ThresholdSimulatorEngine.java** — candidate threshold sweep.
- **Module integration:** `DetectionThresholdSimulatorModule` exposes both `ThresholdSimulatorService` and `ThresholdSimulatorEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionTimeline
- **TimelineEngine.java** — timestamp-range selection and ordering.
- **Module integration:** `DetectionTimelineModule` exposes both `TimelineService` and `TimelineEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionTrainingMode
- **TrainingModeEngine.java** — attempt score and best-score summary.
- **Module integration:** `DetectionTrainingModeModule` exposes both `TrainingModeService` and `TrainingModeEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

### DetectionWhitelist
- **WhitelistEngine.java** — normalized trusted-identifier matching.
- **Module integration:** `DetectionWhitelistModule` exposes both `WhitelistService` and `WhitelistEngine`; accepted module publications are stored in the local feature repository and broadcast to the shared event bus.

## Shared Core

The twelve Core classes provide module registration, event validation, a bounded shared event bus, immutable event envelopes, listener contracts, basic privacy filtering, and a cross-feature workspace. The workspace indexes the latest 5,000 events, supports cross-module/type/text searches, exposes module lookup and returns aggregate counts by module and event type.

## Cross-feature workflows

### Signal-to-alert workflow

Call `DetectionCenter.getWorkflow().processSignal(...)` with a caller-supplied signal, score and immutable `DetectionCenterWorkflowPolicy`. The workflow coordinates the following feature engines and services in order:

1. **DetectionEventCapture** — applies the caller's include/exclude event-type policy.
2. **DetectionBlacklist**, **DetectionWhitelist** and **DetectionIgnoreList** — evaluate the supplied identifier sets. Whitelist enforcement is opt-in through `whitelistRequired`.
3. **DetectionEventDeduplicator** — creates a SHA-256 fingerprint from the normalized event and checks previously recorded fingerprints.
4. **DetectionCooldown** — checks the last accepted timestamp for the same identifier and records allowed/blocked decisions.
5. **DetectionAlertLevels** and **DetectionAlertEscalation** — combine score-derived severity with repeat-alert thresholds.
6. **DetectionAlertSuppression** — checks the caller-supplied suppression window.
7. **DetectionAlertRouting** — resolves the destination for the resulting severity.
8. **DetectionAlertCenter**, **DetectionAlertHistory**, **DetectionEventAggregator**, **DetectionTimeline**, **DetectionEventLogger** and **DetectionInvestigationAssistant** — record the resulting alert and its audit trail.
9. Each accepted module publication enters the shared bus and is indexed by `DetectionCenterWorkspace`.

The returned `DetectionCenterWorkflowResult` distinguishes ALERT_CREATED, FILTERED, BLOCKED, DUPLICATE, COOLDOWN, SUPPRESSED and REJECTED outcomes and lists completed stages. The workflow never treats an input as proof of cheating and does not issue punishments.

## Boundaries

- Original classes and public APIs are retained.
- Feature services add an additional structured record/query/analytics workflow; they do not silently rewrite the original component's existing storage behavior.
- All inputs are caller-supplied. No live Minecraft/Forge hooks, packet inspection, player tracking or automated cheat verdicts are included.
- Screenshot capture validates external references only; it does not capture the screen.
- Import/export helpers prepare in-memory data only; no file system writes or network transfers are added.
- Permission checks use caller-supplied permission sets. Alpha rank, Founder/Owner and StaffMods permission rules are unchanged.
- Storage is process-local and bounded per feature. No Supabase, remote persistence, GUI or production registration is added.
- Privacy redaction is basic, not a complete security boundary.
- Compilation, automated tests, Java 8 compatibility and in-game behavior have not been verified.

See each feature README and `Core/README.md` for the full file-by-file responsibilities.


### Investigation preparation workflow

Call `DetectionCenter.getInvestigationWorkflow().prepare(request)` with a `DetectionCenterInvestigationRequest`. The workflow joins **DetectionEvidenceAutoLinker**, **DetectionReplayLinker**, **DetectionScreenshotCapture**, **DetectionPrivacyFilter**, **DetectionTimeline**, **DetectionReplaySimulator**, **DetectionInvestigationAssistant**, **DetectionReviewMode** and **DetectionExporter**. It finds case/time-window evidence, resolves locally stored replay references, validates a supplied screenshot reference, filters timeline entries, redacts configured keys, prepares CSV text, calculates checklist completion and replay interpolation, and evaluates review-mode gates. The workflow records its preparation events through the shared registry/event bus. It does not capture images, fetch remote replay data, write files or finalize an external review.
