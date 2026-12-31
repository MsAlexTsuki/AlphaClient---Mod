# Appeal Evidence Viewer Prototype

## Purpose
Expands the original `AppealEvidenceViewer` foundation (enabled flag and free-form string records) into a structured evidence-metadata review workflow. It complements the existing `AppealReviewWorkspace.AppealEvidence` metadata model without modifying or replacing that module.

## Java files
- **AppealEvidenceViewer.java** — Compatibility facade preserving `addRecord`, `getRecords`, `isEnabled`, `setEnabled`, and `clear`.
- **EvidenceItem.java / EvidenceRequest.java / EvidenceResult.java** — Immutable evidence metadata, typed submission input, and explicit operation results.
- **EvidenceType.java / EvidenceStatus.java / EvidenceEventType.java** — Evidence categories, review states, and audit event types.
- **EvidenceEvent.java / EvidenceHistory.java** — Timestamped append-only history for submission, review changes, and notes.
- **EvidenceValidator.java** — Validates required identifiers, labels, references, types, and bounded metadata lengths.
- **EvidenceAccessPolicy.java** — Fail-closed host authorization boundary for submission, viewing, and review.
- **EvidenceRepository.java / InMemoryEvidenceRepository.java** — Repository contract and synchronized process-local metadata implementation with optimistic update checks.
- **EvidenceClock.java / EvidenceSettings.java** — Injectable time source, enablement, and input/search limits.
- **EvidenceService.java** — Permission-gated submission, review decisions, notes, filtered listing, and history access.
- **EvidenceQuery.java / EvidenceSearchService.java** — Search by appeal, submitter, label/description text, type, and status.
- **EvidenceSummary.java** — Aggregate counts by review status and evidence type.
- **EvidenceReference.java** — Classifies reference formats without resolving, opening, or downloading them.
- **EvidenceFormatter.java** — Compact metadata representation for a future staff-facing list or export adapter.

## Workflow
1. A trusted host adapter supplies the appeal ID and authenticated submitter ID.
2. The submitter registers evidence metadata: label, opaque reference, description, and evidence type.
3. The service validates metadata and checks the configured access policy.
4. Authorized reviewers can accept, reject, request clarification, or add review notes.
5. Every accepted change appends a timestamped event.
6. Authorized viewers can search and inspect metadata and its event history.

## Relationship to existing appeal prototypes
`AppealReviewWorkspace` already contains `AppealEvidence` and `AppealReviewService.addEvidence(...)`. Those files and APIs remain unchanged. This prototype provides a separate, more detailed metadata-review and audit layer; it does not automatically connect to or replace the existing appeal board.

## Boundaries and verification
- Evidence references are opaque metadata. The prototype does not open files, render previews, validate remote URLs, upload/download content, or verify that a referenced resource exists.
- The default facade uses an in-memory repository and no access-policy implementation. Structured submission, listing, review, and history access therefore fail closed until an approved adapter is supplied.
- Actor IDs are caller-provided identifiers, not authentication. Production integration must obtain them from the trusted staff session and connect the policy to the authoritative Alpha permission system.
- Data is process-local and is lost when the process exits. No Supabase, remote persistence, network calls, telemetry, GUI, Forge hooks, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included.
- Compilation, automated tests, and in-game behavior have not been verified.
