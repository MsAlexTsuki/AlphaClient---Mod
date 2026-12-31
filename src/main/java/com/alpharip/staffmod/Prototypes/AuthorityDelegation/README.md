# Authority Delegation Prototype

## Purpose
Expands the original AuthorityDelegation record holder into a local delegation request and lifecycle model.

## Preserved API
- `enabled`, default `true`
- `isEnabled()`, `setEnabled(boolean)`
- `addRecord(String)`, `getRecords()`, `clearRecords()`

## Java files
- `AuthorityDelegation.java`
- `DelegationRecord.java`
- `DelegationStatus.java`
- `DelegationScope.java`
- `DelegationRequest.java`
- `DelegationValidator.java`
- `DelegationAuthorizationPolicy.java`
- `DenyAllDelegationAuthorizationPolicy.java`
- `DelegationRepository.java`
- `InMemoryDelegationRepository.java`
- `DelegationResult.java`
- `DelegationResultCode.java`
- `DelegationEvent.java`
- `DelegationEventType.java`
- `DelegationClock.java`
- `SystemDelegationClock.java`
- `DelegationService.java`
- `DelegationSnapshot.java`
- `DelegationQuery.java`
- `DelegationFormatter.java`
- `DelegationFilterService.java`

## Lifecycle
A request is validated, checked by the injected authorization policy, and stored as PENDING. An authorized host actor may approve or reject it. Approved records may be revoked; elapsed approved records may be marked EXPIRED. Queries can filter by participant and status.

## Security boundary
The default policy is `DenyAllDelegationAuthorizationPolicy`. It denies every request, approval, and revocation. Caller-supplied IDs are not authenticated identities. Example scope constants are labels only. The local active-scope query is not an authorization decision for a real Alpha action.

A future integration must use the existing authoritative Alpha permission system, validate who may delegate each scope, prevent delegation of higher privileges, and re-check permissions when a protected action executes. Do not infer rank access or alter Founder/Owner rules.

## Integration limits
In-memory storage and bounded local audit events only. No UI, Forge hooks, persistence, Supabase, network activity, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes.

## Verification
Compilation, automated tests, security review, Forge compatibility, and in-game behavior have not been verified.
