# Alpha Staff Center — StaffOps Workspace Expansion

## Purpose

Alpha Staff Center is a workspace and navigation layer for the existing StaffOps tools. It provides a configurable structure of workspaces, pages, and panel references so staff-facing features can be organized in one central location.

This is an expansion layer, not a replacement for existing StaffOps modules and not a second Alpha Control Center.

## Responsibility boundaries

- **Alpha Staff Center:** organizes workspace pages, registers panel descriptors, exposes a searchable panel catalog, validates navigation requests, and publishes local workspace events.
- **Existing Staff Dashboard Expansion modules:** remain responsible for their own domains, including attendance, availability, competency, coverage, goals, improvement plans, workload alerts, presence, rank comparison, responsibilities, reviews, shifts, duty mode, handoffs, and queue tasks.
- **Alpha Control Center:** remains responsible for module discovery/control models, permission-policy contracts, toggles, bulk actions, presets, and audit history.
- **Alpha Module Manager:** remains responsible for the Mods menu expansion and module browsing workflow.

Staff Center panel entries are references/descriptors only. Registering a panel does not instantiate, control, authorize, or modify the referenced feature.

## Included behavior

- Main `AlphaStaffCenter` facade retaining the original enabled-state and string-entry API.
- Configurable local settings for unavailable-panel visibility, last-workspace preference, and recent-workspace limit.
- Immutable workspace and page models.
- Panel descriptors with stable IDs, title, description, category, status, target reference, and display order.
- Panel placement metadata for a future layout renderer.
- Separate registries for workspaces and panel descriptors.
- Workspace validation and a replaceable workspace storage interface.
- In-memory workspace storage only.
- Workspace registration/removal lifecycle with local events.
- Panel catalog registration/removal lifecycle with local events.
- Text/category search across registered panel descriptors.
- Navigation-request validation against workspace, page, panel membership, and panel availability.
- Immutable dashboard snapshots for a future Staff Center screen.
- Event listener subscriptions with explicit close behavior.

## Intended workspace structure

A future host may define workspaces such as moderation, team operations, investigations, or general staff tools. Each workspace can contain pages, and each page can reference registered panels. The prototype deliberately does not prescribe or automatically create a final workspace list.

## Integration and safety boundaries

- No actual StaffOps panel is registered automatically. A future adapter must register the approved panel descriptors.
- Navigation currently validates a request and publishes an event; it does not open a Minecraft screen or invoke another module.
- Panel status is supplied by the registering adapter; no runtime health check is performed.
- No rank resolution, permission grants, or access decisions are implemented. The production host must apply the canonical Alpha permission system before exposing or opening a panel.
- Do not infer rank access from display names, panel metadata, or local workspace contents.
- Existing rank ordering, Founder exclusivity, Owner restrictions, and StaffMods access rules are not changed by this prototype.
- No Supabase, remote persistence, network calls, file persistence, Forge registration, Minecraft GUI, or production module wiring is included.
- No AlphaClient Core, `development` branch, Alpha Launcher, or existing Staff Dashboard/Alpha Control Center implementation is changed.

## Java file inventory

- `AlphaStaffCenter.java` — Main facade and composition root; retains the source idea's legacy API.
- `config/StaffCenterSettings.java` — Local workspace presentation preferences.
- `model/StaffWorkspace.java` / `model/StaffWorkspacePage.java` — Immutable workspace and page models.
- `model/StaffPanelDescriptor.java` — Metadata reference for an existing StaffOps panel.
- `model/StaffPanelCategory.java` / `model/StaffPanelStatus.java` — Panel catalog classification and supplied status.
- `model/StaffPanelPlacement.java` — Render-neutral placement metadata.
- `model/StaffNavigationRequest.java` — Requested workspace/page/panel navigation.
- `model/StaffCenterEvent.java` — Typed workspace, panel, and navigation events.
- `model/StaffCenterSnapshot.java` — Immutable workspace and panel catalog snapshot.
- `registry/StaffWorkspaceRegistry.java` / `registry/StaffPanelRegistry.java` — In-memory workspace and panel registries.
- `validation/StaffWorkspaceValidator.java` — Validates workspace structure and unique page IDs.
- `storage/StaffWorkspaceStore.java` / `storage/InMemoryStaffWorkspaceStore.java` — Replaceable storage contract and process-local implementation.
- `service/StaffWorkspaceService.java` — Workspace registration, removal, validation, and local store coordination.
- `service/StaffPanelCatalogService.java` — Panel descriptor registration and removal.
- `service/StaffNavigationService.java` — Validates navigation requests and publishes accepted requests.
- `service/StaffCenterDashboardService.java` — Builds immutable overview snapshots.
- `service/StaffCenterService.java` — Composes the workspace, panel, navigation, and dashboard services.
- `search/StaffCenterSearchQuery.java` / `search/StaffCenterSearchService.java` — Text/category panel search.
- `event/StaffCenterEventListener.java` / `event/StaffCenterSubscription.java` / `event/StaffCenterEventBus.java` — Local event subscriptions and dispatch.

## Verification boundary

The prototype files and documentation are present on the `mod-ideas` branch. Source presence has been checked against the Git tree. Compilation, automated tests, GUI rendering, actual panel registration, permission integration, and in-game behavior have not been verified.
