# Alpha Module Manager — Mods Menu Expansion Prototype

## Purpose

This prototype is an expansion layer for the existing AlphaClient `AlphaModMenu`. It is not a replacement menu and does not create a second module system. The intended entry point is a **MODULE MANAGER** page opened from the existing Mods interface.

The existing menu remains responsible for its established categories, module tiles, module settings, Profiles, StaffMods navigation, and permission-gated visibility. The manager adds an organized workspace around those existing modules.

## Intended menu experience

1. **Overview** — totals for available, enabled, disabled, unavailable, configurable, and favorited modules.
2. **All modules** — a management view over the same module list already used by the existing menu, with text/category/status filters, sorting, and pagination.
3. **Favorites** — pin frequently used modules by their stable module IDs.
4. **Groups** — create local custom groups containing references to existing module IDs. Groups do not register new modules.
5. **Module details** — inspect the module description, category, availability, enabled state, and whether its existing settings screen can be opened.
6. **Saved workspaces** — preserve the manager's selected view, filters, and sort order for the current process.

From a module detail, enable/disable and settings actions are delegated through an adapter to the existing module action and permission path. This prototype must not toggle a live module directly or bypass the existing permission checks.

## Relationship to existing AlphaClient systems

- `gui/AlphaModMenu.java` remains the host menu.
- `modules/AlphaModuleRegistry.java` remains the source of registered modules.
- Existing `AlphaModule` instances remain the owners of live enabled state and settings.
- Existing permission services remain the authority for access and module actions.
- This prototype defines the adapter contracts needed to expose those existing systems in a manager page. It does not edit or import production files from the `development` branch.
- The separate `AlphaControlCenter` prototype is a broader StaffOps dashboard model. This prototype is specifically the menu-native organization/navigation layer; it does not duplicate that prototype's audit log, presets, or control registry.

## Java files

- `AlphaModuleManager.java` — Facade preserving the original enabled-state and string-record API; composes local favorites, groups, workspaces, and controller.
- `ModuleManagerMenuExtension.java` — Describes the proposed entry inside the existing Mods menu.
- `ModuleManagerMenuHost.java` / `ModuleManagerMenuAdapter.java` — Host navigation and integration contracts.
- `ModuleManagerModuleSource.java` / `ModuleManagerMenuModule.java` — Read-only adapter and immutable module view model.
- `ModuleManagerActionGateway.java` / `ModuleManagerAction.java` / `ModuleManagerActionResult.java` — Delegation boundary for existing toggle and settings actions.
- `ModuleManagerMenuController.java` — Filtering, sorting, favorites, and action delegation.
- `ModuleManagerView.java` / `ModuleManagerNavigationRequest.java` / `ModuleManagerSession.java` — Navigation state and selected module.
- `ModuleManagerSearchQuery.java` / `ModuleManagerStatusFilter.java` / `ModuleManagerSortOrder.java` — Search, category/status filters, and sort modes.
- `ModuleManagerFavoriteStore.java` — Session-local favorite IDs.
- `ModuleManagerGroup.java` / `ModuleManagerGroupStore.java` / `ModuleManagerGroupView.java` — User-defined groups of existing module IDs.
- `ModuleManagerWorkspace.java` / `ModuleManagerWorkspaceStore.java` / `ModuleManagerWorkspaceFactory.java` — In-memory saved manager views.
- `ModuleManagerDashboardSnapshot.java` / `ModuleManagerOverviewModel.java` / `ModuleManagerStatusSummary.java` — Immutable overview and count models.
- `ModuleManagerModuleDetails.java` / `ModuleManagerSelection.java` — Detail and selection models.
- `ModuleManagerLayoutSettings.java` — Manager-only layout preferences.
- `ModuleManagerPaginator.java` — Page slicing for long module lists.
- `ModuleManagerIntegrationStatus.java` — Explicit prototype/adapter integration state.

## Safety and scope boundaries

- No new production module registry is created.
- No live `AlphaModule` is toggled by this prototype.
- The action gateway must call the existing permission-aware action path; this prototype does not resolve ranks or permissions.
- Existing rank order, StaffMods access, Founder privacy, Beta placement/assignability, and Bhop placement are unchanged and are not redefined here.
- The manager must display only modules already exposed to the current user by the existing menu. It must not reveal hidden categories or locked modules.
- Favorites, groups, and workspaces are in-memory only and are lost when the process ends.
- No Supabase, network calls, remote persistence, or disk persistence are included.
- No Minecraft GUI, Forge registration, menu button, runtime module discovery, or production adapter is connected yet.

## Verification

The source files and repository paths were added on branch `mod-ideas`. The prototype has not been compiled, automated-tested, or run in Minecraft. The host menu integration and action gateway remain implementation work, not completed functionality.
