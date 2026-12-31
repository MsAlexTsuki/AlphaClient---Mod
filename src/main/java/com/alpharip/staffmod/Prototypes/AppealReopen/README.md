# Appeal Reopen Prototype

## Purpose
Expands the original AppealReopen foundation into a structured appeal-reopen request and review lifecycle while preserving its original enabled-state and free-form string-record API.

## Java files
- **AppealReopen.java** — Preserves the original addRecord, getRecords, isEnabled, setEnabled, and clear API.
- **AppealReopenRequest.java** — Typed appeal ID, requester ID, and reason input.
- **AppealReopenCase.java** — Immutable request snapshot with reviewer, decision note, state, and timestamps.
- **AppealReopenStatus.java** — Pending, under-review, approved, rejected, and withdrawn states.
- **AppealReopenDecision.java** — Explicit approve/reject decision values.
- **AppealReopenResult.java** — Typed operation result codes and messages.
- **AppealReopenEventType.java** — Lifecycle event categories.
- **AppealReopenEvent.java** — Timestamped append-only lifecycle event.
- **AppealReopenHistory.java** — Immutable event-history snapshot.
- **AppealReopenSettings.java** — Enablement and bounded request, input, and history limits.
- **AppealReopenValidator.java** — Validates request identifiers, reasons, and notes.
- **AppealReopenAccessPolicy.java** — Fail-closed authorization adapter contract.
- **AppealReopenRepository.java** — Storage contract with snapshot-checked updates.
- **InMemoryAppealReopenRepository.java** — Synchronized process-local storage and bounded event history.
- **AppealReopenClock.java** — Injectable time-source contract.
- **SystemAppealReopenClock.java** — System clock implementation.
- **AppealReopenQuery.java** — Optional appeal, requester, reviewer, status, and text filters.
- **AppealReopenSearchService.java** — Newest-first request filtering.
- **AppealReopenSummary.java** — Aggregate counts by lifecycle status.
- **AppealReopenService.java** — Coordinates requests, review, decisions, withdrawal, notes, access checks, search, and history.
- **AppealReopenFormatter.java** — Compact text representation for a future staff-facing list.

## Workflow
1. A caller submits an appeal ID, requester ID, and reason.
2. The service validates the request and checks the configured access-policy adapter.
3. Authorized staff can start review and approve or reject the request with a decision note.
4. The requester can withdraw a pending request when the access policy permits it.
5. Accepted operations update an immutable request snapshot and append a timestamped event.
6. Authorized viewers can search requests and inspect event history.

## Boundaries and verification
- The original string-record facade and structured request repository are separate data paths.
- The default repository is in-memory only. Structured operations fail closed until an approved AppealReopenAccessPolicy is supplied.
- Actor IDs are caller-provided identifiers, not authentication. Production integration must use the trusted staff session and authoritative Alpha permission source.
- Approval records an approved request only. It does not change the underlying appeal status; that requires a separately approved integration with the existing appeal workflow.
- This prototype does not replace or modify AppealReviewWorkspace or its existing review flow.
- No GUI, Forge hooks, persistent storage, Supabase, network calls, telemetry, production registration, AlphaClient Core, development, Alpha Launcher, or rank/permission changes are included.
- Compilation, automated tests, and in-game behavior have not been verified.
