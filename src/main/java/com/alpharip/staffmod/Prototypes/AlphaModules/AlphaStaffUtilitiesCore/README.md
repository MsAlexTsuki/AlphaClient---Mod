# Alpha Staff Utilities Core

## Purpose
A shared, local foundation for independently registered StaffOps utility modules. It provides a common module contract, stable descriptors, an ordered registry, policy-gated action dispatch, search, immutable snapshots, and bounded local audit history.

## Included components
- `AlphaStaffUtilitiesCore.java` — Preserves the original enabled-state and string-entry API and exposes the registry/service facade.
- `UtilityModule.java`, `UtilityModuleDescriptor.java`, `UtilityModuleState.java`, `UtilityCategory.java` — Module contract, metadata, lifecycle state, and category model.
- `UtilityModuleRegistry.java` — Ordered registration, lookup, and removal by stable module ID.
- `UtilityAction.java`, `UtilityActionResult.java`, `UtilityExecutionContext.java` — Immutable action request, result, and caller-supplied execution context.
- `UtilityAccessPolicy.java` — Mandatory authorization adapter boundary for action execution.
- `UtilityCoreService.java` — Coordinates dispatch, authorization checks, exception isolation, snapshots, and audit records.
- `UtilityCoreSnapshot.java`, `UtilityModuleSnapshot.java` — Immutable read models for a future StaffOps UI.
- `UtilitySearchQuery.java`, `UtilitySearchService.java` — Search by module ID/name/description and optional category.
- `UtilityAuditEntry.java`, `UtilityAuditLog.java` — Bounded in-memory audit trail containing action metadata and outcomes.
- `UtilitySettings.java` — Validated local settings model.
- `UtilityText.java` — Shared required-text validation.

## Execution flow
1. A utility adapter registers itself with a unique descriptor ID.
2. A caller creates an action and supplies an execution context.
3. The core rejects unknown or disabled modules.
4. The supplied access-policy adapter must approve the action before the module is invoked.
5. The result is recorded in the bounded local audit log.

## Boundaries and integration work
- The access policy is an interface only. No rank resolution, Founder/Owner handling, or permission grants are implemented here; production integration must use the existing authoritative Alpha permission system.
- Actor identity is caller-supplied metadata and is not authentication.
- No concrete StaffOps utility modules are registered by default.
- No Minecraft/Forge event hooks, GUI, keybinds, persistent storage, Supabase, network transport, telemetry, AlphaClient Core integration, `development` changes, or Alpha Launcher changes are included.
- The audit log is process-local and bounded; it is not a compliance-grade persistent audit store.
- Compilation, automated tests, and in-game behavior have not been verified.
