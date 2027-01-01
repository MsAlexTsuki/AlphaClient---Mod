# Break-Glass Action Request Prototype

## Purpose

This prototype expands `staffops/ideas/BreakGlassActionRequest.java` into a structured emergency-access request and review workflow.

**Security boundary:** this prototype records requests and human review decisions only. It does not create, issue, activate, extend or enforce emergency access. A request marked `APPROVED` is approved only in this local review workflow. A trusted server-side authorization system must independently determine whether an action is permitted.

## Source preservation

- `BreakGlassActionRequest.java` is copied byte-for-byte from the original idea.
- Its original package, constants, nested `Request` class, validation, synchronized local creation and snapshot API are retained.
- Supporting implementation classes use `com.alpharip.staffmod.prototypes.breakglass`.
- The original source file is removed from `staffops/ideas/` only after this copy is committed.

## Java file inventory

- **BreakGlassActionRequest.java** — Exact byte-for-byte copy of the original idea class, retaining its original package, constants, nested Request API, local map behavior, validation and synchronized methods.
- **BreakGlassStatus.java** — Defines pending, approved, rejected and cancelled lifecycle states; approval is a review result only, never access activation.
- **BreakGlassScope.java** — Enumerates requested emergency-operation categories as review metadata only; no scope is mapped to a permission.
- **BreakGlassDecisionType.java** — Defines approve, reject and request-changes outcomes for an authorized reviewer.
- **BreakGlassRequester.java** — Immutable requester identity supplied by an external trusted account adapter.
- **BreakGlassReviewDecision.java** — Stores reviewer identity, decision, note and timestamp in an immutable value object.
- **BreakGlassRequestRecord.java** — Immutable request aggregate with requester, reason, requested scopes, timestamps, status and decision history; guards review and cancellation transitions.
- **BreakGlassSettings.java** — Validates configurable local limits for open requests, reason length and decisions per request; these are workflow limits, not security policy.
- **BreakGlassClock.java** — Injectable timestamp boundary for deterministic behavior.
- **SystemBreakGlassClock.java** — Provides JVM wall-clock timestamps.
- **BreakGlassIdGenerator.java** — Separates request identity generation from storage and workflow.
- **UuidBreakGlassIdGenerator.java** — Generates UUID request identifiers.
- **BreakGlassValidationIssue.java** — Represents one field-specific validation message.
- **BreakGlassValidationResult.java** — Exposes an immutable collection of validation issues and a validity check.
- **BreakGlassRequestValidator.java** — Validates requester, reason, configured reason length and requested scopes before persistence.
- **BreakGlassStore.java** — Defines request lookup, insertion, update and snapshot persistence operations.
- **InMemoryBreakGlassStore.java** — Implements synchronized process-local storage, duplicate-ID prevention and immutable snapshots.
- **BreakGlassAuditType.java** — Defines audit categories for creation, approval, rejection, changes requested and cancellation.
- **BreakGlassAuditEntry.java** — Stores immutable actor-attributed audit metadata without credentials or access tokens.
- **BreakGlassAuditStore.java** — Defines append-only audit persistence operations.
- **InMemoryBreakGlassAuditStore.java** — Implements bounded synchronized process-local audit history.
- **BreakGlassReviewerAuthorizer.java** — Defines the trusted reviewer authorization boundary; the adapter must use authenticated authority.
- **DenyAllBreakGlassReviewerAuthorizer.java** — Provides a fail-closed default that rejects every reviewer until a trusted adapter is supplied.
- **BreakGlassOperationResult.java** — Returns structured success/failure codes, messages and optional updated request state.
- **BreakGlassRequestQuery.java** — Carries optional status, requester and requested-scope filters.
- **BreakGlassQueryService.java** — Filters stored requests and returns newest-first immutable results.
- **BreakGlassService.java** — Coordinates request creation, validation, reviewer authorization, self-review prevention, state transitions, cancellation and audit entries; it never grants access.
- **BreakGlassCsvExporter.java** — Exports request metadata with CSV-escaped text cells and no secrets.
- **BreakGlassDiagnostics.java** — Reports missing storage, reviewer authorization, Supabase and trusted server-side review integrations without changing state.
- **BreakGlassModule.java** — Wires local repositories, service, query, export and diagnostics; safe defaults deny all reviewers.
- **BreakGlassWorkflowFacade.java** — Provides UI-neutral submit, review, cancel and list operations.

## Workflow

1. A trusted caller supplies requester identity, reason and one or more requested scopes.
2. `BreakGlassRequestValidator` validates required fields and configured input limits.
3. `BreakGlassService` checks feature enablement and the pending-request limit.
4. A unique request ID is generated and the immutable request aggregate is stored.
5. The creation is appended to the audit store.
6. A reviewer submits a decision. `BreakGlassReviewerAuthorizer` must authorize the reviewer; the default implementation denies every reviewer.
7. The service prevents self-review, permits decisions only while pending and records the decision and audit entry.
8. Requests can be filtered and exported for review.

## Example

```java
BreakGlassModule module = BreakGlassModule.createSafeDefaults();

BreakGlassRequester requester =
        new BreakGlassRequester("account-uuid", "Example Staff Member");

Set<BreakGlassScope> scopes =
        EnumSet.of(BreakGlassScope.STAFF_TOOL_ACCESS);

BreakGlassOperationResult result = module.getService().create(
        requester,
        "Emergency review required because the normal workflow is unavailable.",
        scopes
);

// Safe defaults deny every reviewer.
// Creating or approving a request never grants access.
```

## Security and integration boundaries

- The default reviewer authorizer is deny-all. Do not replace it with a client-controlled rank or role check.
- Requester and reviewer identities must come from trusted authenticated context; display names are not proof of identity.
- Approval is not a permission grant. There is no access token, credential, privilege mutation, temporary role, bypass flag or enforcement hook.
- Request and audit stores are in-memory only; data is lost when the process ends.
- The original idea marks Supabase and server support as required. No Supabase schema, RPC, migration, credentials, HTTP client or remote persistence was added.
- No trusted server plugin, approval quorum, MFA, notification transport, emergency session, expiry enforcement or revocation mechanism is implemented.
- No GUI, command, keybind, Forge/Mixin hook, AlphaClient Core, `development`, AlphaLauncher, rank system or staff permission integration was added.
- Existing rank and permission rules remain untouched.

## Verification status

- Repository-level source-copy integrity, file inventory and documentation are checked after commit.
- No Java compilation or automated tests were run.
- Java 8 / Forge 1.8.9 compatibility and runtime behavior are not verified.
