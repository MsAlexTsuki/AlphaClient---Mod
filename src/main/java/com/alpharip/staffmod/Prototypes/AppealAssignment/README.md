# Appeal Assignment

## Purpose
A dedicated StaffOps prototype for assigning staff reviewers to appeal cases and tracking each assignment's lifecycle. The existing `AppealReviewWorkspace` already contains an `AppealReviewerAssignment` model; this prototype is an expansion focused on assignment operations, workload limits, authorization boundaries, and searchable assignment records. It does not replace or modify that existing workspace.

## Java components
- `AppealAssignment.java` — Compatibility facade preserving the original `addRecord`, `getRecords`, `isEnabled`, `setEnabled`, and `clear` methods.
- `AppealAssignmentEntry.java` — Immutable assignment record linking an appeal, staff member, assigning actor, role, status, timestamps, and optional note.
- `AppealAssignmentRole.java` / `AppealAssignmentStatus.java` — Primary, secondary, observer roles and active/completed/released/reassigned lifecycle states.
- `AppealAssignmentRequest.java` / `AppealAssignmentResult.java` — Typed assignment input and explicit operation outcomes.
- `AppealAssignmentValidator.java` — Required-field and note-length validation.
- `AppealAssignmentRepository.java` / `InMemoryAppealAssignmentRepository.java` — Replaceable storage contract and synchronized process-local implementation.
- `AppealAssignmentAccessPolicy.java` — Required host authorization adapter; assignment, viewing, and management must be denied when no policy is connected.
- `AppealAssignmentClock.java` / `AppealAssignmentSettings.java` — Injectable time source, enablement, active workload limit, and primary-reviewer policy.
- `AppealAssignmentService.java` — Assignment creation, duplicate prevention, optional single-primary-reviewer rule, workload checks, and permission-gated lifecycle changes.
- `AppealAssignmentQuery.java` / `AppealAssignmentSearchService.java` — Filtering by appeal, staff member, role, and status.
- `AppealAssignmentHistory.java` / `AppealAssignmentAuditLog.java` — Audit data model and bounded process-local audit buffer.
- `AppealAssignmentWorkload.java` — Staff workload summary and capacity indicator.

## Workflow
1. An authorized staff actor submits an appeal ID, target staff ID, role, and optional note.
2. The service validates the request and checks the injected authorization policy.
3. It prevents duplicate active role assignments and enforces the configured active-assignment limit.
4. A primary-reviewer uniqueness rule is applied unless explicitly configured otherwise.
5. Authorized managers can change assignment lifecycle status.
6. Staff-side queries can filter the assignment repository.

## Integration and safety boundaries
- Connect the access-policy interface to the existing authoritative Alpha staff permission system. Do not infer rank permissions or grant access from this prototype.
- The prototype does not decide which ranks may review appeals. Existing rank ordering, Founder exclusivity, Owner restrictions, and all current permission rules remain untouched.
- The audit log is a standalone bounded data structure; the service does not yet append to it automatically.
- Repository storage is process-local memory. No assignment survives a restart.
- IDs are supplied by the future appeal/staff integration; this prototype does not authenticate actors or verify that an appeal or staff account exists.
- Assignment lifecycle and workload checks are local operations; concurrent multi-process consistency requires an approved persistence/transaction layer.

## Integration required
A future integration must connect the existing appeal case source, staff directory, real authorization adapter, persistent storage, staff UI, and audit lifecycle. Add tests for authorization denial, duplicate assignments, primary reviewer policy, workload limits, status transitions, malformed input, and concurrent assignment attempts.

## Boundaries and verification
No GUI, Forge event registration, network transport, persistent disk storage, Supabase, telemetry, account integration, or production appeal-system wiring is included. The existing `AppealReviewWorkspace` and other prototypes are not modified. No AlphaClient Core, `development`, Alpha Launcher, or rank/permission rules are changed. Compilation, automated tests, and in-game behavior have not been verified.
