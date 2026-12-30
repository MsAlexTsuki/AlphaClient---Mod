# DectectionCenter — Combined Detection Center Prototype

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/DectectionCenter/`
**Branch:** `mod-ideas`
**Original ideas:** 54
**Java files added:** 172 (three per feature + ten shared Core files).

## Architecture

Each original idea has its own child folder. Each child contains the original class moved into a unique package, one module adapter, one feature validator and a dedicated README. The original class API and current in-memory behavior are retained. The shared Core composition root registers all 54 adapters on one bounded event bus.

## Feature modules

### DetectionAlertCenter
- **Category:** `alerts`.
- **Original purpose:** Collects alert records supplied by another detection component.
- **Preserved public API:** add, getAlerts, clear.
- **Files:** `DetectionAlertCenter/DetectionAlertCenter.java`, `DetectionAlertCenter/DetectionAlertCenterModule.java`, `DetectionAlertCenter/DetectionAlertCenterValidator.java` and `DetectionAlertCenter/README.md`.

### DetectionAlertComparison
- **Category:** `alerts`.
- **Original purpose:** Compares detection alerts using stored reference labels; UI, persistence and live integration remain external.
- **Preserved public API:** addRecord, getRecords, isEnabled, setEnabled, clear.
- **Files:** `DetectionAlertComparison/DetectionAlertComparison.java`, `DetectionAlertComparison/DetectionAlertComparisonModule.java`, `DetectionAlertComparison/DetectionAlertComparisonValidator.java` and `DetectionAlertComparison/README.md`.

### DetectionAlertEscalation
- **Category:** `alerts`.
- **Original purpose:** Tracks escalation levels by alert identifier.
- **Preserved public API:** record, get, snapshot, clear.
- **Files:** `DetectionAlertEscalation/DetectionAlertEscalation.java`, `DetectionAlertEscalation/DetectionAlertEscalationModule.java`, `DetectionAlertEscalation/DetectionAlertEscalationValidator.java` and `DetectionAlertEscalation/README.md`.

### DetectionAlertHistory
- **Category:** `alerts`.
- **Original purpose:** Stores alert history entries.
- **Preserved public API:** add, snapshot, clear.
- **Files:** `DetectionAlertHistory/DetectionAlertHistory.java`, `DetectionAlertHistory/DetectionAlertHistoryModule.java`, `DetectionAlertHistory/DetectionAlertHistoryValidator.java` and `DetectionAlertHistory/README.md`.

### DetectionAlertLevels
- **Category:** `alerts`.
- **Original purpose:** Defines ordered INFO, LOW, MEDIUM, HIGH and CRITICAL severity levels.
- **Preserved public API:** getSeverity, isAtLeast.
- **Files:** `DetectionAlertLevels/DetectionAlertLevels.java`, `DetectionAlertLevels/DetectionAlertLevelsModule.java`, `DetectionAlertLevels/DetectionAlertLevelsValidator.java` and `DetectionAlertLevels/README.md`.

### DetectionAlertRouting
- **Category:** `alerts`.
- **Original purpose:** Maps alert levels to destination labels.
- **Preserved public API:** setRoute, getRoute, snapshot.
- **Files:** `DetectionAlertRouting/DetectionAlertRouting.java`, `DetectionAlertRouting/DetectionAlertRoutingModule.java`, `DetectionAlertRouting/DetectionAlertRoutingValidator.java` and `DetectionAlertRouting/README.md`.

### DetectionAlertSearch
- **Category:** `alerts`.
- **Original purpose:** Searches stored alert entries by text.
- **Preserved public API:** add, search.
- **Files:** `DetectionAlertSearch/DetectionAlertSearch.java`, `DetectionAlertSearch/DetectionAlertSearchModule.java`, `DetectionAlertSearch/DetectionAlertSearchValidator.java` and `DetectionAlertSearch/README.md`.

### DetectionAlertSuppression
- **Category:** `alerts`.
- **Original purpose:** Tracks alert keys currently suppressed.
- **Preserved public API:** suppress, isSuppressed, unsuppress.
- **Files:** `DetectionAlertSuppression/DetectionAlertSuppression.java`, `DetectionAlertSuppression/DetectionAlertSuppressionModule.java`, `DetectionAlertSuppression/DetectionAlertSuppressionValidator.java` and `DetectionAlertSuppression/README.md`.

### DetectionBenchmarkSuite
- **Category:** `performance`.
- **Original purpose:** Stores finite named benchmark measurements and exposes snapshots and average.
- **Preserved public API:** record, snapshot, size, average, clear.
- **Files:** `DetectionBenchmarkSuite/DetectionBenchmarkSuite.java`, `DetectionBenchmarkSuite/DetectionBenchmarkSuiteModule.java`, `DetectionBenchmarkSuite/DetectionBenchmarkSuiteValidator.java` and `DetectionBenchmarkSuite/README.md`.

### DetectionBlacklist
- **Category:** `policy`.
- **Original purpose:** Stores identifiers explicitly marked for special review by configuration.
- **Preserved public API:** add, remove, contains, getIdentifiers, clear.
- **Files:** `DetectionBlacklist/DetectionBlacklist.java`, `DetectionBlacklist/DetectionBlacklistModule.java`, `DetectionBlacklist/DetectionBlacklistValidator.java` and `DetectionBlacklist/README.md`.

### DetectionContextWindow
- **Category:** `context`.
- **Original purpose:** Maintains a bounded sequence of caller-supplied context entries.
- **Preserved public API:** setCapacity, getCapacity, add, getEntries, clear.
- **Files:** `DetectionContextWindow/DetectionContextWindow.java`, `DetectionContextWindow/DetectionContextWindowModule.java`, `DetectionContextWindow/DetectionContextWindowValidator.java` and `DetectionContextWindow/README.md`.

### DetectionCooldown
- **Category:** `alerts`.
- **Original purpose:** Tracks cooldown timing using caller-supplied current time.
- **Preserved public API:** setCooldownMillis, getCooldownMillis, isReady, tryTrigger, reset.
- **Files:** `DetectionCooldown/DetectionCooldown.java`, `DetectionCooldown/DetectionCooldownModule.java`, `DetectionCooldown/DetectionCooldownValidator.java` and `DetectionCooldown/README.md`.

### DetectionCPUProfiler
- **Category:** `performance`.
- **Original purpose:** Records caller-supplied CPU usage measurements and exposes snapshots and average.
- **Preserved public API:** record, snapshot, size, average, clear.
- **Files:** `DetectionCPUProfiler/DetectionCPUProfiler.java`, `DetectionCPUProfiler/DetectionCPUProfilerModule.java`, `DetectionCPUProfiler/DetectionCPUProfilerValidator.java` and `DetectionCPUProfiler/README.md`.

### DetectionDebugConsole
- **Category:** `debugging`.
- **Original purpose:** Stores diagnostic messages.
- **Preserved public API:** add, snapshot, clear.
- **Files:** `DetectionDebugConsole/DetectionDebugConsole.java`, `DetectionDebugConsole/DetectionDebugConsoleModule.java`, `DetectionDebugConsole/DetectionDebugConsoleValidator.java` and `DetectionDebugConsole/README.md`.

### DetectionDebugger
- **Category:** `debugging`.
- **Original purpose:** Stores enabled state and troubleshooting entries; detection logic and integration remain external.
- **Preserved public API:** isEnabled, setEnabled, addEntry, getEntries, clearEntries.
- **Files:** `DetectionDebugger/DetectionDebugger.java`, `DetectionDebugger/DetectionDebuggerModule.java`, `DetectionDebugger/DetectionDebuggerValidator.java` and `DetectionDebugger/README.md`.

### DetectionDebugGraph
- **Category:** `debugging`.
- **Original purpose:** Stores string samples intended for a future debug graph.
- **Preserved public API:** add, snapshot, clear.
- **Files:** `DetectionDebugGraph/DetectionDebugGraph.java`, `DetectionDebugGraph/DetectionDebugGraphModule.java`, `DetectionDebugGraph/DetectionDebugGraphValidator.java` and `DetectionDebugGraph/README.md`.

### DetectionDebugOverlay
- **Category:** `debugging`.
- **Original purpose:** Stores values intended for a future debug overlay UI.
- **Preserved public API:** add, snapshot, clear.
- **Files:** `DetectionDebugOverlay/DetectionDebugOverlay.java`, `DetectionDebugOverlay/DetectionDebugOverlayModule.java`, `DetectionDebugOverlay/DetectionDebugOverlayValidator.java` and `DetectionDebugOverlay/README.md`.

### DetectionDebugTimeline
- **Category:** `debugging`.
- **Original purpose:** Stores timestamped debug entries.
- **Preserved public API:** getTimestamp, getMessage, add, snapshot, clear.
- **Files:** `DetectionDebugTimeline/DetectionDebugTimeline.java`, `DetectionDebugTimeline/DetectionDebugTimelineModule.java`, `DetectionDebugTimeline/DetectionDebugTimelineValidator.java` and `DetectionDebugTimeline/README.md`.

### DetectionEventAggregator
- **Category:** `events`.
- **Original purpose:** Aggregates counts by event category.
- **Preserved public API:** record, get, snapshot, clear.
- **Files:** `DetectionEventAggregator/DetectionEventAggregator.java`, `DetectionEventAggregator/DetectionEventAggregatorModule.java`, `DetectionEventAggregator/DetectionEventAggregatorValidator.java` and `DetectionEventAggregator/README.md`.

### DetectionEventCapture
- **Category:** `events`.
- **Original purpose:** Stores typed event records supplied by another component.
- **Preserved public API:** getType, getTimestamp, getDetails, add, getRecords, clear.
- **Files:** `DetectionEventCapture/DetectionEventCapture.java`, `DetectionEventCapture/DetectionEventCaptureModule.java`, `DetectionEventCapture/DetectionEventCaptureValidator.java` and `DetectionEventCapture/README.md`.

### DetectionEventDeduplicator
- **Category:** `events`.
- **Original purpose:** Tracks event identifiers to reject duplicate occurrences.
- **Preserved public API:** firstOccurrence, clear, size.
- **Files:** `DetectionEventDeduplicator/DetectionEventDeduplicator.java`, `DetectionEventDeduplicator/DetectionEventDeduplicatorModule.java`, `DetectionEventDeduplicator/DetectionEventDeduplicatorValidator.java` and `DetectionEventDeduplicator/README.md`.

### DetectionEventLogger
- **Category:** `events`.
- **Original purpose:** Stores event log entries behind an enabled flag; live event collection remains external.
- **Preserved public API:** isEnabled, setEnabled, addEntry, getEntries, clearEntries.
- **Files:** `DetectionEventLogger/DetectionEventLogger.java`, `DetectionEventLogger/DetectionEventLoggerModule.java`, `DetectionEventLogger/DetectionEventLoggerValidator.java` and `DetectionEventLogger/README.md`.

### DetectionEventProfiler
- **Category:** `performance`.
- **Original purpose:** Counts caller-supplied event categories and amounts.
- **Preserved public API:** record, get, snapshot, clear.
- **Files:** `DetectionEventProfiler/DetectionEventProfiler.java`, `DetectionEventProfiler/DetectionEventProfilerModule.java`, `DetectionEventProfiler/DetectionEventProfilerValidator.java` and `DetectionEventProfiler/README.md`.

### DetectionEvidenceAutoLinker
- **Category:** `evidence`.
- **Original purpose:** Stores links between detection cases and evidence references; UI and persistence remain external.
- **Preserved public API:** addRecord, getRecords, isEnabled, setEnabled, clear.
- **Files:** `DetectionEvidenceAutoLinker/DetectionEvidenceAutoLinker.java`, `DetectionEvidenceAutoLinker/DetectionEvidenceAutoLinkerModule.java`, `DetectionEvidenceAutoLinker/DetectionEvidenceAutoLinkerValidator.java` and `DetectionEvidenceAutoLinker/README.md`.

### DetectionExporter
- **Category:** `data-transfer`.
- **Original purpose:** Stores export entries behind an enabled flag; actual file export is not implemented.
- **Preserved public API:** isEnabled, setEnabled, addEntry, getEntries, clearEntries.
- **Files:** `DetectionExporter/DetectionExporter.java`, `DetectionExporter/DetectionExporterModule.java`, `DetectionExporter/DetectionExporterValidator.java` and `DetectionExporter/README.md`.

### DetectionGraph
- **Category:** `visualization`.
- **Original purpose:** Stores directed relationships between caller-supplied detection nodes.
- **Preserved public API:** connect, getEdges, clear.
- **Files:** `DetectionGraph/DetectionGraph.java`, `DetectionGraph/DetectionGraphModule.java`, `DetectionGraph/DetectionGraphValidator.java` and `DetectionGraph/README.md`.

### DetectionHeatmap
- **Category:** `visualization`.
- **Original purpose:** Aggregates supplied event counts by caller-defined cell key.
- **Preserved public API:** record, getCellCounts, clear.
- **Files:** `DetectionHeatmap/DetectionHeatmap.java`, `DetectionHeatmap/DetectionHeatmapModule.java`, `DetectionHeatmap/DetectionHeatmapValidator.java` and `DetectionHeatmap/README.md`.

### DetectionIgnoreList
- **Category:** `policy`.
- **Original purpose:** Maintains identifiers ignored by a caller.
- **Preserved public API:** add, remove, contains, getIdentifiers, clear.
- **Files:** `DetectionIgnoreList/DetectionIgnoreList.java`, `DetectionIgnoreList/DetectionIgnoreListModule.java`, `DetectionIgnoreList/DetectionIgnoreListValidator.java` and `DetectionIgnoreList/README.md`.

### DetectionImporter
- **Category:** `data-transfer`.
- **Original purpose:** Stores import entries behind an enabled flag; actual file import is not implemented.
- **Preserved public API:** isEnabled, setEnabled, addEntry, getEntries, clearEntries.
- **Files:** `DetectionImporter/DetectionImporter.java`, `DetectionImporter/DetectionImporterModule.java`, `DetectionImporter/DetectionImporterValidator.java` and `DetectionImporter/README.md`.

### DetectionInvestigationAssistant
- **Category:** `investigation`.
- **Original purpose:** Stores investigation-step records behind an enabled flag; UI and persistence remain external.
- **Preserved public API:** addRecord, getRecords, isEnabled, setEnabled, clear.
- **Files:** `DetectionInvestigationAssistant/DetectionInvestigationAssistant.java`, `DetectionInvestigationAssistant/DetectionInvestigationAssistantModule.java`, `DetectionInvestigationAssistant/DetectionInvestigationAssistantValidator.java` and `DetectionInvestigationAssistant/README.md`.

### DetectionMemoryProfiler
- **Category:** `performance`.
- **Original purpose:** Records caller-supplied memory measurements and exposes snapshots and average.
- **Preserved public API:** record, snapshot, size, average, clear.
- **Files:** `DetectionMemoryProfiler/DetectionMemoryProfiler.java`, `DetectionMemoryProfiler/DetectionMemoryProfilerModule.java`, `DetectionMemoryProfiler/DetectionMemoryProfilerValidator.java` and `DetectionMemoryProfiler/README.md`.

### DetectionPerformanceMonitor
- **Category:** `performance`.
- **Original purpose:** Aggregates caller-supplied operation durations without automatic instrumentation.
- **Preserved public API:** recordDuration, getSampleCount, getTotalNanos, getMaximumNanos, getAverageNanos, reset.
- **Files:** `DetectionPerformanceMonitor/DetectionPerformanceMonitor.java`, `DetectionPerformanceMonitor/DetectionPerformanceMonitorModule.java`, `DetectionPerformanceMonitor/DetectionPerformanceMonitorValidator.java` and `DetectionPerformanceMonitor/README.md`.

### DetectionPerformanceProfiler
- **Category:** `performance`.
- **Original purpose:** Accumulates caller-supplied durations for named operations.
- **Preserved public API:** record, get, snapshot, clear.
- **Files:** `DetectionPerformanceProfiler/DetectionPerformanceProfiler.java`, `DetectionPerformanceProfiler/DetectionPerformanceProfilerModule.java`, `DetectionPerformanceProfiler/DetectionPerformanceProfilerValidator.java` and `DetectionPerformanceProfiler/README.md`.

### DetectionPermissionGuard
- **Category:** `policy`.
- **Original purpose:** Passes through a caller-supplied permission decision; permission sources remain external.
- **Preserved public API:** isAllowed.
- **Files:** `DetectionPermissionGuard/DetectionPermissionGuard.java`, `DetectionPermissionGuard/DetectionPermissionGuardModule.java`, `DetectionPermissionGuard/DetectionPermissionGuardValidator.java` and `DetectionPermissionGuard/README.md`.

### DetectionPrivacyFilter
- **Category:** `privacy`.
- **Original purpose:** Optionally redacts simple token/password/secret assignments in caller-supplied text.
- **Preserved public API:** isEnabled, setEnabled, filter.
- **Files:** `DetectionPrivacyFilter/DetectionPrivacyFilter.java`, `DetectionPrivacyFilter/DetectionPrivacyFilterModule.java`, `DetectionPrivacyFilter/DetectionPrivacyFilterValidator.java` and `DetectionPrivacyFilter/README.md`.

### DetectionProfiles
- **Category:** `configuration`.
- **Original purpose:** Stores named detection settings as key/value profiles.
- **Preserved public API:** create, setValue, getValue, remove, snapshot.
- **Files:** `DetectionProfiles/DetectionProfiles.java`, `DetectionProfiles/DetectionProfilesModule.java`, `DetectionProfiles/DetectionProfilesValidator.java` and `DetectionProfiles/README.md`.

### DetectionReplayLinker
- **Category:** `replay`.
- **Original purpose:** Associates detection identifiers with caller-supplied replay references.
- **Preserved public API:** link, getReplayReference, unlink, snapshot.
- **Files:** `DetectionReplayLinker/DetectionReplayLinker.java`, `DetectionReplayLinker/DetectionReplayLinkerModule.java`, `DetectionReplayLinker/DetectionReplayLinkerValidator.java` and `DetectionReplayLinker/README.md`.

### DetectionReplaySimulator
- **Category:** `replay`.
- **Original purpose:** Stores finite numeric replay/simulation samples and exposes snapshots and average.
- **Preserved public API:** record, snapshot, size, average, clear.
- **Files:** `DetectionReplaySimulator/DetectionReplaySimulator.java`, `DetectionReplaySimulator/DetectionReplaySimulatorModule.java`, `DetectionReplaySimulator/DetectionReplaySimulatorValidator.java` and `DetectionReplaySimulator/README.md`.

### DetectionReviewMode
- **Category:** `review`.
- **Original purpose:** Stores MANUAL, ASSISTED or READ_ONLY review mode and whether manual decisions are allowed.
- **Preserved public API:** getMode, setMode, allowsManualDecisions.
- **Files:** `DetectionReviewMode/DetectionReviewMode.java`, `DetectionReviewMode/DetectionReviewModeModule.java`, `DetectionReviewMode/DetectionReviewModeValidator.java` and `DetectionReviewMode/README.md`.

### DetectionRuleEditor
- **Category:** `rules`.
- **Original purpose:** Maintains editable detection-rule draft entries.
- **Preserved public API:** add, snapshot, clear.
- **Files:** `DetectionRuleEditor/DetectionRuleEditor.java`, `DetectionRuleEditor/DetectionRuleEditorModule.java`, `DetectionRuleEditor/DetectionRuleEditorValidator.java` and `DetectionRuleEditor/README.md`.

### DetectionRuleExporter
- **Category:** `rules`.
- **Original purpose:** Stores rule text entries intended for export; no filesystem writing is included.
- **Preserved public API:** add, snapshot, clear.
- **Files:** `DetectionRuleExporter/DetectionRuleExporter.java`, `DetectionRuleExporter/DetectionRuleExporterModule.java`, `DetectionRuleExporter/DetectionRuleExporterValidator.java` and `DetectionRuleExporter/README.md`.

### DetectionRuleImporter
- **Category:** `rules`.
- **Original purpose:** Stores rule text supplied by a caller; no filesystem parsing is included.
- **Preserved public API:** add, snapshot, clear.
- **Files:** `DetectionRuleImporter/DetectionRuleImporter.java`, `DetectionRuleImporter/DetectionRuleImporterModule.java`, `DetectionRuleImporter/DetectionRuleImporterValidator.java` and `DetectionRuleImporter/README.md`.

### DetectionRulePreview
- **Category:** `rules`.
- **Original purpose:** Maintains a read-only snapshot of supplied rule draft entries.
- **Preserved public API:** add, snapshot, clear.
- **Files:** `DetectionRulePreview/DetectionRulePreview.java`, `DetectionRulePreview/DetectionRulePreviewModule.java`, `DetectionRulePreview/DetectionRulePreviewValidator.java` and `DetectionRulePreview/README.md`.

### DetectionRuleProfiles
- **Category:** `rules`.
- **Original purpose:** Stores named groups of detection rule strings.
- **Preserved public API:** addRule, getRules.
- **Files:** `DetectionRuleProfiles/DetectionRuleProfiles.java`, `DetectionRuleProfiles/DetectionRuleProfilesModule.java`, `DetectionRuleProfiles/DetectionRuleProfilesValidator.java` and `DetectionRuleProfiles/README.md`.

### DetectionRuleRollback
- **Category:** `rules`.
- **Original purpose:** Stores rule text versions and returns a selected historical version.
- **Preserved public API:** save, get, rollbackTo, snapshot.
- **Files:** `DetectionRuleRollback/DetectionRuleRollback.java`, `DetectionRuleRollback/DetectionRuleRollbackModule.java`, `DetectionRuleRollback/DetectionRuleRollbackValidator.java` and `DetectionRuleRollback/README.md`.

### DetectionRuleTester
- **Category:** `rules`.
- **Original purpose:** Evaluates finite numeric values against inclusive minimum and maximum thresholds.
- **Preserved public API:** atLeast, atMost.
- **Files:** `DetectionRuleTester/DetectionRuleTester.java`, `DetectionRuleTester/DetectionRuleTesterModule.java`, `DetectionRuleTester/DetectionRuleTesterValidator.java` and `DetectionRuleTester/README.md`.

### DetectionRuleVersioning
- **Category:** `rules`.
- **Original purpose:** Stores successive rule text versions and returns selected versions.
- **Preserved public API:** save, get, rollbackTo, snapshot.
- **Files:** `DetectionRuleVersioning/DetectionRuleVersioning.java`, `DetectionRuleVersioning/DetectionRuleVersioningModule.java`, `DetectionRuleVersioning/DetectionRuleVersioningValidator.java` and `DetectionRuleVersioning/README.md`.

### DetectionScenarioSimulator
- **Category:** `simulation`.
- **Original purpose:** Stores finite numeric scenario samples; scenario execution is not implemented.
- **Preserved public API:** record, snapshot, size, average, clear.
- **Files:** `DetectionScenarioSimulator/DetectionScenarioSimulator.java`, `DetectionScenarioSimulator/DetectionScenarioSimulatorModule.java`, `DetectionScenarioSimulator/DetectionScenarioSimulatorValidator.java` and `DetectionScenarioSimulator/README.md`.

### DetectionScreenshotCapture
- **Category:** `evidence`.
- **Original purpose:** Stores references supplied by an external screenshot-capture implementation.
- **Preserved public API:** addReference, getReferences, clear.
- **Files:** `DetectionScreenshotCapture/DetectionScreenshotCapture.java`, `DetectionScreenshotCapture/DetectionScreenshotCaptureModule.java`, `DetectionScreenshotCapture/DetectionScreenshotCaptureValidator.java` and `DetectionScreenshotCapture/README.md`.

### DetectionSimulationMode
- **Category:** `simulation`.
- **Original purpose:** Stores enabled state and simulation entries; simulation execution remains external.
- **Preserved public API:** isEnabled, setEnabled, addEntry, getEntries, clearEntries.
- **Files:** `DetectionSimulationMode/DetectionSimulationMode.java`, `DetectionSimulationMode/DetectionSimulationModeModule.java`, `DetectionSimulationMode/DetectionSimulationModeValidator.java` and `DetectionSimulationMode/README.md`.

### DetectionThresholdSimulator
- **Category:** `simulation`.
- **Original purpose:** Compares a supplied finite score against a proposed threshold.
- **Preserved public API:** exceeds.
- **Files:** `DetectionThresholdSimulator/DetectionThresholdSimulator.java`, `DetectionThresholdSimulator/DetectionThresholdSimulatorModule.java`, `DetectionThresholdSimulator/DetectionThresholdSimulatorValidator.java` and `DetectionThresholdSimulator/README.md`.

### DetectionTimeline
- **Category:** `visualization`.
- **Original purpose:** Stores timestamped detection entries and returns them chronologically.
- **Preserved public API:** add, getEntriesChronologically, clear.
- **Files:** `DetectionTimeline/DetectionTimeline.java`, `DetectionTimeline/DetectionTimelineModule.java`, `DetectionTimeline/DetectionTimelineValidator.java` and `DetectionTimeline/README.md`.

### DetectionTrainingMode
- **Category:** `training`.
- **Original purpose:** Stores enabled state and training entries; training workflow remains external.
- **Preserved public API:** isEnabled, setEnabled, addEntry, getEntries, clearEntries.
- **Files:** `DetectionTrainingMode/DetectionTrainingMode.java`, `DetectionTrainingMode/DetectionTrainingModeModule.java`, `DetectionTrainingMode/DetectionTrainingModeValidator.java` and `DetectionTrainingMode/README.md`.

### DetectionWhitelist
- **Category:** `policy`.
- **Original purpose:** Stores identifiers explicitly marked as trusted by configuration.
- **Preserved public API:** add, remove, contains, getIdentifiers, clear.
- **Files:** `DetectionWhitelist/DetectionWhitelist.java`, `DetectionWhitelist/DetectionWhitelistModule.java`, `DetectionWhitelist/DetectionWhitelistValidator.java` and `DetectionWhitelist/README.md`.

## Shared Core

See `Core/README.md`. Ten Java files provide the composition root, bounded event bus, module descriptors, event envelope, listener contract, shared module base, module registry, common validation, typed validation result and basic secret redaction.

## Event flow

1. A caller supplies module ID, event type, payload and timestamp in milliseconds.
2. The registered module adapter applies its feature-bound validator.
3. The shared module base validates again, applies basic secret redaction and creates an immutable event envelope.
4. The bounded event bus stores the event and notifies subscribers.
5. Other registered tools can inspect recent events or subscribe to future events.

## Example

```java
DetectionCenter center = new DetectionCenter();
center.subscribe(event -> System.out.println(event.getModuleId() + ": " + event.getType()));
DetectionCenterValidationResult result = center.publish("DetectionAlertCenter", "ALERT_RECORDED", "severity=HIGH", 123456L);
```

## Limitations

- Modules publish caller-supplied records; adapters do not automatically invoke or alter the original idea class state.
- No live Minecraft/Forge input collection, player tracking, packet inspection, automated cheat verdicts or punishments are implemented.
- No disk/database persistence, network transport, Supabase, GUI, telemetry or production registration is added.
- Permission checks require caller-supplied state; Alpha rank, Founder/Owner and StaffMods permission rules are unchanged.
- The shared redaction filter only catches a few obvious key-value secret patterns; it is not a complete privacy/security boundary.
- All new shared storage is in-memory. Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.

Each feature folder's README documents its original class, preserved API, adapter and validator responsibilities.
