# Alpha Control Center

## Purpose

A standalone StaffOps control-dashboard model for discovering registered modules, reviewing their state, filtering the module list, applying permission-checked controls, and reviewing an audit trail. The prototype is a local Java model; it is not connected to the live StaffMods menu or runtime module registry.

## Included behavior

- Module descriptors with stable IDs, names, descriptions, categories, availability, enabled state, and error state.
- Registry for registering, retrieving, listing, and unregistering module descriptors.
- Category and status types for grouping and displaying module state.
- Search by module ID, name, or description, with optional category and status filters.
- Permission-policy interface for view, toggle, configure, execute, preset, and audit capabilities.
- Permission-checked enable/disable operations.
- Bulk enable/disable of matching modules, skipping unavailable and error-state modules.
- Named presets containing desired enabled/disabled states.
- Preset validation before application, including module availability and per-module toggle permission checks.
- Bounded audit history for successful and rejected actions.
- Immutable module and dashboard snapshots for a future UI.
- Settings model for disabled/unavailable visibility, bulk-action confirmation preference, and audit limit.
- Original enabled-state and string-record API retained on `AlphaControlCenter`.

## Intended dashboard layout

1. **Overview** — totals for enabled, disabled, unavailable, and error-state modules.
2. **Module list** — category filters, status filters, and text search.
3. **Module details** — description, current state, availability, and error information.
4. **Actions** — permission-checked enable/disable and module-specific action adapter.
5. **Presets** — named configurations for a set of module enabled states.
6. **Audit** — actor, module, action, result, detail, and timestamp.

## Safety and integration boundaries

- No actual StaffMods module is discovered or controlled automatically. A future adapter must register real modules explicitly.
- The prototype does not implement rank resolution. A real `ControlCenterAccessPolicy` must delegate to the approved Alpha permission system. Do not infer access from actor IDs, names, or prototype data.
- The default project does not include a permissive production policy. Every mutating service operation requires a policy object.
- Bulk operations use the same per-module permission checks as individual toggles. Unavailable and error-state modules are skipped.
- Preset application validates every referenced module and permission before changing any module state.
- The action handler is an integration boundary only; no arbitrary command execution is included.
- No Supabase, remote persistence, network calls, file persistence, Forge registration, or Minecraft GUI is included.
- No AlphaClient Core, `development` branch, production StaffMods module, or Alpha Launcher files are changed.

## Java file inventory

- `AlphaControlCenter.java` — Main facade; retains the original enabled-state and string-record methods and exposes the local registry, service, and audit log.
- `ControlCenterAccessPolicy.java` — Authorization contract for each control operation.
- `ControlCenterAction.java` — Auditable action types.
- `ControlCenterAuditEntry.java` — Immutable actor/action/result audit record.
- `ControlCenterAuditLog.java` — Bounded, queryable in-memory audit history.
- `ControlCenterBulkAction.java` — Bulk enable/disable action types.
- `ControlCenterBulkActionService.java` — Executes bulk changes through the permission-checked service.
- `ControlCenterCategory.java` — Module categories.
- `ControlCenterModule.java` — Module descriptor and local desired state.
- `ControlCenterModuleActionHandler.java` — Adapter contract for future module-specific actions.
- `ControlCenterModuleRegistry.java` — Registry implementation.
- `ControlCenterModuleSnapshot.java` — Immutable module read model.
- `ControlCenterModuleStatus.java` — Available, enabled, disabled, unavailable, and error statuses.
- `ControlCenterPermission.java` — Permission capabilities expected by the policy adapter.
- `ControlCenterPreset.java` — Immutable named set of module states.
- `ControlCenterPresetRegistry.java` — In-memory preset collection.
- `ControlCenterRegistry.java` — Named registry facade used by the main service.
- `ControlCenterResult.java` — Success/failure result for control operations.
- `ControlCenterSearchQuery.java` — Module search and filtering criteria.
- `ControlCenterService.java` — Search, snapshots, permission-checked toggles, preset application, and audit recording.
- `ControlCenterSettings.java` — Dashboard display and audit settings.
- `ControlCenterSnapshot.java` — Immutable dashboard summary and module list.

## Verification boundary

The prototype source and documentation are present on the `mod-ideas` branch. Compilation, automated tests, GUI rendering, live module registration, and in-game behavior have not been verified. Production authorization and integration remain separate work.
