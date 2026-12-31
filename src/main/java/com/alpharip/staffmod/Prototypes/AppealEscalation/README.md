# Appeal Escalation Prototype

## Purpose
Expands the original `AppealEscalation` foundation (enabled flag and free-form string records) into a dedicated escalation workflow. This is a separate module from the escalation record already present in `AppealReviewWorkspace`.

## Java files
- **AppealEscalationLog.java** — Compatibility facade preserving `addRecord`, `getRecords`, `isEnabled`, `setEnabled`, and `clear`; exposes the structured service and search service.
- **AppealEscalationEntry.java** — Immutable current escalation snapshot with appeal, reason, creator, reviewer, priority, status, resolution, and lifecycle timestamps.
- **AppealEscalationRequest.java / AppealEscalationResult.java** — Typed creation input and explicit operation results.
- **AppealEscalationStatus.java / AppealEscalationPriority.java / AppealEscalationEventType.java** — Lifecycle, urgency, and audit event enums.
- **AppealEscalationEvent.java / AppealEscalationHistory.java** — Append-only event history for creation, assignment, priority/status changes, notes, and closure.
- **AppealEscalationValidator.java** — Validates required IDs, escalation reasons, reviewer IDs, and note/resolution lengths.
- **AppealEscalationAccessPolicy.java** — Fail-closed adapter boundary for creating, viewing, managing, and assigning escalations.
- **AppealEscalationRepository.java / InMemoryAppealEscalationRepository.java** — Repository contract and synchronized process-local implementation with optimistic snapshot checks on updates.
- **AppealEscalationClock.java / AppealEscalationSettings.java** — Injectable time source, enablement, and bounded input/search settings.
- **AppealEscalationService.java** — Permission-gated creation, reviewer assignment, priority changes, notes, and controlled status transitions.
- **AppealEscalationQuery.java / AppealEscalationSearchService.java** — Filter by appeal, reviewer, creator, status, priority, and text.
- **AppealEscalationSnapshot.java** — Aggregate status and priority counts.
- **AppealEscalationFormatter.java** — Compact text representation for a future staff-facing list or export adapter.

## Workflow
1. A trusted host adapter supplies the appeal ID and authenticated actor ID.
2. The caller creates an escalation request with a reason, priority, and optional target reviewer.
3. The service validates the request and checks the configured access policy before creating the escalation.
4. Authorized staff can assign a reviewer, change priority, add notes, and move the escalation through its lifecycle.
5. Every accepted change appends a timestamped event; the current entry is replaced as an immutable snapshot.
6. Search and summary services provide bounded views for a future staff interface.

## Relationship to existing appeal prototypes
`AppealReviewWorkspace` already contains an `AppealEscalationRecord` and an `escalate(...)` operation. That workflow remains unchanged. This prototype is a separate escalation case-management layer with its own status lifecycle, reviewer assignment, priority, resolution details, query service, and event history. It does not replace or silently wire into the existing appeal review service.

## Boundaries and verification
- The default facade uses an in-memory repository and no access-policy implementation. Structured creation and management therefore fail closed until an approved adapter is supplied.
- Actor IDs are caller-provided identifiers, not authentication. Production integration must obtain them from the trusted staff session and connect the policy to the authoritative Alpha permission system.
- This module does not mutate the source appeal's status, grant permissions, or define rank rules.
- Data is process-local and is lost when the process exits. No Supabase, remote persistence, network calls, telemetry, GUI, Forge hooks, production registration, AlphaClient Core, `development`, or Alpha Launcher changes are included.
- Compilation, automated tests, and in-game behavior have not been verified.
