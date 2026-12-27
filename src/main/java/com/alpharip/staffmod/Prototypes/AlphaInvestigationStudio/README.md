# Alpha Investigation Studio Prototype

## Purpose
A standalone local investigation-management model built from the original AlphaInvestigationStudio composition root. It organizes investigation dossiers, event timelines, evidence references, workflows, assignment history, collaboration notes, change history, and local notifications.

## Included functionality
- Create, update, list, and delete investigation dossiers.
- Track dossier status, priority, creator, assignee, and timestamps.
- Keep a local change-history ledger for dossier lifecycle changes.
- Record typed investigation events and retrieve them in chronological order.
- Filter timeline events by type and inclusive timestamp range; search event summaries, types, and actors.
- Register evidence metadata and references against an investigation.
- Define ordered workflow steps with required-step metadata.
- Track assignment history without applying rank or permission rules.
- Add and remove collaboration notes.
- Publish local notifications, mark them read, and count unread items.
- Search and filter dossiers; create immutable dashboard snapshots.
- Preserve the original composition-root pattern: `register`, `getModule`, and `getModules`.

## Java files
- `AlphaInvestigationStudio.java` — Composition root and module registry.
- `InvestigationCase.java`, `InvestigationStatus.java`, `InvestigationPriority.java` — Core dossier model and enums.
- `InvestigationRepository.java`, `InMemoryInvestigationRepository.java` — Repository contract and process-local implementation.
- `InvestigationValidator.java`, `InvestigationService.java`, `InvestigationChange.java` — Validation, dossier lifecycle, and change history.
- `InvestigationEvent.java`, `InvestigationEventData.java`, `InvestigationTimelineService.java`, `InvestigationEventFilter.java`, `InvestigationEventSearch.java` — Event timeline, filtering, and search.
- `InvestigationEvidence.java`, `InvestigationEvidenceService.java` — Evidence metadata and reference management.
- `InvestigationWorkflowStep.java`, `InvestigationWorkflow.java`, `InvestigationWorkflowService.java` — Workflow definitions and ordered steps.
- `InvestigationAssignment.java`, `InvestigationAssignmentService.java` — Local assignment records and history.
- `InvestigationNote.java`, `InvestigationNotesService.java` — Collaboration notes.
- `InvestigationNotification.java`, `InvestigationNotificationCenter.java` — Local notification state.
- `InvestigationCaseSearch.java`, `InvestigationCaseFilter.java`, `InvestigationDashboardSnapshot.java`, `InvestigationDashboardService.java` — Dossier discovery and dashboard summary.

## Scope and limitations
- Prototype only on the `mod-ideas` branch.
- All supplied repositories and feature collections are in-memory; data is lost when the process ends.
- Evidence is represented by metadata/reference strings; no file upload, attachment storage, malware scanning, or evidence integrity verification is implemented.
- Notes and notifications are local only; there is no multi-user synchronization or push delivery.
- Assignment records do not validate staff identities, ranks, or permissions.
- Workflow steps are definitions only; there is no execution engine or approval enforcement.
- No GUI, Minecraft/Forge hooks, network services, Supabase, or production integration are connected.
- The original access requirement was not specified. No rank or permission rules are introduced or changed.

## Verification
The prototype files, local README, central README entry, and removal of the original composition-root file are checked in the repository. Compilation, automated tests, and in-game behavior have not been verified.
