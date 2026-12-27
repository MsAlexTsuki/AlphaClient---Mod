# Appeal Decision Log Prototype

## Purpose
Expands the original `AppealDecisionLog` foundation (an enabled flag and a list of free-form strings) into a structured, append-only decision history for appeal records.

## Java files
- **AppealDecisionLog.java** — Compatibility facade preserving `addRecord`, `getRecords`, `isEnabled`, `setEnabled`, and `clear`; exposes the structured service and search service.
- **AppealDecisionEntry.java** — Immutable decision entry containing a unique ID, appeal ID, decision maker ID, decision type, rationale, timestamp, and optional superseded-entry reference.
- **AppealDecisionType.java** — Approved, denied, information requested, escalated, reopened, and other outcomes.
- **AppealDecisionRequest.java / AppealDecisionResult.java** — Typed input and explicit recording outcomes.
- **AppealDecisionValidator.java** — Validates required identifiers, decision type, and rationale length.
- **AppealDecisionRepository.java / InMemoryAppealDecisionRepository.java** — Append-only repository contract and synchronized process-local implementation.
- **AppealDecisionAccessPolicy.java** — Fail-closed authorization boundary for recording decisions and viewing appeal history.
- **AppealDecisionClock.java / AppealDecisionSettings.java** — Injectable time source, enablement, rationale limit, and search-result limit.
- **AppealDecisionService.java** — Validates requests, checks authorization, verifies superseded-entry references belong to the same appeal, and appends immutable records.
- **AppealDecisionQuery.java / AppealDecisionSearchService.java** — Filter history by appeal, decision maker, outcome, time range, and rationale text; results are newest first and bounded.
- **AppealDecisionHistory.java / AppealDecisionSnapshot.java** — Immutable per-appeal history view and outcome counts.
- **AppealDecisionFormatter.java** — Formats an entry for a future staff-facing history view or export adapter.

## Workflow
1. A trusted host adapter supplies the appeal ID and authenticated decision-maker ID.
2. The caller creates an `AppealDecisionRequest` with the outcome, rationale, and optional ID of a decision being superseded.
3. `AppealDecisionService` validates the request and asks the configured access policy for permission.
4. The repository appends an immutable record; corrections are represented by a new entry that references the prior decision rather than editing history.
5. The search service provides newest-first filtered history and bounded results.

## Relationship to existing appeal prototypes
The existing `AppealReviewWorkspace` already contains an `AppealDecisionRecord` related object used by its review service. That prototype is not changed. This module is a separate, reusable audit-log layer with stricter actor/rationale validation, an append-only repository contract, explicit access-policy boundary, superseding references, and dedicated history search. The existing `AppealAssignment` prototype is also unchanged.

## Current boundaries
- The default facade uses an in-memory repository and no access-policy implementation; structured writes are therefore denied until an approved adapter is supplied.
- Actor IDs are caller-provided values, not authentication. Production integration must obtain them from the trusted staff session and connect the access policy to the authoritative Alpha permission system.
- The prototype does not alter appeal statuses or decide appeal outcomes; it records decisions supplied by a caller.
- The repository is process-local and does not persist data across restarts.
- No GUI, Minecraft/Forge hooks, event integration, Supabase, network calls, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included.
- Compilation, automated tests, and in-game behavior have not been verified.
