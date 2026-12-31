# Alpha StaffMod Prototype Implementation Guide

This document is the implementation checklist for **every Java file currently located beside `staffops/`** under this package on branch `mod-ideas`.

- Scope inspected: `src/main/java/com/alpharip/staffmod/` outside `staffops/`.
- Current verified repository Java inventory after this addition: **3219 Java files** across **289 Java-containing folders**. See the complete file manifest near the end of this README.
- This is a prototype roadmap, not a claim that these modules are production-ready.
- The existing source idea files under `staffops/ideas/` are not included in this inventory.
- Do not copy these prototypes into AlphaClient Core or `development` unless that work is separately and explicitly authorized.
- Do not change Alpha Launcher as part of this work.
- Do not add Supabase calls, schemas, migrations, credentials, or remote persistence. If a future design may need it, leave a clearly scoped comment only.
- Keep existing features and the established Alpha rank/permission rules unchanged. Staff Dashboard screens must use the real staff authorization layer when that integration is separately approved; local prototype data must never grant permissions.
- Target environment: Minecraft 1.8.9, Forge 11.15.1.2318, Java 8 / current project ForgeGradle setup. Confirm the actual build configuration before selecting APIs.

## How to use this checklist

For each file, the note describes its current responsibility as indicated by the source and the work required before a production integration. A model/enum/DTO may need only validation, tests, and wiring; a GUI or event adapter usually needs more. Do not rewrite a file just because it appears in this list.

**Status meanings**
- **Present in prototype:** a Java source file exists and already contains the named model, calculation, GUI, or adapter boundary.
- **Integration required:** the file still needs to be connected to real Minecraft/Forge events, an approved module entry point, a menu, or another production source.
- **Verify:** compile and behavior have not been established by this inventory. Never mark a feature tested without running the relevant checks.

---

## Auto Commands on Join

Folder: `AutoCommandsOnJoin/`

- **AutoCommandsOnJoin.java** — Compatibility facade preserving the original enabled flag and add/get/clear API.
- **AutoCommand.java** — Immutable per-server command entry with insertion sequence.
- **AutoCommandValidator.java** — Validates non-empty server identifiers and slash-prefixed commands.
- **ServerIdentityNormalizer.java** — Trims server identifiers and normalizes case using Locale.ROOT.
- **AutoCommandStore.java** — Replaceable storage contract for per-server command lists.
- **InMemoryAutoCommandStore.java** — Synchronized process-local store with defensive snapshots.
- **AutoCommandService.java** — Coordinates validation, add/list/clear operations and immutable snapshots.
- **AutoCommandResult.java** — Typed accepted/rejected result for configuration changes.
- **AutoCommandSnapshot.java** — Immutable copy of the complete server-command mapping and counts.
- **JoinContext.java** — Server identity supplied by a future join-event adapter.
- **JoinCommandPlan.java** — Immutable ordered command list selected for one server.
- **JoinCommandPlanner.java** — Creates a server-specific plan only when global enablement is true.
- **CommandDispatchGateway.java** — Explicit host dispatch boundary; no Minecraft implementation.
- **CommandDispatchResult.java** — Represents the host gateway's accepted/rejected response.
- **AutoCommandExecutionStatus.java** — Dispatch states ACCEPTED, REJECTED and NOT_ATTEMPTED.
- **AutoCommandExecution.java** — Immutable outcome for one command dispatch attempt.
- **AutoCommandExecutionReport.java** — Aggregates ordered outcomes and accepted/rejected totals.
- **AutoCommandExecutionCoordinator.java** — Sequentially delegates a plan to a supplied gateway and captures failures.
- **AutoCommandQuery.java** — Optional server and command-substring filter criteria.
- **AutoCommandFilter.java** — Filters snapshots by server and case-insensitive command substring.
- **AutoCommandEventType.java** — Local lifecycle event categories.
- **AutoCommandEvent.java** — Timestamped local event data model; no event bus or remote reporting.
- **AutoCommandFormatter.java** — Formats dispatch reports into readable plain text.

**Integration required:** connect a join-event adapter to the existing client lifecycle and provide an explicitly approved command-dispatch gateway. The prototype stores configured commands, creates plans and models dispatch results; it does not send chat or commands itself. No GUI, persistence, Supabase, production registration, Core/development, Launcher or rank/permission changes are included. Compilation and in-game behavior have not been verified.

## AutoText

Folder: `AutoText/`

- **AutoText.java** — Facade retaining the original enabled=false, category=Chat/automation and style=default settings.
- **AutoTextEntry.java** — Immutable user-defined text snippet with identifier, content, category, style and creation/update timestamps.
- **AutoTextCategory.java** — Validated value object for a snippet category label.
- **AutoTextStyle.java** — Validated value object for a snippet style label.
- **AutoTextValidator.java** — Validates required identifiers, content, category and style fields.
- **AutoTextRepository.java** — Storage contract for finding, listing, saving and removing snippets.
- **InMemoryAutoTextRepository.java** — Synchronized process-local repository that preserves insertion order and returns immutable list copies.
- **AutoTextResult.java** — Typed success/failure response for snippet management operations.
- **AutoTextService.java** — Coordinates validation and add/update/remove/list/snapshot operations while preserving creation timestamps on updates.
- **AutoTextSnapshot.java** — Immutable snapshot of the configured snippet collection.
- **AutoTextQuery.java** — Defines optional category, style and text-substring search criteria.
- **AutoTextFilter.java** — Filters snapshots by category, style and case-insensitive content substring.
- **AutoTextSelection.java** — Represents an explicit selection by snippet identifier.
- **AutoTextPreview.java** — Carries preview text for an explicitly selected snippet.
- **AutoTextFormatter.java** — Creates previews only when AutoText is enabled and formats snippet metadata.
- **AutoTextEventType.java** — Defines local entry lifecycle and preview event categories.
- **AutoTextEvent.java** — Timestamped local event data model without a remote event bus.
- **AutoTextUsageRecord.java** — Stores a local timestamped record of an explicitly selected snippet.
- **AutoTextHistory.java** — Defines the local usage-history recording and retrieval contract.
- **InMemoryAutoTextHistory.java** — Implements bounded, newest-first process-local usage history.

**Integration required:** the current prototype manages local snippets and previews explicit selections only. A future host integration would need to provide an approved UI insertion action. It does not insert or send chat messages. No Forge hooks, automatic triggers, persistence, Supabase, production registration, Core/development, Launcher or rank/permission changes are included. Compilation and in-game behavior have not been verified.

## Auto-Walk

Folder: `AutoWalk/`

- **AutoWalk.java** — Compatibility facade preserving the original enabled=true default, feature metadata, option methods, record methods, search and clear API.
- **AutoWalkOption.java** — Immutable key/value representation for an individual option.
- **AutoWalkOptionStore.java** — Replaceable storage contract for option lookup, update/removal and snapshots.
- **InMemoryAutoWalkOptionStore.java** — Synchronized process-local option storage; null values remove keys and invalid keys are ignored as in the original.
- **AutoWalkRecord.java** — Immutable record value with an insertion sequence number.
- **AutoWalkRecordStore.java** — Storage contract for append, list, search and clear operations.
- **InMemoryAutoWalkRecordStore.java** — Synchronized process-local record store with insertion sequence and case-insensitive search.
- **AutoWalkResultCode.java** — Typed outcomes for stop-rule configuration operations.
- **AutoWalkResult.java** — Carries a typed operation result and explanatory message.
- **AutoWalkStopRule.java** — Caller-defined stop condition key, description and enabled state; it does not prescribe a Minecraft condition.
- **AutoWalkStopRuleValidator.java** — Validates required stop-rule ID, condition key and description.
- **AutoWalkStopRuleStore.java** — Storage contract for stop-rule lookup, listing, updates and removal.
- **InMemoryAutoWalkStopRuleStore.java** — Synchronized process-local stop-rule storage with defensive list snapshots.
- **AutoWalkStopSignal.java** — Represents a condition signal supplied by a future adapter or caller.
- **AutoWalkEvaluationContext.java** — Bundles caller-supplied condition signals and timestamp without reading Minecraft state.
- **AutoWalkDecisionCode.java** — Distinguishes continue-allowed, stop-requested, disabled and invalid-context decisions.
- **AutoWalkDecision.java** — Immutable decision with matched condition key and timestamp.
- **AutoWalkDecisionEngine.java** — Requests a stop only when an enabled configured rule matches an active supplied signal; otherwise reports no matching stop condition.
- **AutoWalkDecisionService.java** — Coordinates stop-rule validation, CRUD operations and decision evaluation.
- **AutoWalkSnapshot.java** — Immutable view of enablement, options, records and stop rules.
- **AutoWalkService.java** — Preserves option and record operations while coordinating replaceable local stores and snapshots.
- **AutoWalkQuery.java** — Carries optional condition-key and text filter criteria.
- **AutoWalkFilter.java** — Filters stop rules by exact condition key and case-insensitive ID/description text.
- **AutoWalkFormatter.java** — Formats a decision into a concise diagnostic string.

**Integration required:** connect a future approved host adapter to supply real condition signals and, separately, implement movement-input control. The prototype only evaluates configured signals; it does not press or hold movement keys. No default stop conditions are invented because the source does not specify them. No Forge hooks, GUI, keybind, persistence, Supabase, production registration, Core/development, Launcher or rank/permission changes are included. Compilation and in-game behavior have not been verified.

## AutoTip

Folder: `AutoTip/`

- **AutoTip.java** — Facade preserving the original disabled/category/style defaults and exposing the service.
- **AutoTipRule.java** — Immutable per-server rule with caller-defined ID, command, interval and enabled state.
- **AutoTipValidator.java** — Validates required rule fields, slash-prefixed commands and positive intervals.
- **AutoTipRepository.java** — Rule storage contract.
- **InMemoryAutoTipRepository.java** — Synchronized process-local rule storage.
- **AutoTipResultCode.java** — Typed configuration outcome codes.
- **AutoTipResult.java** — Configuration result and explanatory message.
- **AutoTipContext.java** — Host-supplied server identity and current timestamp.
- **AutoTipPlan.java** — Immutable collection of due rules.
- **AutoTipHistory.java** — Last-attempt and execution-history contract.
- **InMemoryAutoTipHistory.java** — Process-local latest-attempt timestamps.
- **AutoTipScheduler.java** — Finds enabled rules matching the current server whose intervals have elapsed.
- **AutoTipDispatchGateway.java** — Explicit host dispatch boundary; no Minecraft implementation.
- **AutoTipDispatchResult.java** — Gateway acceptance/rejection response.
- **AutoTipExecutionStatus.java** — Accepted, rejected and failed outcome states.
- **AutoTipExecution.java** — One immutable dispatch-attempt record.
- **AutoTipExecutionReport.java** — Aggregate attempt report and outcome counts.
- **AutoTipEventType.java** — Local rule/dispatch event categories.
- **AutoTipEvent.java** — Timestamped local diagnostic event.
- **AutoTipService.java** — Coordinates rule management, planning, gateway dispatch, history and bounded diagnostics.
- **AutoTipSnapshot.java** — Immutable configuration and event snapshot.
- **AutoTipQuery.java** — Optional server/text filter criteria.
- **AutoTipFilter.java** — Case-insensitive server and ID/command filtering.
- **AutoTipFormatter.java** — Plain-text execution report formatter.

**Integration required:** provide explicit rule configuration and connect a future approved host adapter to supply the current server/time and a real command-dispatch gateway. The prototype does not send Minecraft commands itself. The source does not define a default command, server, interval or trigger. No live Forge hooks, GUI, keybind, persistence, Supabase, production registration, Core/development, Launcher or rank/permission changes are included. Compilation and in-game behavior have not been verified.

## Arrow to Starting Point

Folder: `ArrowToStartingPoint/`

- **ArrowToStartingPoint.java** — Preserves the original enablement, distance, and direction settings.
- **ArrowNavigationSettings.java / ArrowPosition.java / ArrowTarget.java** — Define settings, supplied player position/yaw, and destination.
- **ArrowNavigationStatus.java / ArrowNavigationResult.java** — Represent disabled, invalid, ready, and at-target outcomes.
- **ArrowNavigationValidator.java** — Validates identifiers and finite coordinate/yaw values.
- **ArrowBearingCalculator.java / ArrowDistanceCalculator.java / ArrowAngleCalculator.java** — Calculate target bearing, horizontal distance, and shortest signed relative turn.
- **ArrowNavigationService.java** — Coordinates calculations without accessing Minecraft state.
- **ArrowIndicatorModel.java / ArrowIndicatorFormatter.java** — Produce render-neutral label, distance, and direction values.
- **ArrowTargetRegistry.java / ArrowNavigationSession.java** — Manage local targets and the selected target.
- **ArrowNavigationController.java** — Combines the session, registry, service, and formatter.

**Integration required:** supply live player coordinates/yaw, define the actual starting-point target and lifecycle, handle dimensions, and connect a HUD renderer through an approved client UI path. No runtime hooks, GUI, persistent waypoint storage, Supabase, Core/development changes, production registration, rank/permission changes, or Launcher changes are included. Compilation and in-game behavior have not been verified.

## Ask Mentor Button

Folder: `AskMentorButton/`

- **AskMentorButton.java** — Preserves the original constants and the `create(id, author, question)` / `snapshot()` facade.
- **MentorRequest.java / MentorRequestStatus.java** — Represent immutable requests and the OPEN, CLAIMED, ANSWERED, and CLOSED lifecycle states.
- **MentorRequestValidator.java** — Validates required fields and request/response length limits.
- **MentorRequestRepository.java / InMemoryMentorRequestRepository.java** — Define request storage and provide a process-local implementation.
- **MentorRequestService.java** — Creates requests, claims open requests, records an answer from the assigned mentor ID, closes requests, and exposes lookup/snapshot operations.
- **MentorRequestAccessPolicy.java / UnconfirmedMentorRequestAccessPolicy.java** — Define the future authorization boundary and a deny-by-default reference implementation. These are not wired into the service.
- **MentorRequestFilter.java / MentorRequestQueryService.java** — Filter local requests by status and text.
- **MentorRequestSettings.java / MentorRequestSummary.java / MentorRequestFormatter.java** — Provide local presentation settings, status counts, and a compact text representation.
- **MentorRequestResult.java / MentorRequestEvent.java** — Define typed result and lifecycle event data for future integration.

**Scope:** This is a local request-management model, not a connected mentor button. The original source marks required access as `Unconfirmed`; no Alpha rank or permission rule has been inferred. The service does not authenticate or authorize actors, and the access-policy contract is not connected. There is no GUI, chat delivery, notification system, mentor discovery, live account lookup, Forge event integration, persistence, Supabase, network activity, production registration, Core/development changes, or Alpha Launcher change. Compilation, automated tests, and in-game behavior have not been verified.

## Access Review Reminder

Folder: `AccessReviewReminder/`

- **AccessReviewEntry.java** — Represents one staff member's review record (identity/name, rank, last-reviewed date, review interval, next-review date, and status). Complete date/interval validation, stable identity handling, and status-boundary tests; ensure due/upcoming calculations use one consistent clock and timezone.
- **AccessReviewReminder.java** — Owns the reminder instance and entry operations (load, list, add, update, mark reviewed, remove, due count, upcoming count). Finish the lifecycle and error handling around loading; connect it only to an approved local storage path and authorized staff data source.
- **AccessReviewReminderGui.java** — Displays and manages review reminders. Complete selection, add/edit/remove/mark-reviewed interactions, empty/loading/error states, scrolling, and screen navigation; register it only through an approved Staff Dashboard entry and apply the real staff permission checks.
- **AccessReviewStorage.java** — Handles reminder persistence. Verify its serialization format, malformed-file handling, safe writes, directory creation, and compatibility/versioning; test save/load round trips and recovery from a corrupt or missing file.

## Alpha Control Center

Folder: `AlphaControlCenter/`

- **AlphaControlCenter.java** — Main local dashboard facade; preserves the original enabled-state and string-record API.
- **ControlCenterModule.java / ControlCenterModuleRegistry.java** — Describes and registers modules with categories, availability, enabled state, and error state.
- **ControlCenterService.java** — Provides module search, immutable dashboard snapshots, permission-checked toggles, preset application, and audit recording.
- **ControlCenterAccessPolicy.java** — Authorization adapter contract. It must use the approved Alpha permission source; this prototype does not implement rank resolution.
- **ControlCenterBulkActionService.java** — Bulk enable/disable operations using the same per-module permission checks as individual actions.
- **ControlCenterPreset.java / ControlCenterPresetRegistry.java** — In-memory named configurations for module enabled states.
- **ControlCenterAuditLog.java / ControlCenterAuditEntry.java** — Bounded local audit history for accepted and rejected control operations.
- **ControlCenterSearchQuery.java** — Filters modules by text, category, and status.
- **ControlCenterSnapshot.java / ControlCenterModuleSnapshot.java** — Immutable read models for a future dashboard UI.
- **ControlCenterSettings.java** — Dashboard visibility, bulk confirmation preference, and audit retention settings.
- **ControlCenterModuleActionHandler.java** — Adapter contract for future module-specific actions; it does not execute arbitrary commands.

**Integration required:** register actual modules through an approved adapter, connect a real authorization policy, and implement the GUI/lifecycle integration. No production module is controlled by this prototype.


## Alpha Staff Center — StaffOps Workspace Expansion

Folder: `AlphaStaffCenter/`

- **AlphaStaffCenter.java** — Main workspace-shell facade; preserves the original enabled-state and string-entry API and composes the local workspace, panel, search, navigation, and event services.
- **StaffWorkspace.java / StaffWorkspacePage.java** — Immutable workspace/page structure. Pages reference existing panel IDs rather than owning feature implementations.
- **StaffPanelDescriptor.java / StaffPanelCategory.java / StaffPanelStatus.java** — Catalog metadata for existing StaffOps panels; status is supplied by a future adapter, not detected automatically.
- **StaffPanelPlacement.java** — Render-neutral placement metadata for a future workspace layout.
- **StaffWorkspaceRegistry.java / StaffPanelRegistry.java** — Separate in-memory registries for workspace definitions and panel descriptors.
- **StaffWorkspaceService.java / StaffWorkspaceValidator.java** — Workspace validation, registration/removal, and storage coordination.
- **StaffWorkspaceStore.java / InMemoryStaffWorkspaceStore.java** — Replaceable storage contract with process-local storage only.
- **StaffPanelCatalogService.java** — Registers/removes descriptors for existing StaffOps tools.
- **StaffNavigationRequest.java / StaffNavigationService.java** — Validates a requested workspace/page/panel relationship and publishes an event; it does not open a screen.
- **StaffCenterSearchQuery.java / StaffCenterSearchService.java** — Searches panel descriptors by text and category.
- **StaffCenterDashboardService.java / StaffCenterSnapshot.java / StaffCenterService.java** — Compose immutable overview snapshots and the workspace services.
- **StaffCenterEvent.java / StaffCenterEventListener.java / StaffCenterSubscription.java / StaffCenterEventBus.java** — Local lifecycle and navigation events with explicit listener subscriptions.
- **StaffCenterSettings.java** — Local display and workspace-history preferences.

**Scope:** Alpha Staff Center is the workspace/navigation layer for existing StaffOps features. It does not duplicate Alpha Control Center module controls or replace the existing Staff Dashboard Expansion modules. Panel registration is explicit; navigation only validates and emits an event. No GUI, live module wiring, permission implementation, rank changes, Supabase, remote persistence, Forge registration, production integration, or Alpha Launcher changes are included. Compilation and in-game testing have not been performed.


## Alpha Module Manager — Mods Menu Expansion

Folder: `AlphaModuleManager/`

- **AlphaModuleManager.java** — Preserves the original enabled-state and string-record API and composes the menu-extension services.
- **ModuleManagerMenuExtension.java / ModuleManagerMenuHost.java / ModuleManagerMenuAdapter.java** — Describe the proposed entry inside the existing Mods menu and define host navigation/adapter contracts.
- **ModuleManagerModuleSource.java / ModuleManagerMenuModule.java** — Read-only bridge and immutable view model for modules already registered in AlphaClient.
- **ModuleManagerActionGateway.java / ModuleManagerAction.java / ModuleManagerActionResult.java** — Delegation boundary for existing permission-aware enable/disable and settings actions; no live module is controlled directly.
- **ModuleManagerMenuController.java** — Provides filtering, sorting, favorites, and action delegation.
- **ModuleManagerView.java / ModuleManagerNavigationRequest.java / ModuleManagerSession.java** — Manager navigation and current selection state.
- **ModuleManagerSearchQuery.java / ModuleManagerStatusFilter.java / ModuleManagerSortOrder.java** — Text/category/status filters and sorting modes for the manager view.
- **ModuleManagerFavoriteStore.java** — Session-local favorites by stable module ID.
- **ModuleManagerGroup.java / ModuleManagerGroupStore.java / ModuleManagerGroupView.java** — Local custom groups that reference existing modules without registering new ones.
- **ModuleManagerWorkspace.java / ModuleManagerWorkspaceStore.java / ModuleManagerWorkspaceFactory.java** — In-memory saved views, filters, and sort preferences.
- **ModuleManagerDashboardSnapshot.java / ModuleManagerOverviewModel.java / ModuleManagerStatusSummary.java** — Immutable overview and module-state summaries.
- **ModuleManagerModuleDetails.java / ModuleManagerSelection.java** — Module detail and selection models.
- **ModuleManagerLayoutSettings.java / ModuleManagerPaginator.java** — Manager-only presentation settings and page slicing.
- **ModuleManagerIntegrationStatus.java** — Explicit status for the future host-adapter integration.

**Integration required:** add the entry and manager page to the existing `AlphaModMenu`, read from the existing `AlphaModuleRegistry`, and delegate all live actions through the current permission-aware module path. No production menu button, GUI, live module action, or rank/permission implementation is connected. Existing menu categories, settings, Profiles, StaffMods access, and rank rules remain authoritative.

## Alpha Communication Core

Folder: `AlphaCommunicationCore/`

- **AlphaCommunicationCore.java** — Retains the original enabled-state and record-list API and exposes a local service factory. Verify compatibility with any future callers before integration.
- **CommunicationAccessPolicy.java** — Defines the authorization boundary for sending to a channel. Connect it only to the approved authorization source; do not infer permissions from the prototype identity object.
- **CommunicationChannel.java** — Defines General, Staff, Alerts, and System channels. Confirm the final channel list and visibility rules before production use.
- **CommunicationEvent.java** — Carries immutable delivery, rejection, and history-clear event data. Verify event ordering and timestamp expectations.
- **CommunicationEventBus.java** — Dispatches events to thread-safe subscriptions and isolates listener runtime failures. Test unsubscribe behavior and listener lifecycle.
- **CommunicationEventListener.java** — Listener contract for consumers of communication events.
- **CommunicationEventType.java** — Defines the supported event categories.
- **CommunicationHistory.java** — Keeps a bounded in-memory history and supports filtered snapshots. Add approved persistence only if separately specified.
- **CommunicationIdentity.java** — Holds sender ID and display name. It does not authenticate the sender or prove their rank.
- **CommunicationMessage.java** — Immutable message envelope with ID, channel, type, priority, sender, content, and timestamp.
- **CommunicationMessageFactory.java** — Creates validated message envelopes and assigns IDs/timestamps.
- **CommunicationMessageFilter.java** — Filters history by channel, type, content/sender text, and timestamp.
- **CommunicationMessagePriority.java** — Defines Low, Normal, High, and Critical priorities.
- **CommunicationMessageType.java** — Defines Message, Announcement, Alert, and System message types.
- **CommunicationMessageValidator.java** — Enforces required fields and a 500-character content limit; add tests for whitespace and boundary cases.
- **CommunicationNotificationSink.java** — Defines a future UI notification adapter; it does not render notifications itself.
- **CommunicationService.java** — Coordinates validation, authorization, transport, history, event publication, and optional notification delivery.
- **CommunicationSettings.java** — Holds enabled state, notification preference, and bounded history size. Settings are in-memory only.
- **CommunicationSnapshot.java** — Exposes an immutable read-only state for a future panel or diagnostic view.
- **CommunicationSubscription.java** — Provides an explicit close operation for listener lifecycle management.
- **CommunicationTransport.java** — Defines the message-delivery boundary. Keep remote/network delivery out of this prototype unless separately approved.
- **CommunicationTransportResult.java** — Represents accepted or rejected delivery results.
- **InMemoryCommunicationTransport.java** — Stores accepted messages in this process only; it performs no network operations.
- **PrototypeCommunicationAccessPolicy.java** — Permissive policy for isolated demonstrations only. Replace it with a real authorization adapter before production use.

**Integration required:** connect the service to an approved StaffOps entry point and real authorization source; decide final channel visibility and notification behavior; add lifecycle/bootstrap and UI adapters; test concurrent delivery, event ordering, history limits, and error handling. No production authorization, Forge registration, remote transport, or UI integration is included in this prototype.

## Accessibility Theme

Folder: `AccessibilityTheme/`

- **AccessibilityThemeGui.java** — Provides the prototype settings screen. Replace placeholder records with concrete accessibility controls and preview each setting; wire the controls to the client rendering/font/color systems only after the intended options and defaults are specified.
- **AccessibilityThemeSettings.java** — Holds local accessibility settings and records. Define the actual theme model (for example, text scale, contrast, color choices, and readable UI states) before adding fields; validate ranges and ensure settings can be applied consistently. The current file explicitly leaves the actual options undefined.

## Adjustable Third Person

Folder: `AdjustThirdPerson/`

- **AdjustableThirdPersonCameraDistance.java** — Stores rear/front camera distance settings and local configuration. Validate minimum/maximum values, load/save behavior, defaults, and malformed config recovery; expose settings to the actual camera calculation without changing vanilla behavior when disabled.
- **ThirdPersonOptionsGui.java** — Provides the standalone third-person options screen. Finish live slider/value feedback, reset/default behavior, bounds, and return navigation; make sure the layout works at supported resolutions.
- **ThirdPersonOptionsHooks.java** — Defines the hook methods for adding/opening the third-person options entry. Connect these methods to the actual Minecraft Options screen through the project's approved hook/transformer mechanism; prevent duplicate buttons and verify navigation. The source currently describes this hook as a prototype boundary, not an installed hook.


## Armor Upgrade Comparison

Folder: `ArmorUpgradeComparison/`

- **ArmorUpgradeComparison.java** — Preserves the original `enabled`, `compareProtection`, and `compareDurability` flags and exposes the structured comparison service.
- **ArmorSlot.java / ArmorPiece.java / ArmorLoadout.java** — Represent four armor slots, caller-supplied item identifiers and normalized protection/durability values, and immutable loadouts.
- **ArmorComparisonSettings.java / ArmorComparisonPreset.java / ArmorComparisonSettingsFactory.java** — Configure protection-versus-durability weighting with balanced, protection-focused, and durability-focused presets.
- **ArmorComparisonValidator.java / ArmorComparisonScorer.java** — Validate loadouts, numeric values, and weights, then calculate weighted slot scores.
- **ArmorSlotComparison.java / ArmorComparisonResult.java / ArmorComparisonStatus.java** — Expose per-slot differences and an immutable overall result with typed status.
- **ArmorComparisonService.java / ArmorComparisonHistory.java** — Compare explicit loadout inputs and retain a bounded process-local history.
- **ArmorComparisonRecommendation.java / ArmorComparisonFormatter.java** — Classify a successful result as upgrade, downgrade, or equivalent and format a compact summary.
- **ArmorComparisonSnapshot.java / ArmorComparisonStatistics.java / ArmorComparisonInput.java / ArmorComparisonResultCode.java** — Provide history snapshots, basic result counts, a named request model, and a result-code enum.

**Scope:** Expands the source's three configuration flags into an explicit-input armor comparison model. Protection values and durability values are supplied by the caller; durability is normalized against each piece's supplied maximum. Slot scores are averaged across slots present in either loadout. The weighting is relative and is not a Minecraft armor formula or an in-game effectiveness guarantee. The prototype does not inspect inventories or equipped items, calculate enchantment or combat damage, render previews, modify armor, or connect to Minecraft/Forge events or GUI screens. History is process-local. No persistence, Supabase, network calls, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included. Compilation, automated tests, and in-game behavior have not been verified.

## Area Surface Calculator

Folder: `AreaSurfaceCalculator/`

- **AreaSurfaceCalculator.java** — Retains the original public `enabled` and `targetId` fields and exposes the separate structured service.
- **SurfacePoint.java / SurfacePolygon.java** — Immutable two-dimensional vertices and ordered polygon input.
- **SurfaceMeasurement.java / SurfaceCalculationResult.java** — Measurement values and typed success/failure outcomes.
- **SurfaceCalculatorSettings.java / SurfaceValidator.java** — Enablement, bounded polygon/vertex limits, and input validation.
- **SurfaceGeometry.java** — Calculates polygon area with the shoelace formula, perimeter, axis-aligned bounds, and centroid.
- **SurfaceRepository.java / InMemorySurfaceRepository.java** — Replaceable repository contract and synchronized process-local polygon storage.
- **SurfaceQuery.java / SurfaceFilter.java** — Case-insensitive polygon-ID filtering.
- **SurfaceStatistics.java** — Aggregates polygon count, total area, total perimeter, and average area.
- **SurfaceEventType.java / SurfaceEvent.java / SurfaceEventHistory.java** — Bounded timestamped local lifecycle history.
- **SurfaceClock.java / SystemSurfaceClock.java** — Injectable time source and system-clock implementation.
- **SurfaceCalculatorService.java** — Coordinates validation, registration/update, measurement, filtering, removal, statistics, and clearing.
- **SurfaceMeasurementFormatter.java** — Compact text output for a measurement.

**Scope:** Expands the source's enabled/target-ID placeholder into an explicit-input 2D polygon calculator. Coordinates are caller-supplied and their units are unspecified. This is not a 3D surface mesh calculator and does not read Minecraft blocks, chunks, entities, or world regions. The original `targetId` remains unconnected. Storage is in-memory only. No GUI, Forge hooks, automatic target discovery, persistence, Supabase, network calls, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included. Compilation, automated tests, and in-game behavior have not been verified.

## Analytics — Combo Analysis

Folder: `Analystics/Combo Analysis/`

- **ComboAnalysisAfterFight.java** — Records hit timestamps and derives combo lengths from the configured hit-gap rule. Connect it to the correct combat hit events, define fight/session boundaries, handle duplicate/out-of-order timestamps, and test empty, single-hit, and long-gap cases.
- **ComboConfig.java** — Holds the maximum allowed gap between hits. Validate the configured range and define the exact boundary rule (equal to the threshold versus greater than it); expose approved settings if a GUI is added.
- **ComboResult.java** — Carries one completed combo analysis result. Verify that the result is immutable and contains the timestamps/statistics needed by the display or history; test duration and hit-count edge cases.
- **ComboSession.java** — Manages a live combo session (record hit, finish, cancel, finished state). Connect it to fight lifecycle events, prevent recording after completion, and ensure finish/cancel cannot create duplicate results.
- **ComboStats.java** — Calculates summary values such as hit count, combo count, longest combo, average interval, and largest gap. Verify denominator/empty-data handling and test the calculations against known timestamp sequences.

## Analytics — Target Switch

Folder: `Analystics/Target/`

- **TargetSwitchAnalyzer.java** — Stores target-switch events and exposes event/stat snapshots. Connect it to the actual target-selection source; define what counts as a target change, ignore null/self/duplicate transitions where appropriate, and enforce the configured event limit.
- **TargetSwitchConfig.java** — Holds the maximum retained event count. Validate the limit and define behavior when it is reduced below the current event count.
- **TargetSwitchResult.java** — Represents a completed analysis interval with start/end times, events, and stats. Verify immutable snapshots and safe handling of zero-duration or empty sessions.
- **TargetSwitchSession.java** — Records switches during one session and supports finish/cancel. Connect session start/end to the relevant combat lifecycle and prevent post-finish recording.
- **TargetSwitchStats.java** — Calculates switch count, unique targets, and interval statistics. Define how repeated targets and zero intervals are treated; test empty, one-event, and repeated-target cases.

## Badges — Anniversary

Folder: `Badges/Anniversary/`

- **AnniversaryBadgeCalculator.java** — Calculates earned anniversary milestones from the account creation date. Verify calendar-month/year handling, leap-day behavior, future/null dates, and consistency with the milestone definitions.
- **AnniversaryBadgeGui.java** — Displays anniversary milestone status and opens the Birthday Celebration screen. Complete badge presentation, responsive layout, settings retention, and navigation; connect account creation date only to an approved source. Do not replace the existing Profiles UI with this prototype.
- **AnniversaryBadgeSettings.java** — Holds the local enable state and manually supplied account creation date. Add robust date validation and approved local persistence if required; keep the account-data source disconnected until explicitly specified.
- **AnniversaryBadgeStatus.java** — Represents one tier's earned/locked state and earned date. Verify consistency between tier, earned flag, and date; ensure consumers receive safe immutable status data.
- **AnniversaryBadgeTier.java** — Defines supported account-age milestones and display metadata. Verify the exact milestone list and chronological ordering against the approved badge design; keep threshold semantics consistent with the calculator.

### Badges — Anniversary Birthday Celebration

Folder: `Badges/Anniversary/Birthday/`

- **BirthdayCelebrationGui.java** — Lets the user set/clear a birthday and toggle the celebration. Complete persistence if approved, validation and leap-day messaging, and navigation; clearly communicate that the current setting is session-only.
- **BirthdayCelebrationService.java** — Detects the matching calendar day and requests one confetti burst. Connect it to the client tick only when a player/world is present; ensure exactly one burst per calendar day/session, reset behavior on world changes, and no emission when disabled or no birthday is configured.
- **BirthdayCelebrationSettings.java** — Holds the local birthday and enabled state. Validate dates and define February 29 behavior for non-leap years; do not silently invent an alternate date.
- **BirthdayConfettiParticle.java** — Carries position, motion, color, and lifetime for one particle. Validate finite coordinates, sensible motion/lifetime bounds, and immutable values.
- **BirthdayConfettiParticleSink.java** — Defines the adapter boundary for spawning particles. Implement a Minecraft 1.8.9 particle adapter that maps every field to the actual particle renderer; this interface alone does not render anything.

## Badges — Playtime

Folder: `Badges/Playtime/`

- **PlaytimeBadgeCalculator.java** — Converts total playtime seconds into earned/locked badge statuses. Verify threshold boundaries and avoid rounding the source total before calculating progress.
- **PlaytimeBadgeGui.java** — Displays total playtime and milestone progress. Finish navigation, responsive rows/scrolling, and badge presentation; open it from an approved client UI entry.
- **PlaytimeBadgeService.java** — Reads the existing cumulative Playtime Tracker and calculates current badges. Verify the tracker API/package and ensure the badge module does not start a second timer or alter the tracker's persistence/tracking behavior.
- **PlaytimeBadgeStatus.java** — Represents current/required seconds, earned state, remaining time, and progress. Verify clamping (0–100%), zero/invalid thresholds, and consistency of derived values.
- **PlaytimeBadgeTier.java** — Defines the seven requested thresholds: 1 hour, 1 day, 1 month, 3 months, 6 months, 1 year, and 2 years. Confirm that month/year conversions match the existing Playtime Tracker's convention and keep the display order correct.

## Block Break Ring

Folder: `Block Break Ring/`

- **BlockBreakProgressRing.java** — Owns module state, configuration, progress, and settings access. Connect start/stop to real block-breaking state and respect the enabled setting; avoid a second competing block-progress source.
- **BlockBreakRingAnimation.java** — Smooths progress transitions. Verify interpolation, reset behavior, frame-rate independence, and progress clamping.
- **BlockBreakRingConfig.java** — Holds enable, background, smoothing, line width, radius, opacity, and color settings. Validate every range and preserve safe defaults for missing/invalid values.
- **BlockBreakRingEventHandler.java** — Receives client tick and world-render events. Register/unregister through the correct Forge lifecycle, derive progress from the current block-breaking state, and clear stale state on world/player changes.
- **BlockBreakRingGui.java** — Exposes ring settings. Complete interactive controls, preview, reset, and persistence; verify that settings update the renderer immediately.
- **BlockBreakRingRenderer.java** — Draws the ring in the world/HUD render context. Implement correct coordinate transforms, depth/blend state restoration, scaling, and cleanup so rendering does not affect other modules.
- **BlockBreakRingSnapshot.java** — Exposes an immutable view of ring state. Verify snapshot consistency and ensure the renderer does not mutate module state through it.

## Block Placement Preview

Folder: `BlockPlacementPreview/`

- **BlockPlacementPreview.java** — Owns preview state and world-render behavior. Connect to the actual placement/target block calculation, validate collision/replaceability rules, and render only when the feature is enabled and the player/world are valid.
- **BlockPlacementPreviewCommand.java** — Defines the command entry. Register it with the client command system, implement argument/help/error behavior, and ensure it changes only this module's settings.
- **BlockPlacementPreviewGui.java** — Provides preview settings UI. Complete actual control interactions, preview feedback, and navigation; verify all settings are reflected by the renderer.
- **BlockPlacementPreviewSettings.java** — Holds enable, collision display, and opacity settings. Validate opacity and define defaults; ensure collision display does not bypass Minecraft placement rules.

## Clutch Highlights

Folder: `Clutch/`

- **ClutchHighlight.java** — Represents one recorded clutch highlight with type, description, and timestamp. Verify immutable data, valid event labels, and stable ordering.
- **ClutchHighlightType.java** — Defines the event labels available to a highlight. Align the enum with the approved clutch event list and provide clear display labels.
- **ClutchHighlights.java** — Manages enable/config state and retained highlight records. Connect it to actual game events (fall saves, block placements, pearl saves, or other approved clutch events); define deduplication, retention, and clear behavior.
- **ClutchHighlightsConfig.java** — Defines the maximum number of retained highlights. Validate the limit and ensure older entries are evicted predictably.

## Combo Breaker Cue

Folder: `Combo/`

- **ComboBreakerConfig.java** — Holds cue duration and enabled reason categories. Validate duration and ensure each reason has an explicit default.
- **ComboBreakerCue.java** — Detects/represents a broken combo cue and exposes its active display state. Connect it to the actual combat combo/session source; define the exact break condition, avoid duplicate cues, expire cues reliably, and connect the result to a HUD renderer.

## Attack Indicator

Folder: `src/main/java/com/alpharip/staffmod/Prototypes/AttackIndicator/`.

- **AttackIndicatorMod.java** — Standalone facade preserving the original feature concept; accepts host-supplied cooldown strength and player/font-renderer/module/debug visibility conditions.
- **AttackIndicatorCalculator.java / AttackIndicatorSnapshot.java / AttackIndicatorValidator.java** — Validate the normalized vanilla cooldown value and convert it into a clamped percentage snapshot.
- **AttackIndicatorService.java / AttackIndicatorResult.java / AttackIndicatorVisibilityPolicy.java** — Coordinate calculation, visibility gating, text, and READY/charging state.
- **AttackIndicatorSettings.java** — Holds HUD visibility, the `Attack: ` prefix, and screen coordinates.
- **AttackIndicatorFormatter.java / AttackIndicatorColor.java** — Format the percentage and define display colors.
- **AttackIndicatorHudModel.java / AttackIndicatorRenderAdapter.java** — Define render-neutral HUD values and a future renderer boundary.
- **AttackIndicatorHistory.java** — Keeps a bounded, in-memory history of valid percentage snapshots.
- **AttackIndicatorClock.java / SystemAttackIndicatorClock.java** — Provide an injectable timestamp source.

**Current status:** The standalone percentage calculation, validation, visibility policy, text/color presentation, settings model, render adapter contract, and bounded local history are present in source.

**Still missing / not verified:** Live player-value acquisition, connection to the existing `AlphaModuleRegistry`, Forge overlay event registration, actual font rendering, settings GUI/menu registration, persistent settings/history, compilation, and Minecraft 1.8.9 runtime testing. The original source's live `RenderGameOverlayEvent.Text` integration is deliberately not copied into this isolated prototype. No Supabase, AlphaClient Core, `development`, Alpha Launcher, or rank/permission integration is included.


## Cooldowns

Folder: `Cooldowns/`

- **Cooldowns.java** — Provides shared deadline-based cooldown tracking (start, remaining, ready/active, cancel, expiry cleanup). Verify clock handling, identifier uniqueness, cleanup, and behavior after world/server changes; do not let it overwrite unrelated cooldown keys.
- **enderpearl/PearlCooldown.java** — Holds pearl cooldown settings, option/record helpers, and remaining-time calculations. Connect it to actual pearl throw events and the correct HUD/menu display; define whether the timer is client-estimated or server-confirmed and avoid presenting estimates as authoritative.

## Indicators — Bow

Folder: `Indicators/Bow/`

- **BowChargeCalculator.java** — Converts draw ticks into a charge percentage. Verify the Minecraft 1.8.9 bow draw formula and boundary behavior from zero to full charge.
- **BowChargeConfig.java** — Holds full-charge tick and ready-percentage thresholds. Validate values and document the chosen threshold semantics.
- **BowChargeIndicator.java** — Maintains current charge state and recorded observations. Connect it to actual held-item/use-item state and tick updates; clear on release, item switch, death, and world change; expose data to a HUD renderer.
- **BowChargeSnapshot.java** — Carries immutable draw ticks, charge percentage, readiness, and timestamp. Verify clamping and snapshot timing.

## Indicators — Knockback

Folder: `Indicators/Knockback/`

- **KnockbackDirectionIndicator.java** — Tracks the horizontal direction/magnitude of received knockback. Connect to the correct velocity/knockback event or packet source; distinguish server corrections from actual knockback and clear stale direction after the configured visibility window.
- **KnockbackDirectionSnapshot.java** — Carries direction components, normalized direction, magnitude, and timestamp. Verify zero-vector handling and immutable values.
- **KnockbackIndicatorConfig.java** — Holds visibility duration and minimum magnitude. Validate both settings and define units clearly.

## Opponent Profiles

Folder: `OpponentProfiles/`

- **OpponentProfile.java** — Stores/aggregates opponent encounter information and win counts. Define stable opponent identity, encounter lifecycle, reset behavior, and data ownership; connect it only to actual duel/fight events after the data model is approved.

## Predictions — Armor

Folder: `Predictions/Armor/`

- **ArmorBreakPrediction.java** — Aggregates armor damage observations and produces per-opponent/per-slot predictions. Connect it to actual combat damage and armor durability changes; identify equipment swaps, reset on opponent/session changes, and do not claim a prediction when samples are insufficient.
- **ArmorBreakPredictionConfig.java** — Defines minimum samples and maximum samples per slot. Validate limits and ensure bounded history.
- **ArmorBreakResult.java** — Represents remaining durability, average damage, estimated hits to break, and prediction availability. Verify calculations, unknown durability handling, and rounding; do not display impossible negative durability.
- **ArmorDurabilityTracker.java** — Tracks durability observations for armor pieces. Complete the tracking lifecycle, slot/opponent keying, item replacement detection, and safe cleanup.
- **ArmorSlot.java** — Defines supported armor equipment slots. Verify mapping to Minecraft 1.8.9 inventory slots and keep ordering/display names consistent.

## Predictions — Ender Pearl

Folder: `Predictions/Enderpearl/`

- **EnderPearlLandingPrediction.java** — Coordinates settings, prediction requests, and recorded results. Connect it to actual pearl throw velocity/origin and world collision data; display a prediction only while its input is valid and label uncertainty honestly.
- **EnderPearlPredictionConfig.java** — Holds gravity, air drag, and maximum simulation ticks. Calibrate against Minecraft 1.8.9 projectile behavior and validate physics ranges.
- **EnderPearlPredictionResult.java** — Represents trajectory, predicted landing, simulation ticks, collision status, and confidence. Define confidence meaning and distinguish confirmed collision from timeout/no collision.
- **EnderPearlTrajectoryPredictor.java** — Simulates projectile motion and queries collisions through its collision probe. Implement the real world collision probe, account for block/entity collision and relevant projectile physics, and compare predicted paths with observed pearl trajectories.
- **EnderPearlVector.java** — Provides immutable three-dimensional vector operations. Verify arithmetic, distance, and zero-vector behavior; add tests for the operations used by the predictor.

## Staff Dashboard Expansion — Attendance

Folder: `Staff Dashboard Expansion/Attendance/`

- **StaffAttendanceGui.java** — Displays attendance and check-in/check-out controls. Complete date selection, staff filtering, empty/error states, and navigation; register only under the approved Staff Dashboard permission layer.
- **StaffAttendanceManager.java** — Coordinates check-in/check-out sessions and attendance queries. Enforce one valid open session per staff identity, handle duplicate actions and day boundaries, and validate durations.
- **StaffAttendanceOverview.java** — Exposes clock-in/out and aggregate attendance queries. Verify totals and date grouping; the production host must supply authenticated staff identity and approved data.
- **StaffAttendanceSession.java** — Represents one check-in/check-out interval. Validate timestamps and prevent negative or overlapping sessions; test open and completed session behavior.

## Staff Dashboard Expansion — Availability

Folder: `Staff Dashboard Expansion/Availability/`

- **StaffAvailabilityBoard.java** — Manages availability entries, status changes, filtering, counts, and snapshots. Define identity uniqueness, stale-entry handling, and update conflict behavior; connect shared state only through a separately approved mechanism.
- **StaffAvailabilityEntry.java** — Represents one staff member's availability and note. Validate identity/status/note length and update timestamps; prevent stale updates from overwriting newer data.
- **StaffAvailabilityGui.java** — Displays and edits staff availability. Complete status selection, note editing, refresh, filtering, and navigation; register under real staff permissions.
- **StaffAvailabilityStatus.java** — Defines availability states and next-state behavior. Confirm the approved state list and transitions; do not allow a UI cycle to skip required states.

## Staff Dashboard Expansion — Competency

Folder: `Staff Dashboard Expansion/Competency/`

- **StaffCompetency.java** — Defines one competency (name, category, description, creation time). Validate required fields and stable IDs; define how competency categories are displayed.
- **StaffCompetencyAssessment.java** — Represents one staff member's assessment for a competency. Validate identity, competency reference, level, notes, and assessment time.
- **StaffCompetencyGui.java** — Displays the competency matrix and assessment controls. Complete create/edit/remove/assess interactions, filtering, and navigation; protect all operations with the actual staff permission layer.
- **StaffCompetencyLevel.java** — Defines assessment levels and their order. Confirm the exact approved scale and transitions; keep display labels and numeric values consistent.
- **StaffCompetencyManager.java** — Creates/removes competencies and assessments and builds the matrix. Enforce valid references and one defined assessment policy per staff/competency; add safe update/removal behavior and tests.
- **StaffCompetencyMatrix.java** — Represents the combined competency/assessment view. Verify lookup behavior for missing assessments and stable ordering; ensure it cannot mutate manager-owned data unexpectedly.

## Staff Dashboard Expansion — Coverage Forecast

Folder: `Staff Dashboard Expansion/Coverage/`

- **CoverageForecastManager.java** — Manages coverage requirements and calculated results. Define overlap rules and the source of scheduled staff; test boundary times and duplicate requirements.
- **CoverageRequirement.java** — Represents a time window and minimum staffing requirement. Validate start/end order, minimum staff count, and timezone assumptions.
- **CoverageResult.java** — Represents scheduled staff, required staff, shortage, and coverage state. Verify shortage never becomes negative and that boundary conditions are handled.
- **StaffCoverageForecast.java** — Coordinates requirements and coverage forecasts. Connect to the approved shift schedule source; define which staff count as available/qualified and ensure no local prototype data is treated as authoritative.
- **StaffCoverageForecastGui.java** — Displays coverage requirements and forecast results. Complete date/time controls, shortage highlighting, refresh, and navigation; register only after explicit Staff Dashboard integration approval.

## Staff Dashboard Expansion — Goals

Folder: `Staff Dashboard Expansion/Goals/`

- **StaffGoal.java** — Represents a team goal, description, deadline, status, progress, and timestamps. Validate progress range, required fields, and deadline behavior; ensure overdue status is derived consistently.
- **StaffGoalBoard.java** — Manages goal creation, updates, progress, removal, snapshots, and counts. Enforce stable IDs, valid status transitions, and safe team filtering; define ownership/edit permissions at integration time.
- **StaffGoalBoardGui.java** — Displays and edits the goal board. Complete create/edit/delete, status/progress controls, team filtering, and deadline presentation; wire to approved dashboard navigation.
- **StaffGoalStatus.java** — Defines goal lifecycle states and transitions. Confirm the approved lifecycle and prevent invalid transitions.

## Staff Dashboard Expansion — Improvement Plan

Folder: `Staff Dashboard Expansion/Improvement Plan/`

- **StaffImprovementAction.java** — Represents an action item and its completion state. Validate description and completion updates; preserve action order and associate it with the correct plan.
- **StaffImprovementEvaluation.java** — Represents a dated reviewer evaluation and progress percentage. Validate reviewer/notes/date and progress range; define how multiple evaluations affect displayed progress.
- **StaffImprovementManager.java** — Creates/removes plans, manages actions/evaluations, and counts plans. Add lookup/update safeguards and lifecycle tests; data is currently memory-only.
- **StaffImprovementPlan.java** — Holds staff member, objective, deadline, status, progress, actions, and evaluations. Validate fields and keep derived action counts/progress consistent after changes.
- **StaffImprovementPlanGui.java** — Displays and edits improvement plans. Complete plan/action/evaluation CRUD, progress/status controls, and navigation; apply real staff permissions when integrated.
- **StaffImprovementStatus.java** — Defines improvement-plan lifecycle states. Confirm approved transitions and ensure the GUI and manager use the same rules.

## Staff Dashboard Expansion — Overloaded Staff Alert

Folder: `Staff Dashboard Expansion/OverloadedStaffAlert/`

- **OverloadedStaffAlert.java** — Coordinates staff workload values and generated alerts. Connect workload inputs to the approved task source; define deduplication, alert refresh, dismissal, and stale staff handling.
- **StaffWorkload.java** — Represents one staff member's open task count and identity. Validate counts and identity updates; ensure completed tasks cannot reduce the count below zero.
- **WorkloadAlert.java** — Represents an alert with staff, count, threshold, level, and message. Verify severity/message consistency and immutable alert snapshots.
- **WorkloadConfig.java** — Holds moderate and overloaded thresholds. Validate ordering and minimum values; define behavior when thresholds are equal or changed at runtime.
- **WorkloadLevel.java** — Classifies workload into levels. Verify exact threshold inclusivity and test below/at/above each boundary.
- **WorkloadManager.java** — Registers staff and updates workload/task counts. Connect to the approved task source, prevent duplicate task counting, and reconcile counts when assignments change.

## Staff Dashboard Expansion — Presence

Folder: `Staff Dashboard Expansion/Presence/`

- **StaffPresenceEntry.java** — Represents one observed staff member's status and observation time. Define stale timeout behavior and validate timestamps/status.
- **StaffPresenceGui.java** — Displays filtered/sorted staff presence. Connect it to the approved client-visible presence source; complete refresh/empty states and Staff Dashboard navigation.
- **StaffPresenceList.java** — Stores and updates observed presence entries. Define identity keys, update ordering, removal, and stale cleanup; do not introduce remote storage in this prototype.
- **StaffPresenceManager.java** — Applies status filters, sort modes, stale rules, and visible-entry selection. Verify stable sorting and boundary behavior; keep data acquisition separate from presentation.

## Staff Dashboard Expansion — Rank Comparison

Folder: `Staff Dashboard Expansion/Rank Comp/`

- **StaffRankComparison.java** — Compares two permission-name sets and derives shared/unique permissions. Replace manually entered labels with the canonical approved permission source only after integration is authorized; do not infer or change actual rank permissions.
- **StaffRankComparisonGui.java** — Displays a local comparison result. Complete profile selection, comparison refresh, scrolling, and empty states; clearly label manual data and never use this screen to grant/revoke permissions.
- **StaffRankComparisonModule.java** — Provides the in-memory comparison facade. Connect it to the approved rank/permission data source and Staff Dashboard navigation only after approval; add validation for duplicate/blank permission names.
- **StaffRankComparisonResult.java** — Carries shared, first-only, and second-only permission sets. Verify immutable collections and deterministic display order.
- **StaffRankProfile.java** — Represents a manually supplied role name and permission set. Validate names and permission values; keep it explicitly separate from the real Alpha rank model until approved integration.

## Staff Dashboard Expansion — Responsibility Board

Folder: `Staff Dashboard Expansion/Responsibility Board/`

- **StaffResponsibility.java** — Represents a responsibility with title, description, assignee, priority, and status. Validate required fields and updates; define whether reassignment/status changes are audited.
- **StaffResponsibilityBoard.java** — Exposes enabled state and the responsibility manager. Connect it to the Staff Dashboard only through approved navigation and permissions.
- **StaffResponsibilityBoardGui.java** — Displays and edits responsibilities. Complete create/edit/assign/priority/status/filter interactions and navigation; handle empty and overflow states.
- **StaffResponsibilityManager.java** — Creates, retrieves, removes, filters, and counts responsibilities. Enforce stable IDs and valid filters; define safe update and duplicate behavior.
- **StaffResponsibilityPriority.java** — Defines priority levels and display names. Confirm the approved order and ensure sorting uses the same order as the GUI.
- **StaffResponsibilityStatus.java** — Defines assignment/status states and next-state behavior. Confirm valid transitions and prevent accidental cycling into invalid states.

## Staff Dashboard Expansion — Review Calendar

Folder: `Staff Dashboard Expansion/Review Calendar/`

- **StaffReview.java** — Represents a dated review, staff member, notes, status, and reminder state. Validate date/time and reminder values; ensure overdue/reminder calculations use one consistent clock.
- **StaffReviewBoardGui.java** — Displays reviews grouped by status. Complete board filtering, item selection, status updates, and navigation; reuse the existing calendar manager rather than creating duplicate review data.
- **StaffReviewCalendar.java** — Provides the year-calendar facade and manager access. Complete screen registration and approved permission checks; keep shared synchronization out of this prototype.
- **StaffReviewCalendarGui.java** — Displays the year/month calendar. Finish date navigation, review markers, selection, and opening the day/editor/board views; verify all views share the same manager.
- **StaffReviewCalendarManager.java** — Owns review CRUD, date queries, status changes, and reminders. Validate updates, date boundaries, reminder acknowledgement, and stable ordering; test all queries against sample dates.
- **StaffReviewDayGui.java** — Displays reviews for a selected day. Complete selection, create/edit/delete/status actions, and return navigation using the shared manager.
- **StaffReviewEditorGui.java** — Creates/edits a review. Validate title, staff name, date/time, notes, status, and reminder interval; return changes to the same calendar manager.
- **StaffReviewReminder.java** — Represents a calculated reminder for a review. Verify reminder date and overdue behavior, including acknowledged and cancelled/completed reviews.
- **StaffReviewStatus.java** — Defines review lifecycle states. Confirm valid transitions and ensure calendar, editor, and board use identical labels and rules.

## Staff Dashboard Expansion — Shifts and Checklist

Folder: `Staff Dashboard Expansion/Shifts/`

- **ChecklistCategory.java** — Defines checklist categories and labels. Confirm the category set and stable display order.
- **ChecklistItem.java** — Represents one checklist task and completion state. Validate title/category and ensure updates preserve identity.
- **ShiftStartChecklist.java** — Manages checklist items, completion, reset, and progress. Define default checklist content and reset timing; connect the checklist to a real staff shift only after the shift workflow is approved.
- **ShiftStartChecklistGui.java** — Displays and updates the shift-start checklist. Complete category filtering, checkbox interaction, reset confirmation, and navigation.
- **StaffShift.java** — Represents a staff shift with start/end, staff, title, and status. Validate time ranges and overlap behavior; handle shifts crossing midnight.
- **StaffShiftBoard.java** — Coordinates shift records, status updates, queries, and conflicts. Define conflict rules and identity matching; connect to the approved staff schedule source only after approval.
- **StaffShiftBoardGui.java** — Displays the shift schedule. Complete create/edit/delete/status, date navigation, conflict indicators, and Staff Dashboard registration/permissions.
- **StaffShiftManager.java** — Provides shift scheduling and status-cycle operations. Validate scheduling constraints and prevent invalid transitions or duplicate assignments.
- **StaffShiftStatus.java** — Defines shift lifecycle states. Confirm approved state transitions and ensure the board/manager agree.

## Staff Dashboard Expansion — Staff Duty Mode

Folder: `Staff Dashboard Expansion/Staff Duty Mode/`

- **StaffDutyManager.java** — Manages local duty mode, on/off duty, busy state, and notes. Connect to a server-authoritative workflow only in a separately approved integration; local state must not determine actual staff permissions or assignment authority.
- **StaffDutyMode.java** — Represents one staff member's duty state and duration. Validate identity/state/time and define behavior when state changes repeatedly.
- **StaffDutyModeGui.java** — Displays and changes local duty state. Complete controls and status feedback; clearly identify the prototype as local and unsynchronized.
- **StaffDutyState.java** — Defines duty states and assignment availability metadata. Confirm the approved state model; do not use this enum to bypass real authorization.

## Staff Dashboard Expansion — Staff Handoff

Folder: `Staff Dashboard Expansion/Staff Handoff/`

- **StaffHandoff.java** — Represents a handoff from one staff member to another, including summary, timestamp, and status. Validate sender/recipient/summary and define immutable identity and update rules.
- **StaffHandoffGui.java** — Displays and responds to handoffs. Complete recipient filtering, accept/reject/withdraw controls, detail view, and navigation; ensure users can act only on handoffs they are authorized to access.
- **StaffHandoffManager.java** — Creates, accepts, rejects, withdraws, retrieves, and filters handoffs. Enforce valid state transitions and recipient ownership; add duplicate/conflict handling. Shared handoffs/notifications are not implemented in this local prototype.
- **StaffHandoffStatus.java** — Defines handoff states. Verify the full lifecycle and prevent invalid transitions.

## Staff Dashboard Expansion — Staff Queue

Folder: `Staff Dashboard Expansion/Staff Queue/`

- **StaffQueue.java** — Manages task creation, assignment, claiming, status, completion, cancellation, filtering, and capacity. Define ownership and transition rules; connect task input to an approved source only after permission checks are designed.
- **StaffQueueEntry.java** — Represents one queue task and its metadata. Validate title/description/creator/assignment/timestamps and ensure updates preserve identity.
- **StaffQueueGui.java** — Displays and manages queue tasks. Complete create/claim/assign/status/complete/cancel interactions, filters, and navigation; enforce actual staff permissions.
- **StaffQueuePriority.java** — Defines priority values and ordering weight. Confirm ordering and use it consistently for sorting and display.
- **StaffQueueStatus.java** — Defines task lifecycle states. Confirm valid transitions and prevent completion/cancellation from being reversed without an explicit rule.

## Statistics — Duels

Folder: `Statistics/Duels/`

- **DuelRecord.java** — Represents one duel outcome and timestamp. Validate opponent/result/time and define duplicate-result handling.
- **DuelStatisticsConfig.java** — Holds history enablement and maximum history size. Validate limits and define eviction behavior.
- **DuelStatisticsSnapshot.java** — Exposes opponent totals, win rate, streaks, and history. Verify immutable snapshots, division-by-zero handling, and deterministic history ordering.
- **OpponentSpecificDuelStatistics.java** — Aggregates duel outcomes per opponent, including wins/losses/streaks/history. Connect to the actual duel completion source; define opponent identity, duplicate match prevention, reset behavior, and bounded history.

## Timing — Block Placement

Folder: `Timing/Block placement timing/`

- **BlockPlacementSample.java** — Represents one interval and its recording timestamp. Validate non-negative interval and monotonic timestamps.
- **BlockPlacementTiming.java** — Records consecutive placement intervals and exposes samples/averages/stats. Connect to the actual successful block-placement event (not attempted clicks); reset on world/player changes and avoid counting cancelled/failed placements.
- **BlockPlacementTimingConfig.java** — Holds slow-placement threshold and sample limit. Validate ranges and define retention behavior.
- **BlockPlacementTimingStats.java** — Calculates sample count, slow count, average, fastest/slowest, and standard deviation. Verify empty/single-sample behavior and statistical correctness.

## Timing — Combat Timer

Folder: `Timing/Combat Timer/`

- **CombatTimer.java** — Contains timer state, event/chat handling, settings, and settings screen. Verify chat-pattern matching against actual supported server messages, avoid false positives, register event listeners correctly, and connect HUD rendering only when enabled. Keep settings local; do not add remote storage.

## Timing — Block Break

Folder: `Timing/block break timing/`

- **BlockBreakSample.java** — Represents one block-break interval and timestamp. Validate non-negative intervals and monotonic timestamps.
- **BlockBreakTiming.java** — Records intervals between successful block breaks and calculates statistics. Connect to the correct successful break event; distinguish different blocks/tools/contexts if required by the final feature design.
- **BlockBreakTimingConfig.java** — Holds slow threshold and maximum sample count. Validate ranges and bounded history.
- **BlockBreakTimingStats.java** — Calculates sample/slow counts, average, fastest/slowest, and standard deviation. Verify empty/single-sample and threshold-boundary behavior.

## Trackers — Arrow Tracker

Folder: `Trackers/Arrow Tracker/`

- **ArrowTrack.java** — Stores one arrow's identity, origin, current position, and timestamps. Connect updates to the actual projectile entity; handle entity removal, world changes, and invalid positions.
- **ArrowTracker.java** — Manages tracked arrows, settings, and history. Add Forge entity-spawn/tick/removal hooks and connect the approved display; enforce the maximum tracked-arrow count and clear stale entities.
- **ArrowTrackerConfig.java** — Defines the maximum number of tracked arrows. Validate the limit and define which arrow is evicted when capacity is reached.
- **ArrowTrackerSnapshot.java** — Exposes immutable arrow position, flight time, and distance data. Verify snapshot accuracy and avoid exposing mutable tracking objects to render code.

## Trainers — Aim Trainer

Folder: `Trainers/Aim Trainer/`

- **AimDriftHeatmap.java** — Aggregates aim-offset samples into heatmap cells. Define coordinate normalization and screen/world reference frame; cap samples and test edge-cell behavior.
- **AimTrainerConfig.java** — Holds heatmap grid settings. Validate grid dimensions and define reset/retention defaults.
- **AimTrainerResult.java** — Represents hits, misses, accuracy, elapsed time, and heatmap data. Verify accuracy and snapshot consistency for zero attempts.
- **AimTrainerSession.java** — Records aim offsets, hits, misses, and session completion. Connect to the actual trainer target/input events; define session start/end and prevent post-finish samples.
- **AimTrainerStats.java** — Aggregates hit/miss/attempt counts and accuracy. Verify zero-attempt handling and consistency with the session result.

## Trainers — Bridge

Folder: `Trainers/Bridge/`

- **BridgePersonalBest.java** — Stores and clears the best completed run. Define the comparison rule (time, accuracy, or combined metric) and test ties.
- **BridgeRun.java** — Tracks block placements, misplacements, and completion state for one run. Connect successful/incorrect placement events from Forge; define start/finish conditions and ignore unrelated placements.
- **BridgeRunResult.java** — Represents completed-run timing, placement counts, speed, and accuracy. Verify formulas and zero-placement behavior.
- **BridgeRunStats.java** — Aggregates placement and accuracy statistics. Verify count consistency and safe calculations.
- **BridgeSpeedTrainer.java** — Coordinates runs, history, personal best, and configuration. Connect to a trainer start/finish UI and real placement events; bound history and handle cancellation/world changes.
- **BridgeTrainerConfig.java** — Holds maximum history size. Validate the limit and define eviction behavior.

## Trainers — Ender Pearl Accuracy Practice

Folder: `Trainers/enderpearl/`

- **EnderPearlAccuracyPractice.java** — Manages practice target, pending throws, landing results, accuracy, streaks, error, and history. Connect to actual pearl throw and landing/entity events; define target placement, timeout/cancel behavior, and what counts as an accurate throw. Complete a dedicated practice GUI/visual target flow if required by the final design.

## Date Display HUD

Folder: `DateDisplayHud/`

- **DateDisplayHud.java** — Owns the feature configuration and creates display snapshots; preserve the original disabled-by-default state and the `HUD/time` category.
- **DateDisplayConfig.java** — Immutable settings for enablement, date format, style, screen-corner position, color, scale, offsets, and optional background.
- **DateDisplayConfigBuilder.java** — Builds and validates immutable date display settings.
- **DateDisplayFormat.java** — Provides ISO, numeric, long, and custom date pattern choices.
- **DateDisplayStyle.java** — Defines date-only, weekday-plus-date, and compact presentation.
- **DateDisplayPosition.java** — Defines the four HUD corner anchors.
- **DateDisplayColor.java** — Defines the supported text colors.
- **DateDisplayClock.java** — Separates the date source from formatting for deterministic testing.
- **SystemDateDisplayClock.java** — Supplies the machine's local date and time.
- **DateDisplayFormatter.java** — Formats the calendar date using the selected pattern and local locale; it does not append a clock time.
- **DateDisplaySnapshot.java** — Carries one immutable formatted result and the settings used to produce it.
- **DateDisplayService.java** — Coordinates the clock, formatter, and snapshot creation.
- **DateDisplayValidator.java** — Checks required settings, scale/offset bounds, and custom date patterns.
- **DateDisplayRenderLayout.java** — Resolves a selected corner anchor within the scaled screen.
- **DateDisplayTextMetrics.java** — Measures text dimensions at the configured HUD scale.
- **DateDisplayRenderAdapter.java** — Draws the date using Minecraft 1.8.9 font and GUI rendering APIs.
- **DateDisplayHudEventHandler.java** — Defines a Forge overlay event adapter; it is not registered automatically.
- **DateDisplayGuiModel.java** — Holds temporary settings edits for the demonstration screen.
- **DateDisplayPreview.java** — Produces a deterministic preview from a fixed sample date.
- **DateDisplaySettingsGui.java** — Provides a standalone demonstration screen for enablement and presentation settings.

**Remaining integration:** register the feature through an approved HUD/module entry point, register the overlay handler, connect the settings screen to the approved menu, and verify rendering at supported GUI scales/resolutions. No persistence, Supabase, network calls, or time-of-day display are included. Compilation and in-game behavior remain unverified.

## Date and Time HUD

Folder: `DateTimeHud/`

- **DateTimeHud.java** — Feature facade retaining the original enabled state, option access, record history, search, and clear behavior.
- **DateTimeConfig.java** — Immutable date/time and HUD presentation settings.
- **DateTimeConfigBuilder.java** — Configuration builder.
- **DateTimeFormat.java** — ISO, numeric, long, US, and custom date formats.
- **DateTimePosition.java** — Four HUD corner anchors.
- **DateTimeColor.java** — Text color choices.
- **DateTimeZoneMode.java** — System, UTC, and custom timezone modes.
- **DateTimeClock.java** — Injectable clock boundary.
- **SystemDateTimeClock.java** — System clock implementation.
- **DateTimeFormatterService.java** — Date/time formatting and timezone resolution.
- **DateTimeDisplaySnapshot.java** — Immutable formatted display payload.
- **DateTimeDisplayService.java** — Clock and formatter coordination.
- **DateTimeConfigValidator.java** — Configuration validation.
- **DateTimeSettingsStore.java** — In-memory configuration and option storage.
- **DateTimeRecordStore.java** — Thread-safe searchable record history.
- **DateTimeRenderLayout.java** — HUD position calculation.
- **DateTimeHudRenderer.java** — Minecraft 1.8.9 HUD drawing adapter.
- **DateTimeHudEventHandler.java** — Forge overlay event adapter; registration is not performed.
- **DateTimeSettingsGuiModel.java** — Demonstration settings model.
- **DateTimeSettingsGui.java** — Standalone demonstration settings screen.

**Remaining integration:** connect an approved HUD/module entry point, register the overlay handler, integrate the settings screen, and verify timezone and rendering behavior in-game. No persistent storage, Supabase, network calls, or remote clock service is included. Compilation and in-game behavior remain unverified.

## Package and integration checks

The inventory shows package declarations with different capitalization/naming conventions (for example, `Badges` folders declare lowercase packages, while some other folders declare uppercase path segments). Before any future integration:

1. Verify every package declaration against the project's Java source/package conventions. Do not rename packages or paths without an explicit scoped change.
2. Verify imports and cross-module API calls against the current branch source; do not assume a prototype compiles because its files exist.
3. Check Java 8 compatibility and Minecraft 1.8.9 / Forge 11.15.1.2318 APIs. Avoid newer Minecraft/Forge classes.
4. Register event handlers only once and unregister/clear state on world unload, disconnect, player change, and module disable where relevant.
5. Keep GUI entry points, event handlers, renderers, models, and storage responsibilities separated.
6. Validate user-controlled values, cap collections, handle missing/corrupt local config safely, and avoid blocking work on the client thread.
7. Add focused tests or deterministic test harnesses for calculations, thresholds, state transitions, date/time boundaries, and persistence.
8. Verify visual behavior at supported GUI scales/resolutions and restore OpenGL/render state after custom rendering.
9. Apply real authorization at the production host for Staff Dashboard features. Rank comparison data is informational only; it must not change Alpha rank or permission rules.
10. Keep prototypes isolated from AlphaClient Core and `development` until a separate implementation request explicitly authorizes a specific scope.

## Current verification boundary

This README was assembled from the `mod-ideas` branch tree and source-file declarations at the time of creation. It is an implementation checklist, not a compile report. The listed prototypes have **not** been collectively compiled or tested in-game as part of creating this document. A file being present does not prove that its imports, package path, API usage, UI, event registration, persistence, or runtime behavior are correct.


## Wrapped — Annual Alpha Wrapped Summary

Folder: `Wrapped/`

- **AnnualAlphaWrappedSession.java** — Immutable local session sample containing start time, end time, and server identifier. Validate timestamps and define how open sessions are finalized before production use.
- **AnnualAlphaWrappedPeriod.java** — Identifies the calendar-year reporting period. Extend only when additional reporting periods are explicitly required.
- **AnnualAlphaWrappedSummary.java** — Immutable annual result containing year, total playtime, session count, visited-server count, and availability. Keep result values non-negative and define whether an empty year should be hidden or shown as an empty recap.
- **AnnualAlphaWrappedSettings.java** — Holds local enablement/opt-in and selected-year state. Add local persistence and a settings UI only after defaults and opt-in behavior are confirmed; this prototype does not sync settings remotely.
- **AnnualAlphaWrappedCalculator.java** — Calculates session overlap with the selected calendar year and counts distinct non-empty server identifiers. Verify timezone boundaries, daylight-saving transitions, open sessions, duplicate/unknown server identifiers, and large-duration overflow.
- **AnnualAlphaWrappedService.java** — Coordinates calculation from caller-supplied session samples and respects the local enabled setting. Connect a real, approved yearly activity source only in a separately authorized implementation; do not infer annual history from a lifetime total.
- **AnnualAlphaWrappedCard.java** — Draws reusable statistic cards for the Wrapped GUI. Verify rendering at supported GUI scales and restore/avoid changing shared render state.
- **AnnualAlphaWrappedGui.java** — Displays the annual recap preview with playtime, sessions, servers visited, year, and a back action. Add year navigation, loading/error states, and a real menu entry only after the data source and UX are specified.

**Prototype boundary:** This folder accepts supplied local session samples only. It does not retrieve account history, persist annual session records, call Supabase, or integrate with AlphaClient Core. The settings object is currently in-memory. No compile or in-game test is claimed for this prototype.


## Achievements — Achievement Checklist with Explanations

Folder: `achievements/`

- **AchievementEntry.java** — Holds one achievement's ID, title, description, explanation, category, target, progress, and unlock timestamp. Validate timestamp semantics and define how progress is populated by approved gameplay events.
- **AchievementChecklist.java** — Provides an in-memory registry, progress updates, unlock operations, and completed-entry queries. Add persistence only after the local data format and lifecycle are specified.
- **AchievementChecklistSearch.java** — Performs case-insensitive matching against title, description, explanation, and category. Add tests for empty queries, null input, and Unicode/case behavior.
- **AchievementChecklistSettings.java** — Holds session-local enablement and search query. Persistence and a settings editor are not implemented.
- **AchievementChecklistGui.java** — Provides a Minecraft 1.8.9 preview with selectable entries, progress states, explanation text, and navigation. Connect it to a real menu only after the catalogue and entry source are defined; finish layout/overflow handling for long text and larger lists.

**Prototype boundary:** No predefined achievement list, gameplay event hooks, persistent storage, Supabase integration, account synchronization, or AlphaClient Core integration is included. The GUI requires caller-supplied entries. No compile or in-game test is claimed.


### Achievements — Suffixes

Folder: `achievements/suffix/`

- **AchievementSuffixEntry.java** — Defines a suffix ID, the achievement ID required to unlock it, display text, and description. Confirm the final suffix catalogue and display-format rules before adding production definitions.
- **AchievementSuffixRegistry.java** — Stores caller-supplied suffix definitions in insertion order and rejects duplicate IDs. Add validation/tests for catalogue consistency and define whether removal is permitted after a suffix has been selected.
- **AchievementSuffixSettings.java** — Holds the session-local enabled state and selected suffix ID. Local persistence and a user-facing settings entry are not implemented.
- **AchievementSuffixService.java** — Resolves whether a suffix is unlocked by checking its required entry in the existing local `AchievementChecklist`; allows selection only when that achievement is unlocked. It does not render suffixes in chat, tab list, nametags, or profiles.
- **AchievementSuffixGui.java** — Provides a Minecraft 1.8.9 preview for browsing suffix definitions, showing locked/unlocked state, selecting an unlocked suffix, disabling it, and returning to the parent screen. Verify scrolling/layout with large catalogues and supported GUI scales.

**Prototype boundary:** The suffix catalogue must be supplied by the caller; no default suffixes are invented. Unlock checks use the in-memory achievement checklist only. There is no chat/name rendering hook, persistent storage, Supabase integration, account synchronization, permission/rank change, or AlphaClient Core integration. No compile or in-game test is claimed.

## Account — Account Linking

Folder: `account/`

- **AccountLink.java** — Immutable local account reference containing a generated local ID, provider label, account identifier, display name, creation timestamp, and local state. It stores no passwords, tokens, or other credentials; ownership and identity are not verified.
- **AccountLinkStatus.java** — Distinguishes a locally registered entry from a locally disconnected entry. These states are UI/prototype states, not proof of an authenticated external connection.
- **AccountLinkValidator.java** — Validates required provider, account identifier, and display-name lengths. Add provider-specific format rules only after the supported providers and identity requirements are defined.
- **AccountLinkRegistry.java** — Maintains account references in insertion order, rejects duplicate provider/identifier pairs, updates local state, removes entries, and exposes immutable list snapshots. It is in-memory only.
- **AccountLinkingSettings.java** — Holds the prototype enable flag and selected local entry ID. Settings are session-local and are not persisted.
- **AccountLinking.java** — Main facade exposing the registry and settings and clearing local prototype data.
- **AccountLinkingService.java** — Coordinates local entry creation, selection, disconnection, and removal. Creation records user-supplied labels only; it does not perform an OAuth flow, verify account ownership, or establish a real account link.
- **AccountLinkingGui.java** — Provides a Minecraft 1.8.9 screen preview for adding local references, selecting entries, disconnecting/removing them, and toggling the prototype. The UI explicitly labels entries as local and unverified; complete scrolling, layout overflow handling, and parent-screen integration before production use.

**Prototype boundary:** This is a local UI/data-model prototype only. It does not authenticate accounts, connect Microsoft/Minecraft identities, store credentials, persist entries, synchronize account data, call Supabase, or integrate with AlphaClient Core. A production implementation requires an explicitly approved identity provider and secure authentication/verification design. No compile or in-game test is claimed.



## Achievement Wall — Profile Achievement Display

Folder: `achievements/`

- **AchievementWall.java** — Coordinates the profile-wall prototype and preserves the original idea class's unlock-record API. It can also read unlocked entries from the existing local `AchievementChecklist`; it does not change the checklist's definitions or progress rules.
- **AchievementWallEntry.java** — Creates an immutable display snapshot for one achievement, including title, category, progress, unlock state, and unlock timestamp.
- **AchievementWallSort.java** — Defines recent-first, oldest-first, title, and category ordering.
- **AchievementWallSettings.java** — Holds session-local enablement, locked-entry visibility, sorting, and search-query settings.
- **AchievementWallSnapshot.java** — Exposes an immutable filtered wall result and total/unlocked/locked counts with a completion percentage.
- **AchievementWallService.java** — Builds the wall from the existing in-memory `AchievementChecklist`, applies text filtering and locked-entry visibility, and sorts the result deterministically.
- **AchievementWallGui.java** — Provides a Minecraft 1.8.9 profile-wall preview with paged entries, completion summary, sorting, and a locked-entry visibility toggle. It is not registered in an existing menu.

**Prototype boundary:** The wall reuses caller-supplied entries from the existing local `AchievementChecklist`. It does not invent an achievement catalogue, add gameplay event hooks, persist data, synchronize accounts, call Supabase, alter rank/permission behavior, or integrate with AlphaClient Core. Settings remain in-memory. The GUI requires an approved entry point and further layout verification. No compile or in-game test is claimed.


## Trackers — Acknowledgement

Folder: `Trackers/Acknowledgement/`

- **AcknowledgementTracker.java** — Main facade for the local acknowledgement workflow. Retains the original `isEnabled`, `setEnabled`, `addRecord`, `getRecords`, and `clearRecords` methods while exposing structured acknowledgement operations. The legacy string-record view is local and in-memory.
- **AcknowledgementEntry.java** — Stores one acknowledgement with a stable ID, creator, subject, details, creation timestamp, status, and acknowledgement attribution/timestamp. Verify timestamp and identity rules against the final workflow requirements.
- **AcknowledgementStatus.java** — Defines the two prototype states: `PENDING` and `ACKNOWLEDGED`. Confirm whether additional states are required before production use.
- **AcknowledgementValidator.java** — Validates creator, subject, and details lengths. Confirm the final field limits and whether additional content rules are needed.
- **AcknowledgementRegistry.java** — Maintains bounded in-memory records, acknowledges pending entries, searches record text/attribution, and exposes list snapshots. Define retention/eviction and deletion policies before production use.
- **AcknowledgementSettings.java** — Holds session-local enablement, acknowledged-entry visibility, and maximum record count. Settings are not persisted.
- **AcknowledgementService.java** — Coordinates record creation, acknowledgement, filtering, and clearing. It uses the local system clock and caller-supplied staff identity; it does not verify identity or enforce staff permissions.
- **AcknowledgementGui.java** — Provides a Minecraft 1.8.9 preview for selecting records and acknowledging them. It is not connected to a menu and still needs layout/scrolling verification for large lists and supported GUI scales.

**Prototype boundary:** Records exist only in memory. There is no Supabase integration, remote synchronization, persistence, identity verification, staff permission enforcement, Forge event integration, or AlphaClient Core integration. The original plain-string methods remain available as a compatibility layer. No compile or in-game test is claimed.


## Acting Rank Assignment — Temporary Staff Rank Tracking

Folder: `ActingRankAssignment/`

- **ActingRankAssignment.java** — Main facade for the local prototype. Preserves the original `isEnabled`, `setEnabled`, `addRecord`, `getRecords`, and `clearRecords` methods while exposing the structured registry, settings, and service.
- **ActingRankEntry.java** — Immutable assignment record containing the staff member, current rank, acting rank, assigning staff member, reason, assignment/expiry timestamps, lifecycle status, and optional revocation attribution.
- **ActingRankStatus.java** — Defines the local lifecycle states `ACTIVE`, `EXPIRED`, and `REVOKED`.
- **ActingRankValidator.java** — Validates required names/ranks, field lengths, distinct current and acting ranks, and timestamp order. Rank names remain caller-supplied; no rank hierarchy is hardcoded.
- **ActingRankSettings.java** — Holds session-local enablement, expired-entry visibility, and the maximum number of retained records.
- **ActingRankRegistry.java** — Stores records in insertion order, supports lookup and staff-name filtering, exposes immutable snapshots, counts active assignments, and applies a bounded in-memory record limit.
- **ActingRankService.java** — Creates time-limited assignments, revokes active assignments, marks expired records, and searches assignment text. It uses caller-supplied staff identities and the local system clock.
- **ActingRankAssignmentGui.java** — Provides a Minecraft 1.8.9 preview for entering staff/current/acting rank details, duration, reason, reviewing records, and revoking a selected active assignment. It is not registered in an existing menu.

**Prototype boundary:** Acting ranks are informational workflow records only. This prototype does not change a staff member's actual rank, grant or remove permissions, modify rank hierarchy, authenticate the assigning staff member, persist records, call Supabase, synchronize accounts, integrate with Forge events, or connect to AlphaClient Core. Rank names are free-form input and no production policy for who may assign which acting rank has been defined. Settings and records are in-memory only. GUI layout and interaction still require in-game verification. No compile or in-game test is claimed.


## Active Device List and Global Sign-Out

Folder: `ActiveDeviceListGlobalSignOut/`

- **ActiveDeviceListGlobalSignOut.java** — Main facade exposing the local device registry, settings, and service.
- **ActiveDeviceSession.java** — Immutable device-session snapshot containing a local ID, device name, platform, account label, creation/last-seen timestamps, current-device flag, and local sign-out state.
- **ActiveDeviceStatus.java** — Defines the local states `ACTIVE`, `SIGN_OUT_REQUESTED`, and `SIGNED_OUT`. These are prototype states, not remote authentication claims.
- **ActiveDeviceValidator.java** — Validates required device/platform labels, field lengths, and timestamp order. It does not verify device identity.
- **ActiveDeviceSettings.java** — Holds session-local enablement, signed-out visibility, and the maximum retained device count.
- **ActiveDeviceRegistry.java** — Maintains a bounded in-memory registry and exposes immutable list snapshots and lookup/replacement operations.
- **ActiveDeviceSignOutResult.java** — Reports how many local sign-out requests were recorded or skipped, with an explicit non-confirmation message.
- **ActiveDeviceService.java** — Registers caller-supplied device snapshots, requests individual sign-outs, records a global sign-out request for all other active devices, and accepts a separate confirmation that a remote sign-out was completed.
- **ActiveDeviceListGlobalSignOutGui.java** — Provides a Minecraft 1.8.9 preview for reviewing device records, requesting an individual sign-out, and requesting sign-out for all other devices. It is not registered in an existing menu.

**Prototype boundary:** Device records are supplied locally by the caller and remain in memory. A sign-out action only records local intent; it does not terminate a Microsoft, Alpha, or other remote session. The separate `confirmRemoteSignOut` method is an integration boundary and must only be called after a trusted backend confirms revocation. There is no account authentication, device fingerprinting, IP collection, credential/token storage, remote API, persistence, Supabase integration, Forge event integration, or AlphaClient Core integration. The current device is excluded from sign-out requests. The GUI requires in-game layout/interaction verification. No compile or in-game test is claimed.

## Store — Central Store Core and Addons

Folder: `store/`

- **Store.java** — Central Store core. Maintains the enabled state, registers Store sections, tracks the selected section, and exposes the Addons section facade. It is the shared entry point for future Store sections.
- **Addons/AddonStore.java** — Addons section facade. Coordinates the local catalogue, search/filter, settings, and state manager.
- **Addons/AddonEntry.java** — Immutable add-on metadata record containing ID, name, description, version, author, and category.
- **Addons/AddonCategory.java** — Initial category definitions: All, HUD, Cosmetic, Utility, Gameplay, Staff, and Other. Confirm the final catalogue taxonomy before production use.
- **Addons/AddonRegistry.java** — Bounded in-memory catalogue with duplicate-ID rejection and local installation-state tracking.
- **Addons/AddonSearch.java** — Case-insensitive local search across ID, name, description, and author, with category filtering.
- **Addons/AddonInstallState.java** — Defines Available, Installed, Disabled, and Removed local catalogue states.
- **Addons/AddonManager.java** — Applies local state transitions. Marking an entry Installed does not download files, modify the client, or execute add-on code.
- **Addons/AddonStoreSettings.java** — Holds session-local enablement, selected category, search query, and display style. Settings are not persisted.
- **Addons/AddonStoreGui.java** — Minecraft 1.8.9 preview for browsing supplied entries, searching, and changing local Installed/Disabled state. It is not registered in an existing menu.

**Prototype boundary:** The central Store and Addons catalogue are local prototypes. Add-on entries must be supplied by a caller; no real catalogue service, downloads, external distribution, file installation, code loading/execution, persistence, account synchronization, Supabase integration, Forge event integration, or AlphaClient Core integration is included. The GUI is a preview only. No compile or in-game test is claimed.



## Adjustable Rain and Snow Speed

Folder: `AdjustableRainAndSnowSpeed/`

- **AdjustableRainAndSnowSpeed.java** — Main facade exposing the local settings, controller, and standalone settings-screen factory. The original idea's `enabled` and `style` fields are retained for source-level continuity.
- **WeatherType.java** — Identifies the two independently configurable weather channels: rain and snow.
- **WeatherSpeedSettings.java** — Holds overall enablement, separate rain/snow toggles, and independent speed multipliers. Multipliers are clamped to 0.25x–3.0x; values are in-memory only.
- **WeatherSpeedSnapshot.java** — Provides an immutable read snapshot of the current toggles and multipliers.
- **WeatherSpeedController.java** — Applies channel toggles and multiplier changes and exposes effective values. Disabled channels or the overall module return the vanilla multiplier (1.0x).
- **AdjustableRainAndSnowSpeedGui.java** — Provides a standalone Minecraft 1.8.9 settings preview with separate rain/snow sliders, channel toggles, overall enablement, reset, and Done controls. It is not registered in an existing menu.

**Prototype boundary:** This prototype models separate rain and snow speed settings only. It does not hook Minecraft's weather renderer, change actual precipitation particle timing, distinguish biome-specific weather, persist settings, call Supabase, integrate with Forge events, or connect to AlphaClient Core. The GUI is a preview and is not wired into the client. No compile or in-game test is claimed.


## Adjustable Star Density

Folder: `AdjustableStarDensity/`

- **AdjustableStarDensity.java** — Main facade exposing the local settings, controller, and standalone settings-screen factory. The original idea's `enabled` and `style` fields are retained for source-level continuity.
- **StarDensitySettings.java** — Holds the enabled state, density percentage (0–200%, default 100%), and selected visual style. Settings are in-memory only; disabled mode reports the neutral 1.0x multiplier.
- **StarDensityStyle.java** — Defines the prototype display styles: Default, Soft, and Bright. These are configuration labels only until a renderer is implemented.
- **StarDensitySnapshot.java** — Exposes an immutable snapshot of enablement, density, style, and effective multiplier.
- **StarDensityController.java** — Coordinates enablement, density changes, style cycling, reset, and snapshot creation.
- **AdjustableStarDensityGui.java** — Provides a standalone Minecraft 1.8.9 settings preview with a density slider, enable toggle, style cycling, reset, and Done/back navigation. It is not registered in an existing menu.

**Prototype boundary:** This prototype models star-density settings and a standalone GUI preview only. It does not modify Minecraft's night-sky renderer, generate/remove stars, apply the selected visual styles, persist settings, call Supabase, integrate with Forge events, or connect to AlphaClient Core. The 0–200% range and three style labels are prototype defaults, not requirements stated in the original idea. No compile or in-game test is claimed.

## AFK Camera

Folder: `AfkCamera/`

- **AfkCamera.java** — Main facade exposing local settings, the activity tracker, the state controller, and a standalone settings-screen factory.
- **AfkCameraSettings.java** — Holds enablement, the inactivity delay (prototype default: 60 seconds; configurable from 5 to 600 seconds), and the selected camera preset. Settings remain in memory only.
- **AfkCameraStyle.java** — Defines the proposed display presets Default, Slow Orbit, and Gentle Sweep. These are labels/state only; camera movement is not implemented.
- **AfkActivityTracker.java** — Accepts activity timestamps from a future input/event adapter and calculates elapsed inactivity. It deliberately does not decide which player inputs count as activity.
- **AfkCameraSnapshot.java** — Provides an immutable view of enablement, known activity, idle state, elapsed idle time, delay, and selected preset.
- **AfkCameraController.java** — Evaluates whether the configured idle threshold has been reached and reports when a future camera adapter may activate the selected behavior.
- **AfkCameraGui.java** — Provides a standalone Minecraft 1.8.9 settings preview with enable, delay, preset cycling, reset, and Done/back controls. It is not registered in an existing menu.

**Prototype boundary:** The 60-second default, 5–600-second range, and three preset labels are prototype choices because the source idea does not specify them. The prototype does not yet determine actual player activity from Minecraft input/events, move or rotate the camera, restore the camera on activity, persist settings, call Supabase, integrate with Forge events, or connect to AlphaClient Core. No compile or in-game test is claimed.

## Aimassist Expansion

Folder: `Aimassist Expansion/`

- **AimAssistMod.java** — Standalone Forge client-tick prototype facade. It owns local settings and delegates updates to the controller; it is not registered with the existing AlphaModule system.
- **AimAssistMode.java** — Defines Smooth, Snap, Dynamic, Predictive, Horizontal, Vertical, and Adaptive correction profiles. Verify each profile's feel and boundaries in controlled gameplay before production use.
- **AimAssistSettings.java** — Holds enablement, mode, target priority, range, angle, speed, step, and prediction settings in memory only. Add approved persistence and migration only in a separately authorized integration.
- **AimAssistController.java** — Coordinates target collection, priority selection, prediction offset, angle gating, and bounded rotation updates. Validate target switching and edge cases before integration.
- **AimTarget.java** — Immutable target snapshot with position, per-tick displacement, and distance. Confirm displacement sampling and entity lifecycle handling against live Minecraft updates.
- **AimTargetSelector.java** — Collects visible, alive player targets within range. The current priority enum is exposed; crosshair and lowest-angle currently share the angle score and require a dedicated crosshair ray comparison for exact distinction.
- **AimRotationCalculator.java** — Calculates yaw/pitch deltas without mutating player rotation. Verify angle conventions and boundary cases in Minecraft 1.8.9.
- **AimSmoothingController.java** — Applies bounded correction factors for the selected mode. Tune and validate mode behavior; Snap is immediate up to the configured maximum step, not an unrestricted instant rotation.
- **AimAssistGui.java** — Standalone preview for enablement, mode, and priority selection. It is not registered in the existing AlphaClient menu and does not expose every setting yet.

**Integration boundary:** This is an independent prototype folder beside `staffops/`. It does not modify the existing `development` AimAssist, AlphaClient Core, rank permissions, or Alpha Launcher. No Supabase, remote persistence, attacks, or packet sending are included. Compile and in-game behavior have not been verified.


## Aim Pattern Library

Folder: `Aim Pattern Library/`

- **AimPatternLibrary.java** — Main facade exposing the local registry, settings, and service. Retains the original numeric observation API (`record`, `size`, `snapshot`, `mean`, and `reset`) for source-level continuity.
- **AimPattern.java** — Immutable named pattern snapshot with category, creation timestamp, and numeric observations.
- **AimPatternCategory.java** — Defines the prototype organization labels General, Horizontal, Vertical, Smoothing, Targeting, and Other. These are labels, not aim-assist modes.
- **AimPatternStats.java** — Calculates count, mean, minimum, maximum, and population standard deviation for a pattern's observations.
- **AimPatternValidator.java** — Validates pattern names and rejects non-finite numeric observations.
- **AimPatternRegistry.java** — Maintains a bounded in-memory collection of patterns and supports creation, observation recording, renaming, categorization, removal, and immutable snapshots.
- **AimPatternSettings.java** — Holds session-local selected-pattern, category-filter, and statistics-display settings.
- **AimPatternService.java** — Coordinates pattern management, filtering, deletion, and statistics access.
- **AimPatternLibraryGui.java** — Provides a standalone Minecraft 1.8.9 preview for creating, filtering, reviewing, and deleting local patterns. The GUI is not registered in an existing menu; pattern selection and richer editing controls still require completion.

**Prototype boundary:** The source idea only supplied a numeric observation accumulator. Named patterns, categories, the 50-pattern default limit, statistics, and the GUI are prototype expansions. Observations are caller-supplied numeric values; no live aim data is collected, no aim behavior is changed, and no pattern recognition or automatic comparison is implemented. Data and settings remain in memory only. There is no persistence, Supabase integration, Forge event integration, or AlphaClient Core integration. No compile or in-game test is claimed.



## Singleplayer — Easy Craft

Folder: `Singleplayer/EasyCraft/`

- **EasyCraft.java** — Owns the recipe catalog and local favorites collection for the standalone prototype. It is not registered with AlphaClient Core.
- **EasyCraftCategory.java** — Defines the compact recipe-book categories: All, Building, Tools, Combat, Food, Redstone, and Misc.
- **EasyCraftRecipe.java** — Wraps a vanilla/Forge `IRecipe`, copies its output and supported shaped/shapeless ingredients, assigns a display category, and creates a local favorite key. Ingredient extraction for custom third-party recipe implementations still needs compatibility review.
- **EasyCraftRecipeCatalog.java** — Reads the recipes registered in Minecraft/Forge's `CraftingManager`, skips invalid outputs, and filters by search, category, and favorites.
- **EasyCraftFavorites.java** — Manages the user's favorite recipe keys and saves changes through local storage.
- **EasyCraftFavoriteStorage.java** — Reads/writes favorites in `config/alphaclient/easycraft-favorites.properties`; no account or remote storage is used.
- **EasyCraftCraftingAdapter.java** — Defines the integration contract for checking available crafts and requesting crafting through the active vanilla Crafting Table container. A real container adapter is still required.
- **EasyCraftTableButton.java** — Draws the small book-icon button intended for the vanilla Crafting Table GUI.
- **EasyCraftCraftingTableHook.java** — Provides the narrow button creation/opening boundary for `GuiCrafting` only. The actual call sites in the vanilla screen or an approved mixin have not been added.
- **EasyCraftGui.java** — Provides a compact modern-Recipe-Book-inspired GUI with category tabs, search, recipe icons, ingredient preview, favorite toggle, available-craft count, Craft, and Back controls. It is designed to be opened only from the Crafting Table context.

**Prototype boundary:** This is an independent Singleplayer prototype folder beside `staffops/`. It does not change AlphaClient Core, `development`, the normal player inventory GUI, Alpha Launcher, rank/permission rules, or Supabase. The book button is a hook component, not yet injected into the live Crafting Table screen. The adapter that safely transfers ingredients through the vanilla `ContainerWorkbench` and performs the requested craft is not implemented yet; the Craft button delegates to that adapter contract. The recipe catalog reads registered vanilla/Forge recipes, but custom recipe ingredient extraction may need additional adapters. Favorites are local-only. No compile, automated test, or in-game test is claimed because this branch contains no build configuration in the inspected tree and no runtime test was run.

## Player History

Folder: `playerhistory/`

- **PlayerHistory.java** — Standalone module facade. Retains the original lightweight record API and exposes explicit lifecycle and GUI-opening methods.
- **PlayerHistoryEntry.java** — Immutable per-player summary with UUID, latest name, first/last observation timestamps, session count, and accumulated observed online duration.
- **PlayerHistoryEvent.java** — Immutable first-observed/joined/left event with timestamp and connection context.
- **PlayerHistoryStore.java** — Maintains player summaries and a bounded 500-event timeline; returns sorted immutable snapshots.
- **PlayerHistoryStorage.java** — Loads/saves local Properties data at `config/alphaclient/player-history.properties`; skips malformed individual entries and replaces files through a temporary write.
- **PlayerHistoryTracker.java** — Samples the active client's visible network player list every 20 client ticks, ignores the local player, and records observed presence transitions.
- **PlayerHistoryEventHandler.java** — Forge client-tick adapter. Registration is explicit; no AlphaClient Core hook is added.
- **PlayerHistoryFormatter.java** — Formats timestamps and observed durations.
- **PlayerHistoryGui.java** — Standalone searchable and scrollable player list with online/offline state, session count, and total observed time.

**Prototype boundary:** The original idea only provided an in-memory text-record model. Live player-list sampling, per-UUID summaries, event history, the searchable GUI, local persistence, the 20-tick sampling interval, and the 500-event cap are prototype expansions. The tracker sees only entries exposed by the local client and cannot recover history from before registration or inspect server-side/private data. First-sample entries are labelled FIRST_OBSERVED rather than confirmed joins. No menu button, keybind, rank permission, StaffMods integration, Supabase, or AlphaClient Core registration is included. Minecraft/Forge compatibility, compilation, and in-game behavior remain unverified.

## Air HUD

Folder: `AirHud/`

- **AirHud.java** — Standalone module facade with explicit Forge event registration, settings access, local loading/saving, and GUI opening. It does not depend on AlphaModuleRegistry.
- **AirHudSettings.java** — Holds enablement, label visibility, one of four screen-corner positions, and a selectable text color.
- **AirHudRenderer.java** — Displays remaining air ticks and a tick-derived seconds estimate while the local player is underwater.
- **AirHudEventHandler.java** — Provides the Forge overlay-event listener boundary.
- **AirHudStorage.java** — Loads and saves settings locally at `config/alphaclient/air-hud.properties`.
- **AirHudGui.java** — Standalone settings screen for enablement, label visibility, position, and color.

**Prototype boundary:** The original idea only contained a minimal overlay event handler dependent on AlphaModuleRegistry. The standalone facade, settings, local persistence, corner positioning, color selection, and GUI are prototype expansions. No existing menu button, keybind, AlphaClient Core registration, Supabase, or Launcher integration is included. The displayed seconds are estimated from client air ticks. Compilation and in-game behavior remain unverified.


## Armor Break Warning

Folder: `armorbreakwarning/`

- **ArmorBreakWarning.java** — Standalone module facade with explicit Forge event registration, local settings, storage, and GUI opening.
- **ArmorBreakWarningSettings.java** — Holds enablement and the remaining-durability threshold. The default is 10%; the standalone GUI cycles through 5%, 10%, 15%, 20%, and 25%.
- **ArmorBreakWarningRenderer.java** — Counts equipped damageable armor pieces at or below the configured remaining-durability threshold and renders the warning in the HUD.
- **ArmorBreakWarningEventHandler.java** — Provides the Forge overlay-event adapter.
- **ArmorBreakWarningStorage.java** — Loads and saves local settings at `config/alphaclient/armor-break-warning.properties`.
- **ArmorBreakWarningGui.java** — Standalone settings screen for enablement and threshold selection.

**Prototype boundary:** The original idea provides a fixed 10% threshold and a HUD warning with the number of low-durability armor pieces. The configurable threshold and standalone settings screen are prototype additions. This checks only the local player's equipped armor; it is separate from opponent armor-break prediction. Registration is explicit. No existing menu button, keybind, AlphaModuleRegistry integration, AlphaClient Core registration, rank permission, Supabase, or Launcher integration is included. Compilation and in-game behavior remain unverified.


## Armor Tinting

Folder: `ArmorTinting/`

- **ArmorTinting.java** — Standalone facade retaining the original enabled flag and record-list API.
- **ArmorTintService.java** — Creates, renames, activates, updates, and removes local tint profiles; applies presets to individual armor slots.
- **ArmorTintSettings.java** — Holds feature enablement and the active profile ID.
- **ArmorColor.java** and **ArmorColorParser.java** — Validated RGB values and six-digit hexadecimal parsing.
- **ArmorSlot.java** and **ArmorTint.java** — Four armor slots and their individual color/enabled settings.
- **ArmorTintProfile.java** — Immutable named profiles with per-slot tint selections.
- **ArmorTintPreset.java** and **ArmorTintPalette.java** — Named colors and a small built-in palette.
- **ArmorTintValidator.java** — Validates profile IDs and display names.
- **ArmorTintRepository.java** and **InMemoryArmorTintRepository.java** — Profile storage contract and bounded in-memory implementation.
- **ArmorTintResult.java** — Operation result with status, message, and optional profile.

**Prototype boundary:** This is a standalone data/service prototype. It models RGB tint profiles and per-slot selections only; it does not change Minecraft item colors, inspect equipped armor, render a preview/HUD, provide a GUI, or register Forge events. Storage is in-memory only. No Supabase, network, AlphaClient Core, production registration, rank/permission, or Launcher integration is included. Compilation and in-game behavior have not been verified.

## Auto Loading Server Profiles — complete source and integration audit (2026-11-27)

**Location:** \`src/main/java/com/alpharip/staffmod/AutoLoadingServerProfiles/\`  
**Branch:** \`mod-ideas\`  
**Purpose:** Select an existing AlphaClient profile from the Minecraft server address after a connection is reported to the prototype controller.

This section is an inspection-based record of the code currently present. It does not claim that the prototype is compiled, registered, connected to Forge events, or verified in-game.

### 1. Overall project status

**Status: substantial standalone logic prototype; not a complete in-game feature.**

The folder contains ten Java files split into five responsibility packages:

- \`matching/\`: address normalization and match selection.
- \`model/\`: immutable server-to-profile binding and match data.
- \`registry/\`: in-memory binding collection.
- \`runtime/\`: controller, activation boundary, and result.
- \`storage/\`: local Properties persistence contract and implementation.

The prototype already contains the core algorithm and supporting data/storage pieces. It is more than an empty idea stub, but it is not an end-to-end Minecraft feature. There is no implemented Minecraft connection listener, no real adapter to the active AlphaClient Profiles manager, no lifecycle/bootstrap owner, and no GUI for configuring bindings.

**What the current source can do when called by an external integration:**

1. Normalize a supplied server address.
2. Compare it with enabled server-address bindings.
3. Prefer an exact match over a domain/subdomain match.
4. Prefer the most specific matching binding when multiple domain bindings match.
5. Return the selected profile identifier to an activation adapter.
6. Report no match, activation accepted, or activation rejected.
7. Load and save binding records through a caller-supplied local Properties file path.

**What it does not do by itself:** detect a Minecraft connection, discover the active profile list, validate that a referenced profile exists, switch the real AlphaClient profile, decide when to load/save, expose controls to the player, or register itself with AlphaClient.

### 2. Complete Java-file inventory — every file in this prototype

There are exactly **10 Java source files** in the module at this branch snapshot.

#### 2.1 \`matching/ServerAddressNormalizer.java\`

**Role:** Static address normalization and address-compatibility rules.

**Public API:**

- \`normalize(String address)\`
  - Rejects null or blank input with \`IllegalArgumentException\`.
  - Trims surrounding whitespace and lowercases using \`Locale.ROOT\`.
  - Removes a leading URI scheme through \`://\`.
  - Removes the path and query portions.
  - Removes trailing dots from a non-bracketed hostname.
  - Preserves an explicitly supplied port rather than inserting a default port.
  - For a non-bracketed single-colon address, validates that the port contains digits and is in the range 1–65535.
  - Handles bracketed address text separately, intended for IPv6-style literals.
- \`matches(String configuredAddress, String connectedAddress)\`
  - Normalizes both inputs.
  - Requires an explicitly configured port to equal the connected port.
  - Accepts an exact host match.
  - Otherwise accepts a DNS-style subdomain only when the connected host ends in a dot plus the configured host. This avoids treating an arbitrary string suffix as a subdomain.
  - A binding without a configured port can match the same host when the connected address uses a port.
- \`specificity(String address)\`
  - Scores the host length and adds one point when a port is explicitly present. The matcher uses this score to choose between matching domain bindings.

**Private implementation pieces:** \`split(...)\` separates host and optional port; \`isDnsName(...)\` prevents colon-containing literals from being treated as DNS names; the private \`Address\` value holder carries host and port.

**Current limitations / validation gaps visible in source:**

- The bracketed-address branch checks the port's digit format but does not apply the 1–65535 numeric range check used by the non-bracketed branch.
- The bracketed branch does not reject an empty host between the brackets.
- The code does not perform full DNS syntax validation or IDN conversion.
- URI fragments are not explicitly stripped.
- These are code-inspection findings, not claims that a particular in-game connection currently fails.

#### 2.2 \`matching/ServerProfileMatcher.java\`

**Role:** Chooses the best enabled binding for one connected server address.

**Public API:**

- \`findBest(String connectedAddress, Collection<ServerProfileBinding> bindings)\`
  - Returns no match for null/blank connection input or a null collection.
  - Ignores null binding entries and disabled bindings.
  - Normalizes the connected address.
  - Uses \`ServerAddressNormalizer.matches(...)\` for compatibility.
  - Gives an exact normalized address match priority over a domain match.
  - When match types are equal, prefers the greater specificity score.
  - Returns a \`ServerProfileMatch\` carrying the selected binding and match type, or \`null\` when nothing matches.

**Tie behavior:** When two candidates have the same match type and specificity score, the first encountered candidate remains selected. The registry currently preserves insertion order through \`LinkedHashMap\`.

**Not included:** profile existence validation, user-facing explanation, server event detection, or activation.

#### 2.3 \`model/ServerProfileBinding.java\`

**Role:** Immutable mapping from a server address/domain to an existing profile identifier.

**Stored fields:**

- \`serverAddress\`: normalized address/domain.
- \`profileId\`: nonblank identifier supplied by the caller.
- \`enabled\`: whether the matcher may use this binding.

**Public API:** Constructor plus \`getServerAddress()\`, \`getProfileId()\`, and \`isEnabled()\`.

**Validation:** Address and profile identifier must not be null or blank. The server address is normalized during construction.

**Not included:** checking the profile identifier against AlphaClient's actual profile registry, renaming a profile when its binding changes, or automatically deleting bindings when a profile is deleted.

#### 2.4 \`model/ServerProfileMatch.java\`

**Role:** Immutable result describing which binding was selected.

**Data:**

- Selected \`ServerProfileBinding\`.
- \`Type.EXACT\` or \`Type.DOMAIN\`.

**Validation:** Constructor rejects a null binding or null type.

**Public API:** \`getBinding()\` and \`getType()\`.

This class describes a decision; it does not activate anything.

#### 2.5 \`registry/ServerProfileRegistry.java\`

**Role:** Thread-synchronized in-memory registry of server-to-profile bindings.

**Public API:**

- \`put(ServerProfileBinding)\`: adds or replaces the binding under its normalized address key.
- \`remove(String serverAddress)\`: normalizes the supplied address and removes that key.
- \`get(String serverAddress)\`: normalizes the supplied address and returns the matching binding.
- \`getAll()\`: returns an unmodifiable snapshot list, not the mutable internal map.
- \`replaceAll(Collection<ServerProfileBinding>)\`: clears the current registry and inserts the supplied values; null means an empty registry.
- \`size()\`: returns the number of registered bindings.

**Implementation details:** A \`LinkedHashMap\` preserves insertion order. Public registry methods are synchronized. Adding another binding for the same normalized address replaces the previous entry.

**Not included:** automatic persistence, automatic profile-deletion cleanup, a GUI, or validation that the target profile exists.

#### 2.6 \`runtime/ServerProfileActivationPort.java\`

**Role:** Integration boundary for the real AlphaClient Profiles implementation.

**Contract:**

- \`boolean activateProfile(String profileId)\`

A future Minecraft/AlphaClient adapter must implement this interface and call the approved real profile-selection API. Returning \`true\` means the adapter accepted the activation request; returning \`false\` means it rejected it.

**Current state:** This is only an interface. No implementation that calls \`ModuleProfileManager\` is present in this module.

#### 2.7 \`runtime/ServerProfileAutoLoadController.java\`

**Role:** Coordinates matching and delegates activation.

**Dependencies supplied through its constructor:**

- \`ServerProfileRegistry\`
- \`ServerProfileMatcher\`
- \`ServerProfileActivationPort\`

The constructor rejects null dependencies.

**Public API:**

- \`onServerConnected(String serverAddress)\`
  1. Reads a snapshot of registry bindings.
  2. Asks the matcher for the best match.
  3. Returns \`NO_MATCH\` when there is no match.
  4. Calls \`activateProfile(profileId)\` when a match exists.
  5. Returns either \`ACTIVATED\` or \`ACTIVATION_REJECTED\` with the selected match.

**Important boundary:** The method name describes the event the future integration should report. This class does not subscribe to a Minecraft or Forge connection event. Another component must call it after the appropriate connection-success point.

**Not included:** client-thread scheduling, connection lifecycle registration, duplicate-event suppression, retry policy, or exception-to-result conversion around the activation adapter.

#### 2.8 \`runtime/ServerProfileAutoLoadResult.java\`

**Role:** Immutable outcome of one auto-load attempt.

**Statuses:**

- \`NO_MATCH\`: no enabled binding matched.
- \`ACTIVATED\`: a match existed and the activation adapter returned true.
- \`ACTIVATION_REJECTED\`: a match existed but the adapter returned false.

**Public API:** Static factories \`noMatch()\`, \`activated(match)\`, and \`rejected(match)\`; getters \`getStatus()\` and \`getMatch()\`.

For \`NO_MATCH\`, the match is null. For the other states, the controller supplies the selected match.

**Not included:** user-facing messages, logging, notification display, or persistence of the last result.

#### 2.9 \`storage/ServerProfileStore.java\`

**Role:** Persistence abstraction.

**Contract:**

- \`List<ServerProfileBinding> load() throws IOException\`
- \`void save(List<ServerProfileBinding> bindings) throws IOException\`

The registry and matching logic depend on this interface rather than a concrete file format.

**Not included:** a default path, automatic startup loading, automatic save-on-change, schema migration, or a lifecycle owner.

#### 2.10 \`storage/PropertiesServerProfileStore.java\`

**Role:** Local Java Properties implementation of \`ServerProfileStore\`.

**Constructor:** Receives a caller-supplied \`Path\`; null is rejected. The class does not decide the AlphaClient configuration directory itself.

**Load behavior:**

- Returns an empty list when the file does not exist.
- Loads the Properties file when present.
- Reads \`binding.count\`.
- Reads each indexed record's \`server\`, \`profile\`, and \`enabled\` values.
- Defaults a missing \`enabled\` property to true.
- Rejects missing server/profile values and wraps invalid binding data in \`IOException\`.
- Rejects a negative or non-numeric binding count.

**Save behavior:**

- Rejects a null list.
- Creates the parent directory when necessary.
- Writes the binding count and each address/profile/enabled value.
- Uses \`Properties.store(...)\` with the comment \`Alpha Client - Auto Loading Server Profiles\`.

**Current limitations visible in source:**

- The write is direct to the target file; there is no temporary-file plus atomic-replacement strategy.
- There is no explicit upper bound on the number of loaded bindings.
- \`Boolean.parseBoolean\` maps any value other than case-insensitive \`true\` to false; malformed boolean text is not separately rejected.
- The caller must handle load/save timing and I/O errors.
- No compile, round-trip test, corruption test, or runtime test is claimed here.

### 3. Data flow and ownership

The intended call sequence is:

1. A future client lifecycle component chooses the local Properties path.
2. It calls \`ServerProfileStore.load()\`.
3. It supplies the loaded records to \`ServerProfileRegistry.replaceAll(...)\`.
4. A future Forge/Minecraft connection adapter detects a successful server connection and obtains the actual connected address.
5. That adapter calls \`ServerProfileAutoLoadController.onServerConnected(address)\` on the correct client thread.
6. The controller asks \`ServerProfileMatcher\` to select the best enabled binding.
7. The controller delegates the selected profile ID to \`ServerProfileActivationPort\`.
8. The production adapter validates and activates the existing AlphaClient profile.
9. When a binding is created, edited, enabled, disabled, or removed, the owning settings/lifecycle component saves \`registry.getAll()\` through \`ServerProfileStore.save(...)\`.

Steps 1–3, 4–5, 8, and 9 are not wired into the live client by this prototype. The core classes for matching, registry, persistence, controller, and the adapter contract are present.

### 4. Matching rules currently encoded in source

| Configured binding | Connected address | Expected matcher outcome |
|---|---|---|
| \`play.example.net\` | \`play.example.net\` | Exact |
| \`example.net\` | \`play.example.net\` | Domain |
| \`example.net\` | \`eu.play.example.net\` | Domain |
| \`play.example.net:25566\` | \`play.example.net:25566\` | Exact |
| \`play.example.net:25566\` | \`play.example.net:25565\` | No match |
| \`other.net\` | \`play.example.net\` | No match |
| disabled \`play.example.net\` | \`play.example.net\` | Ignored |

A configured host without a port is intentionally port-agnostic. A configured host with a port requires the same connected port. An exact match wins over a broader domain match. Among domain matches, the more specific configured host wins.

### 5. Existing AlphaClient profile-related source — do not confuse these systems

#### 5.1 Active profile manager in \`development\`

The inspected \`development\` branch contains:

- \`src/main/java/com/alpharip/staffmod/profile/ModuleProfileManager.java\`
- \`src/main/java/com/alpharip/staffmod/profile/Profile.java\`
- \`src/main/java/com/alpharip/staffmod/profile/ProfileManager.java\`

The source comment in \`ProfileManager.java\` explicitly marks that class as deprecated and says the active AlphaClient Profiles system is \`ModuleProfileManager\`, which owns \`profiles.json\`.

The inspected \`ModuleProfileManager\` contains profile loading/saving, default-profile handling, profile listing, selection, creation, rename and deletion operations, profile/module settings, module-state application, and mod-colour handling. It also retains legacy Bhop profile data for backwards compatibility. Its nested \`BhopProfile\` model contains profile data; the old name in that model must not be interpreted as proof that the entire Profiles feature is still a standalone Bhop-only feature.

The deprecated \`ProfileManager\` retains legacy profile-file compatibility and references \`profiles_legacy.json\` and the old \`bhop_profiles.json\` migration path. \`Profile.java\` is the associated legacy profile data class in that older manager.

**Important:** This is the existing general AlphaClient Profiles system. It is the intended future activation target only after its actual API and lifecycle are integrated deliberately. The new prototype currently does not call it.

#### 5.2 Other profile-related files beside \`staffops/\` on \`mod-ideas\`

These files are present in the inspected \`mod-ideas\` tree, but are not the new auto-loader:

- \`Customization/ServerProfiles.java\`
  - Its physical path is under \`Customization/\`, but its declared package is \`com.alpharip.staffmod.staffops.ideas\`.
  - It stores an enabled flag, generic string options, and a list of string records.
  - It supports recording, listing, searching, and clearing those records.
  - Its own class comment describes it as a client-side foundation; Minecraft event hooks, rendering, and network integration are separate.
  - It does not implement the server-address-to-AlphaClient-profile matching algorithm in the new module.
- \`Customization/ServerProfileSpecificKeybinds.java\`
  - Its declared package is also \`com.alpharip.staffmod.staffops.ideas\`.
  - It currently contains only an enabled flag, an active-server-profile string, and a \`separateBindingsByServer\` flag.
  - The class comment explicitly says runtime integration is not implemented.
  - It does not yet switch keybind sets on connection.

Neither of these two files is a substitute for the active \`development/profile/ModuleProfileManager\`, and neither is the new auto-loader.

### 6. Branch-by-branch presence matrix

| Component | \`mod-ideas\` | AlphaClient \`development\` | Alpha Launcher |
|---|---|---|---|
| New \`AutoLoadingServerProfiles/\` folder | **Present** | **Absent** in inspected branch tree | Not applicable; no matching module folder |
| Address normalizer and matcher | **Present** | **Absent** | **Absent** |
| Server-address → profile binding registry | **Present** | **Absent** | **Absent** |
| Properties persistence for those bindings | **Present** | **Absent** | **Absent** |
| Auto-load controller and activation interface | **Present** | **Absent** | **Absent** |
| Real Minecraft/Forge connection-event adapter for this feature | **Absent** | **Absent** | **Absent** |
| Adapter that calls the real active AlphaClient profile manager | **Absent** | Existing profile manager exists, but no auto-loader adapter | **Absent** |
| Existing general AlphaClient Profiles manager | Other prototype/legacy foundations exist; not the production manager | **Present** | Community account profiles are separate |
| Server-profile binding management GUI | **Absent** | **Absent** for this feature | **Absent** |

The branch checks above are source-tree checks at the snapshot recorded in this README. “Absent” means no matching implementation was found in the inspected branch tree; it does not claim that no future work or untracked local file can exist.

### 7. Alpha Launcher overlap — what exists and what does not

The inspected Alpha Launcher branch is \`feature/changelog-audit-logging\`.

**Existing Launcher functionality related by the word “profile” or by AlphaClient module management:**

- The Launcher has community-profile data such as display name, bio, and avatar URL. The inspected migration adds \`bio\` and \`avatar_url\` to \`public.profiles\`, limits the bio to 160 characters, and defines storage policies for profile avatars.
- The Launcher has a Minecraft-account linking data path. The inspected migration creates \`public.alpha_minecraft_accounts\` and an authenticated \`link_minecraft_uuid(...)\` flow to associate Minecraft UUIDs with an Alpha community profile.
- The Launcher has a Client Mod Permissions Manager. Its inspected source manages module access by community rank, player-specific overrides, category grants, and revocation. It mirrors the AlphaClient StaffMods folder structure and deliberately excludes Founder-only personal modules from the Developer → Mods catalog.
- These are community identity, linked-account, and module-permission features. They are not Minecraft server-specific gameplay profile switching.

**Not present in the inspected Launcher branch for Auto Loading Server Profiles:**

- No server-address-to-AlphaClient-profile binding list.
- No exact-host/subdomain matching for Minecraft multiplayer connections.
- No profile activation request sent from Launcher to the running Minecraft client when a server is joined.
- No Auto Loading Server Profiles settings screen or persistence.
- No Launcher dependency is required by the current local-only prototype.

**Scope decision:** This prototype remains a client-side Minecraft feature. The Launcher is not modified, and no new Supabase table, migration, RPC, or remote storage is required for the currently documented design.

### 8. Implementation work still required for a complete in-game feature

The following work is still outstanding. It is not represented as already implemented.

1. **Connection event integration**
   - Identify the correct Minecraft 1.8.9 / Forge 11.15.1.2318 successful-connection lifecycle point.
   - Add a dedicated adapter that obtains the actual connected server address.
   - Ensure it does not trigger on failed connection attempts, menu previews, or stale server data.
   - Invoke the controller on the Minecraft client thread.
2. **Profile activation adapter**
   - Inspect the exact current \`ModuleProfileManager\` API on \`development\` at integration time.
   - Resolve the binding's profile identifier against the real profile list.
   - Define behavior when the profile was renamed or deleted.
   - Activate through the existing profile system without creating a second profile manager or bypassing existing module/profile application logic.
   - Return a truthful accepted/rejected result.
3. **Runtime/bootstrap ownership**
   - Construct the registry, matcher, store, activation adapter, and controller once.
   - Choose a stable local config path under the approved AlphaClient configuration directory.
   - Load bindings at the correct client lifecycle point.
   - Save after changes and handle I/O errors.
   - Avoid duplicate Forge event registrations and duplicate runtime instances.
4. **Binding management UI**
   - List configured server addresses and their target profiles.
   - Add, edit, remove, enable, and disable bindings.
   - Populate profile choices from the real Profiles manager rather than accepting arbitrary IDs only.
   - Show validation errors for malformed addresses, duplicate bindings, missing profiles, and storage failures.
   - Make it clear that a domain binding can apply to its subdomains.
5. **Profile lifecycle consistency**
   - Decide what happens to a binding when its target profile is renamed or deleted.
   - Prevent silent activation of a different profile if an identifier becomes stale.
   - Define behavior for duplicate matching bindings and equal-specificity ties.
6. **Hardening**
   - Validate bracketed IPv6 host/port values consistently with normal host/port values.
   - Decide whether URI fragments and internationalized hostnames should be supported.
   - Consider atomic file replacement, malformed boolean rejection, and a sensible maximum binding count.
   - Add tests for normalization, exact/domain matching, port rules, priority, disabled bindings, persistence round trips, malformed files, and missing profiles.
7. **Verification**
   - Compile with the actual project ForgeGradle/Java 8 setup.
   - Run focused unit tests where the project test setup permits.
   - Verify successful join, failed join, server switch, subdomain match, exact match priority, profile deletion/rename, and local save/reload in Minecraft 1.8.9.
   - Confirm no existing profile behavior, Bhop compatibility data, rank rules, or module permissions are changed.

### 9. Current completeness assessment

| Area | Assessment |
|---|---|
| Address normalization | **Implemented in prototype source; edge-case validation still needed** |
| Exact host matching | **Implemented in prototype source; not runtime-tested** |
| Domain/subdomain matching | **Implemented in prototype source; not runtime-tested** |
| Port-aware matching | **Implemented in prototype source; bracketed IPv6 port validation gap remains** |
| Match priority | **Implemented in prototype source; equal-score tie policy is insertion order** |
| In-memory binding registry | **Implemented in prototype source** |
| Local Properties store | **Implemented in prototype source; hardening and round-trip verification remain** |
| Controller/result flow | **Implemented as a callable prototype flow** |
| Actual profile activation | **Missing; interface only** |
| Minecraft/Forge connection detection | **Missing** |
| Lifecycle/bootstrap | **Missing** |
| Binding GUI | **Missing** |
| AlphaClient \`development\` integration | **Not present** |
| Alpha Launcher integration | **Not present and not required by the current design** |
| Supabase/remote persistence | **Not present and not required by the current design** |
| Build / automated test / in-game verification | **Not verified** |

### 10. Scope and preservation rules

- The prototype belongs to \`mod-ideas\` only until a separate integration task is authorized.
- The original idea file under \`staffops/ideas/\` was removed when this prototype was created; the new module is the replacement location.
- The existing \`development\` Profiles system remains separate and unchanged.
- The existing \`Customization/ServerProfiles.java\` and \`ServerProfileSpecificKeybinds.java\` files remain separate and unchanged.
- Alpha Launcher remains unchanged.
- No Supabase or remote service is used.
- No AlphaClient Core, rank, permission, StaffMods, or Bhop behavior is changed by this README update.
- This document records source presence and missing integration work; it does not certify compilation or runtime behavior.

## Sibling module directory inventory

The following counts are taken from the current `mod-ideas` Git tree. There are **63 top-level sibling directories** beside `staffops/`; **62 contain Java source files** and `Donator Modules/` currently contains no Java source file. The counts do not imply that any folder is a complete or tested feature.

| Sibling folder | Java files |
|---|---:|
| `AccessibilityTheme/` | 2 |
| `AccessReviewReminder/` | 4 |
| `account/` | 8 |
| `achievements/` | 17 |
| `ActingRankAssignment/` | 8 |
| `ActiveDeviceListGlobalSignOut/` | 9 |
| `AdjustableRainAndSnowSpeed/` | 6 |
| `AdjustableStarDensity/` | 6 |
| `AdjustThirdPerson/` | 3 |
| `Adventure Diary/` | 4 |
| `AfkCamera/` | 7 |
| `Aim Pattern Library/` | 9 |
| `AirHud/` | 7 |
| `AlphaClans/` | 16 |
| `AlphaCrashReporter/` | 33 |
| `Analystics/` | 10 |
| `animalbreedingcooldowntimer/` | 8 |
| `armorbreakwarning/` | 6 |
| `ArrowCounter/` | 7 |
| `AutoLoadingServerProfiles/` | 10 |
| `autosave/` | 8 |
| `Badges/` | 15 |
| `basestorageledger/` | 5 |
| `Bestiary/` | 5 |
| `BiomeHud/` | 6 |
| `Block Break Ring/` | 7 |
| `cases/` | 88 |
| `ChestItemTotal/` | 9 |
| `Clutch/` | 4 |
| `Combo/` | 2 |
| `Cooldowns/` | 2 |
| `Customization/` | 33 |
| `Donator Modules/` | 0 |
| `gui/` | 1 |
| `hitbox/` | 4 |
| `Indicators/` | 7 |
| `Kitmap & HCF/` | 4 |
| `Lifetime Stats Book/` | 4 |
| `LootFeed/` | 4 |
| `MinecraftWindowAlphaClient/` | 7 |
| `OpponentProfiles/` | 1 |
| `Pet Memorial/` | 4 |
| `playerhistory/` | 9 |
| `Predictions/` | 16 |
| `punishmentcommandpreflight/` | 5 |
| `punishmentconflictdetector/` | 5 |
| `Remember Villagers/` | 8 |
| `rememberchestinventory/` | 8 |
| `resourcepackorganizer/` | 4 |
| `screenshotcomparison/` | 11 |
| `Singleplayer/` | 10 |
| `Sounds/` | 2 |
| `Staff Dashboard Expansion/` | 81 |
| `Statistics/` | 4 |
| `TimeTill/` | 7 |
| `Timing/` | 12 |
| `togglesneak/` | 11 |
| `Trackers/` | 12 |
| `Trainers/` | 23 |
| `Viewer/` | 16 |
| `Weather-Reactive HUD/` | 4 |
| `Wrapped/` | 8 |
| **Total in sibling folders** | **679** |

## Current Java Source Inventory (authoritative)

Snapshot: branch `mod-ideas`, commit/tree `ba25bc56f7196c3cb9f3b9d7cc74932469d4ac56`.
Count: **679 Java files across 62 sibling folders, plus 1 root-level Java file (680 total)**.
This manifest is generated from the current Git tree. It excludes everything under `staffops/` and excludes non-Java files. A listed file being present does not mean it compiles, is registered, or has been tested.

### `AccessibilityTheme/`

- `AccessibilityThemeGui.java`
- `AccessibilityThemeSettings.java`

### `AccessReviewReminder/`

- `AccessReviewEntry.java`
- `AccessReviewReminder.java`
- `AccessReviewReminderGui.java`
- `AccessReviewStorage.java`

### `AlphaControlCenter/`

- `AlphaControlCenter.java`
- `ControlCenterAccessPolicy.java`
- `ControlCenterAction.java`
- `ControlCenterAuditEntry.java`
- `ControlCenterAuditLog.java`
- `ControlCenterBulkAction.java`
- `ControlCenterBulkActionService.java`
- `ControlCenterCategory.java`
- `ControlCenterModule.java`
- `ControlCenterModuleActionHandler.java`
- `ControlCenterModuleRegistry.java`
- `ControlCenterModuleSnapshot.java`
- `ControlCenterModuleStatus.java`
- `ControlCenterPermission.java`
- `ControlCenterPreset.java`
- `ControlCenterPresetRegistry.java`
- `ControlCenterRegistry.java`
- `ControlCenterResult.java`
- `ControlCenterSearchQuery.java`
- `ControlCenterService.java`
- `ControlCenterSettings.java`
- `ControlCenterSnapshot.java`

### `AlphaCommunicationCore/`

- `AlphaCommunicationCore.java`
- `CommunicationAccessPolicy.java`
- `CommunicationChannel.java`
- `CommunicationEvent.java`
- `CommunicationEventBus.java`
- `CommunicationEventListener.java`
- `CommunicationEventType.java`
- `CommunicationHistory.java`
- `CommunicationIdentity.java`
- `CommunicationMessage.java`
- `CommunicationMessageFactory.java`
- `CommunicationMessageFilter.java`
- `CommunicationMessagePriority.java`
- `CommunicationMessageType.java`
- `CommunicationMessageValidator.java`
- `CommunicationNotificationSink.java`
- `CommunicationService.java`
- `CommunicationSettings.java`
- `CommunicationSnapshot.java`
- `CommunicationSubscription.java`
- `CommunicationTransport.java`
- `CommunicationTransportResult.java`
- `InMemoryCommunicationTransport.java`
- `PrototypeCommunicationAccessPolicy.java`

### `account/`

- `AccountLink.java`
- `AccountLinking.java`
- `AccountLinkingGui.java`
- `AccountLinkingService.java`
- `AccountLinkingSettings.java`
- `AccountLinkRegistry.java`
- `AccountLinkStatus.java`
- `AccountLinkValidator.java`

### `achievements/`

- `AchievementChecklist.java`
- `AchievementChecklistGui.java`
- `AchievementChecklistSearch.java`
- `AchievementChecklistSettings.java`
- `AchievementEntry.java`
- `AchievementSuffixEntry.java`
- `AchievementSuffixGui.java`
- `AchievementSuffixRegistry.java`
- `AchievementSuffixService.java`
- `AchievementSuffixSettings.java`
- `AchievementWall.java`
- `AchievementWallEntry.java`
- `AchievementWallGui.java`
- `AchievementWallService.java`
- `AchievementWallSettings.java`
- `AchievementWallSnapshot.java`
- `AchievementWallSort.java`

### `ActingRankAssignment/`

- `ActingRankAssignment.java`
- `ActingRankAssignmentGui.java`
- `ActingRankEntry.java`
- `ActingRankRegistry.java`
- `ActingRankService.java`
- `ActingRankSettings.java`
- `ActingRankStatus.java`
- `ActingRankValidator.java`

### `ActiveDeviceListGlobalSignOut/`

- `ActiveDeviceListGlobalSignOut.java`
- `ActiveDeviceListGlobalSignOutGui.java`
- `ActiveDeviceRegistry.java`
- `ActiveDeviceService.java`
- `ActiveDeviceSession.java`
- `ActiveDeviceSettings.java`
- `ActiveDeviceSignOutResult.java`
- `ActiveDeviceStatus.java`
- `ActiveDeviceValidator.java`

### `AdjustableRainAndSnowSpeed/`

- `AdjustableRainAndSnowSpeed.java`
- `AdjustableRainAndSnowSpeedGui.java`
- `WeatherSpeedController.java`
- `WeatherSpeedSettings.java`
- `WeatherSpeedSnapshot.java`
- `WeatherType.java`

### `AdjustableStarDensity/`

- `AdjustableStarDensity.java`
- `AdjustableStarDensityGui.java`
- `StarDensityController.java`
- `StarDensitySettings.java`
- `StarDensitySnapshot.java`
- `StarDensityStyle.java`

### `AdjustThirdPerson/`

- `AdjustableThirdPersonCameraDistance.java`
- `ThirdPersonOptionsGui.java`
- `ThirdPersonOptionsHooks.java`

### `Adventure Diary/`

- `AdventureDiaryBook.java`
- `AdventureDiaryEntry.java`
- `AdventureDiaryEvent.java`
- `DramaticDiaryNarrator.java`

### `AfkCamera/`

- `AfkActivityTracker.java`
- `AfkCamera.java`
- `AfkCameraController.java`
- `AfkCameraGui.java`
- `AfkCameraSettings.java`
- `AfkCameraSnapshot.java`
- `AfkCameraStyle.java`

### `Aim Pattern Library/`

- `AimPattern.java`
- `AimPatternCategory.java`
- `AimPatternLibrary.java`
- `AimPatternLibraryGui.java`
- `AimPatternRegistry.java`
- `AimPatternService.java`
- `AimPatternSettings.java`
- `AimPatternStats.java`
- `AimPatternValidator.java`

### `AimAnalyzer/`

- `AimAnalysisResult.java`
- `AimAnalysisSettings.java`
- `AimAnomaly.java`
- `AimAnomalyType.java`
- `AimAnalyzer.java`
- `AimAnalyzerService.java`
- `AimClock.java`
- `AimEvent.java`
- `AimEventType.java`
- `AimFilter.java`
- `AimFormatter.java`
- `AimQuery.java`
- `AimRepository.java`
- `AimRotationDelta.java`
- `AimSample.java`
- `AimSampleResult.java`
- `AimStatistics.java`
- `AimSummary.java`
- `AimTrend.java`
- `AimValidator.java`
- `AimWindow.java`
- `InMemoryAimRepository.java`
- `SystemAimClock.java`

### `AimChangeAnalyzer/`

- `AimChangeAnalysisResult.java`
- `AimChangeAnomaly.java`
- `AimChangeAnalyzer.java`
- `AimChangeClassification.java`
- `AimChangeClock.java`
- `AimChangeDirection.java`
- `AimChangeEvent.java`
- `AimChangeEventType.java`
- `AimChangeFilter.java`
- `AimChangeFormatter.java`
- `AimChangeObservation.java`
- `AimChangeQuery.java`
- `AimChangeRepository.java`
- `AimChangeSample.java`
- `AimChangeSampleResult.java`
- `AimChangeService.java`
- `AimChangeSettings.java`
- `AimChangeStatistics.java`
- `AimChangeTrend.java`
- `AimChangeValidator.java`
- `AimChangeWindow.java`
- `InMemoryAimChangeRepository.java`
- `SystemAimChangeClock.java`

### `AimDecelerationAnalyzer/`

- `AimDecelerationAnalysisResult.java`
- `AimDecelerationAnomaly.java`
- `AimDecelerationAnalyzer.java`
- `AimDecelerationEvent.java`
- `AimDecelerationEventType.java`
- `AimDecelerationFormatter.java`
- `AimDecelerationService.java`
- `AimDecelerationSettings.java`
- `AimDecelerationStatistics.java`
- `AimDecelerationTrend.java`
- `AimDecelerationType.java`
- `AimDecelerationObservation.java`
- `AimVelocityClock.java`
- `AimVelocityFilter.java`
- `AimVelocityQuery.java`
- `AimVelocityRepository.java`
- `AimVelocitySample.java`
- `AimVelocitySampleResult.java`
- `AimVelocityValidator.java`
- `AimVelocityWindow.java`
- `InMemoryAimVelocityRepository.java`
- `SystemAimVelocityClock.java`

### `AirHud/`

- `AirHud.java`
- `AirHudEventHandler.java`
- `AirHudGui.java`
- `AirHudRenderer.java`
- `AirHudSettings.java`
- `AirHudStorage.java`
- `MinecraftForgeBridge.java`

### `AlphaClans/`

- `AlphaClans.java`
- `Clan.java`
- `ClanChatMessage.java`
- `ClanCommand.java`
- `ClanCommandHandler.java`
- `ClanCommandParser.java`
- `ClanInvite.java`
- `ClanMember.java`
- `ClanPermission.java`
- `ClanPlayerDirectory.java`
- `ClanRepository.java`
- `ClanResult.java`
- `ClanRole.java`
- `ClanScreenModel.java`
- `ClanService.java`
- `FileClanRepository.java`


### `AlphaModuleManager/`

- `AlphaModuleManager.java`
- `ModuleManagerAction.java`
- `ModuleManagerActionGateway.java`
- `ModuleManagerActionResult.java`
- `ModuleManagerDashboardSnapshot.java`
- `ModuleManagerFavoriteStore.java`
- `ModuleManagerGroup.java`
- `ModuleManagerGroupStore.java`
- `ModuleManagerGroupView.java`
- `ModuleManagerIntegrationStatus.java`
- `ModuleManagerLayoutSettings.java`
- `ModuleManagerMenuAdapter.java`
- `ModuleManagerMenuController.java`
- `ModuleManagerMenuExtension.java`
- `ModuleManagerMenuHost.java`
- `ModuleManagerMenuModule.java`
- `ModuleManagerModuleDetails.java`
- `ModuleManagerModuleSource.java`
- `ModuleManagerNavigationRequest.java`
- `ModuleManagerOverviewModel.java`
- `ModuleManagerPaginator.java`
- `ModuleManagerSearchQuery.java`
- `ModuleManagerSelection.java`
- `ModuleManagerSession.java`
- `ModuleManagerSortOrder.java`
- `ModuleManagerStatusFilter.java`
- `ModuleManagerStatusSummary.java`
- `ModuleManagerView.java`
- `ModuleManagerWorkspace.java`
- `ModuleManagerWorkspaceFactory.java`
- `ModuleManagerWorkspaceStore.java`

### `AlphaCrashReporter/`

- `AlphaCrashReporter.java`
- `CrashAnalysisResult.java`
- `CrashAnalyzer.java`
- `CrashCaptureException.java`
- `CrashCategory.java`
- `CrashClassifier.java`
- `CrashDetector.java`
- `CrashEnvironment.java`
- `CrashEventListener.java`
- `CrashExportService.java`
- `CrashFingerprint.java`
- `CrashFixCatalog.java`
- `CrashHistoryFilter.java`
- `CrashModuleInfo.java`
- `CrashPattern.java`
- `CrashPatternGrouper.java`
- `CrashPrivacyFilter.java`
- `CrashReport.java`
- `CrashReportBuilder.java`
- `CrashReportCodec.java`
- `CrashReportDetailsScreen.java`
- `CrashReporterBootstrap.java`
- `CrashReporterConfig.java`
- `CrashReporterController.java`
- `CrashReporterScreen.java`
- `CrashReportManager.java`
- `CrashReportRepository.java`
- `CrashReportStatus.java`
- `CrashSeverity.java`
- `CrashSource.java`
- `FileCrashReportRepository.java`
- `SuggestedFix.java`
- `UncaughtExceptionHandlerAdapter.java`

### `Analystics/`

- `ComboAnalysisAfterFight.java`
- `ComboConfig.java`
- `ComboResult.java`
- `ComboSession.java`
- `ComboStats.java`
- `TargetSwitchAnalyzer.java`
- `TargetSwitchConfig.java`
- `TargetSwitchResult.java`
- `TargetSwitchSession.java`
- `TargetSwitchStats.java`

### `animalbreedingcooldowntimer/`

- `AnimalBreedingCooldownTimer.java`
- `AnimalBreedingEntry.java`
- `AnimalBreedingEventHandler.java`
- `AnimalBreedingGui.java`
- `AnimalBreedingHud.java`
- `AnimalBreedingSettings.java`
- `AnimalBreedingStorage.java`
- `AnimalBreedingTracker.java`

### `armorbreakwarning/`

- `ArmorBreakWarning.java`
- `ArmorBreakWarningEventHandler.java`
- `ArmorBreakWarningGui.java`
- `ArmorBreakWarningRenderer.java`
- `ArmorBreakWarningSettings.java`
- `ArmorBreakWarningStorage.java`

### `ArrowCounter/`

- `ArrowCounter.java`
- `ArrowCounterEventHandler.java`
- `ArrowCounterGui.java`
- `ArrowCounterRenderer.java`
- `ArrowCounterScanner.java`
- `ArrowCounterSettings.java`
- `ArrowCounterStorage.java`

### `AutoLoadingServerProfiles/`

- `PropertiesServerProfileStore.java`
- `ServerAddressNormalizer.java`
- `ServerProfileActivationPort.java`
- `ServerProfileAutoLoadController.java`
- `ServerProfileAutoLoadResult.java`
- `ServerProfileBinding.java`
- `ServerProfileMatch.java`
- `ServerProfileMatcher.java`
- `ServerProfileRegistry.java`
- `ServerProfileStore.java`

### `autosave/`

- `AutoSave.java`
- `AutoSaveEventHandler.java`
- `AutoSaveFormatter.java`
- `AutoSaveGui.java`
- `AutoSaveHud.java`
- `AutoSaveSettings.java`
- `AutoSaveState.java`
- `AutoSaveStorage.java`

### `Badges/`

- `AnniversaryBadgeCalculator.java`
- `AnniversaryBadgeGui.java`
- `AnniversaryBadgeSettings.java`
- `AnniversaryBadgeStatus.java`
- `AnniversaryBadgeTier.java`
- `BirthdayCelebrationGui.java`
- `BirthdayCelebrationService.java`
- `BirthdayCelebrationSettings.java`
- `BirthdayConfettiParticle.java`
- `BirthdayConfettiParticleSink.java`
- `PlaytimeBadgeCalculator.java`
- `PlaytimeBadgeGui.java`
- `PlaytimeBadgeService.java`
- `PlaytimeBadgeStatus.java`
- `PlaytimeBadgeTier.java`

### `basestorageledger/`

- `BaseStorageLedger.java`
- `BaseStorageLedgerGui.java`
- `StorageLedgerIndex.java`
- `StorageLedgerItem.java`
- `StorageLowAlert.java`

### `Bestiary/`

- `Bestiary.java`
- `BestiaryBook.java`
- `BestiaryEntry.java`
- `BestiaryKillEventHandler.java`
- `BestiaryTracker.java`

### `BiomeHud/`

- `BiomeHud.java`
- `BiomeHudEventHandler.java`
- `BiomeHudGui.java`
- `BiomeHudRenderer.java`
- `BiomeHudSettings.java`
- `BiomeHudStorage.java`

### `Block Break Ring/`

- `BlockBreakProgressRing.java`
- `BlockBreakRingAnimation.java`
- `BlockBreakRingConfig.java`
- `BlockBreakRingEventHandler.java`
- `BlockBreakRingGui.java`
- `BlockBreakRingRenderer.java`
- `BlockBreakRingSnapshot.java`

### `cases/`

- `AppealCase.java`
- `AppealConflictDetector.java`
- `AppealConflictDetectorGui.java`
- `AppealConflictFinding.java`
- `AppealConflictFormatter.java`
- `AppealConflictPolicy.java`
- `AppealConflictRegistry.java`
- `AppealConflictReport.java`
- `AppealConflictRule.java`
- `AppealConflictService.java`
- `AppealInvolvement.java`
- `AppealInvolvementType.java`
- `BlindCase.java`
- `BlindCaseAnonymizer.java`
- `BlindCaseEvidence.java`
- `BlindCaseReviewFormatter.java`
- `BlindCaseReviewGui.java`
- `BlindCaseReviewService.java`
- `BlindCaseView.java`
- `BlindReviewDecision.java`
- `BlindReviewOutcome.java`
- `BlindReviewSession.java`
- `CaseAgeHighlighter.java`
- `CaseDocumentationScore.java`
- `CaseEscalationTimer.java`
- `CaseEscalationTimerGui.java`
- `CaseMergeApproval.java`
- `CaseMilestoneBoard.java`
- `CaseOwnershipTransfer.java`
- `CasePriority.java`
- `CasePriorityOverride.java`
- `CaseQualitySampler.java`
- `CaseRedactionTool.java`
- `CaseRedactionToolGui.java`
- `CaseSeverityRating.java`
- `CaseSlaMonitor.java`
- `CaseStatus.java`
- `CaseTags.java`
- `CaseTimeline.java`
- `DetectionCaseAutoLinker.java`
- `DetectionCaseAutoLinkerGui.java`
- `DetectionLink.java`
- `DetectionLinkService.java`
- `DetectionLinkStorage.java`
- `DetectionRecord.java`
- `EscalationCase.java`
- `EscalationCaseState.java`
- `EscalationDeadline.java`
- `EscalationFormatter.java`
- `EscalationNotification.java`
- `EscalationNotificationManager.java`
- `EscalationNotificationType.java`
- `EscalationPolicy.java`
- `EscalationStatus.java`
- `EscalationStorage.java`
- `EscalationTracker.java`
- `EvidenceCaseLinker.java`
- `EvidenceCaseLinkerGui.java`
- `EvidenceLink.java`
- `EvidenceLinkService.java`
- `EvidenceLinkStorage.java`
- `ExecutiveCaseFlag.java`
- `GuidedCaseWalkthrough.java`
- `InvestigationCaseExport.java`
- `InvestigationCaseExportGui.java`
- `InvestigationCaseImport.java`
- `InvestigationCaseImportGui.java`
- `InvestigationCaseManager.java`
- `InvestigationCaseManagerGui.java`
- `InvestigationCases.java`
- `InvestigationCaseStorage.java`
- `OverdueCaseAlert.java`
- `PracticeCaseSimulator.java`
- `RedactionDocument.java`
- `RedactionEntry.java`
- `RedactionService.java`
- `RedactionStorage.java`
- `RejectedCaseReview.java`
- `SeniorCaseChecklist.java`
- `SeniorCaseCommandCenter.java`
- `SeniorCaseLock.java`
- `SeniorCaseNotes.java`
- `SeniorCaseQueue.java`
- `SensitiveCaseFlag.java`
- `StaffCaseLock.java`
- `StaffCasePermissions.java`
- `StaffConductCase.java`
- `StaleCaseSweeper.java`

### `ChestItemTotal/`

- `ChestItemTotal.java`
- `ChestItemTotalEntry.java`
- `ChestItemTotalEventHandler.java`
- `ChestItemTotalGui.java`
- `ChestItemTotalRenderer.java`
- `ChestItemTotalScanner.java`
- `ChestItemTotalSettings.java`
- `ChestItemTotalSnapshot.java`
- `ChestItemTotalStorage.java`

### `Clutch/`

- `ClutchHighlight.java`
- `ClutchHighlights.java`
- `ClutchHighlightsConfig.java`
- `ClutchHighlightType.java`

### `Combo/`

- `ComboBreakerConfig.java`
- `ComboBreakerCue.java`

### `Cooldowns/`

- `Cooldowns.java`
- `PearlCooldown.java`

### `Customization/`

- `AlphaThemeManager.java`
- `BasicColorFilters.java`
- `BlockOverlayCustomizer.java`
- `BlockPaletteColorGenerator.java`
- `ColorBlindAccessibilityMode.java`
- `ColorCodePreview.java`
- `ConfigProfiles.java`
- `CustomBlockOutlineColor.java`
- `CustomGuiScale.java`
- `CustomInventoryBackground.java`
- `CustomScoreboard.java`
- `CustomScoreboardStyling.java`
- `DynamicTheme.java`
- `EnchantGlintCustomization.java`
- `EnchantmentGlintSettings.java`
- `GildedLedgerTheme.java`
- `HotbarLoadoutPresets.java`
- `HotbarManager.java`
- `HudAlignmentGuidesAndSnapToGrid.java`
- `OneHandedKeyboardLayout.java`
- `PerPlayerChatColors.java`
- `PerScreenGuiScaling.java`
- `PvpHudEditor.java`
- `RarityBasedTooltipColors.java`
- `ReduceScreenShake.java`
- `SelectableHeartStyles.java`
- `SensitivityProfilesPerItem.java`
- `ServerProfiles.java`
- `ServerProfileSpecificKeybinds.java`
- `ShareableProfiles.java`
- `TransparentHotbar.java`
- `ViewBobbingCustomizer.java`
- `WaterColorBrightnessControls.java`

### `gui/`

- `AlphaModMenu.java`

### `hitbox/`

- `HitboxGeometry.java`
- `HitboxModule.java`
- `HitboxRenderer.java`
- `HitboxSettings.java`

### `Indicators/`

- `BowChargeCalculator.java`
- `BowChargeConfig.java`
- `BowChargeIndicator.java`
- `BowChargeSnapshot.java`
- `KnockbackDirectionIndicator.java`
- `KnockbackDirectionSnapshot.java`
- `KnockbackIndicatorConfig.java`

### `Kitmap & HCF/`

- `AllyFactionNotes.java`
- `AllyFactionNotesModule.java`
- `AllyFactionNotesScreen.java`
- `AllyFactionNotesStore.java`

### `Lifetime Stats Book/`

- `LifetimeStat.java`
- `LifetimeStatsBook.java`
- `LifetimeStatsSnapshot.java`
- `LifetimeStatsTracker.java`

### `LootFeed/`

- `LootFeed.java`
- `LootFeedEntry.java`
- `LootFeedHud.java`
- `LootFeedTracker.java`

### `MinecraftWindowAlphaClient/`

- `AlphaClientJarVersionResolver.java`
- `LwjglWindowTitleTarget.java`
- `MinecraftWindowAlphaClient.java`
- `MinecraftWindowTitleController.java`
- `MinecraftWindowTitleFormatter.java`
- `MinecraftWindowTitleSettings.java`
- `MinecraftWindowTitleTarget.java`

### `OpponentProfiles/`

- `OpponentProfile.java`

### `Pet Memorial/`

- `PetDeathRecorder.java`
- `PetMemorialBook.java`
- `PetMemorialFormatter.java`
- `PetMemorialRecord.java`

### `playerhistory/`

- `PlayerHistory.java`
- `PlayerHistoryEntry.java`
- `PlayerHistoryEvent.java`
- `PlayerHistoryEventHandler.java`
- `PlayerHistoryFormatter.java`
- `PlayerHistoryGui.java`
- `PlayerHistoryStorage.java`
- `PlayerHistoryStore.java`
- `PlayerHistoryTracker.java`

### `Predictions/`

- `ArmorBreakPrediction.java`
- `ArmorBreakPredictionConfig.java`
- `ArmorBreakResult.java`
- `ArmorDurabilityTracker.java`
- `ArmorDurabilityWarningConfig.java`
- `ArmorDurabilityWarningMod.java`
- `ArmorDurabilityWarningPiece.java`
- `ArmorDurabilityWarningRenderer.java`
- `ArmorDurabilityWarningResult.java`
- `ArmorDurabilityWarningScanner.java`
- `ArmorSlot.java`
- `EnderPearlLandingPrediction.java`
- `EnderPearlPredictionConfig.java`
- `EnderPearlPredictionResult.java`
- `EnderPearlTrajectoryPredictor.java`
- `EnderPearlVector.java`

### `punishmentcommandpreflight/`

- `PunishmentCommandDraft.java`
- `PunishmentCommandParser.java`
- `PunishmentCommandPreflight.java`
- `PunishmentCommandPreflightGui.java`
- `PunishmentCommandRule.java`

### `punishmentconflictdetector/`

- `PunishmentConflict.java`
- `PunishmentConflictDetector.java`
- `PunishmentConflictDetectorGui.java`
- `PunishmentRecord.java`
- `PunishmentType.java`

### `Remember Villagers/`

- `remembervillagertrade.java`
- `RememberVillagerTradesGui.java`
- `VillagerTradeCapture.java`
- `VillagerTradeEntry.java`
- `VillagerTradeEventHandler.java`
- `VillagerTradeRecord.java`
- `VillagerTradeRegistry.java`
- `VillagerTradeStorage.java`

### `rememberchestinventory/`

- `ChestItemSnapshot.java`
- `ChestMemoryEntry.java`
- `ChestMemoryManager.java`
- `ChestMemoryScanner.java`
- `ChestMemorySearch.java`
- `ChestMemoryStorage.java`
- `RememberChestInventory.java`
- `RememberChestInventoryGui.java`

### `resourcepackorganizer/`

- `ResourcePackEntry.java`
- `ResourcePackFileManager.java`
- `ResourcePackOrganizer.java`
- `ResourcePackOrganizerGui.java`

### `screenshotcomparison/`

- `ScreenshotComparison.java`
- `ScreenshotComparisonComposer.java`
- `ScreenshotComparisonConfig.java`
- `ScreenshotComparisonImage.java`
- `ScreenshotComparisonImageLoader.java`
- `ScreenshotComparisonMode.java`
- `ScreenshotComparisonPair.java`
- `ScreenshotComparisonScreen.java`
- `ScreenshotComparisonTexture.java`
- `ScreenshotDifferenceAnalyzer.java`
- `ScreenshotDifferenceResult.java`

### `Singleplayer/`

- `EasyCraft.java`
- `EasyCraftCategory.java`
- `EasyCraftCraftingAdapter.java`
- `EasyCraftCraftingTableHook.java`
- `EasyCraftFavorites.java`
- `EasyCraftFavoriteStorage.java`
- `EasyCraftGui.java`
- `EasyCraftRecipe.java`
- `EasyCraftRecipeCatalog.java`
- `EasyCraftTableButton.java`

### `Sounds/`

- `AlertSounds.java`
- `AlertSoundsGui.java`

### `Staff Dashboard Expansion/`

- `ChecklistCategory.java`
- `ChecklistItem.java`
- `CoverageForecastManager.java`
- `CoverageRequirement.java`
- `CoverageResult.java`
- `OverloadedStaffAlert.java`
- `ShiftStartChecklist.java`
- `ShiftStartChecklistGui.java`
- `StaffAttendanceGui.java`
- `StaffAttendanceManager.java`
- `StaffAttendanceOverview.java`
- `StaffAttendanceSession.java`
- `StaffAvailabilityBoard.java`
- `StaffAvailabilityEntry.java`
- `StaffAvailabilityGui.java`
- `StaffAvailabilityStatus.java`
- `StaffCompetency.java`
- `StaffCompetencyAssessment.java`
- `StaffCompetencyGui.java`
- `StaffCompetencyLevel.java`
- `StaffCompetencyManager.java`
- `StaffCompetencyMatrix.java`
- `StaffCoverageForecast.java`
- `StaffCoverageForecastGui.java`
- `StaffDutyManager.java`
- `StaffDutyMode.java`
- `StaffDutyModeGui.java`
- `StaffDutyState.java`
- `StaffGoal.java`
- `StaffGoalBoard.java`
- `StaffGoalBoardGui.java`
- `StaffGoalStatus.java`
- `StaffHandoff.java`
- `StaffHandoffGui.java`
- `StaffHandoffManager.java`
- `StaffHandoffStatus.java`
- `StaffImprovementAction.java`
- `StaffImprovementEvaluation.java`
- `StaffImprovementManager.java`
- `StaffImprovementPlan.java`
- `StaffImprovementPlanGui.java`
- `StaffImprovementStatus.java`
- `StaffPresenceEntry.java`
- `StaffPresenceGui.java`
- `StaffPresenceList.java`
- `StaffPresenceManager.java`
- `StaffQueue.java`
- `StaffQueueEntry.java`
- `StaffQueueGui.java`
- `StaffQueuePriority.java`
- `StaffQueueStatus.java`
- `StaffRankComparison.java`
- `StaffRankComparisonGui.java`
- `StaffRankComparisonModule.java`
- `StaffRankComparisonResult.java`
- `StaffRankProfile.java`
- `StaffResponsibility.java`
- `StaffResponsibilityBoard.java`
- `StaffResponsibilityBoardGui.java`
- `StaffResponsibilityManager.java`
- `StaffResponsibilityPriority.java`
- `StaffResponsibilityStatus.java`
- `StaffReview.java`
- `StaffReviewBoardGui.java`
- `StaffReviewCalendar.java`
- `StaffReviewCalendarGui.java`
- `StaffReviewCalendarManager.java`
- `StaffReviewDayGui.java`
- `StaffReviewEditorGui.java`
- `StaffReviewReminder.java`
- `StaffReviewStatus.java`
- `StaffShift.java`
- `StaffShiftBoard.java`
- `StaffShiftBoardGui.java`
- `StaffShiftManager.java`
- `StaffShiftStatus.java`
- `StaffWorkload.java`
- `WorkloadAlert.java`
- `WorkloadConfig.java`
- `WorkloadLevel.java`
- `WorkloadManager.java`

### `Statistics/`

- `DuelRecord.java`
- `DuelStatisticsConfig.java`
- `DuelStatisticsSnapshot.java`
- `OpponentSpecificDuelStatistics.java`

### `TimeTill/`

- `TimeTillEventHandler.java`
- `TimeTillFormatter.java`
- `TimeTillGui.java`
- `TimeTillRenderer.java`
- `TimeTillSettings.java`
- `TimeTillStorage.java`
- `timetillsunsetornight.java`

### `Timing/`

- `BlockBreakSample.java`
- `BlockBreakTiming.java`
- `BlockBreakTimingConfig.java`
- `BlockBreakTimingStats.java`
- `BlockPlacementSample.java`
- `BlockPlacementTiming.java`
- `BlockPlacementTimingConfig.java`
- `BlockPlacementTimingStats.java`
- `BrewingStandReader.java`
- `BrewingTimer.java`
- `BrewingTimerSettingsScreen.java`
- `CombatTimer.java`

### `togglesneak/`

- `AbstractToggleMovementModule.java`
- `ToggleMovementController.java`
- `ToggleMovementInput.java`
- `ToggleMovementKeyBindings.java`
- `ToggleMovementKeyHandler.java`
- `ToggleMovementKeyState.java`
- `ToggleMovementModule.java`
- `ToggleMovementRuntime.java`
- `ToggleMovementType.java`
- `ToggleSneak.java`
- `ToggleSprint.java`

### `Trackers/`

- `AcknowledgementEntry.java`
- `AcknowledgementGui.java`
- `AcknowledgementRegistry.java`
- `AcknowledgementService.java`
- `AcknowledgementSettings.java`
- `AcknowledgementStatus.java`
- `AcknowledgementTracker.java`
- `AcknowledgementValidator.java`
- `ArrowTrack.java`
- `ArrowTracker.java`
- `ArrowTrackerConfig.java`
- `ArrowTrackerSnapshot.java`

### `Trainers/`

- `AimDriftHeatmap.java`
- `AimTrainerConfig.java`
- `AimTrainerResult.java`
- `AimTrainerSession.java`
- `AimTrainerStats.java`
- `BridgePersonalBest.java`
- `BridgeRun.java`
- `BridgeRunResult.java`
- `BridgeRunStats.java`
- `BridgeSpeedTrainer.java`
- `BridgeTrainerConfig.java`
- `EnderPearlAccuracyPractice.java`
- `PotionThrowCoach.java`
- `PotionThrowCoachConfig.java`
- `PotionThrowCoachPanel.java`
- `PotionThrowCoachStats.java`
- `PotionThrowResult.java`
- `WarmupRoutine.java`
- `WarmUpRoutineRunner.java`
- `WarmUpRoutineRunnerPanel.java`
- `WarmupSession.java`
- `WarmupStats.java`
- `WarmupStep.java`

### `Viewer/`

- `ConnectionFormatter.java`
- `ConnectionSnapshot.java`
- `ConnectionState.java`
- `ConnectionTracker.java`
- `ItemNbtViewer.java`
- `ItemNbtViewerGui.java`
- `NbtTreeBuilder.java`
- `NbtTreeNode.java`
- `PlayerConnectionViewer.java`
- `PlayerConnectionViewerEventHandler.java`
- `PlayerConnectionViewerGui.java`
- `PlayerDirectionFormatter.java`
- `PlayerDirectionSnapshot.java`
- `PlayerDirectionViewer.java`
- `PlayerDirectionViewerEventHandler.java`
- `PlayerDirectionViewerGui.java`

### `Weather-Reactive HUD/`

- `HudWeatherPalette.java`
- `WeatherCondition.java`
- `WeatherPaletteResolver.java`
- `WeatherReactiveHudModel.java`

### `Wrapped/`

- `AnnualAlphaWrappedCalculator.java`
- `AnnualAlphaWrappedCard.java`
- `AnnualAlphaWrappedGui.java`
- `AnnualAlphaWrappedPeriod.java`
- `AnnualAlphaWrappedService.java`
- `AnnualAlphaWrappedSession.java`
- `AnnualAlphaWrappedSettings.java`
- `AnnualAlphaWrappedSummary.java`

### Package root

- `StaffMod.java`

## Remember Chest Inventory

Folder: `rememberchestinventory/`

- **RememberChestInventory.java** — Standalone prototype entry point. Owns the manager, scanner, local storage lifecycle, and GUI opening. It is not registered with the live client module system yet.
- **ChestMemoryEntry.java** — Immutable snapshot of one chest, keyed by dimension and block coordinates, with chest name, observation timestamp, and item summaries.
- **ChestItemSnapshot.java** — Immutable item summary containing registry-style item ID, display name, metadata, and stack count. The Minecraft inventory-to-snapshot adapter still needs implementation.
- **ChestMemoryManager.java** — Maintains a bounded, insertion-ordered chest history, replaces a prior snapshot at the same location, supports clearing, and exposes search results.
- **ChestMemoryScanner.java** — Converts observed item summaries into a detached chest snapshot. It is an adapter boundary; it does not currently read a Minecraft container or chest tile entity.
- **ChestMemorySearch.java** — Searches remembered chest names, dimension/coordinates, item display names, and item IDs.
- **ChestMemoryStorage.java** — Saves and loads snapshots to a local properties file with bounded record counts and text encoding. No remote persistence or Supabase calls are used.
- **RememberChestInventoryGui.java** — Provides a searchable list of remembered chest locations, dimension, observation time, and item-type count, with clear-history and Done actions. It does not yet display each stored item stack or connect to an automatic chest-open event.

**Current prototype status:** The data model, bounded history, search, local persistence, and basic viewer GUI are present. Automatic capture from Minecraft 1.8.9 chest inventories, live module registration, item-level GUI details, and build/runtime verification remain outstanding. Do not describe automatic chest remembering as working until the Forge/container adapter is implemented and tested.

## AutoSave

Folder: `autosave/`

- **AutoSave.java** — Standalone prototype entry point. Owns settings, save-state tracking, local persistence, HUD rendering, GUI opening, and registration of its Forge event adapter. It is not connected to the live AlphaClient module/menu registry.
- **AutoSaveEventHandler.java** — Observes Forge `WorldEvent.Save` events and forwards server-side save observations to the module; also forwards HUD overlay events. The event path has not been runtime-verified against the project's exact Forge build.
- **AutoSaveFormatter.java** — Formats elapsed time since the latest observed world-save event for the HUD.
- **AutoSaveGui.java** — Provides enable/disable, HUD visibility, recent-save display window, scale, and X/Y position controls with a preview.
- **AutoSaveHud.java** — Displays a temporary "World saved" indicator after an observed save event, respecting HUD visibility and debug-screen state.
- **AutoSaveSettings.java** — Holds local display, duration, position, and scale settings with bounds.
- **AutoSaveState.java** — Stores a thread-safe timestamp and world name for the most recently observed save event.
- **AutoSaveStorage.java** — Persists HUD settings locally under `config/alphaclient/autosave.properties`; no remote or Supabase storage is used.

**Current prototype status:** The standalone classes, configurable HUD, settings GUI, and local settings persistence are present. The event adapter is written against Forge's world-save and overlay event APIs, but event delivery, actual singleplayer autosave timing, GUI navigation, and HUD rendering have not been compiled or runtime-tested. The prototype is not yet registered in the normal AlphaClient module interface. It reports an observed save event; it does not control Minecraft's save interval or force a save.

## Animal Breeding Cooldown Timer

Folder: `animalbreedingcooldowntimer/`

- **AnimalBreedingCooldownTimer.java** — Standalone prototype entry point. Owns settings, per-animal tracking, local persistence, HUD registration, and GUI opening. It is not registered in the live AlphaClient module/menu system.
- **AnimalBreedingEntry.java** — Immutable record for one animal, including UUID, display name, last successful breeding timestamp, configured cooldown, and remaining-time calculation.
- **AnimalBreedingEventHandler.java** — Defines the callback boundary for a confirmed successful breeding event. It deliberately does not infer breeding from nearby animals or a baby spawn.
- **AnimalBreedingGui.java** — Provides module/HUD toggles, configurable cooldown duration, a tracked-animal overview, and a clear-history action.
- **AnimalBreedingHud.java** — Displays the tracked animals and their remaining cooldown or Ready state.
- **AnimalBreedingSettings.java** — Holds local enable, HUD, interval, and position settings. The 60-second interval is a prototype default inherited from the original idea stub, not a verified vanilla Minecraft cooldown.
- **AnimalBreedingStorage.java** — Persists settings and tracked-animal snapshots locally in a properties file. No remote persistence or Supabase calls are used.
- **AnimalBreedingTracker.java** — Maintains a bounded registry of per-animal cooldown entries.

**Current prototype status:** The data model, per-animal timer calculations, local settings/history persistence, basic GUI, and HUD renderer are present in source. Successful breeding detection is not connected to a verified Minecraft 1.8.9 / Forge 11.15.1.2318 hook; the callback must be invoked only after the game confirms a successful breeding event. Module/menu registration, compile verification, and runtime testing remain outstanding. Do not describe automatic breeding detection or cooldown tracking in-game as working until that hook is implemented and tested.

### Inventory notes

- `ArrowCounter/`, `BiomeHud/`, `ChestItemTotal/`, `Remember Villagers/`, and `TimeTill/` are included because their Java prototype files are present in this snapshot.
- The current manifest is authoritative for file presence. Older explanatory sections above may describe earlier prototype states; if a folder or file is absent from this manifest, it is not present in this snapshot.
- `BlockPlacementPreview/` and `Aimassist Expansion/` are not present in this snapshot and are therefore not counted.


## Alpha Clans

Folder: `AlphaClans/` (a sibling of `staffops/`).

- **AlphaClans.java** — Standalone entry point that creates the clan service and UI-ready screen model using a caller-supplied local storage path.
- **Clan.java / ClanMember.java / ClanRole.java / ClanPermission.java** — Clan identity, membership, owner/officer/member roles, and permission model.
- **ClanInvite.java / ClanChatMessage.java** — Expiring invitations and bounded clan chat records.
- **ClanService.java** — Clan lifecycle and authorization operations: create, invite, accept/decline, leave, kick, promote/demote, transfer ownership, rename, change tag, disband, and chat.
- **ClanCommand.java / ClanCommandParser.java / ClanCommandHandler.java** — Tokenized command model, quoted argument parsing, and command dispatch. Multi-word clan names are accepted by `/clan create <name> <tag>`.
- **ClanPlayerDirectory.java** — Integration boundary for resolving Minecraft player names to UUIDs; a Minecraft-backed adapter is still required.
- **ClanRepository.java / FileClanRepository.java** — Local-only versioned binary persistence with bounded record counts and atomic replacement.
- **ClanScreenModel.java** — Immutable UI snapshot model for clan details, members, chat, and pending invitations.

**Current status:** The standalone clan domain, command parsing/dispatch, UI data model, and local persistence are present. Storage loading and saving now reject invalid owner/member/invitation relationships and invalid record bounds; chat messages are capped at 256 characters. The original idea stub was moved into this standalone module and is no longer kept under `staffops/ideas/`.

**Still missing / not verified:** A rendered Minecraft `GuiScreen`, command registration with Minecraft, a Minecraft player-directory adapter, server-authoritative persistence and cross-player synchronization, and AlphaClient module/menu wiring. No Supabase integration is used. Compile and runtime behavior have not been verified by this inventory.




## Case Escalation Timer

Folder: `cases/caseescalationtimer/`.

- **CaseEscalationTimer.java** — Standalone module facade. Owns the tracker, caller-supplied warning policy, local notification manager, and storage adapter; it is not registered in the live AlphaClient module system.
- **EscalationCase.java** — Immutable case timer record with ID, title, optional reference, opening/deadline timestamps, state, and pause accounting. Pausing and resuming shifts the deadline by the paused duration.
- **EscalationCaseState.java** — Defines the OPEN, PAUSED, and RESOLVED lifecycle states.
- **EscalationDeadline.java** — Creates deadlines from an explicit positive duration and calculates remaining time.
- **EscalationStatus.java** — Represents no deadline, open, warning, due, overdue, paused, and resolved states.
- **EscalationPolicy.java** — Holds a caller-supplied warning window. It defaults to no warning window; no Alpha escalation SLA or warning threshold is assumed.
- **EscalationTracker.java** — Maintains the in-memory case registry and supports add, replace, remove, lookup, and snapshot operations.
- **EscalationNotificationType.java** — Defines local warning, deadline-reached, and overdue notification event types.
- **EscalationNotification.java** — Immutable local notification event data; it does not send chat messages or server commands.
- **EscalationNotificationManager.java** — Emits one local event when a case enters a warning, due, or overdue state.
- **EscalationFormatter.java** — Calculates deadline status and formats remaining/overdue time.
- **EscalationStorage.java** — Loads and saves case records in a local JSON file. No remote persistence or Supabase calls are used.
- **CaseEscalationTimerGui.java** — Standalone GUI to add cases with a deadline in hours, view their status/countdown, and pause or resume timers. Changes must be explicitly saved.

**Current status:** The prototype data model, configurable warning window, deadline calculations, pause/resume handling, local notification events, local JSON persistence, and basic GUI are present in source. The warning window is disabled by default because no approved Alpha threshold was supplied.

**Still missing / not verified:** The prototype does not fetch case data, assign staff, define Alpha escalation rules, deliver native toast/chat notifications, or connect to a server. Resolved state can be set through the API but is not yet exposed as a GUI action. No rank/permission checks, StaffMods registration, or live module integration are included. No Supabase integration is used. Compilation and Minecraft 1.8.9 / Forge 11.15.1.2318 runtime behavior have not been verified.


## Minecraft Window AlphaClient

Folder: `MinecraftWindowAlphaClient/` (a sibling of `staffops/`).

- **MinecraftWindowAlphaClient.java** — Standalone prototype entry point. Resolves the installed AlphaClient JAR version and asks the controller to apply the formatted title. It is not registered with AlphaClient Core or the live module menu.
- **AlphaClientJarVersionResolver.java** — Reads the AlphaClient version from package implementation metadata, then falls back to the running JAR manifest. If neither source provides a version, it returns `Unknown`; it does not invent or hardcode a release number.
- **MinecraftWindowTitleFormatter.java** — Formats the requested title as `AlphaClient <JAR version> + Forge 1.8.9`. The `1.8.9` suffix is the requested Minecraft/Forge target label; no separate Forge build number is shown.
- **MinecraftWindowTitleController.java** — Applies the title only when enabled and avoids sending the same title repeatedly.
- **MinecraftWindowTitleSettings.java** — Holds the local enabled setting. A settings GUI and persistence are not included.
- **MinecraftWindowTitleTarget.java** — Defines the boundary for setting the native window title.
- **LwjglWindowTitleTarget.java** — Uses LWJGL 2 `Display.setTitle` when the display has been created.

**Current status:** The standalone title formatter, JAR-version lookup, enable setting, controller, and LWJGL 2 target adapter are present in source. The intended example is `AlphaClient 0.5.XX + Forge 1.8.9`, with the AlphaClient version read from the actual installed JAR metadata.

**Still missing / not verified:** Automatic invocation at the correct Minecraft display lifecycle point, module/menu registration, settings persistence or GUI, and compile/runtime verification. The prototype has not been built or tested in Minecraft 1.8.9 / Forge 11.15.1.2318. The version resolver returns `Unknown` if the packaged JAR does not contain readable version metadata. No AlphaClient Core, `development`, Alpha Launcher, or Supabase integration is included.


## ToggleSneak & ToggleSprint

Folder: `togglesneak/` (a sibling of `staffops/`).

- **ToggleSneak.java** — Holds local enabled/toggled state for sneak. It starts enabled but not toggled; disabling the module clears its active state.
- **ToggleSprint.java** — Holds local enabled/toggled state for sprint. It starts enabled but not toggled; disabling the module clears its active state.
- **ToggleMovementKeyBindings.java** — Registers separate user-configurable activation keybindings. Both default to unbound so the prototype does not take over an existing control.
- **ToggleMovementKeyHandler.java** — Consumes the activation key presses on client ticks and applies the states to Minecraft's existing vanilla sneak/sprint key bindings. It preserves physical keyboard/mouse input when a toggle is off, and releases movement keys while a GUI is open or the game is unfocused.
- **ToggleMovementRuntime.java** — Owns the two state models and event handler with explicit start/stop methods. It is not started automatically by AlphaClient Core.
- **assets/alphaclient/lang/en_US.lang** — Supplies the movement category and keybinding labels.

**Current status:** The standalone state models, configurable activation bindings, client-tick adapter, explicit runtime lifecycle, and English keybinding labels are present in source. Both modules start enabled with their toggled movement state off; assign activation keys in Options → Controls.

**Still missing / not verified:** The runtime is not wired into a client lifecycle or module menu, and no settings GUI or persistence is included. Forge compilation and Minecraft 1.8.9 in-game behavior have not been verified. No AlphaClient Core, `development`, Alpha Launcher, or Supabase integration is included.


## Alpha Level System — AlphaPerms ID Rewards

Folder: `src/main/java/com/alpharip/staffmod/Prototypes/AlphaLevelSystem/`.

- **LevelRewardDefinition.java** — Stores only the level and the opaque ID assigned to it. It does not store a reward category, display name, or reward-specific payload.
- **LevelRewardHandler.java** — Generic dispatch contract. The ID is passed through unchanged with a stable transaction ID.
- **AlphaPermsRewardProvider.java** — Host integration boundary for granting an ID through AlphaPerms. The provider must validate the Alpha account and make delivery idempotent using the supplied transaction ID.
- **AlphaPermsLevelRewardHandler.java** — Sends every non-empty reward ID to the configured AlphaPerms provider. It does not classify IDs as ranks, modules, cosmetics, coins, or any other type.
- **LevelRewardStore.java** — Storage boundary for level/ID assignments and per-account delivery records.
- **InMemoryLevelRewardStore.java** — Session-local implementation for prototype use. Reward assignments and delivery records are lost when the process exits.
- **LevelRewardService.java** — Adds/removes IDs, lists assignments, resolves the generic handler, and attempts level rewards once per account/level/ID. A failed provider response leaves the reward eligible for retry.
- **AlphaLevelCommandTerminal.java** — Founder-only terminal interface. `setreward <level> <id>` and `takereward <level> <id>` accept the ID as the only reward reference; no reward type is requested.
- **LevelRewardAdminBackend.java** — Connects the terminal's reward commands and `rewardlist` output to `LevelRewardService`, while delegating account/XP operations to a host-supplied backend.
- **LevelCatalog.java** — Supplies the configured level numbers used to show levels without rewards; level creation remains delegated to the host backend.
- **AlphaLevelSystem.java** — Retains the original constructor and adds optional `LevelRewardService` support plus `grantLevelRewards(accountId, reachedLevel)` for the host to call after confirming a level-up.

**Integration example:** configure an `AlphaPermsRewardProvider` backed by the approved AlphaPerms integration, register it through `AlphaPermsLevelRewardHandler`, and pass the resulting `LevelRewardService` into `AlphaLevelSystem`. Assign any AlphaPerms ID to a level. When the host confirms that an account reached that level, it calls `AlphaLevelSystem.grantLevelRewards(accountId, level)`. The Alpha Level System does not need to know what the ID represents.

**Current status:** ID-only reward assignment and dispatch through an AlphaPerms provider boundary are present in source. The actual AlphaPerms provider, durable reward assignments and delivery records, live level-up event, account identity adapter, and startup configuration for the terminal backend are not wired. The terminal reward adapter is available but must be configured by the host with a LevelRewardService and LevelCatalog. No Supabase, AlphaClient Core, `development`, or Alpha Launcher integration is included. Compilation and runtime behavior have not been verified.


## Bow Accuracy Tracker

Folder: `src/main/java/com/alpharip/staffmod/Prototypes/BowAccuracyTracker/`.

- **BowAccuracyTracker.java** — Standalone entry point that owns configuration, the tracking service, and the GUI model.
- **BowAccuracyConfig.java** — Defines the maximum shots per session and bounded in-memory history size.
- **BowShotOutcome.java / BowShot.java** — Represents each manually recorded hit or miss and its timestamp.
- **BowAccuracySession.java** — Tracks one practice session, supports undo and clear, and prevents recording after completion.
- **BowAccuracySummary.java / BowAccuracyStats.java** — Calculates shot totals, hit percentage, best consecutive-hit streak, and session duration.
- **BowAccuracySnapshot.java** — Exposes an immutable UI state snapshot.
- **BowAccuracyHistory.java** — Keeps a bounded list of completed session summaries in memory.
- **BowAccuracyService.java** — Coordinates session lifecycle, shot recording, summaries, and history.
- **BowAccuracyFormatter.java / BowAccuracyValidator.java** — Formats accuracy and duration values and validates configuration limits.
- **BowShotRecorder.java** — Defines a future integration boundary for verified Minecraft bow-hit events; it is not connected to Forge.
- **BowAccuracyGuiModel.java / BowAccuracyGui.java** — Supplies display values and an initial Minecraft 1.8.9 screen with manual hit/miss, undo, clear, and finish controls.

**Current status:** Manual hit/miss recording, session statistics, bounded in-memory history, and the initial GUI are present in source. The original idea placeholder has been replaced by this standalone prototype.

**Still missing / not verified:** Automatic bow-shot and hit detection, a verified Minecraft/Forge event adapter, module/menu registration, persistent history, compilation, and in-game testing. The prototype does not infer a hit or miss from projectile behavior. No Supabase, AlphaClient Core, `development`, Alpha Launcher, or rank/permission integration is included.


## Rod Cooldown

Folder: `src/main/java/com/alpharip/staffmod/Prototypes/RodCooldown/`.

- **RodCooldown.java** — Standalone entry point that owns the cooldown configuration, tracker, GUI model, and GUI factory. The host must call `onRodCast(context)` after a successful local-player rod cast.
- **RodCooldownConfig.java** — Holds the cooldown duration (250–60,000 ms), HUD visibility, millisecond display preference, and history limit (1–250 entries).
- **RodCooldownState.java** — Defines the READY and COOLING_DOWN states.
- **RodCooldownTimer.java** — Tracks the start/end timestamps, calculates remaining time, and clears an expired timer when queried.
- **RodCooldownTracker.java** — Starts and resets the timer, validates cast context, counts recorded casts, and maintains the recent cast history.
- **RodCooldownSnapshot.java** — Exposes the current state, remaining and total duration, cast count, and normalized progress.
- **RodCooldownHistory.java / RodCooldownHistoryEntry.java** — Keep a bounded, newest-first in-memory list of cast contexts, timestamps, and configured durations.
- **RodClock.java / SystemRodClock.java** — Provide an injectable clock boundary and a system-clock implementation.
- **RodCooldownFormatter.java** — Formats remaining time and READY/cooling-down status text.
- **RodCooldownHudPosition.java** — Holds non-negative HUD coordinates, initially at (8, 8).
- **RodCooldownHudModel.java** — Prepares HUD visibility, position, status text, and ready/cooling-down colors; it does not draw the overlay.
- **RodCooldownGuiModel.java** — Supplies cooldown snapshots, history size/latest context, configured duration, and the HUD model to the screen.
- **RodCooldownGui.java** — Provides the initial Minecraft 1.8.9 demonstration screen with simulated cast, reset, and HUD-toggle controls.
- **RodCastInputSource.java** — Defines the future successful-rod-cast callback boundary; no Forge item-use listener is registered.

**Current status:** The standalone cooldown calculation, configurable duration, cast counter, bounded in-memory history, status formatting, HUD presentation model, and demonstration GUI are present in source. The GUI's simulated cast records demo data only.

**Still missing / not verified:** Automatic fishing-rod use detection, Forge event registration, actual HUD rendering, user-adjustable HUD positioning through the GUI, disk persistence, module/menu registration, compilation, and Minecraft 1.8.9 runtime testing. No Supabase, AlphaClient Core, `development`, Alpha Launcher, or rank/permission integration is included.


## Recently Completed Standalone Prototypes

The following eleven prototypes were created in `Prototypes/` from the corresponding StaffOps ideas. Their original idea placeholders were removed after the prototypes were created. These are source-presence and scope notes, not a claim that the features are integrated, compiled, or runtime-tested.

### ReactionTimeTest

- **Present:** randomized reaction signal, false-start handling, configurable trial session, mean/median/best statistics, in-memory session history, CSV text export, and an initial Minecraft 1.8.9 GUI.
- **Not connected / not verified:** gameplay or menu registration, persistent history, build compilation, and in-game behavior.
- **Backend:** local/in-memory; no Supabase or network dependency.

### AlphaDailyChallenges

- **Present:** daily challenge selection, three challenge slots, categories, difficulty, progress/completion states, in-memory history and statistics, and an initial Minecraft 1.8.9 demonstration GUI.
- **Not connected / not verified:** actual gameplay-event progress tracking, persistent history, menu registration, build compilation, and in-game behavior. The GUI's progress controls are demonstration controls.
- **Backend:** local/in-memory; no Supabase or network dependency.

### BowAccuracyTracker

- **Present:** manual hit/miss recording, accuracy and shot statistics, best consecutive-hit streak, session summaries, bounded in-memory history, undo/clear/finish controls, and an initial Minecraft 1.8.9 GUI.
- **Not connected / not verified:** automatic bow-shot/hit event integration, persistent history, menu registration, build compilation, and in-game behavior. The recorder is an integration boundary, not a registered Forge listener.
- **Backend:** local/in-memory; no Supabase or network dependency.

### EnemyPearlThrownAlert

- **Present:** configurable alert settings, friend filtering, per-player cooldowns, recent throw history, notification construction, a simple approximate trajectory estimate, and an initial demonstration GUI.
- **Not connected / not verified:** automatic pearl-throw event detection, Forge listener registration, accurate landing physics, persistent history, menu registration, build compilation, and in-game behavior. The event source is an integration interface.
- **Backend:** local/in-memory; no Supabase or network dependency.

### AssistTracker

- **Present:** damage contribution aggregation, configurable contribution window and minimum damage, final-killer exclusion, assist results/statistics, bounded in-memory history, and an initial demonstration GUI.
- **Not connected / not verified:** live combat event registration, server-authoritative validation, team/faction logic, persistent history, menu registration, build compilation, and in-game behavior. The event source is an integration interface and the GUI uses demo events.
- **Backend:** local/in-memory; no Supabase or network dependency.

### DamageNumbers

- **Present:** normal, critical, healing, and blocked-damage event models; formatting, configurable colors/scale/animation/fade, render-entry preparation, bounded in-memory history, and an initial demonstration GUI.
- **Not connected / not verified:** automatic damage detection, actual world-space overlay rendering, live entity positions, persistent history, menu registration, build compilation, and in-game behavior. The overlay model prepares data but is not a renderer.
- **Backend:** local/in-memory; no Supabase or network dependency.

### RodCooldown

- **Present:** configurable cooldown duration, cast timer/state, cast counter, bounded in-memory cast history, status formatting, HUD presentation model, and an initial Minecraft 1.8.9 demonstration GUI.
- **Not connected / not verified:** automatic rod-use event detection, Forge listener registration, actual HUD drawing, persistent history, menu registration, build compilation, and in-game behavior. The cast input source is an integration interface.
- **Backend:** local/in-memory; no Supabase or network dependency.

### DamageStatisticsByWeapon

- **Present:** validated weapon damage event records, bounded in-memory history, per-weapon hit/critical/total/average/highest-hit aggregation, overall totals, damage-descending sorting, All and Critical-only filters, and a demonstration GUI with synthetic sword/bow events.
- **Not connected / not verified:** automatic weapon identification, live combat event capture, server-authoritative damage validation, persistent history, menu registration, build compilation, and in-game behavior. The GUI records synthetic demo events only.
- **Backend:** local/in-memory; no Supabase or network dependency.

### DataBoundaryViewer

- **Present:** a manually populated in-memory registry; immutable records and snapshots; validation; categories for feature type, storage, synchronization, sensitivity, retention, access scope, and evidence status; text search; structured filters; sorting; aggregate counts; and a Minecraft 1.8.9 demonstration GUI with synthetic example records.
- **Evidence handling:** all bundled records are explicitly marked illustrative. The viewer does not claim that they represent actual AlphaClient storage or network behavior. Records can be marked verified, declared, illustrative, or unknown.
- **Not connected / not verified:** automatic source-code scanning, runtime storage inspection, network observation, persistent storage, live feature declarations, Forge event registration, StaffMods menu registration, build compilation, and in-game behavior.
- **Backend:** local/in-memory only; no Supabase, network calls, or server integration.

### EnchantGlintTuner

- **Present:** enable/disable state, seven color presets, custom RGB color support through the service API, intensity and speed controls, Static/Diagonal/Pulse/Wave animation modes, style resolution, bounded in-memory settings history, and an initial Minecraft 1.8.9 GUI.
- **Not connected / not verified:** actual enchantment-glint render-pass replacement, custom-color sliders in the GUI, Diagonal/Wave animation rendering, persistent settings, menu registration, build compilation, and in-game behavior. The render adapter is an integration contract, not a registered render hook.
- **Backend:** local/in-memory; no Supabase or network dependency.

### RootCauseReview

- **Present:** validated incident creation, severity and status models, direct/underlying cause classification, impact notes, per-incident timeline, corrective and preventive plans, action items with owner/status, summary counts, bounded in-memory activity history, post-mortem text export, and an initial Minecraft 1.8.9 demonstration GUI.
- **Not connected / not verified:** full incident editing and action-management GUI workflows, real staff incident sources, Staff Dashboard/menu registration, production permission enforcement, local file persistence, build compilation, and in-game behavior. The GUI creates a synthetic demo incident only.
- **Backend:** local/in-memory; no Supabase or network dependency.

---

## Complete Prototype Java File Inventory

Snapshot: branch `mod-ideas`, read from the Git tree at the time this section was generated.

- **133 top-level prototype folders** under `src/main/java/com/alpharip/staffmod/Prototypes/`.
- **2,010 Java source files** across those folders (including nested Java files).
- **2,109 total tracked files** under `Prototypes/` (Java and non-Java files).
- The inventory below lists source paths exactly as present in the branch. A listed file proves source presence only; it does not prove compilation, registration, integration, or runtime correctness.
- Nested files are shown relative to their top-level prototype folder. Non-Java documentation and placeholder files are not included in the Java file lists.

### `AccessibilityTheme/`

- `AccessibilityThemeGui.java`
- `AccessibilityThemeSettings.java`

### `AccessReviewReminder/`

- `AccessReviewEntry.java`
- `AccessReviewReminder.java`
- `AccessReviewReminderGui.java`
- `AccessReviewStorage.java`

### `account/`

- `AccountLink.java`
- `AccountLinking.java`
- `AccountLinkingGui.java`
- `AccountLinkingService.java`
- `AccountLinkingSettings.java`
- `AccountLinkRegistry.java`
- `AccountLinkStatus.java`
- `AccountLinkValidator.java`

### `achievements/`

- `AchievementChecklist.java`
- `AchievementChecklistGui.java`
- `AchievementChecklistSearch.java`
- `AchievementChecklistSettings.java`
- `AchievementEntry.java`
- `AchievementWall.java`
- `AchievementWallEntry.java`
- `AchievementWallGui.java`
- `AchievementWallService.java`
- `AchievementWallSettings.java`
- `AchievementWallSnapshot.java`
- `AchievementWallSort.java`
- `suffix/AchievementSuffixEntry.java`
- `suffix/AchievementSuffixGui.java`
- `suffix/AchievementSuffixRegistry.java`
- `suffix/AchievementSuffixService.java`
- `suffix/AchievementSuffixSettings.java`

### `ActingRankAssignment/`

- `ActingRankAssignment.java`
- `ActingRankAssignmentGui.java`
- `ActingRankEntry.java`
- `ActingRankRegistry.java`
- `ActingRankService.java`
- `ActingRankSettings.java`
- `ActingRankStatus.java`
- `ActingRankValidator.java`

### `ActiveDeviceListGlobalSignOut/`

- `ActiveDeviceListGlobalSignOut.java`
- `ActiveDeviceListGlobalSignOutGui.java`
- `ActiveDeviceRegistry.java`
- `ActiveDeviceService.java`
- `ActiveDeviceSession.java`
- `ActiveDeviceSettings.java`
- `ActiveDeviceSignOutResult.java`
- `ActiveDeviceStatus.java`
- `ActiveDeviceValidator.java`

### `AdjustableRainAndSnowSpeed/`

- `AdjustableRainAndSnowSpeed.java`
- `AdjustableRainAndSnowSpeedGui.java`
- `WeatherSpeedController.java`
- `WeatherSpeedSettings.java`
- `WeatherSpeedSnapshot.java`
- `WeatherType.java`

### `AdjustableStarDensity/`

- `AdjustableStarDensity.java`
- `AdjustableStarDensityGui.java`
- `StarDensityController.java`
- `StarDensitySettings.java`
- `StarDensitySnapshot.java`
- `StarDensityStyle.java`

### `AdjustThirdPerson/`

- `AdjustableThirdPersonCameraDistance.java`
- `ThirdPersonOptionsGui.java`
- `ThirdPersonOptionsHooks.java`

### `Adventure Diary/`

- `AdventureDiaryBook.java`
- `AdventureDiaryEntry.java`
- `AdventureDiaryEvent.java`
- `DramaticDiaryNarrator.java`

### `AfkCamera/`

- `AfkActivityTracker.java`
- `AfkCamera.java`
- `AfkCameraController.java`
- `AfkCameraGui.java`
- `AfkCameraSettings.java`
- `AfkCameraSnapshot.java`
- `AfkCameraStyle.java`

### `Aim Pattern Library/`

- `AimPattern.java`
- `AimPatternCategory.java`
- `AimPatternLibrary.java`
- `AimPatternLibraryGui.java`
- `AimPatternRegistry.java`
- `AimPatternService.java`
- `AimPatternSettings.java`
- `AimPatternStats.java`
- `AimPatternValidator.java`

### `AimAnalyzer/`

- `AimAnalysisResult.java`
- `AimAnalysisSettings.java`
- `AimAnomaly.java`
- `AimAnomalyType.java`
- `AimAnalyzer.java`
- `AimAnalyzerService.java`
- `AimClock.java`
- `AimEvent.java`
- `AimEventType.java`
- `AimFilter.java`
- `AimFormatter.java`
- `AimQuery.java`
- `AimRepository.java`
- `AimRotationDelta.java`
- `AimSample.java`
- `AimSampleResult.java`
- `AimStatistics.java`
- `AimSummary.java`
- `AimTrend.java`
- `AimValidator.java`
- `AimWindow.java`
- `InMemoryAimRepository.java`
- `SystemAimClock.java`

### `AimChangeAnalyzer/`

- `AimChangeAnalysisResult.java`
- `AimChangeAnomaly.java`
- `AimChangeAnalyzer.java`
- `AimChangeClassification.java`
- `AimChangeClock.java`
- `AimChangeDirection.java`
- `AimChangeEvent.java`
- `AimChangeEventType.java`
- `AimChangeFilter.java`
- `AimChangeFormatter.java`
- `AimChangeObservation.java`
- `AimChangeQuery.java`
- `AimChangeRepository.java`
- `AimChangeSample.java`
- `AimChangeSampleResult.java`
- `AimChangeService.java`
- `AimChangeSettings.java`
- `AimChangeStatistics.java`
- `AimChangeTrend.java`
- `AimChangeValidator.java`
- `AimChangeWindow.java`
- `InMemoryAimChangeRepository.java`
- `SystemAimChangeClock.java`

### `AimDecelerationAnalyzer/`

- `AimDecelerationAnalysisResult.java`
- `AimDecelerationAnomaly.java`
- `AimDecelerationAnalyzer.java`
- `AimDecelerationEvent.java`
- `AimDecelerationEventType.java`
- `AimDecelerationFormatter.java`
- `AimDecelerationService.java`
- `AimDecelerationSettings.java`
- `AimDecelerationStatistics.java`
- `AimDecelerationTrend.java`
- `AimDecelerationType.java`
- `AimDecelerationObservation.java`
- `AimVelocityClock.java`
- `AimVelocityFilter.java`
- `AimVelocityQuery.java`
- `AimVelocityRepository.java`
- `AimVelocitySample.java`
- `AimVelocitySampleResult.java`
- `AimVelocityValidator.java`
- `AimVelocityWindow.java`
- `InMemoryAimVelocityRepository.java`
- `SystemAimVelocityClock.java`

### `AirHud/`

- `AirHud.java`
- `AirHudEventHandler.java`
- `AirHudGui.java`
- `AirHudRenderer.java`
- `AirHudSettings.java`
- `AirHudStorage.java`
- `MinecraftForgeBridge.java`

### `AlphaClans/`

- `AlphaClans.java`
- `Clan.java`
- `ClanChatMessage.java`
- `ClanCommand.java`
- `ClanCommandHandler.java`
- `ClanCommandParser.java`
- `ClanInvite.java`
- `ClanMember.java`
- `ClanPermission.java`
- `ClanPlayerDirectory.java`
- `ClanRepository.java`
- `ClanResult.java`
- `ClanRole.java`
- `ClanScreenModel.java`
- `ClanService.java`
- `FileClanRepository.java`

### `AlphaCoinsSystem/`

- `AlphaCoinsAccountService.java`
- `AlphaCoinsBalanceProvider.java`
- `AlphaCoinsPaymentReceipt.java`
- `AlphaCoinsPaymentRequest.java`
- `AlphaCoinsPaymentResult.java`
- `AlphaCoinsPaymentService.java`
- `AlphaCoinsPaymentStatus.java`
- `AlphaCoinsSessionProvider.java`
- `AlphaCoinsSystem.java`
- `AlphaCoinsTransaction.java`
- `AlphaCoinsWalletSnapshot.java`
- `InMemoryAlphaCoinsBalanceProvider.java`

### `AlphaCrashReporter/`

- `AlphaCrashReporter.java`
- `CrashAnalysisResult.java`
- `CrashAnalyzer.java`
- `CrashCaptureException.java`
- `CrashCategory.java`
- `CrashClassifier.java`
- `CrashDetector.java`
- `CrashEnvironment.java`
- `CrashEventListener.java`
- `CrashExportService.java`
- `CrashFingerprint.java`
- `CrashFixCatalog.java`
- `CrashHistoryFilter.java`
- `CrashModuleInfo.java`
- `CrashPattern.java`
- `CrashPatternGrouper.java`
- `CrashPrivacyFilter.java`
- `CrashReport.java`
- `CrashReportBuilder.java`
- `CrashReportCodec.java`
- `CrashReportDetailsScreen.java`
- `CrashReporterBootstrap.java`
- `CrashReporterConfig.java`
- `CrashReporterController.java`
- `CrashReporterScreen.java`
- `CrashReportManager.java`
- `CrashReportRepository.java`
- `CrashReportStatus.java`
- `CrashSeverity.java`
- `CrashSource.java`
- `FileCrashReportRepository.java`
- `SuggestedFix.java`
- `UncaughtExceptionHandlerAdapter.java`

### `AlphaDailyChallenges/`

- `AlphaDailyChallengesPrototype.java`
- `DailyChallenge.java`
- `DailyChallengeCatalog.java`
- `DailyChallengeCategory.java`
- `DailyChallengeClock.java`
- `DailyChallengeDay.java`
- `DailyChallengeDifficulty.java`
- `DailyChallengeFormatter.java`
- `DailyChallengeGenerator.java`
- `DailyChallengeGuiModel.java`
- `DailyChallengeHistory.java`
- `DailyChallengeProgress.java`
- `DailyChallengeService.java`
- `DailyChallengesGui.java`
- `DailyChallengeSnapshot.java`
- `DailyChallengeStatistics.java`
- `DailyChallengeStatus.java`
- `DailyChallengeValidator.java`

### `AlphaLevelSystem/`

- `AccountLevelProfile.java`
- `AlphaLevelCommandTerminal.java`
- `AlphaLevelGui.java`
- `AlphaLevelSystem.java`
- `AlphaPermsLevelRewardHandler.java`
- `AlphaPermsRewardProvider.java`
- `ConfiguredLevelCurve.java`
- `FileBackedLevelRewardStore.java`
- `FileBackedXpLedger.java`
- `InMemoryLevelRewardStore.java`
- `InMemoryXpLedger.java`
- `LevelCatalog.java`
- `LevelCurve.java`
- `LevelProgressionService.java`
- `LevelRewardAdminBackend.java`
- `LevelRewardDefinition.java`
- `LevelRewardHandler.java`
- `LevelRewardService.java`
- `LevelRewardStore.java`
- `LevelSnapshot.java`
- `LocalAlphaLevelStorage.java`
- `LocalJsonFile.java`
- `PlaytimeXpConfig.java`
- `PlaytimeXpTracker.java`
- `XpAward.java`
- `XpLedger.java`
- `XpSource.java`

### `Analystics/`

- `Combo Analysis/ComboAnalysisAfterFight.java`
- `Combo Analysis/ComboConfig.java`
- `Combo Analysis/ComboResult.java`
- `Combo Analysis/ComboSession.java`
- `Combo Analysis/ComboStats.java`
- `Target/TargetSwitchAnalyzer.java`
- `Target/TargetSwitchConfig.java`
- `Target/TargetSwitchResult.java`
- `Target/TargetSwitchSession.java`
- `Target/TargetSwitchStats.java`

### `animalbreedingcooldowntimer/`

- `AnimalBreedingCooldownTimer.java`
- `AnimalBreedingEntry.java`
- `AnimalBreedingEventHandler.java`
- `AnimalBreedingGui.java`
- `AnimalBreedingHud.java`
- `AnimalBreedingSettings.java`
- `AnimalBreedingStorage.java`
- `AnimalBreedingTracker.java`

### `AppealHeadsUpAlert/`

- `AppealAlert.java`
- `AppealAlertAccessPolicy.java`
- `AppealAlertClock.java`
- `AppealAlertEvent.java`
- `AppealAlertEventType.java`
- `AppealAlertFilter.java`
- `AppealAlertFormatter.java`
- `AppealAlertHistory.java`
- `AppealAlertPriority.java`
- `AppealAlertQuery.java`
- `AppealAlertRepository.java`
- `AppealAlertResult.java`
- `AppealAlertService.java`
- `AppealAlertSettings.java`
- `AppealAlertStatus.java`
- `AppealAlertSummary.java`
- `AppealAlertValidator.java`
- `AppealHeadsUpAlert.java`
- `InMemoryAppealAlertRepository.java`
- `SystemAppealAlertClock.java`

### `AppealReopen/`

- `AppealReopen.java`
- `AppealReopenRequest.java`
- `AppealReopenCase.java`
- `AppealReopenStatus.java`
- `AppealReopenDecision.java`
- `AppealReopenResult.java`
- `AppealReopenEventType.java`
- `AppealReopenEvent.java`
- `AppealReopenHistory.java`
- `AppealReopenSettings.java`
- `AppealReopenValidator.java`
- `AppealReopenAccessPolicy.java`
- `AppealReopenRepository.java`
- `InMemoryAppealReopenRepository.java`
- `AppealReopenClock.java`
- `SystemAppealReopenClock.java`
- `AppealReopenQuery.java`
- `AppealReopenSearchService.java`
- `AppealReopenSummary.java`
- `AppealReopenService.java`
- `AppealReopenFormatter.java`

### `AppealReviewWorkspace/`

- `AppealCase.java`
- `AppealDecisionRecord.java`
- `AppealDecisionType.java`
- `AppealEscalationRecord.java`
- `AppealEvidence.java`
- `AppealReopenRequest.java`
- `AppealReviewAccess.java`
- `AppealReviewBoard.java`
- `AppealReviewController.java`
- `AppealReviewerAssignment.java`
- `AppealReviewFilter.java`
- `AppealReviewNote.java`
- `AppealReviewService.java`
- `AppealReviewSort.java`
- `AppealReviewStorage.java`
- `AppealReviewSummary.java`
- `AppealReviewWorkspaceGui.java`
- `AppealStatus.java`

### `armorbreakwarning/`

- `ArmorBreakWarning.java`
- `ArmorBreakWarningEventHandler.java`
- `ArmorBreakWarningGui.java`
- `ArmorBreakWarningRenderer.java`
- `ArmorBreakWarningSettings.java`
- `ArmorBreakWarningStorage.java`

### `ArrowCounter/`

- `ArrowCounter.java`
- `ArrowCounterEventHandler.java`
- `ArrowCounterGui.java`
- `ArrowCounterRenderer.java`
- `ArrowCounterScanner.java`
- `ArrowCounterSettings.java`
- `ArrowCounterStorage.java`

### `AssistTracker/`

- `AssistAward.java`
- `AssistConfig.java`
- `AssistEventSource.java`
- `AssistFormatter.java`
- `AssistGuiModel.java`
- `AssistHistory.java`
- `AssistLedger.java`
- `AssistPlayerStats.java`
- `AssistRecord.java`
- `AssistResult.java`
- `AssistService.java`
- `AssistSession.java`
- `AssistSnapshot.java`
- `AssistStats.java`
- `AssistTracker.java`
- `AssistTrackerGui.java`
- `AssistValidator.java`
- `DamageContribution.java`
- `DamageEvent.java`

### `AuditFindingsBoard/`

- `AuditFinding.java`
- `AuditFindingAction.java`
- `AuditFindingAssignment.java`
- `AuditFindingCategory.java`
- `AuditFindingEvidenceReference.java`
- `AuditFindingHistoryEntry.java`
- `AuditFindingNote.java`
- `AuditFindingResolution.java`
- `AuditFindingsAccess.java`
- `AuditFindingsBoard.java`
- `AuditFindingsController.java`
- `AuditFindingSeverity.java`
- `AuditFindingsExport.java`
- `AuditFindingsFilter.java`
- `AuditFindingsGui.java`
- `AuditFindingsRegistry.java`
- `AuditFindingsService.java`
- `AuditFindingsSort.java`
- `AuditFindingsStorage.java`
- `AuditFindingsSummary.java`
- `AuditFindingStatus.java`
- `AuditFindingsValidator.java`

### `AttackIndicator/`

- `AttackIndicatorCalculator.java`
- `AttackIndicatorClock.java`
- `AttackIndicatorColor.java`
- `AttackIndicatorFormatter.java`
- `AttackIndicatorHistory.java`
- `AttackIndicatorHudModel.java`
- `AttackIndicatorMod.java`
- `AttackIndicatorRenderAdapter.java`
- `AttackIndicatorResult.java`
- `AttackIndicatorService.java`
- `AttackIndicatorSettings.java`
- `AttackIndicatorSnapshot.java`
- `AttackIndicatorValidator.java`
- `AttackIndicatorVisibilityPolicy.java`
- `SystemAttackIndicatorClock.java`

### `AutoLoadingServerProfiles/`

- `matching/ServerAddressNormalizer.java`
- `matching/ServerProfileMatcher.java`
- `model/ServerProfileBinding.java`
- `model/ServerProfileMatch.java`
- `registry/ServerProfileRegistry.java`
- `runtime/ServerProfileActivationPort.java`
- `runtime/ServerProfileAutoLoadController.java`
- `runtime/ServerProfileAutoLoadResult.java`
- `storage/PropertiesServerProfileStore.java`
- `storage/ServerProfileStore.java`

### `autosave/`

- `AutoSave.java`
- `AutoSaveEventHandler.java`
- `AutoSaveFormatter.java`
- `AutoSaveGui.java`
- `AutoSaveHud.java`
- `AutoSaveSettings.java`
- `AutoSaveState.java`
- `AutoSaveStorage.java`

### `Badges/`

- `Anniversary/AnniversaryBadgeCalculator.java`
- `Anniversary/AnniversaryBadgeGui.java`
- `Anniversary/AnniversaryBadgeSettings.java`
- `Anniversary/AnniversaryBadgeStatus.java`
- `Anniversary/AnniversaryBadgeTier.java`
- `Anniversary/Birthday/BirthdayCelebrationGui.java`
- `Anniversary/Birthday/BirthdayCelebrationService.java`
- `Anniversary/Birthday/BirthdayCelebrationSettings.java`
- `Anniversary/Birthday/BirthdayConfettiParticle.java`
- `Anniversary/Birthday/BirthdayConfettiParticleSink.java`
- `Playtime/PlaytimeBadgeCalculator.java`
- `Playtime/PlaytimeBadgeGui.java`
- `Playtime/PlaytimeBadgeService.java`
- `Playtime/PlaytimeBadgeStatus.java`
- `Playtime/PlaytimeBadgeTier.java`

### `basestorageledger/`

- `BaseStorageLedger.java`
- `BaseStorageLedgerGui.java`
- `StorageLedgerIndex.java`
- `StorageLedgerItem.java`
- `StorageLowAlert.java`

### `Bestiary/`

- `Bestiary.java`
- `BestiaryBook.java`
- `BestiaryEntry.java`
- `BestiaryKillEventHandler.java`
- `BestiaryTracker.java`

### `BiomeHud/`

- `BiomeHud.java`
- `BiomeHudEventHandler.java`
- `BiomeHudGui.java`
- `BiomeHudRenderer.java`
- `BiomeHudSettings.java`
- `BiomeHudStorage.java`

### `Block Break Ring/`

- `BlockBreakProgressRing.java`
- `BlockBreakRingAnimation.java`
- `BlockBreakRingConfig.java`
- `BlockBreakRingEventHandler.java`
- `BlockBreakRingGui.java`
- `BlockBreakRingRenderer.java`
- `BlockBreakRingSnapshot.java`

### `BlockGuide/`

- `BlockGuide.java`
- `BlockGuideDataProvider.java`
- `BlockGuideDrop.java`
- `BlockGuideDropResolver.java`
- `BlockGuideEventHandler.java`
- `BlockGuideFormatter.java`
- `BlockGuideGui.java`
- `BlockGuideOverlayHook.java`
- `BlockGuideRenderer.java`
- `BlockGuideSettings.java`
- `BlockGuideSnapshot.java`
- `BlockGuideStorage.java`

### `BowAccuracyTracker/`

- `BowAccuracyConfig.java`
- `BowAccuracyFormatter.java`
- `BowAccuracyGui.java`
- `BowAccuracyGuiModel.java`
- `BowAccuracyHistory.java`
- `BowAccuracyService.java`
- `BowAccuracySession.java`
- `BowAccuracySnapshot.java`
- `BowAccuracyStats.java`
- `BowAccuracySummary.java`
- `BowAccuracyTracker.java`
- `BowAccuracyValidator.java`
- `BowShot.java`
- `BowShotOutcome.java`
- `BowShotRecorder.java`

### `BuilderGridAndRulerOverlay/`

- `BuilderGridAnchor.java`
- `BuilderGridAndRulerOverlay.java`
- `BuilderGridCalculator.java`
- `BuilderGridEventHandler.java`
- `BuilderGridGui.java`
- `BuilderGridRenderer.java`
- `BuilderGridRulerHudRenderer.java`
- `BuilderGridSettings.java`
- `BuilderGridSnapshot.java`
- `BuilderGridStorage.java`

### `BuildSymmetryGuides/`

- `BlockCoordinates.java`
- `BuildSymmetryGuideConfig.java`
- `BuildSymmetryGuides.java`
- `BuildSymmetryGuidesEventHandler.java`
- `BuildSymmetryGuidesGui.java`
- `BuildSymmetryGuidesRenderer.java`
- `BuildSymmetryGuideStorage.java`
- `SymmetryAxis.java`
- `SymmetryCalculator.java`
- `SymmetryGuideColor.java`
- `SymmetryGuidePoint.java`
- `SymmetryGuideSnapshot.java`

### `cases/`

- `appealconflictdetector/AppealCase.java`
- `appealconflictdetector/AppealConflictDetector.java`
- `appealconflictdetector/AppealConflictDetectorGui.java`
- `appealconflictdetector/AppealConflictFinding.java`
- `appealconflictdetector/AppealConflictFormatter.java`
- `appealconflictdetector/AppealConflictPolicy.java`
- `appealconflictdetector/AppealConflictRegistry.java`
- `appealconflictdetector/AppealConflictReport.java`
- `appealconflictdetector/AppealConflictRule.java`
- `appealconflictdetector/AppealConflictService.java`
- `appealconflictdetector/AppealInvolvement.java`
- `appealconflictdetector/AppealInvolvementType.java`
- `blindcasereview/BlindCase.java`
- `blindcasereview/BlindCaseAnonymizer.java`
- `blindcasereview/BlindCaseEvidence.java`
- `blindcasereview/BlindCaseReviewFormatter.java`
- `blindcasereview/BlindCaseReviewGui.java`
- `blindcasereview/BlindCaseReviewService.java`
- `blindcasereview/BlindCaseView.java`
- `blindcasereview/BlindReviewDecision.java`
- `blindcasereview/BlindReviewOutcome.java`
- `blindcasereview/BlindReviewSession.java`
- `caseescalationtimer/CaseEscalationTimer.java`
- `caseescalationtimer/CaseEscalationTimerGui.java`
- `caseescalationtimer/EscalationCase.java`
- `caseescalationtimer/EscalationCaseState.java`
- `caseescalationtimer/EscalationDeadline.java`
- `caseescalationtimer/EscalationFormatter.java`
- `caseescalationtimer/EscalationNotification.java`
- `caseescalationtimer/EscalationNotificationManager.java`
- `caseescalationtimer/EscalationNotificationType.java`
- `caseescalationtimer/EscalationPolicy.java`
- `caseescalationtimer/EscalationStatus.java`
- `caseescalationtimer/EscalationStorage.java`
- `caseescalationtimer/EscalationTracker.java`
- `CaseRedactionTool/CaseRedactionTool.java`
- `CaseRedactionTool/CaseRedactionToolGui.java`
- `CaseRedactionTool/RedactionDocument.java`
- `CaseRedactionTool/RedactionEntry.java`
- `CaseRedactionTool/RedactionService.java`
- `CaseRedactionTool/RedactionStorage.java`
- `DetectionCaseAutoLinker/DetectionCaseAutoLinker.java`
- `DetectionCaseAutoLinker/DetectionCaseAutoLinkerGui.java`
- `DetectionCaseAutoLinker/DetectionLink.java`
- `DetectionCaseAutoLinker/DetectionLinkService.java`
- `DetectionCaseAutoLinker/DetectionLinkStorage.java`
- `DetectionCaseAutoLinker/DetectionRecord.java`
- `EvidenceCaseLinker/EvidenceCaseLinker.java`
- `EvidenceCaseLinker/EvidenceCaseLinkerGui.java`
- `EvidenceCaseLinker/EvidenceLink.java`
- `EvidenceCaseLinker/EvidenceLinkService.java`
- `EvidenceCaseLinker/EvidenceLinkStorage.java`
- `ideas/management/CaseAgeHighlighter.java`
- `ideas/management/CaseMergeApproval.java`
- `ideas/management/CaseMilestoneBoard.java`
- `ideas/management/CaseOwnershipTransfer.java`
- `ideas/management/CasePriority.java`
- `ideas/management/CasePriorityOverride.java`
- `ideas/management/CaseSeverityRating.java`
- `ideas/management/CaseSlaMonitor.java`
- `ideas/management/CaseStatus.java`
- `ideas/management/CaseTags.java`
- `ideas/management/CaseTimeline.java`
- `ideas/management/ExecutiveCaseFlag.java`
- `ideas/management/OverdueCaseAlert.java`
- `ideas/management/SensitiveCaseFlag.java`
- `ideas/management/StaleCaseSweeper.java`
- `ideas/permissions/StaffCasePermissions.java`
- `ideas/review/CaseDocumentationScore.java`
- `ideas/review/CaseQualitySampler.java`
- `ideas/review/GuidedCaseWalkthrough.java`
- `ideas/review/PracticeCaseSimulator.java`
- `ideas/review/RejectedCaseReview.java`
- `ideas/review/SeniorCaseChecklist.java`
- `ideas/review/SeniorCaseCommandCenter.java`
- `ideas/review/SeniorCaseLock.java`
- `ideas/review/SeniorCaseNotes.java`
- `ideas/review/SeniorCaseQueue.java`
- `ideas/review/StaffCaseLock.java`
- `ideas/review/StaffConductCase.java`
- `InvestigationCaseExport/InvestigationCaseExport.java`
- `InvestigationCaseExport/InvestigationCaseExportGui.java`
- `InvestigationCaseImport/InvestigationCaseImport.java`
- `InvestigationCaseImport/InvestigationCaseImportGui.java`
- `InvestigationCaseManager/InvestigationCaseManager.java`
- `InvestigationCaseManager/InvestigationCaseManagerGui.java`
- `InvestigationCaseManager/InvestigationCases.java`
- `InvestigationCaseManager/InvestigationCaseStorage.java`

### `ChestItemTotal/`

- `ChestItemTotal.java`
- `ChestItemTotalEntry.java`
- `ChestItemTotalEventHandler.java`
- `ChestItemTotalGui.java`
- `ChestItemTotalRenderer.java`
- `ChestItemTotalScanner.java`
- `ChestItemTotalSettings.java`
- `ChestItemTotalSnapshot.java`
- `ChestItemTotalStorage.java`

### `ChunkBorders/`

- `ChunkBorders.java`
- `ChunkBordersEventHandler.java`
- `ChunkBordersGui.java`
- `ChunkBordersRenderer.java`
- `ChunkBordersSettings.java`
- `ChunkBordersSnapshot.java`
- `ChunkBordersStorage.java`
- `ChunkBorderStyle.java`

### `Clutch/`

- `ClutchHighlight.java`
- `ClutchHighlights.java`
- `ClutchHighlightsConfig.java`
- `ClutchHighlightType.java`

### `Combo/`

- `ComboBreakerConfig.java`
- `ComboBreakerCue.java`

### `Cooldowns/`

- `Cooldowns.java`
- `enderpearl/PearlCooldown.java`

### `CraftabilityTooltip/`

- `CraftabilityCalculator.java`
- `CraftabilityIngredient.java`
- `CraftabilityIngredientStatus.java`
- `CraftabilityInventoryScanner.java`
- `CraftabilityRecipe.java`
- `CraftabilityRecipeCatalog.java`
- `CraftabilityRecipeExtractor.java`
- `CraftabilityResult.java`
- `CraftabilitySettings.java`
- `CraftabilitySettingsStorage.java`
- `CraftabilityTooltip.java`
- `CraftabilityTooltipHandler.java`
- `CraftabilityTooltipKey.java`
- `CraftabilityTooltipRenderer.java`
- `TooltipIconRow.java`
- `TooltipRenderPlan.java`

### `Customization/`

- `AlphaThemeManager.java`
- `BasicColorFilters.java`
- `BlockOverlayCustomizer.java`
- `BlockPaletteColorGenerator.java`
- `ColorBlindAccessibilityMode.java`
- `ColorCodePreview.java`
- `ConfigProfiles.java`
- `CustomBlockOutlineColor.java`
- `CustomGuiScale.java`
- `CustomInventoryBackground.java`
- `CustomScoreboard.java`
- `CustomScoreboardStyling.java`
- `DynamicTheme.java`
- `EnchantGlintCustomization.java`
- `EnchantmentGlintSettings.java`
- `GildedLedgerTheme.java`
- `HotbarLoadoutPresets.java`
- `HotbarManager.java`
- `HudAlignmentGuidesAndSnapToGrid.java`
- `OneHandedKeyboardLayout.java`
- `PerPlayerChatColors.java`
- `PerScreenGuiScaling.java`
- `PvpHudEditor.java`
- `RarityBasedTooltipColors.java`
- `ReduceScreenShake.java`
- `SelectableHeartStyles.java`
- `SensitivityProfilesPerItem.java`
- `ServerProfiles.java`
- `ServerProfileSpecificKeybinds.java`
- `ShareableProfiles.java`
- `TransparentHotbar.java`
- `ViewBobbingCustomizer.java`
- `WaterColorBrightnessControls.java`

### `DamageNumbers/`

- `DamageNumber.java`
- `DamageNumberAnimation.java`
- `DamageNumberColor.java`
- `DamageNumberConfig.java`
- `DamageNumberEvent.java`
- `DamageNumberFormatter.java`
- `DamageNumberGuiModel.java`
- `DamageNumberHistory.java`
- `DamageNumberOverlayModel.java`
- `DamageNumberPosition.java`
- `DamageNumberRenderEntry.java`
- `DamageNumbers.java`
- `DamageNumberService.java`
- `DamageNumbersGui.java`
- `DamageNumberSnapshot.java`
- `DamageNumberType.java`
- `DamageNumberValidator.java`

### `DamageStatisticsByWeapon/`

- `DamageStatisticsByWeapon.java`
- `DamageStatisticsByWeaponGui.java`
- `WeaponDamageRecord.java`
- `WeaponDamageStats.java`
- `WeaponDamageSummary.java`
- `WeaponDamageTracker.java`

### `DataBoundaryViewer/`

- `DataAccessScope.java`
- `DataBoundaryCategory.java`
- `DataBoundaryDemoData.java`
- `DataBoundaryEntry.java`
- `DataBoundaryEntryBuilder.java`
- `DataBoundaryEvidence.java`
- `DataBoundaryFilter.java`
- `DataBoundaryFormatter.java`
- `DataBoundaryQuery.java`
- `DataBoundaryRegistry.java`
- `DataBoundarySnapshot.java`
- `DataBoundarySortOrder.java`
- `DataBoundarySummary.java`
- `DataBoundaryValidator.java`
- `DataBoundaryViewer.java`
- `DataBoundaryViewerGui.java`
- `DataRetentionPolicy.java`
- `DataSensitivity.java`
- `DataStorageType.java`
- `DataSyncDirection.java`

### `DateDisplayHud/`

- `DateDisplayHud.java`
- `DateDisplayConfig.java`
- `DateDisplayConfigBuilder.java`
- `DateDisplayFormat.java`
- `DateDisplayStyle.java`
- `DateDisplayPosition.java`
- `DateDisplayColor.java`
- `DateDisplayClock.java`
- `SystemDateDisplayClock.java`
- `DateDisplayFormatter.java`
- `DateDisplaySnapshot.java`
- `DateDisplayService.java`
- `DateDisplayValidator.java`
- `DateDisplayRenderLayout.java`
- `DateDisplayTextMetrics.java`
- `DateDisplayRenderAdapter.java`
- `DateDisplayHudEventHandler.java`
- `DateDisplayGuiModel.java`
- `DateDisplayPreview.java`
- `DateDisplaySettingsGui.java`

### `DateTimeHud/`

- `DateTimeHud.java`
- `DateTimeConfig.java`
- `DateTimeConfigBuilder.java`
- `DateTimeFormat.java`
- `DateTimePosition.java`
- `DateTimeColor.java`
- `DateTimeZoneMode.java`
- `DateTimeClock.java`
- `SystemDateTimeClock.java`
- `DateTimeFormatterService.java`
- `DateTimeDisplaySnapshot.java`
- `DateTimeDisplayService.java`
- `DateTimeConfigValidator.java`
- `DateTimeSettingsStore.java`
- `DateTimeRecordStore.java`
- `DateTimeRenderLayout.java`
- `DateTimeHudRenderer.java`
- `DateTimeHudEventHandler.java`
- `DateTimeSettingsGuiModel.java`
- `DateTimeSettingsGui.java`

### `EnchantGlintTuner/`

- `EnchantGlintRenderAdapter.java`
- `EnchantGlintTunerPrototype.java`
- `GlintAnimation.java`
- `GlintColor.java`
- `GlintColorMath.java`
- `GlintIntensity.java`
- `GlintPreset.java`
- `GlintPresetCatalog.java`
- `GlintRenderContext.java`
- `GlintRenderStyle.java`
- `GlintSettingsHistory.java`
- `GlintSettingsService.java`
- `GlintSettingsSnapshot.java`
- `GlintSettingsValidator.java`
- `GlintStyleResolver.java`
- `GlintTunerConfig.java`
- `GlintTunerGui.java`
- `GlintTunerGuiModel.java`

### `EnemyPearlThrownAlert/`

- `EnemyPearlThrownAlert.java`
- `EnemyPearlThrownAlertGui.java`
- `PearlAlertConfig.java`
- `PearlAlertCooldown.java`
- `PearlAlertFormatter.java`
- `PearlAlertGuiModel.java`
- `PearlAlertHistory.java`
- `PearlAlertNotification.java`
- `PearlAlertNotificationFactory.java`
- `PearlAlertService.java`
- `PearlAlertSnapshot.java`
- `PearlAlertValidator.java`
- `PearlLandingEstimate.java`
- `PearlLandingEstimator.java`
- `PearlThrowDetection.java`
- `PearlThrowEventSource.java`
- `PearlThrowRecord.java`

### `FishingBiteAlarm/`

- `FishingBiteAlarm.java`
- `FishingBiteAlarmEventHandler.java`
- `FishingBiteAlarmGui.java`
- `FishingBiteAlarmSettings.java`
- `FishingBiteAlarmStorage.java`
- `FishingBiteDetector.java`
- `FishingBiteNotifier.java`
- `FishingHookSample.java`

### `gui/`

- `AlphaModMenu.java`

### `hitbox/`

- `HitboxGeometry.java`
- `HitboxModule.java`
- `HitboxRenderer.java`
- `HitboxSettings.java`

### `IncidentPostMortemBoard/`

- `IncidentAction.java`
- `IncidentAssignment.java`
- `IncidentCategory.java`
- `IncidentImpact.java`
- `IncidentLesson.java`
- `IncidentPostMortemAccess.java`
- `IncidentPostMortemBoard.java`
- `IncidentPostMortemController.java`
- `IncidentPostMortemExport.java`
- `IncidentPostMortemFilter.java`
- `IncidentPostMortemGui.java`
- `IncidentPostMortemService.java`
- `IncidentPostMortemSort.java`
- `IncidentPostMortemStorage.java`
- `IncidentPostMortemSummary.java`
- `IncidentPostMortemValidator.java`
- `IncidentRecord.java`
- `IncidentRootCause.java`
- `IncidentSeverity.java`
- `IncidentStatus.java`
- `IncidentTimelineEntry.java`

### `Indicators/`

- `Bow/BowChargeCalculator.java`
- `Bow/BowChargeConfig.java`
- `Bow/BowChargeIndicator.java`
- `Bow/BowChargeSnapshot.java`
- `Knockback/KnockbackDirectionIndicator.java`
- `Knockback/KnockbackDirectionSnapshot.java`
- `Knockback/KnockbackIndicatorConfig.java`

### `Kitmap & HCF/`

- `Factions/ally/AllyFactionNotes.java`
- `Factions/ally/AllyFactionNotesModule.java`
- `Factions/ally/AllyFactionNotesScreen.java`
- `Factions/ally/AllyFactionNotesStore.java`

### `Lifetime Stats Book/`

- `LifetimeStat.java`
- `LifetimeStatsBook.java`
- `LifetimeStatsSnapshot.java`
- `LifetimeStatsTracker.java`

### `LootFeed/`

- `LootFeed.java`
- `LootFeedEntry.java`
- `LootFeedHud.java`
- `LootFeedTracker.java`

### `MinecraftWindowAlphaClient/`

- `AlphaClientJarVersionResolver.java`
- `LwjglWindowTitleTarget.java`
- `MinecraftWindowAlphaClient.java`
- `MinecraftWindowTitleController.java`
- `MinecraftWindowTitleFormatter.java`
- `MinecraftWindowTitleSettings.java`
- `MinecraftWindowTitleTarget.java`

### `OpponentProfiles/`

- `OpponentProfile.java`

### `Pet Memorial/`

- `PetDeathRecorder.java`
- `PetMemorialBook.java`
- `PetMemorialFormatter.java`
- `PetMemorialRecord.java`

### `playerhistory/`

- `PlayerHistory.java`
- `PlayerHistoryEntry.java`
- `PlayerHistoryEvent.java`
- `PlayerHistoryEventHandler.java`
- `PlayerHistoryFormatter.java`
- `PlayerHistoryGui.java`
- `PlayerHistoryStorage.java`
- `PlayerHistoryStore.java`
- `PlayerHistoryTracker.java`

### `Predictions/`

- `Armor/ArmorBreakPrediction.java`
- `Armor/ArmorBreakPredictionConfig.java`
- `Armor/ArmorBreakResult.java`
- `Armor/ArmorDurabilityTracker.java`
- `Armor/ArmorDurabilityWarningConfig.java`
- `Armor/ArmorDurabilityWarningMod.java`
- `Armor/ArmorDurabilityWarningPiece.java`
- `Armor/ArmorDurabilityWarningRenderer.java`
- `Armor/ArmorDurabilityWarningResult.java`
- `Armor/ArmorDurabilityWarningScanner.java`
- `Armor/ArmorSlot.java`
- `Enderpearl/EnderPearlLandingPrediction.java`
- `Enderpearl/EnderPearlPredictionConfig.java`
- `Enderpearl/EnderPearlPredictionResult.java`
- `Enderpearl/EnderPearlTrajectoryPredictor.java`
- `Enderpearl/EnderPearlVector.java`

### `punishmentcommandpreflight/`

- `PunishmentCommandDraft.java`
- `PunishmentCommandParser.java`
- `PunishmentCommandPreflight.java`
- `PunishmentCommandPreflightGui.java`
- `PunishmentCommandRule.java`

### `punishmentconflictdetector/`

- `PunishmentConflict.java`
- `PunishmentConflictDetector.java`
- `PunishmentConflictDetectorGui.java`
- `PunishmentRecord.java`
- `PunishmentType.java`

### `ReactionTimeTest/`

- `ReactionTimeConfig.java`
- `ReactionTimeCsvExporter.java`
- `ReactionTimeGuiModel.java`
- `ReactionTimePhase.java`
- `ReactionTimeRating.java`
- `ReactionTimeResult.java`
- `ReactionTimeService.java`
- `ReactionTimeSession.java`
- `ReactionTimeSnapshot.java`
- `ReactionTimeStats.java`
- `ReactionTimeTest.java`
- `ReactionTimeTestGui.java`
- `ReactionTimeTrial.java`
- `ReactionTimeValidator.java`

### `RootCauseReview/`

- `RootCauseReview.java`
- `RootCauseReviewGui.java`
- `IncidentReviewDraft.java`
- `IncidentRecord.java`
- `IncidentSeverity.java`
- `IncidentStatus.java`
- `IncidentRootCause.java`
- `IncidentActionStatus.java`
- `IncidentActionItem.java`
- `IncidentTimelineEntry.java`
- `IncidentReviewValidator.java`
- `IncidentReviewService.java`
- `IncidentReviewHistory.java`
- `IncidentReviewSnapshot.java`
- `IncidentPostMortemSummary.java`
- `IncidentPostMortemFormatter.java`
- `IncidentReviewGuiModel.java`

### `Remember Villagers/`

- `remembervillagertrade.java`
- `RememberVillagerTradesGui.java`
- `VillagerTradeCapture.java`
- `VillagerTradeEntry.java`
- `VillagerTradeEventHandler.java`
- `VillagerTradeRecord.java`
- `VillagerTradeRegistry.java`
- `VillagerTradeStorage.java`

### `rememberchestinventory/`

- `ChestItemSnapshot.java`
- `ChestMemoryEntry.java`
- `ChestMemoryManager.java`
- `ChestMemoryScanner.java`
- `ChestMemorySearch.java`
- `ChestMemoryStorage.java`
- `RememberChestInventory.java`
- `RememberChestInventoryGui.java`

### `resourcepackorganizer/`

- `ResourcePackEntry.java`
- `ResourcePackFileManager.java`
- `ResourcePackOrganizer.java`
- `ResourcePackOrganizerGui.java`

### `RiskMitigationBoard/`

- `RiskBoard.java`
- `RiskBoardAccess.java`
- `RiskBoardController.java`
- `RiskBoardExport.java`
- `RiskBoardFilter.java`
- `RiskBoardService.java`
- `RiskBoardSort.java`
- `RiskBoardStorage.java`
- `RiskBoardSummary.java`
- `RiskCategory.java`
- `RiskMitigationAction.java`
- `RiskMitigationBoardGui.java`
- `RiskNote.java`
- `RiskRecord.java`
- `RiskSeverity.java`
- `RiskStatus.java`

### `RodCooldown/`

- `RodCastInputSource.java`
- `RodClock.java`
- `RodCooldown.java`
- `RodCooldownConfig.java`
- `RodCooldownFormatter.java`
- `RodCooldownGui.java`
- `RodCooldownGuiModel.java`
- `RodCooldownHistory.java`
- `RodCooldownHistoryEntry.java`
- `RodCooldownHudModel.java`
- `RodCooldownHudPosition.java`
- `RodCooldownSnapshot.java`
- `RodCooldownState.java`
- `RodCooldownTimer.java`
- `RodCooldownTracker.java`
- `RodCooldownValidator.java`
- `SystemRodClock.java`

### `RuleReferenceOverlay/`

- `InMemoryRuleRepository.java`
- `RuleCategory.java`
- `RuleContext.java`
- `RuleEntry.java`
- `RuleMatch.java`
- `RuleMatcher.java`
- `RuleReferenceAccess.java`
- `RuleReferenceCache.java`
- `RuleReferenceConfig.java`
- `RuleReferenceController.java`
- `RuleReferenceOverlay.java`
- `RuleReferenceOverlayGui.java`
- `RuleReferenceResult.java`
- `RuleReferenceService.java`
- `RuleRepository.java`
- `RuleSearchQuery.java`
- `RuleSeverity.java`

### `SafeLogoutAdvisor/`

- `CombatTagSource.java`
- `CombatTagState.java`
- `CombatTagTracker.java`
- `DisconnectAction.java`
- `DisconnectDecision.java`
- `LogoutRisk.java`
- `LogoutRiskEvaluator.java`
- `LogoutRiskSnapshot.java`
- `LogoutRiskType.java`
- `NearbyEnemySource.java`
- `NearbyPlayer.java`
- `SafeLogoutAdvisor.java`
- `SafeLogoutAdvisorService.java`
- `SafeLogoutConfig.java`
- `SafeLogoutConfirmationGui.java`
- `SafeLogoutController.java`
- `SafeLogoutGuiHook.java`

### `SafePointPointer/`

- `InMemorySafePointRepository.java`
- `PlayerPosition.java`
- `PlayerPositionSource.java`
- `SafePoint.java`
- `SafePointConfig.java`
- `SafePointHudHook.java`
- `SafePointHudRenderer.java`
- `SafePointNavigation.java`
- `SafePointPointer.java`
- `SafePointPointerController.java`
- `SafePointPointerGui.java`
- `SafePointPointerService.java`
- `SafePointRepository.java`
- `SafePointSnapshot.java`
- `SafePointStorage.java`

### `screenshotcomparison/`

- `ScreenshotComparison.java`
- `ScreenshotComparisonComposer.java`
- `ScreenshotComparisonConfig.java`
- `ScreenshotComparisonImage.java`
- `ScreenshotComparisonImageLoader.java`
- `ScreenshotComparisonMode.java`
- `ScreenshotComparisonPair.java`
- `ScreenshotComparisonScreen.java`
- `ScreenshotComparisonTexture.java`
- `ScreenshotDifferenceAnalyzer.java`
- `ScreenshotDifferenceResult.java`

### `SearchableItems/`

- `SearchableItems.java`
- `SIConfig.java`
- `SIConfigStorage.java`
- `SIController.java`
- `SIFavoritesStore.java`
- `SIGuiRenderer.java`
- `SIGuiScreen.java`
- `SIItemCategoryService.java`
- `SIItemEntry.java`
- `SIItemGridLayout.java`
- `SIItemRegistry.java`
- `SIItemSearchQuery.java`
- `SIItemSearchService.java`
- `SIRecipe.java`
- `SIRecipeExtractor.java`
- `SIRecipeIndex.java`
- `SIRecipeIngredient.java`
- `SIRecipePanelRenderer.java`
- `SIRecipeType.java`
- `SIRecipeViewModel.java`

### `Singleplayer/`

- `EasyCraft/EasyCraft.java`
- `EasyCraft/EasyCraftCategory.java`
- `EasyCraft/EasyCraftCraftingAdapter.java`
- `EasyCraft/EasyCraftCraftingTableHook.java`
- `EasyCraft/EasyCraftFavorites.java`
- `EasyCraft/EasyCraftFavoriteStorage.java`
- `EasyCraft/EasyCraftGui.java`
- `EasyCraft/EasyCraftRecipe.java`
- `EasyCraft/EasyCraftRecipeCatalog.java`
- `EasyCraft/EasyCraftTableButton.java`

### `Sounds/`

- `Alert Sound/AlertSounds.java`
- `Alert Sound/AlertSoundsGui.java`

### `Staff Dashboard Expansion/`

- `Attendance/StaffAttendanceGui.java`
- `Attendance/StaffAttendanceManager.java`
- `Attendance/StaffAttendanceOverview.java`
- `Attendance/StaffAttendanceSession.java`
- `Availability/StaffAvailabilityBoard.java`
- `Availability/StaffAvailabilityEntry.java`
- `Availability/StaffAvailabilityGui.java`
- `Availability/StaffAvailabilityStatus.java`
- `Competency/StaffCompetency.java`
- `Competency/StaffCompetencyAssessment.java`
- `Competency/StaffCompetencyGui.java`
- `Competency/StaffCompetencyLevel.java`
- `Competency/StaffCompetencyManager.java`
- `Competency/StaffCompetencyMatrix.java`
- `Coverage/CoverageForecastManager.java`
- `Coverage/CoverageRequirement.java`
- `Coverage/CoverageResult.java`
- `Coverage/StaffCoverageForecast.java`
- `Coverage/StaffCoverageForecastGui.java`
- `Goals/StaffGoal.java`
- `Goals/StaffGoalBoard.java`
- `Goals/StaffGoalBoardGui.java`
- `Goals/StaffGoalStatus.java`
- `Improvement Plan/StaffImprovementAction.java`
- `Improvement Plan/StaffImprovementEvaluation.java`
- `Improvement Plan/StaffImprovementManager.java`
- `Improvement Plan/StaffImprovementPlan.java`
- `Improvement Plan/StaffImprovementPlanGui.java`
- `Improvement Plan/StaffImprovementStatus.java`
- `OverloadedStaffAlert/OverloadedStaffAlert.java`
- `OverloadedStaffAlert/StaffWorkload.java`
- `OverloadedStaffAlert/WorkloadAlert.java`
- `OverloadedStaffAlert/WorkloadConfig.java`
- `OverloadedStaffAlert/WorkloadLevel.java`
- `OverloadedStaffAlert/WorkloadManager.java`
- `Presence/StaffPresenceEntry.java`
- `Presence/StaffPresenceGui.java`
- `Presence/StaffPresenceList.java`
- `Presence/StaffPresenceManager.java`
- `Rank Comp/StaffRankComparison.java`
- `Rank Comp/StaffRankComparisonGui.java`
- `Rank Comp/StaffRankComparisonModule.java`
- `Rank Comp/StaffRankComparisonResult.java`
- `Rank Comp/StaffRankProfile.java`
- `Responsibility Board/StaffResponsibility.java`
- `Responsibility Board/StaffResponsibilityBoard.java`
- `Responsibility Board/StaffResponsibilityBoardGui.java`
- `Responsibility Board/StaffResponsibilityManager.java`
- `Responsibility Board/StaffResponsibilityPriority.java`
- `Responsibility Board/StaffResponsibilityStatus.java`
- `Review Calendar/StaffReview.java`
- `Review Calendar/StaffReviewBoardGui.java`
- `Review Calendar/StaffReviewCalendar.java`
- `Review Calendar/StaffReviewCalendarGui.java`
- `Review Calendar/StaffReviewCalendarManager.java`
- `Review Calendar/StaffReviewDayGui.java`
- `Review Calendar/StaffReviewEditorGui.java`
- `Review Calendar/StaffReviewReminder.java`
- `Review Calendar/StaffReviewStatus.java`
- `Shifts/ChecklistCategory.java`
- `Shifts/ChecklistItem.java`
- `Shifts/ShiftStartChecklist.java`
- `Shifts/ShiftStartChecklistGui.java`
- `Shifts/StaffShift.java`
- `Shifts/StaffShiftBoard.java`
- `Shifts/StaffShiftBoardGui.java`
- `Shifts/StaffShiftManager.java`
- `Shifts/StaffShiftStatus.java`
- `Staff Duty Mode/StaffDutyManager.java`
- `Staff Duty Mode/StaffDutyMode.java`
- `Staff Duty Mode/StaffDutyModeGui.java`
- `Staff Duty Mode/StaffDutyState.java`
- `Staff Handoff/StaffHandoff.java`
- `Staff Handoff/StaffHandoffGui.java`
- `Staff Handoff/StaffHandoffManager.java`
- `Staff Handoff/StaffHandoffStatus.java`
- `Staff Queue/StaffQueue.java`
- `Staff Queue/StaffQueueEntry.java`
- `Staff Queue/StaffQueueGui.java`
- `Staff Queue/StaffQueuePriority.java`
- `Staff Queue/StaffQueueStatus.java`

### `StaffCommandPalette/`

- `PaletteCommand.java`
- `PaletteCommandAccess.java`
- `PaletteCommandAction.java`
- `PaletteCommandCategory.java`
- `PaletteCommandContext.java`
- `PaletteCommandExecutor.java`
- `PaletteCommandRegistry.java`
- `PaletteCommandResult.java`
- `PaletteConfig.java`
- `PaletteController.java`
- `PaletteFavoriteStore.java`
- `PaletteGui.java`
- `PaletteHistoryEntry.java`
- `PaletteHistoryStore.java`
- `PaletteKeybindHook.java`
- `PaletteSearchEngine.java`
- `PaletteSearchQuery.java`
- `PaletteSearchResult.java`
- `PaletteStorage.java`
- `StaffCommandPalette.java`

### `StaffQuietHours/`

- `QuietHoursAccess.java`
- `QuietHoursConfig.java`
- `QuietHoursController.java`
- `QuietHoursDecision.java`
- `QuietHoursGuiAdapter.java`
- `QuietHoursGuiModel.java`
- `QuietHoursNotification.java`
- `QuietHoursNotificationSink.java`
- `QuietHoursPolicy.java`
- `QuietHoursSchedule.java`
- `QuietHoursService.java`
- `QuietHoursSnapshot.java`
- `QuietHoursStorage.java`
- `QuietHoursStorageException.java`
- `StaffQuietHours.java`

### `Statistics/`

- `Duels/DuelRecord.java`
- `Duels/DuelStatisticsConfig.java`
- `Duels/DuelStatisticsSnapshot.java`
- `Duels/OpponentSpecificDuelStatistics.java`

### `TeamRosterOverview/`

- `InMemoryTeamRosterRepository.java`
- `StaffRosterManager.java`
- `TeamRosterAccess.java`
- `TeamRosterConfig.java`
- `TeamRosterController.java`
- `TeamRosterCsvExporter.java`
- `TeamRosterGuiModel.java`
- `TeamRosterImporter.java`
- `TeamRosterImportResult.java`
- `TeamRosterMember.java`
- `TeamRosterMenuHook.java`
- `TeamRosterOverview.java`
- `TeamRosterOverviewGui.java`
- `TeamRosterProvider.java`
- `TeamRosterQuery.java`
- `TeamRosterRepository.java`
- `TeamRosterSearch.java`
- `TeamRosterService.java`
- `TeamRosterSnapshot.java`
- `TeamRosterSort.java`
- `TeamRosterStats.java`
- `TeamRosterStorage.java`
- `TeamRosterStorageException.java`
- `TeamRosterValidator.java`

### `TimeTill/`

- `TimeTillEventHandler.java`
- `TimeTillFormatter.java`
- `TimeTillGui.java`
- `TimeTillRenderer.java`
- `TimeTillSettings.java`
- `TimeTillStorage.java`
- `timetillsunsetornight.java`

### `Timing/`

- `block break timing/BlockBreakSample.java`
- `block break timing/BlockBreakTiming.java`
- `block break timing/BlockBreakTimingConfig.java`
- `block break timing/BlockBreakTimingStats.java`
- `Block placement timing/BlockPlacementSample.java`
- `Block placement timing/BlockPlacementTiming.java`
- `Block placement timing/BlockPlacementTimingConfig.java`
- `Block placement timing/BlockPlacementTimingStats.java`
- `brewing/BrewingStandReader.java`
- `brewing/BrewingTimer.java`
- `brewing/BrewingTimerSettingsScreen.java`
- `Combat Timer/CombatTimer.java`

### `togglesneak/`

- `AbstractToggleMovementModule.java`
- `ToggleMovementController.java`
- `ToggleMovementInput.java`
- `ToggleMovementKeyBindings.java`
- `ToggleMovementKeyHandler.java`
- `ToggleMovementKeyState.java`
- `ToggleMovementModule.java`
- `ToggleMovementRuntime.java`
- `ToggleMovementType.java`
- `ToggleSneak.java`
- `ToggleSprint.java`

### `Trackers/`

- `Acknowledgement/AcknowledgementEntry.java`
- `Acknowledgement/AcknowledgementGui.java`
- `Acknowledgement/AcknowledgementRegistry.java`
- `Acknowledgement/AcknowledgementService.java`
- `Acknowledgement/AcknowledgementSettings.java`
- `Acknowledgement/AcknowledgementStatus.java`
- `Acknowledgement/AcknowledgementTracker.java`
- `Acknowledgement/AcknowledgementValidator.java`
- `Arrow Tracker/ArrowTrack.java`
- `Arrow Tracker/ArrowTracker.java`
- `Arrow Tracker/ArrowTrackerConfig.java`
- `Arrow Tracker/ArrowTrackerSnapshot.java`

### `Trainers/`

- `Aim Trainer/AimDriftHeatmap.java`
- `Aim Trainer/AimTrainerConfig.java`
- `Aim Trainer/AimTrainerResult.java`
- `Aim Trainer/AimTrainerSession.java`
- `Aim Trainer/AimTrainerStats.java`
- `Bridge/BridgePersonalBest.java`
- `Bridge/BridgeRun.java`
- `Bridge/BridgeRunResult.java`
- `Bridge/BridgeRunStats.java`
- `Bridge/BridgeSpeedTrainer.java`
- `Bridge/BridgeTrainerConfig.java`
- `enderpearl/EnderPearlAccuracyPractice.java`
- `potion throw Coach/PotionThrowCoach.java`
- `potion throw Coach/PotionThrowCoachConfig.java`
- `potion throw Coach/PotionThrowCoachPanel.java`
- `potion throw Coach/PotionThrowCoachStats.java`
- `potion throw Coach/PotionThrowResult.java`
- `WarmupTrainer/WarmupRoutine.java`
- `WarmupTrainer/WarmUpRoutineRunner.java`
- `WarmupTrainer/WarmUpRoutineRunnerPanel.java`
- `WarmupTrainer/WarmupSession.java`
- `WarmupTrainer/WarmupStats.java`
- `WarmupTrainer/WarmupStep.java`

### `Viewer/`

- `ItemNbtViewer/ItemNbtViewer.java`
- `ItemNbtViewer/ItemNbtViewerGui.java`
- `ItemNbtViewer/NbtTreeBuilder.java`
- `ItemNbtViewer/NbtTreeNode.java`
- `playerconnectionviewer/ConnectionFormatter.java`
- `playerconnectionviewer/ConnectionSnapshot.java`
- `playerconnectionviewer/ConnectionState.java`
- `playerconnectionviewer/ConnectionTracker.java`
- `playerconnectionviewer/PlayerConnectionViewer.java`
- `playerconnectionviewer/PlayerConnectionViewerEventHandler.java`
- `playerconnectionviewer/PlayerConnectionViewerGui.java`
- `PlayerDirectionViewer/PlayerDirectionFormatter.java`
- `PlayerDirectionViewer/PlayerDirectionSnapshot.java`
- `PlayerDirectionViewer/PlayerDirectionViewer.java`
- `PlayerDirectionViewer/PlayerDirectionViewerEventHandler.java`
- `PlayerDirectionViewer/PlayerDirectionViewerGui.java`

### `Weather-Reactive HUD/`

- `HudWeatherPalette.java`
- `WeatherCondition.java`
- `WeatherPaletteResolver.java`
- `WeatherReactiveHudModel.java`

### `Wrapped/`

- `AnnualAlphaWrappedCalculator.java`
- `AnnualAlphaWrappedCard.java`
- `AnnualAlphaWrappedGui.java`
- `AnnualAlphaWrappedPeriod.java`
- `AnnualAlphaWrappedService.java`
- `AnnualAlphaWrappedSession.java`
- `AnnualAlphaWrappedSettings.java`
- `AnnualAlphaWrappedSummary.java`


### `AlphaStaffCenter/`

- `AlphaStaffCenter.java`
- `config/StaffCenterSettings.java`
- `event/StaffCenterEventBus.java`
- `event/StaffCenterEventListener.java`
- `event/StaffCenterSubscription.java`
- `model/StaffCenterEvent.java`
- `model/StaffCenterSnapshot.java`
- `model/StaffNavigationRequest.java`
- `model/StaffPanelCategory.java`
- `model/StaffPanelDescriptor.java`
- `model/StaffPanelPlacement.java`
- `model/StaffPanelStatus.java`
- `model/StaffWorkspace.java`
- `model/StaffWorkspacePage.java`
- `registry/StaffPanelRegistry.java`
- `registry/StaffWorkspaceRegistry.java`
- `search/StaffCenterSearchQuery.java`
- `search/StaffCenterSearchService.java`
- `service/StaffCenterDashboardService.java`
- `service/StaffCenterService.java`
- `service/StaffNavigationService.java`
- `service/StaffPanelCatalogService.java`
- `service/StaffWorkspaceService.java`
- `storage/InMemoryStaffWorkspaceStore.java`
- `storage/StaffWorkspaceStore.java`
- `validation/StaffWorkspaceValidator.java`


## Alpha Feature Flags

Folder: `AlphaFeatureFlags/`

- **AlphaFeatureFlags.java** — Preserves the original enabled-state and string-record API and exposes the local registry/service.
- **FeatureFlag.java / FeatureFlagCategory.java / FeatureFlagState.java / FeatureFlagOverride.java** — Define immutable flag metadata, categories, display states, and explicit local overrides.
- **FeatureFlagRegistry.java** — Registers uniquely keyed feature definitions.
- **FeatureFlagContext.java / FeatureFlagEvaluator.java / DefaultFeatureFlagEvaluator.java** — Provide a caller context and evaluation boundary; the default evaluator uses local flag state only.
- **FeatureFlagService.java** — Resolves defaults and overrides, resets flags, applies presets, and delegates override storage.
- **FeatureFlagPreset.java / FeatureFlagPresetCatalog.java** — Store named in-memory configurations.
- **FeatureFlagSearchQuery.java / FeatureFlagSearchService.java** — Search by text, category, and enabled state.
- **FeatureFlagSnapshot.java / FeatureFlagManagerModel.java** — Expose immutable state for a future settings screen.
- **FeatureFlagAuditEntry.java / FeatureFlagAuditLog.java** — Keep a bounded local history of accepted flag changes.
- **FeatureFlagSettings.java** — Holds prototype audit and experimental defaults.
- **FeatureFlagStorage.java / InMemoryFeatureFlagStorage.java** — Define a storage boundary with process-local storage only.
- **FeatureFlagValidator.java** — Validates feature keys and required text.

**Integration required:** add approved feature definitions, connect a real settings UI and lifecycle, and decide whether local disk persistence is needed. This prototype does not connect to Minecraft/Forge runtime features, does not make remote configuration calls, and does not implement rank or permission checks. Feature flags must not grant protected access.



## Alpha Friends

Folder: `AlphaFriends/`

- **AlphaFriends.java** — Preserves the original enabled-state and string-record API and exposes the friend registry and service.
- **Friend.java / FriendStatus.java / FriendPresence.java** — Friend profiles and Online, Offline, or Unknown presence data.
- **FriendRegistry.java / FriendService.java / FriendValidator.java** — Add, remove, rename, favorite, load, and save friend profiles with input validation.
- **FriendStorage.java / InMemoryFriendStorage.java** — Storage abstraction and process-local implementation.
- **FriendRequest.java / FriendRequestStatus.java / FriendRequestService.java** — Local pending friend-request handling.
- **FriendNote.java / FriendNoteStore.java** — Per-friend notes.
- **FriendCategory.java / FriendCategoryRegistry.java** — Custom friend categories and assignments.
- **FriendPresenceProvider.java / FriendPresenceCache.java** — Presence integration boundary and local cache.
- **FriendSearchQuery.java / FriendSearchService.java** — Search by name/ID, category, favorite state, and presence.
- **FriendOnlineListener.java / FriendNotificationService.java** — Listener-based online notification boundary.
- **RecentPlayer.java / RecentPlayerHistory.java** — Bounded recent-player history.
- **FriendListSnapshot.java / FriendManagerModel.java** — Sorted immutable list snapshots for a future GUI.

**Integration required:** connect an approved identity source, actual presence/request transport, persistent storage, and a Minecraft/Forge GUI. No network, Supabase, or production client integration is included in this prototype.



## Alpha Genesis Intro

Folder: `AlphaGenesisIntro/`

- **AlphaGenesisIntro.java** — Preserves the original first-start intro constants and enabled/shown API.
- **IntroPhase.java / IntroState.java / IntroStep.java** — Model the five intro phases and playback lifecycle.
- **IntroSettings.java / IntroConfigSnapshot.java / IntroPreferenceService.java** — Configure phase durations, skip behavior, logo/subtitle visibility, and first-start playback.
- **IntroValidator.java** — Validates phase durations and normalized animation progress.
- **IntroStateStore.java / InMemoryIntroStateStore.java** — Abstract first-start completion tracking; current storage is process-local.
- **IntroTimeline.java / IntroController.java / IntroSession.java / IntroCompletionPolicy.java** — Manage phase order, timing, skip, replay, and automatic first-start eligibility.
- **IntroFrame.java / IntroAnimator.java / DefaultIntroAnimator.java / IntroPreviewService.java** — Produce render-neutral animation frames for a future renderer.
- **IntroPlaybackListener.java / IntroEventBus.java** — Expose playback state changes to future UI components.

**Integration required:** add persistent completion storage, approved logo assets, a Minecraft/Forge startup renderer, and a settings UI. The original access requirement remains unconfirmed; this prototype does not modify rank or permission rules.



## Alpha Investigation Studio

Folder: `AlphaInvestigationStudio/`

- **AlphaInvestigationStudio.java** — Local composition root retaining the original module-registration API.
- **InvestigationCase.java / InvestigationStatus.java / InvestigationPriority.java** — Investigation dossier and lifecycle metadata.
- **InvestigationRepository.java / InMemoryInvestigationRepository.java / InvestigationService.java / InvestigationValidator.java** — Dossier CRUD, validation, and local lifecycle history.
- **InvestigationChange.java** — Records dossier changes.
- **InvestigationEvent.java / InvestigationEventData.java / InvestigationTimelineService.java / InvestigationEventFilter.java / InvestigationEventSearch.java** — Chronological event timeline, filters, and search.
- **InvestigationEvidence.java / InvestigationEvidenceService.java** — Evidence metadata and reference tracking.
- **InvestigationWorkflowStep.java / InvestigationWorkflow.java / InvestigationWorkflowService.java** — Ordered workflow definitions.
- **InvestigationAssignment.java / InvestigationAssignmentService.java** — Assignment records and history; no rank checks.
- **InvestigationNote.java / InvestigationNotesService.java** — Local collaboration notes.
- **InvestigationNotification.java / InvestigationNotificationCenter.java** — Local notifications and read state.
- **InvestigationCaseSearch.java / InvestigationCaseFilter.java / InvestigationDashboardSnapshot.java / InvestigationDashboardService.java** — Dossier search, filters, and dashboard summaries.

**Integration required:** persistent storage, evidence file handling, multi-user synchronization, a GUI, and approved access rules. None of these are connected in this prototype.



## Alpha Media Core

Folder: `AlphaMediaCore/`

- **AlphaMediaCore.java** — Preserves the original enabled flag and legacy string-record methods; composes the new media services.
- **MediaItem.java / MediaType.java / MediaVisibility.java / MediaMetadata.java** — Media item metadata and classification.
- **MediaValidator.java** — Input validation.
- **MediaStorage.java / InMemoryMediaStorage.java / MediaEnabledProvider.java / MediaLibraryService.java** — Media catalog lifecycle and storage abstraction.
- **MediaSearchService.java / MediaFilterService.java / MediaSortOrder.java / MediaSortService.java / MediaTagService.java** — Search, filtering, sorting, and tags.
- **MediaCollection.java / MediaCollectionService.java** — Media collections.
- **MediaFavoriteService.java** — Favorites.
- **MediaHistoryEntry.java / MediaHistoryService.java** — Bounded recent-view history.
- **MediaCatalogSnapshot.java / MediaCatalogService.java / MediaLibraryStatistics.java / MediaLibraryOverviewService.java** — Catalog snapshots and overview statistics.
- **MediaExportRecord.java / MediaExportService.java / MediaImportService.java** — Metadata conversion models for future import/export.
- **MediaAccessDescriptor.java** — Descriptive visibility metadata only; no rank enforcement.
- **MediaThumbnail.java** — Thumbnail reference metadata.
- **MediaRecordAdapter.java** — Legacy record adapter.

**Integration required:** persistent storage, actual media file handling, image/video processing, import/export serialization, UI rendering, and approved access enforcement. These are not connected in this prototype.



## Alpha Crash Reporter

Folder: `AlphaCrashReporter/`

- **AlphaCrashReporter.java** — Standalone entry point; preserves the original enabled-state and legacy string-record API, and composes the local crash-reporting services.
- **CrashReport.java / CrashSource.java / CrashCategory.java / CrashSeverity.java / CrashReportStatus.java / CrashEnvironment.java / CrashModuleInfo.java** — Structured crash data, origin, classification, severity, status, and environment context.
- **CrashReportBuilder.java / CrashDetector.java / CrashCaptureException.java / CrashEventListener.java** — Explicit throwable capture, report construction, and listener boundary.
- **CrashFingerprint.java / CrashPattern.java / CrashPatternGrouper.java / CrashAnalysisResult.java / CrashClassifier.java / CrashAnalyzer.java / CrashFixCatalog.java / SuggestedFix.java** — Duplicate grouping, heuristic classification, analysis results, and diagnostic suggestions.
- **CrashReportRepository.java / FileCrashReportRepository.java / CrashReportCodec.java / CrashReportManager.java / CrashReporterConfig.java / CrashHistoryFilter.java** — Local report persistence, encoding, retention, filtering, and configuration.
- **CrashPrivacyFilter.java / CrashExportService.java** — Best-effort sensitive-value redaction and manual text export.
- **CrashReporterController.java / CrashReporterScreen.java / CrashReportDetailsScreen.java** — Local history and report-details screens.
- **CrashReporterBootstrap.java / UncaughtExceptionHandlerAdapter.java** — Optional exception-handler integration boundary; it is not installed automatically.

**Integration required:** connect approved client crash hooks and module instrumentation, decide startup/exception-handler lifecycle, validate privacy filtering, and complete build/runtime testing. No automatic registration, network upload, Supabase, telemetry, or production integration is included. Heuristic diagnoses are suggestions only.


## Alpha Replay Core

Folder: `AlphaReplayCore/`

- **AlphaReplayCore.java** — Prototype entry point; preserves the original enabled-state and legacy string-record methods and exposes the replay manager.
- **ReplayManager.java / ReplaySnapshot.java** — Compose the local replay services and expose a read-only overview.
- **ReplaySession.java / ReplaySessionStatus.java / ReplayEvent.java / ReplayEventType.java / ReplayMarker.java** — Model replay sessions, lifecycle, timestamped typed events, and timeline markers.
- **ReplayRecorder.java / ReplayRecorderState.java / ReplaySettings.java / ReplayClock.java / SystemReplayClock.java** — Explicit recording lifecycle, pause/resume, event limits, capture filters, and injectable time source.
- **ReplayStorage.java / InMemoryReplayStorage.java** — Storage abstraction with process-local storage only.
- **ReplayTimeline.java / ReplayStatistics.java / ReplaySearchQuery.java / ReplaySearchService.java** — Timeline access, session statistics, and local search.
- **ReplayPlaybackController.java / ReplayPlaybackService.java / ReplayPlaybackState.java** — Load, play, pause, stop, seek, playback speed, and due-event retrieval.
- **ReplayValidator.java** — Basic validation of session event ordering.
- **ReplayListener.java / ReplayEventListener.java** — Listener contracts for future UI and runtime adapters.

**Integration required:** connect approved Minecraft/Forge event capture, state serialization, replay rendering, UI/keybinds, persistent storage, and a validated file format. These are not included. The source idea contained only an enabled flag and a string-record list; the replay-session architecture is a prototype interpretation of its name. No production integration, rank enforcement, Supabase, network transport, or Alpha Launcher changes are included. Compilation and in-game testing have not been performed.


## Alpha Server Core

Folder: `AlphaServerCore/`

- **AlphaServerCore.java** — Facade that preserves the source idea's feature constants, enabled state, options, text-record methods, and exposes the structured directory.
- **model/ServerRecord.java** — Immutable server record with ID, name, address, description, enabled state, and tags.
- **model/ServerCoreEvent.java / ServerCoreSnapshot.java** — Typed directory events and immutable overview snapshots.
- **registry/ServerRegistry.java** — Ordered in-memory server registry keyed by stable ID.
- **registry/ServerSelectionState.java** — Selected-server state kept separate from favorites and recent-server history.
- **registry/ServerRepository.java / InMemoryServerRepository.java** — Replaceable storage contract with an in-memory implementation.
- **search/ServerQuery.java / ServerSortOrder.java / ServerSearchService.java** — Search, tag and enabled-state filters, and sorting.
- **service/ServerDirectoryService.java** — Server create, update, remove, select, clear, and search operations.
- **service/ServerRecordValidator.java** — Required-field and duplicate-address validation.
- **service/ServerSelectionController.java / ServerCoreListener.java** — Selection controller and directory event listener contract.

**Scope:** This is a shared server data layer, not a second server manager UI. Favorites, recent servers, folders, and automatic server-profile loading remain separate. The existing `AutoLoadingServerProfiles` prototype is not changed. Minecraft/Forge hooks, GUI, ping/status polling, persistent disk storage, Supabase, production integration, and Alpha Launcher changes are not included. Compilation and in-game testing have not been performed.


### `AntiPhishingWarningForFakeVerificationMessages/`

- `AntiPhishingWarningForFakeVerificationMessages.java`
- `DefaultPhishingRuleSet.java`
- `PasswordRequestRule.java`
- `PhishingAnalysis.java`
- `PhishingMessageAnalyzer.java`
- `PhishingMessageContext.java`
- `PhishingRule.java`
- `PhishingRuleSet.java`
- `PhishingSeverity.java`
- `PhishingSignal.java`
- `PhishingTextMatcher.java`
- `PhishingWarning.java`
- `PhishingWarningFormatter.java`
- `PhishingWarningHistory.java`
- `PhishingWarningListener.java`
- `PhishingWarningPresenter.java`
- `PhishingWarningService.java`
- `PhishingWarningSettings.java`
- `PhishingWarningValidator.java`
- `UntrustedSenderRule.java`
- `UrgentAccountThreatRule.java`
- `VerificationCodeRequestRule.java`
- `VerificationImpersonationRule.java`


## Alpha Social Network Client

Folder: `AlphaSocialNetworkClient/`

- **AlphaSocialNetworkClient.java** — Preserves the original feature constants, enabled state, options, text-record methods, and record search; creates the local social-client service.
- **config/SocialClientSettings.java** — Immutable enablement, queue-capacity, retry-attempt, and retry-delay settings.
- **model/SocialConnectionState.java / SocialConnection.java** — Local service connection states and immutable connection records. A Connected value is not a live network check.
- **model/SocialRequestType.java / SocialRequestStatus.java / SocialRequest.java** — Request intent, lifecycle state, and immutable queued-operation data.
- **model/SocialClientEventType.java / SocialClientEvent.java** — Typed local connection and request lifecycle events.
- **model/SocialClientSnapshot.java** — Immutable overview for a future UI.
- **storage/SocialRequestStore.java / InMemorySocialRequestStore.java** — Replaceable request-storage contract and process-local implementation.
- **queue/SocialRequestValidator.java / SocialRetryPolicy.java** — Request validation, retry eligibility, and bounded exponential retry-delay calculation.
- **queue/SocialRequestFilter.java / SocialRequestSearchService.java** — Local filtering and text search of queued requests.
- **queue/SocialRequestQueue.java** — Synchronized queue lifecycle, capacity checks, claim, completion, failure/retry, and cancellation.
- **service/SocialConnectionService.java** — Local per-service connection-state registry.
- **service/SocialRequestService.java** — Queue operation and discovery facade.
- **service/SocialNetworkClientService.java** — Composition root and local lifecycle-event publication.
- **service/SocialRequestTransport.java / SocialRequestTransportResult.java** — Future delivery boundary only; no network transport is implemented.
- **event/SocialClientEventListener.java / SocialClientSubscription.java / SocialClientEventBus.java** — Local event observer contracts, subscriptions, and dispatch.

**Scope:** This prototype models the connection-state and queued-request foundation described by the original idea. It does not implement a social feed, chat, friend management, authentication, remote API, or actual network connection. Existing `AlphaFriends` remains responsible for its friend-list/request/presence domain, and `AlphaCommunicationCore` remains the separate local communication pipeline. No Supabase, remote persistence, GUI, Forge hooks, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included. Compilation, automated tests, live transport, and in-game behavior have not been verified.

 
## Animated Profile Frame

Folder: `AnimatedProfileFrame/`

- **AnimatedProfileFrame.java** — Preserves the source idea's constants and frame/speed accessors; composes the local animation catalog, selection, settings, and playback controller.
- **ProfileFrame.java / ProfileFrameAnimation.java** — Immutable frame asset references, durations, ordered animation definitions, and looping metadata.
- **ProfileFrameCatalog.java** — In-memory registration and lookup of animation definitions.
- **ProfileFrameValidator.java** — Validates identifiers, frame durations (50–10,000 ms), and playback speed (0.25x–3.0x).
- **ProfileFrameSelection.java / ProfileFramePlaybackSettings.java** — Selected animation ID and validated speed preference.
- **ProfileFrameClock.java / SystemProfileFrameClock.java** — Injectable monotonic clock boundary and system implementation.
- **ProfileFramePlaybackState.java / ProfileFramePlaybackController.java** — Playback lifecycle and current-frame calculations, including looping, one-shot completion, pause, resume, and stop.
- **ProfileFrameRenderFrame.java / ProfileFramePlaybackSnapshot.java** — Immutable current-frame and playback-state data for a future UI.
- **ProfileFrameRenderer.java** — Future renderer adapter contract; it does not render Minecraft textures.

**Scope:** The original source only defines a selected frame string and playback speed. This prototype interprets the idea as an in-memory sequence of frame asset identifiers with timing. The original Donator Alpha+ category is retained as descriptive metadata only; no rank checks or rank rules are implemented or changed. Asset loading, animated texture rendering, Minecraft/Forge hooks, profile GUI integration, persistence, Supabase, production registration, AlphaClient Core, `development`, and Alpha Launcher are not included. Compilation, automated tests, and in-game behavior have not been verified.


## Anti-Phishing Warning for Fake Verification Messages

Folder: `AntiPhishingWarningForFakeVerificationMessages/`

- **AntiPhishingWarningForFakeVerificationMessages.java** — Preserves the original enabled-state, warning-decision, and warning-counter API while exposing the local analysis service.
- **PhishingMessageContext.java / PhishingSignal.java / PhishingSeverity.java / PhishingAnalysis.java** — Represent ephemeral message input, detected signals, severity, and immutable analysis output.
- **PhishingRule.java / PhishingRuleSet.java / DefaultPhishingRuleSet.java** — Define and compose deterministic local detection rules.
- **PhishingTextMatcher.java** — Normalizes text and provides shared phrase matching.
- **UntrustedSenderRule.java / PasswordRequestRule.java / VerificationCodeRequestRule.java / VerificationImpersonationRule.java / UrgentAccountThreatRule.java** — Detect caller-marked untrusted senders, credential/code requests, fake authority claims, and urgent account threats.
- **PhishingMessageAnalyzer.java** — Executes the configured rules and derives a severity level.
- **PhishingWarningSettings.java / PhishingWarningValidator.java** — Control enablement/minimum severity and validate inputs.
- **PhishingWarning.java / PhishingWarningHistory.java** — Store bounded warning metadata without retaining original chat text.
- **PhishingWarningListener.java / PhishingWarningPresenter.java** — Define local event and future chat/HUD presentation boundaries.
- **PhishingWarningFormatter.java / PhishingWarningService.java** — Format warning text and coordinate analysis, history, presentation, and listeners.

**Scope:** Detection is heuristic and may produce false positives or false negatives. Sender trust is supplied by a future approved caller; it is not resolved here. No chat event hook, live chat/HUD rendering, URL reputation lookup, network, Supabase, remote persistence, telemetry, rank/permission changes, AlphaClient Core integration, `development` changes, or Alpha Launcher changes are included. The separate `SuspiciousChatLinkWarning` idea remains separate. Compilation, automated tests, and in-game behavior have not been verified.



## Alpha Staff Utilities Core

Folder: `AlphaStaffUtilitiesCore/`

- **AlphaStaffUtilitiesCore.java** — Preserves the source idea's enabled-state and string-entry API and exposes the local registry/service facade.
- **UtilityModule.java / UtilityModuleDescriptor.java / UtilityModuleState.java / UtilityCategory.java** — Define the shared utility-module contract, stable metadata, lifecycle states, and categories.
- **UtilityModuleRegistry.java** — Maintains ordered module registration and lookup by unique ID.
- **UtilityAction.java / UtilityActionResult.java / UtilityExecutionContext.java** — Model immutable action requests, outcomes, and caller-supplied execution context.
- **UtilityAccessPolicy.java** — Required adapter boundary for authorization; no rank or permission logic is implemented here.
- **UtilityCoreService.java** — Performs module lookup, enabled-state checks, policy-gated dispatch, failure isolation, snapshots, and local audit recording.
- **UtilityCoreSnapshot.java / UtilityModuleSnapshot.java** — Immutable data views for a future StaffOps interface.
- **UtilitySearchQuery.java / UtilitySearchService.java** — Search registered modules by ID, name, description, and category.
- **UtilityAuditEntry.java / UtilityAuditLog.java** — Bounded in-memory action audit metadata.
- **UtilitySettings.java / UtilityText.java** — Validated settings and shared input validation.

**Scope:** This expands the shared utility foundation; it does not register or replace concrete StaffOps tools. Authorization remains an adapter contract and must be connected to the existing authoritative Alpha permission system before production use. Actor IDs are caller-supplied and are not authentication. No Minecraft/Forge hooks, GUI, persistent storage, Supabase, network transport, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included. Compilation, automated tests, and in-game behavior have not been verified.


## Alpha System Monitor

Folder: `AlphaSystemMonitor/`

- **AlphaSystemMonitor.java** — Preserves the original enabled-state and string-record API and exposes explicit metric sampling.
- **SystemMetricsProvider.java / JvmSystemMetricsProvider.java** — Define the provider boundary and collect JVM metrics plus best-effort host CPU, physical-memory, and working-directory disk metrics.
- **OperatingSystemMetrics.java** — Reflectively reads optional operating-system MXBean values; unsupported metrics are omitted.
- **MetricType.java / MetricValue.java / MetricSnapshot.java** — Typed metric identifiers, units, values, and timestamped immutable snapshots.
- **SystemIdentity.java** — Captures OS and Java runtime identity metadata.
- **MonitorSettings.java / MonitorState.java** — Validated local sampling/history settings and monitor states.
- **MonitorService.java** — Coordinates explicit synchronous sampling, bounded history, threshold evaluation, status, and reports.
- **MetricHistory.java** — Keeps a bounded in-memory snapshot history.
- **MetricThreshold.java / MetricThresholdEvaluator.java / MetricAlert.java / AlertSeverity.java** — Evaluate metric thresholds and represent warning/critical alert data.
- **MonitorReport.java** — Immutable latest-snapshot and alert view.
- **MetricFormatter.java / MetricFilter.java** — Format values and filter unavailable entries.

**Scope:** This prototype samples JVM and best-effort host resource metrics only. Sampling is synchronous and must be scheduled by an approved host adapter; no background thread is started. Optional OS metrics may be absent on unsupported runtimes. Disk metrics refer only to the filesystem containing the process working directory. Minecraft/Forge hooks, GUI, automatic scheduling, persistent storage, Supabase, network calls, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, and rank/permission changes are not included. Compilation, automated tests, and in-game behavior have not been verified.


## Alpha Update Checker

Folder: `AlphaUpdateChecker/`

- **AlphaUpdateChecker.java** — Preserves the original enabled-state and string-record API and exposes explicit update checks.
- **UpdateCheckRequest.java / UpdateCheckConfiguration.java** — Carry the installed version, selected release channel, manifest endpoint, and request limits.
- **UpdateChannel.java / UpdatePolicy.java** — Define stable/beta channels and whether beta checks are permitted.
- **Version.java** — Compares numeric dotted versions and basic prerelease suffixes.
- **ManifestTransport.java / UrlConnectionManifestTransport.java** — Provide a replaceable transport and bounded HTTPS-only manifest retrieval with timeouts and redirects disabled.
- **UpdateManifestParser.java / UpdateManifest.java** — Parse UTF-8 Java-properties release metadata into an immutable manifest.
- **UpdateManifestClient.java** — Validates HTTPS manifest/download URLs and coordinates retrieval and parsing.
- **UpdateCheckerService.java / UpdateCheckStatus.java / UpdateCheckResult.java** — Compare installed/latest versions and report available, required, current, disabled, or failed states.
- **UpdateCheckCoordinator.java / UpdateCheckHistory.java** — Apply channel policy and keep bounded local result history.
- **UpdateAvailability.java / UpdateResultMapper.java / UpdateCheckFormatter.java** — Provide UI-neutral availability mapping and status formatting.

**Scope:** Checks only a caller-configured manifest endpoint; no production endpoint is configured. The manifest format is UTF-8 Java-properties. The prototype does not download, install, replace, or execute updates. Stable/beta channel policy, bounded response size, HTTPS-only URLs, request timeouts, and disabled redirects are included. Cryptographic manifest signatures, UI, scheduling, persistence, official endpoint hosting, production integration, AlphaClient Core, `development`, Alpha Launcher, and rank/permission changes are not included. Compilation, automated tests, and in-game behavior have not been verified.


## Anniversary Fireworks

Folder: AnniversaryFireworks/

- **AnniversaryFireworks.java** — Preserves the source feature constants and MonthDay add/remove/match/read API; exposes the date registry, local settings, and celebration service.
- **AnniversaryDateEntry.java / AnniversaryDateRegistry.java** — Named anniversary entries and synchronized in-memory date registration and matching.
- **AnniversaryDateMatcher.java** — Annual month/day matching independent of year.
- **AnniversaryFireworksSettings.java** — Local enablement, bounded particle count, and selected effect pattern.
- **FireworkPattern.java / FireworkColor.java** — Starburst, fountain, and ring patterns with validated RGB values.
- **FireworkParticle.java / FireworkBurst.java** — Immutable renderer-neutral particle and burst data.
- **FireworkEffectFactory.java** — Generates particle trajectories and colors for the selected pattern.
- **FireworkParticleSink.java** — Future Minecraft particle-renderer adapter contract.
- **AnniversaryCelebrationResult.java / AnniversaryEventHistory.java** — Typed outcomes and process-local duplicate suppression per anniversary/date.
- **AnniversaryCelebrationService.java** — Matches configured dates and submits generated particles through the sink.
- **AnniversaryFireworksSnapshot.java** — Immutable state view for a future UI.

**Scope:** Expands the source idea's annual MonthDay matching into multiple named anniversary entries and configurable visual burst patterns. The existing Birthday Confetti prototype remains unchanged and separate. Founder Fun is descriptive metadata only; no Founder rank check or permission change is implemented. Minecraft particle rendering, Forge event registration, UI, persistence, Supabase, AlphaClient Core, development, and Alpha Launcher integration are not included. Compilation, automated tests, and in-game behavior have not been verified.


## Anonymous Staff Feedback

Folder: `AnonymousStaffFeedback/`

- **AnonymousStaffFeedback.java** — Preserves the original enabled-state and string-record API and exposes the structured feedback service.
- **AnonymousFeedbackEntry.java / FeedbackSubmission.java** — Immutable feedback record and submission input; neither includes submitter identity fields.
- **FeedbackCategory.java / FeedbackStatus.java** — Categories and moderation lifecycle states.
- **AnonymousFeedbackValidator.java / FeedbackSubmissionResult.java** — Required-field, category, 2,000-character validation and typed submission outcomes.
- **AnonymousFeedbackRepository.java / InMemoryAnonymousFeedbackRepository.java** — Replaceable storage contract and synchronized process-local implementation.
- **AnonymousFeedbackAccessPolicy.java** — Fail-closed integration boundary for staff viewing and moderation authorization.
- **AnonymousFeedbackClock.java / AnonymousFeedbackSettings.java** — Injectable time source and local enablement.
- **AnonymousFeedbackService.java** — Creates anonymous submissions with random IDs and no account/network identity collection in the data model.
- **AnonymousFeedbackQuery.java / AnonymousFeedbackSearchService.java** — Staff-side filtering by status, category, and message content.
- **AnonymousFeedbackModerationService.java** — Permission-gated status changes and deletion with bounded staff notes.
- **AnonymousFeedbackSnapshot.java** — Aggregate counts for a future staff overview.
- **AnonymousFeedbackPrivacyPolicy.java** — Documents identity-field omission and the limits of anonymity guarantees.

**Scope:** Expands the source idea's enabled flag and string records into categorized submissions and a local staff-review workflow. The in-memory repository is process-local only. A real authorization adapter, player/staff UI, persistence, retention policy, and tests are still required. No absolute anonymity guarantee is made: host/server/network logging outside this model may reveal contextual information. No Supabase, telemetry, account integration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included. Compilation, automated tests, and in-game behavior have not been verified.


## Appeal Assignment

Folder: `AppealAssignment/`

- **AppealAssignment.java** — Preserves the original record-list and enabled-state API while exposing the structured assignment service.
- **AppealAssignmentEntry.java** — Immutable appeal/staff assignment with assigning actor, reviewer role, lifecycle status, timestamps, and optional note.
- **AppealAssignmentRole.java / AppealAssignmentStatus.java** — Primary, secondary, and observer roles; active, completed, released, and reassigned states.
- **AppealAssignmentRequest.java / AppealAssignmentResult.java** — Typed assignment requests and explicit result codes.
- **AppealAssignmentValidator.java** — Validates required IDs, role, and note length.
- **AppealAssignmentRepository.java / InMemoryAppealAssignmentRepository.java** — Replaceable repository contract and synchronized process-local implementation.
- **AppealAssignmentAccessPolicy.java** — Fail-closed adapter boundary for assigning, viewing, and managing appeal assignments.
- **AppealAssignmentClock.java / AppealAssignmentSettings.java** — Injectable time source, enablement, workload limit, and primary-reviewer configuration.
- **AppealAssignmentService.java** — Creates assignments, prevents duplicate active role assignments, enforces workload/primary-reviewer constraints, and permission-gates lifecycle changes.
- **AppealAssignmentQuery.java / AppealAssignmentSearchService.java** — Filters assignment records by appeal, staff member, role, and status.
- **AppealAssignmentHistory.java / AppealAssignmentAuditLog.java** — Audit record model and bounded process-local audit buffer.
- **AppealAssignmentWorkload.java** — Staff workload summary and capacity indicator.

**Scope:** Expands the source idea's simple string-record list into a dedicated appeal-reviewer assignment workflow. The existing `AppealReviewWorkspace` and its `AppealReviewerAssignment` remain untouched; this prototype adds a separate operational assignment layer. The access policy must be connected to the existing authoritative staff permission system; no rank rules are implemented or changed. The in-memory repository and audit buffer are process-local only, and the audit buffer is not yet automatically populated by the service. No GUI, Forge hooks, persistent storage, Supabase, telemetry, account integration, AlphaClient Core, `development`, Alpha Launcher, or production appeal-system integration is included. Compilation, automated tests, and in-game behavior have not been verified.

## Appeal Decision Log

Folder: `AppealDecisionLog/`

- **AppealDecisionLog.java** — Preserves the original free-form string-record and enabled-state API while exposing the structured decision service and search service.
- **AppealDecisionEntry.java** — Immutable decision record with appeal ID, decision-maker ID, outcome, rationale, timestamp, and optional superseded-decision reference.
- **AppealDecisionType.java** — Defines approved, denied, information-requested, escalated, reopened, and other outcomes.
- **AppealDecisionRequest.java / AppealDecisionResult.java** — Typed decision input and explicit recording result codes.
- **AppealDecisionValidator.java** — Validates required identifiers, decision type, and rationale length.
- **AppealDecisionRepository.java / InMemoryAppealDecisionRepository.java** — Append-only repository contract and synchronized process-local implementation.
- **AppealDecisionAccessPolicy.java** — Fail-closed adapter boundary for recording decisions and viewing histories.
- **AppealDecisionClock.java / AppealDecisionSettings.java** — Injectable timestamp source, enablement, rationale limit, and bounded search-result setting.
- **AppealDecisionService.java** — Performs validation and authorization, verifies superseded-decision references belong to the same appeal, and appends immutable entries.
- **AppealDecisionQuery.java / AppealDecisionSearchService.java** — Searches by appeal, decision maker, outcome, time range, and rationale text; returns newest-first bounded results.
- **AppealDecisionHistory.java / AppealDecisionSnapshot.java** — Immutable per-appeal history view and outcome-count summary.
- **AppealDecisionFormatter.java** — Formats structured entries for a future staff-facing history view or export adapter.

**Scope:** Expands the source idea's enabled flag and free-form string list into a structured append-only decision audit layer. The existing `AppealReviewWorkspace` and its `AppealDecisionRecord` workflow remain unchanged; this prototype adds a separate repository, explicit authorization boundary, immutable entries, superseding references, and dedicated history search. The existing `AppealAssignment` prototype is also unchanged. The default repository is process-local, and structured writes are denied until an approved access-policy adapter is supplied. Actor IDs are caller-provided and are not authentication. No GUI, Forge hooks, appeal-status mutation, persistent storage, Supabase, network calls, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included. Compilation, automated tests, and in-game behavior have not been verified.

## Appeal Escalation

Folder: `AppealEscalation/`

- **AppealEscalationLog.java** — Preserves the original free-form record and enabled-state API while exposing the structured escalation service and search service.
- **AppealEscalationEntry.java** — Immutable escalation snapshot with appeal ID, reason, creator, assigned reviewer, priority, status, resolution, and lifecycle timestamps.
- **AppealEscalationRequest.java / AppealEscalationResult.java** — Typed creation request and explicit operation result codes.
- **AppealEscalationStatus.java / AppealEscalationPriority.java / AppealEscalationEventType.java** — Escalation lifecycle, urgency levels, and audit event types.
- **AppealEscalationEvent.java / AppealEscalationHistory.java** — Timestamped append-only history for creation, assignment, priority/status changes, notes, and closure.
- **AppealEscalationValidator.java** — Validates required identifiers, reason/note lengths, and reviewer IDs.
- **AppealEscalationAccessPolicy.java** — Authorization adapter boundary for creation, viewing, management, and assignment.
- **AppealEscalationRepository.java / InMemoryAppealEscalationRepository.java** — Repository contract and synchronized process-local implementation with optimistic update checks.
- **AppealEscalationClock.java / AppealEscalationSettings.java** — Injectable time source, enablement, and bounded input/search settings.
- **AppealEscalationService.java** — Permission-gated escalation creation, reviewer assignment, priority changes, notes, and lifecycle transitions.
- **AppealEscalationQuery.java / AppealEscalationSearchService.java** — Filters by appeal, reviewer, creator, status, priority, and text.
- **AppealEscalationSnapshot.java** — Aggregate status and priority counts.
- **AppealEscalationFormatter.java** — Compact text representation for a future staff-facing list or export adapter.

**Scope:** Expands the source idea's enabled flag and free-form string records into a separate appeal-escalation case-management workflow. The existing `AppealReviewWorkspace` and its `AppealEscalationRecord` / `escalate(...)` operation remain unchanged. This prototype adds a separate escalation lifecycle, reviewer assignment, priority, resolution details, bounded search, and append-only event history. The default repository is process-local, and operations fail closed until an approved access-policy adapter is supplied. Actor IDs are caller-provided and are not authentication. The module does not mutate appeal status, define rank rules, or grant permissions. No GUI, Forge hooks, persistent storage, Supabase, network calls, telemetry, production registration, AlphaClient Core, `development`, or Alpha Launcher changes are included. Compilation, automated tests, and in-game behavior have not been verified.

## Appeal Evidence Viewer

Folder: `AppealEvidenceViewer/`

- **AppealEvidenceViewer.java** — Preserves the original free-form record and enablement API as a compatibility facade.
- **EvidenceItem.java / EvidenceRequest.java / EvidenceResult.java** — Immutable evidence metadata, typed submission input, and operation results.
- **EvidenceType.java / EvidenceStatus.java / EvidenceEventType.java** — Evidence categories, review states, and audit event types.
- **EvidenceEvent.java / EvidenceHistory.java** — Timestamped append-only history for submission, review changes, and notes.
- **EvidenceValidator.java** — Validates identifiers, labels, references, types, and bounded metadata lengths.
- **EvidenceAccessPolicy.java** — Fail-closed authorization boundary for submission, viewing, and review.
- **EvidenceRepository.java / InMemoryEvidenceRepository.java** — Repository contract and synchronized process-local metadata storage.
- **EvidenceClock.java / EvidenceSettings.java** — Injectable time source, enablement, and input/search limits.
- **EvidenceService.java** — Permission-gated submission, review decisions, notes, filtered listing, and history access.
- **EvidenceQuery.java / EvidenceSearchService.java** — Search by appeal, submitter, text, evidence type, and status.
- **EvidenceSummary.java** — Aggregate counts by review status and evidence type.
- **EvidenceReference.java** — Classifies reference formats without opening or resolving the referenced resource.
- **EvidenceFormatter.java** — Compact metadata representation for a future staff-facing list or export adapter.

**Scope:** Expands the source idea's enabled flag and free-form string records into a structured evidence-metadata review workflow. The existing `AppealReviewWorkspace.AppealEvidence` model and `AppealReviewService.addEvidence(...)` remain unchanged. This prototype does not open, preview, upload, download, or verify referenced evidence files. Its default repository is process-local, and structured operations fail closed until an approved access-policy adapter is supplied. Actor IDs are caller-provided and are not authentication. No GUI, Forge hooks, persistent storage, Supabase, network calls, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included. Compilation, automated tests, and in-game behavior have not been verified.

## Acceleration Analyzer

Folder: `AccelerationAnalyzer/`

- **AccelerationAnalyzer.java** — Preserves the original finite-observation API as a compatibility facade.
- **AccelerationSample.java / AccelerationSampleResult.java** — Immutable timestamped observations and explicit ingestion results.
- **AccelerationUnit.java** — Leaves measurement units unspecified because the source idea does not define them.
- **AccelerationSettings.java / AccelerationClock.java** — Enablement, bounded sample/window settings, anomaly threshold, and injectable time source.
- **AccelerationValidator.java** — Validates finite values, timestamps, and source identifier length.
- **AccelerationRepository.java / InMemoryAccelerationRepository.java** — Repository contract and synchronized process-local sample/anomaly storage.
- **AccelerationAnalyzerService.java** — Explicit sample ingestion, rolling-window statistics, coarse trend analysis, and sudden-change detection.
- **AccelerationWindow.java / AccelerationFilter.java** — Latest-N windows and source/time-range filtering.
- **AccelerationStatistics.java / AccelerationAnalysisResult.java / AccelerationTrend.java** — Count, minimum, maximum, mean, sample variance, standard deviation, and trend.
- **AccelerationAnomaly.java / AccelerationAnomalyType.java / AccelerationEvent.java** — Numerical sudden-change events and explicit observation event model.
- **AccelerationSummary.java** — Aggregate sample and anomaly counts.
- **AccelerationFormatter.java** — Compact text representation for a future staff-facing panel or export adapter.

**Scope:** Expands the source idea's finite numeric observation list and average into a timestamped, source-aware analysis prototype with bounded windows, descriptive statistics, coarse trend estimation, and configurable sudden-change events. Measurement units remain unspecified. The prototype does not collect Minecraft movement, interpret physics, or produce cheat verdicts; numerical anomalies are not proof of cheating. The default repository is process-local. No GUI, Forge hooks, persistent storage, Supabase, network calls, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included. Compilation, automated tests, and in-game behavior have not been verified.


## Aim Acceleration Analyzer

Folder: `AimAccelerationAnalyzer/`

- **AimAccelerationAnalyzer.java** — Preserves the original scalar observation API: record, size, immutable snapshot, mean, and reset.
- **AimAccelerationSample.java / AimAccelerationSampleResult.java** — Caller-supplied timestamped scalar observations and typed ingestion outcomes.
- **AimAccelerationSettings.java / AimAccelerationClock.java** — Bounded retention, rolling-window size, sudden-change threshold, enablement, and an injectable clock boundary.
- **AimAccelerationValidator.java** — Validates source IDs, non-negative timestamps, and finite numeric values.
- **AimAccelerationRepository.java / InMemoryAimAccelerationRepository.java** — Replaceable repository contract and synchronized process-local bounded storage.
- **AimAccelerationWindow.java / AimAccelerationQuery.java / AimAccelerationFilter.java** — Latest-N analysis windows and filtering by source and inclusive time range.
- **AimAccelerationStatistics.java** — Count, minimum, maximum, mean, sample variance, and standard deviation.
- **AimAccelerationTrend.java / AimAccelerationAnomaly.java / AimAccelerationAnalysisResult.java** — Coarse first-to-last trend, consecutive-sample change observation, and immutable analysis result.
- **AimAccelerationEventType.java / AimAccelerationEvent.java** — Event data contracts; no event bus or automatic publication is implemented.
- **AimAccelerationSummary.java / AimAccelerationFormatter.java** — Aggregate sample/source counts and a compact textual result.
- **AimAccelerationAnalyzerService.java** — Coordinates explicit sample ingestion, rolling analysis, filtering, summaries, and clearing.

**Scope:** Expands the source idea's finite scalar list and mean into a timestamped, source-aware numerical analysis prototype. The source does not define units or how aim values are obtained, so the prototype leaves both unspecified. It does not collect Minecraft rotations, listen to packets/events, track players, or determine cheating; sudden changes are numerical observations only. The compatibility facade and structured repository are separate data paths. Storage is process-local. No GUI, Forge hooks, automatic collection, persistent storage, Supabase, network calls, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included. Compilation, automated tests, and in-game behavior have not been verified.


## Appeal Reversal Rate

Folder: `AppealReversalRate/`

- **AppealReversalRate.java** — Preserves the original facade API and exposes the structured service.
- **AppealReversalRecord.java / AppealReversalResult.java** — Immutable finalized outcome and typed ingestion result.
- **AppealReversalSettings.java / AppealReversalValidator.java** — Bounded configuration and input validation.
- **AppealReversalRepository.java / InMemoryAppealReversalRepository.java** — Storage contract and bounded process-local implementation.
- **AppealReversalQuery.java / AppealReversalFilter.java / AppealReversalWindow.java** — Time/category filtering and bounded-window helper.
- **AppealReversalStatistics.java / AppealReversalBreakdown.java** — Overall and category-level calculations.
- **AppealReversalTrendPoint.java / AppealReversalTrend.java / AppealReversalAnalysis.java** — Analytics result models; period aggregation is not implemented.
- **AppealReversalEventType.java / AppealReversalEvent.java / AppealReversalHistory.java** — Bounded local event history.
- **AppealReversalClock.java / SystemAppealReversalClock.java** — Injectable time source and system implementation.
- **AppealReversalService.java** — Validates and stores explicit outcomes and calculates rates.
- **AppealReversalFormatter.java** — Formats the rate and numerator/denominator.

**Scope:** Calculates the percentage of accepted finalized appeal records explicitly marked as reversed. Every accepted record is included in the denominator; only records with `reversed=true` count in the numerator. Approval or reopening alone is not inferred to mean reversal. Category breakdowns follow the same rule. The original facade API is retained, with legacy string records separate from structured analytics. Storage is bounded and process-local. Period-based trend aggregation is not implemented; the trend collection is empty. No live appeal integration, GUI, Forge hooks, persistence, Supabase, network calls, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included. Compilation, automated tests, and in-game behavior have not been verified.

## Appeal Reopen

Folder: `AppealReopen/`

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

**Scope:** Expands the source idea into a separate appeal-reopen request and review lifecycle while preserving its original facade API. Approval records the decision only; it does not mutate the underlying appeal status or replace the existing `AppealReviewWorkspace` flow. Structured operations fail closed until an approved access-policy adapter is supplied. Actor IDs are caller-provided and are not authentication. The default repository is process-local. No GUI, Forge hooks, persistent storage, Supabase, network calls, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included. Compilation, automated tests, and in-game behavior have not been verified.

## Appeal Heads-Up Alert

Folder: `AppealHeadsUpAlert/`

- **AppealHeadsUpAlert.java** — Preserves the source API for adding alerts, listing unseen alerts, and marking an alert as seen; also exposes snapshot, size, and clear helpers.
- **AppealAlert.java** — Immutable alert details: alert ID, case ID, summary, optional source ID, timestamp, and priority.
- **AppealAlertPriority.java / AppealAlertStatus.java** — Alert priority and unseen/seen/dismissed state definitions.
- **AppealAlertEventType.java / AppealAlertEvent.java** — Lifecycle event types and timestamped event data.
- **AppealAlertResult.java** — Typed accepted, rejected, and not-found operation results.
- **AppealAlertClock.java / SystemAppealAlertClock.java** — Injectable time source and system-clock implementation.
- **AppealAlertSettings.java / AppealAlertValidator.java** — Enablement, bounded retention, summary-length configuration, and input validation.
- **AppealAlertRepository.java / InMemoryAppealAlertRepository.java** — Repository contract and synchronized process-local storage with oldest-entry trimming.
- **AppealAlertHistory.java** — Bounded in-memory lifecycle history.
- **AppealAlertQuery.java / AppealAlertFilter.java** — Filtering by case ID, text, state, and priority.
- **AppealAlertAccessPolicy.java** — Authorization boundary for viewing and managing alerts; a production adapter must use the approved staff permission source.
- **AppealAlertSummary.java / AppealAlertFormatter.java** — Aggregate state counts and compact text formatting.
- **AppealAlertService.java** — Coordinates alert creation, listing, marking seen, dismissal, summaries, and history.

**Scope:** Expands the source's in-memory unseen-appeal list into a structured alert workflow while preserving the original simple API. Alert data is still supplied explicitly; no appeal event source, automatic detection, notification delivery, or case mutation is connected. The service and compatibility facade are separate data paths. Storage and history are process-local. Actor IDs are caller-provided and are not authentication. The source labels required access as `Unconfirmed`; this prototype does not decide rank access or alter existing rank rules. No GUI, Forge hooks, StaffMods registration, persistent storage, Supabase, network calls, telemetry, production registration, AlphaClient Core, `development`, or Alpha Launcher changes are included. Compilation, automated tests, and in-game behavior have not been verified.



## Aim Sequence Analyzer

Folder: `AimSequenceAnalyzer/`

- **AimSequenceAnalyzer.java** — Preserves the original `record(double)`, `size()`, `snapshot()`, `mean()`, and `reset()` facade.
- **AimSequencePoint.java / AimSequence.java** — Immutable indexed observations and sequence snapshots.
- **AimSequenceSettings.java / AimSequenceClock.java / SystemAimSequenceClock.java** — Local limits, trend tolerance, and injectable timestamps.
- **AimSequenceValidator.java** — Rejects non-finite values and invalid timestamps.
- **AimSequenceRepository.java / InMemoryAimSequenceRepository.java** — Storage contract and bounded process-local implementation.
- **AimSequenceSampleResult.java** — Typed ingestion outcomes.
- **AimSequenceQuery.java / AimSequenceFilter.java / AimSequenceWindow.java** — Inclusive time filtering and latest-window selection.
- **AimSequenceStatistics.java / AimSequenceDelta.java / AimSequenceTrend.java** — Descriptive statistics, adjacent differences, and coarse trend classification.
- **AimSequenceAnalysisResult.java** — Immutable analysis output.
- **AimSequenceEventType.java / AimSequenceEvent.java** — Local diagnostic event records.
- **AimSequenceFormatter.java / AimSequenceAnalyzerService.java** — Summary formatting and orchestration.

**Scope:** This is a scalar sequence-analysis layer that expands the original finite-value list API. It does not collect live Minecraft aim data or make anti-cheat decisions. Related aim prototypes remain unchanged. No Forge hooks, GUI/menu integration, persistent storage, Supabase, network activity, production registration, Core/development changes, rank/permission changes, or Alpha Launcher changes are included. Compilation, automated tests, and in-game behavior have not been verified.

## Aim Analyzer

Folder: `AimAnalyzer/`

- **AimAnalyzer.java** — Preserves the original nested `Sample`, `add`, `getSamples`, and `clear` API; exposes the separate structured service.
- **AimSample.java / AimSampleResult.java** — Immutable source-tagged yaw/pitch input and typed ingestion result.
- **AimAnalysisSettings.java** — Enablement, bounded sample/window sizes, and optional angular-speed/acceleration thresholds.
- **AimClock.java / SystemAimClock.java** — Injectable timestamp source and system-clock implementation.
- **AimValidator.java** — Validates source IDs, non-negative timestamps, and finite yaw/pitch values.
- **AimRepository.java / InMemoryAimRepository.java** — Replaceable storage contract and synchronized bounded process-local implementation.
- **AimQuery.java / AimFilter.java** — Optional source/time filtering and chronological ordering.
- **AimWindow.java** — Selects the latest configured number of samples.
- **AimRotationDelta.java** — Calculates shortest-path yaw changes, pitch changes, elapsed time, per-axis angular rates, and combined angular speed.
- **AimStatistics.java / AimTrend.java** — Descriptive angular-speed statistics and a coarse first-to-last trend.
- **AimAnomalyType.java / AimAnomaly.java** — Configurable numerical threshold observations for angular speed and angular acceleration.
- **AimAnalysisResult.java / AimSummary.java** — Immutable analysis output and aggregate counts.
- **AimEventType.java / AimEvent.java** — Local sample/analysis/clear event records; no event bus or external delivery.
- **AimFormatter.java** — Compact locale-neutral diagnostic summary.
- **AimAnalyzerService.java** — Coordinates explicit ingestion, filtering, rolling-window analysis, statistics, threshold observations, and bounded local event history.

**Scope:** Expands the source idea's timestamped yaw/pitch sample list into a bounded, source-aware rotation-analysis prototype while preserving the original facade API. The structured service calculates shortest-path yaw deltas, pitch deltas, angular rates, coarse angular acceleration, descriptive statistics, trends, and configurable numerical threshold observations. Samples are still caller-supplied; this does not collect live Minecraft rotations or determine cheating. The legacy facade list and structured repository are separate data paths. Storage is process-local. No GUI, Forge hooks, automatic collection, persistent storage, Supabase, network calls, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included. Compilation, automated tests, and in-game behavior have not been verified.


## Aim Change Analyzer

Folder: `AimChangeAnalyzer/`

- **AimChangeAnalyzer.java** — Preserves the original `record`, `size`, `snapshot`, `mean`, and `reset` API; forwards accepted legacy values to the structured service.
- **AimChangeSample.java / AimChangeSampleResult.java** — Immutable source-tagged, timestamped scalar observation and typed ingestion result.
- **AimChangeSettings.java** — Enablement, bounded retention/window sizes, neutral band, and optional spike threshold.
- **AimChangeClock.java / SystemAimChangeClock.java** — Injectable timestamp source and system-clock implementation.
- **AimChangeValidator.java** — Validates source IDs, timestamps, and finite numeric values.
- **AimChangeRepository.java / InMemoryAimChangeRepository.java** — Replaceable storage contract and synchronized bounded in-memory implementation.
- **AimChangeQuery.java / AimChangeFilter.java** — Optional source/time filtering and chronological ordering.
- **AimChangeWindow.java** — Selects the newest configured number of observations.
- **AimChangeDirection.java / AimChangeClassification.java / AimChangeObservation.java** — Signed direction, neutral-band classification, and absolute magnitude.
- **AimChangeStatistics.java** — Count, positive/negative/zero counts, minimum, maximum, mean, median, sample standard deviation, and mean absolute magnitude.
- **AimChangeTrend.java** — Coarse first-to-last scalar trend.
- **AimChangeAnomaly.java** — Configurable absolute-value threshold crossing; not a cheat verdict.
- **AimChangeAnalysisResult.java** — Immutable filtered observations, classifications, anomalies, statistics, and trend.
- **AimChangeEventType.java / AimChangeEvent.java** — Local record/analyze/reset event records; no event bus or external delivery.
- **AimChangeFormatter.java** — Locale-neutral diagnostic summary.
- **AimChangeService.java** — Coordinates explicit ingestion, filtering, bounded analysis, classification, statistics, threshold observations, and bounded event history.

**Scope:** Expands the source idea's scalar value store into a source-aware, timestamped aim-change analysis prototype while preserving its original API. It provides sign and neutral-band classification, descriptive statistics, a coarse trend, and configurable absolute-value spike observations. Legacy facade writes are forwarded to the structured service, while the two stores remain distinct. All observations are caller-supplied; live Minecraft capture, automatic aim-change calculation, Forge hooks, GUI, persistent storage, Supabase, network calls, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, and rank/permission changes are not included. Compilation, automated tests, and in-game behavior have not been verified.


## Aim Deceleration Analyzer

Folder: `AimDecelerationAnalyzer/`

- **AimDecelerationAnalyzer.java** — Preserves the original `record`, `size`, `snapshot`, `mean`, and `reset` API; forwards accepted legacy values to the structured service.
- **AimVelocitySample.java / AimVelocitySampleResult.java** — Immutable source-tagged, timestamped signed velocity sample and typed ingestion result.
- **AimDecelerationSettings.java** — Enablement, bounded retention/window sizes, steady-change tolerance, and minimum deceleration-rate threshold.
- **AimVelocityClock.java / SystemAimVelocityClock.java** — Injectable timestamp source and system-clock implementation.
- **AimVelocityValidator.java** — Validates source IDs, timestamps, and finite velocity values.
- **AimVelocityRepository.java / InMemoryAimVelocityRepository.java** — Replaceable storage contract and synchronized bounded in-memory implementation.
- **AimVelocityQuery.java / AimVelocityFilter.java** — Optional source/time filtering and chronological ordering.
- **AimVelocityWindow.java** — Selects the newest configured number of samples.
- **AimDecelerationType.java / AimDecelerationObservation.java** — Classifies adjacent same-source samples as decelerating, accelerating, or steady based on change in absolute speed; calculates speed-loss rate per second.
- **AimDecelerationStatistics.java** — Type counts and descriptive statistics of pairwise deceleration rates.
- **AimDecelerationAnomaly.java** — Records positive deceleration rates exceeding the configured threshold.
- **AimDecelerationTrend.java** — Coarse first-to-last trend of pairwise deceleration rates.
- **AimDecelerationAnalysisResult.java** — Immutable sample, pairwise observation, anomaly, statistics, and trend output.
- **AimDecelerationEventType.java / AimDecelerationEvent.java** — Local record/analyze/reset event records; no event bus or external delivery.
- **AimDecelerationFormatter.java** — Locale-neutral diagnostic summary.
- **AimDecelerationService.java** — Coordinates explicit ingestion, filtering, bounded windows, pairwise speed-change calculations, statistics, threshold observations, and bounded event history.

**Scope:** Expands the source idea's scalar observation store into a timestamped angular-velocity deceleration analysis prototype while preserving the original API. It calculates changes in absolute speed between consecutive same-source samples, classifies deceleration/acceleration/steady movement, and records optional threshold observations. The structured interpretation treats caller-supplied values as signed angular velocity; it does not calculate velocity from live Minecraft input. The legacy facade and structured repository are separate stores. No live Minecraft capture, Forge hooks, GUI, persistent storage, Supabase, network calls, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included. Compilation, automated tests, and in-game behavior have not been verified.


## Aim Smoothness Analyzer

Folder: `AimSmoothnessAnalyzer/`

- **AimSmoothnessAnalyzer.java** — Preserves the original record, size, snapshot, mean, and reset facade; adds a structured analysis helper.
- **AimSmoothnessSample.java / AimSmoothnessSettings.java** — Immutable indexed scalar observations and bounded retention/tolerance settings.
- **AimSmoothnessClock.java / SystemAimSmoothnessClock.java** — Injectable timestamp source and system implementation.
- **AimSmoothnessValidator.java / AimSmoothnessResult.java** — Finite-value/timestamp validation and typed recording outcomes.
- **AimSmoothnessRepository.java / InMemoryAimSmoothnessRepository.java** — Repository contract and bounded synchronized process-local storage.
- **AimSmoothnessQuery.java / AimSmoothnessFilter.java** — Inclusive timestamp filtering.
- **AimSmoothnessMetrics.java / AimSmoothnessCalculator.java** — Adjacent-delta metrics: mean absolute delta, mean absolute second difference, population standard deviation, and signed delta bounds.
- **AimSmoothnessClassification.java / AimSmoothnessAssessment.java / AimSmoothnessAnalyzerEngine.java** — Coarse steady/variable/insufficient-data classification.
- **AimSmoothnessAnalysis.java / AimSmoothnessService.java** — Immutable analysis output and orchestration.
- **AimSmoothnessEvent.java / AimSmoothnessEventHistory.java / AimSmoothnessFormatter.java** — Bounded local diagnostic history and compact formatting.

**Scope:** Expands the source idea's finite scalar list and mean into a bounded numerical sequence-analysis prototype. The source does not define units or how values are obtained, so neither is inferred. Mean absolute adjacent delta describes step magnitude; mean absolute second difference describes changes between adjacent deltas. STEADY and VARIABLE are coarse numerical labels, not cheat verdicts or behavioral judgments. The compatibility facade and structured service use separate in-memory stores. No live Minecraft rotation/input capture, packet listeners, cheat identification, Forge hooks, GUI, StaffMods registration, persistent storage, Supabase, network activity, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included. Compilation, automated tests, and in-game behavior have not been verified.


## Attack Timing Analyzer

Folder: `AttackTimingAnalyzer/`

- **AttackTimingAnalyzer.java** — Preserves the original record, getCount, getSamples, getAverage, and clear API; exposes the separate structured service.
- **AttackTimingSample.java / AttackTimingSettings.java** — Immutable raw observations with sequence/timestamp metadata and bounded retention/window settings.
- **AttackTimingStatistics.java** — Count, mean, median, minimum, maximum, population standard deviation, and mean absolute deviation.
- **AttackTimingSequence.java** — Signed differences between consecutive raw values.
- **AttackTimingRepository.java / InMemoryAttackTimingRepository.java** — Replaceable storage contract and bounded process-local implementation.
- **AttackTimingQuery.java** — Inclusive timestamp-range filtering.
- **AttackTimingEvent.java** — Local record/clear diagnostic events.
- **AttackTimingAnalyzerService.java** — Coordinates explicit ingestion, filtering, bounded history, rolling statistics, and sequence analysis.

**Scope:** Expands the source's non-negative long sample list while preserving its original facade API. The source does not define units or what each sample represents, so values remain opaque timing quantities; milliseconds, attack intervals, clicks, hit registration, and cheat detection are not inferred. The legacy facade list and structured service repository are separate stores. No live Minecraft/Forge capture, packet listeners, GUI/HUD, StaffMods registration, persistence, Supabase, network activity, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included. Compilation, automated tests, and in-game behavior have not been verified.


## Attack Timing HUD

Folder: `AttackTimingMod/`

- **AttackTimingMod.java** — Facade for state updates, snapshots, HUD presentation, settings, and reset.
- **AttackTimingInput.java / AttackTimingVisibilityPolicy.java** — Explicit adapter input and the original module/player/world/screen visibility gates.
- **AttackTimingStatus.java / AttackTimingSnapshot.java** — HIDDEN, READY, and SWINGING state with sequence/timestamp metadata.
- **AttackTimingSettings.java** — HUD position, ARGB colors, enablement, and bounded history configuration.
- **AttackTimingService.java / AttackTimingValidator.java / AttackTimingResult.java** — State orchestration, input validation, and result vocabulary.
- **AttackTimingRepository.java / InMemoryAttackTimingRepository.java** — Replaceable snapshot storage and bounded process-local implementation.
- **AttackTimingEvent.java / AttackTimingEventType.java / AttackTimingHistory.java** — Bounded local history of state transitions.
- **AttackTimingPresenter.java / AttackTimingRenderModel.java** — Renderer-neutral HUD text, position, visibility, and color.
- **AttackTimingClock.java / SystemAttackTimingClock.java** — Injectable timestamp source and system implementation.

**Scope:** Expands the original AttackTimingMod HUD idea into a renderer-neutral state and presentation prototype while preserving its labels, default position/colors, and visibility gates. READY and SWINGING describe only the local hand-swing flag; they do not represent cooldown, confirmed attacks, hit registration, server timing, click timing, or anti-cheat evidence. The earlier Attack Timing Analyzer remains separate. No Minecraft/Forge imports, event registration, live capture, packet inspection, persistent storage, Supabase, network activity, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included. Compilation, automated tests, Forge compatibility, HUD rendering, and in-game behavior have not been verified.


## Auction Price History from Chat

Folder: `AuctionPriceHistoryFromChat/`

- **AuctionPriceHistoryFromChat.java** — Preserves the original enabled, currencyLabel and searchQuery fields; exposes chat intake, snapshots, service access and clear.
- **AuctionChatMessage.java** — Immutable chat text and timestamp input model for a future host adapter.
- **AuctionListing.java** — Validated item name, BigDecimal price and currency token.
- **AuctionPriceRecord.java** — Immutable observed listing with ID, price, currency, timestamp and original chat line.
- **AuctionPriceHistoryEntry.java** — Adds a local insertion sequence to each stored record.
- **AuctionPriceHistoryStore.java** — Storage interface for add, list and clear operations.
- **InMemoryAuctionPriceHistoryStore.java** — Thread-safe bounded store with a default capacity of 1,000 records.
- **AuctionPriceParserSettings.java** — Caller-defined regex and capture-group indexes for item, decimal price and currency.
- **AuctionChatParseResult.java** — Typed parsed, unmatched, invalid and ignored outcomes.
- **AuctionChatParser.java** — Parses only a configured pattern; no server-specific chat format is assumed.
- **AuctionPriceQuery.java** — Filters by item text, currency and timestamp range.
- **AuctionPriceStatistics.java** — Count, minimum, maximum and average for one currency group.
- **AuctionPriceTrend.java** — First-to-last price direction with insufficient-data state.
- **AuctionPriceValidator.java** — Validates parsed item, price and currency values.
- **AuctionPriceHistorySnapshot.java** — Immutable query result and stored-record count.
- **AuctionPriceHistoryEventType.java** — Accepted, ignored and cleared diagnostic event types.
- **AuctionPriceHistoryEvent.java** — Timestamped local diagnostic event.
- **AuctionPriceHistoryClock.java** — Injectable clock contract.
- **SystemAuctionPriceHistoryClock.java** — System clock used for local diagnostic timestamps.
- **AuctionPriceHistoryFormatter.java** — Formats snapshot entries as readable plain text.
- **AuctionPriceHistoryService.java** — Coordinates parsing, validation, bounded storage, filtering, statistics, trend and diagnostics.

**Scope:** Expands the original configuration-only idea into a configurable chat-listing parser and local price-history model. Since the source did not define chat syntax or currency rules, the parser requires a caller-supplied regular expression and capture groups. Stored records represent observed listings, not confirmed sales. The store is in-memory only. No live chat listener, Forge hooks, GUI, persistence, Supabase, network activity, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included. Java 8 source compilation and a local parser/history smoke test passed; actual server formats, Forge integration and in-game behavior remain unverified.


## Audio Presets

Folder: `AudioPresets/`

- **AudioPresets.java** — Preserves the source fields `enabled = true` and `selectedPreset = "balanced"`; exposes the local service, snapshot, selection, registration, and removal facade.
- **AudioPreset.java** — Immutable preset definition with ID, display name, description, and caller-defined named numeric parameters.
- **AudioPresetParameter.java** — Represents one named numeric parameter without assigning an audio-engine meaning or range.
- **AudioPresetValidator.java** — Validates preset IDs, display names, descriptions, parameter keys, and finite numeric values.
- **AudioPresetRegistry.java / InMemoryAudioPresetRegistry.java** — Define and implement a process-local preset catalog with registration, lookup, listing, and removal.
- **AudioPresetRepository.java / InMemoryAudioPresetRepository.java** — Define a replaceable storage contract and a process-local repository implementation.
- **AudioPresetService.java** — Coordinates validation, preset registration, selection, protected default handling, repository updates, and bounded local event history.
- **AudioPresetSnapshot.java** — Exposes immutable enabled/selected state, catalog entries, and recent local events.
- **AudioPresetSelection.java** — Carries a preset ID and selection timestamp for a future integration layer.
- **AudioPresetResult.java / AudioPresetResultCode.java** — Return typed success and failure outcomes for invalid data, missing presets, disabled state, and protected defaults.
- **AudioPresetEvent.java / AudioPresetEventType.java** — Describe local registration, selection, removal, and rejection events.
- **AudioPresetQuery.java** — Matches preset IDs, display names, and descriptions using case-insensitive text.
- **AudioPresetFormatter.java** — Formats preset and snapshot summaries for a future UI or diagnostic surface.

**Scope:** Expands the source's two-field configuration scaffold into an engine-neutral preset catalog and local management model. The source does not specify actual sound categories, parameter meanings, preset values, or playback behavior; therefore the default `balanced` entry intentionally contains no invented audio settings. Parameter names and numeric values must be supplied by a future, explicitly defined audio adapter. Storage is in-memory only. No sound engine changes, volume manipulation, audio playback, Minecraft/Forge hooks, GUI, keybind, file persistence, Supabase, network activity, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included. Compilation and runtime behavior have not been verified.


## Authority Delegation

Folder: `AuthorityDelegation/`

- **AuthorityDelegation.java** — Preserves the original enabled flag, text-record API, and methods while exposing the delegation service.
- **DelegationRecord.java** — Immutable record of participants, scopes, reason, time window, decision time, and lifecycle status.
- **DelegationStatus.java** — Defines pending, approved, rejected, revoked, and expired states.
- **DelegationScope.java** — Provides example scope labels only; these are not Alpha permission definitions.
- **DelegationRequest.java** — Carries proposed delegation data before validation and authorization.
- **DelegationValidator.java** — Validates opaque IDs, self-delegation, scopes, reason, and time boundaries.
- **DelegationAuthorizationPolicy.java** — Defines host authorization checks for requests, approvals, and revocations.
- **DenyAllDelegationAuthorizationPolicy.java** — Denies all operations by default until a trusted host policy is provided.
- **DelegationRepository.java** — Defines record lookup, listing, and storage operations.
- **InMemoryDelegationRepository.java** — Provides process-local record storage.
- **DelegationResult.java** — Provides typed success and failure results.
- **DelegationResultCode.java** — Enumerates validation, authorization, lookup, duplicate, and lifecycle outcomes.
- **DelegationEvent.java** — Stores timestamped local audit information.
- **DelegationEventType.java** — Defines request, approval, rejection, revocation, expiry, and denial event types.
- **DelegationClock.java** — Defines an injectable time source.
- **SystemDelegationClock.java** — Provides the system clock implementation.
- **DelegationService.java** — Coordinates validation, policy checks, lifecycle transitions, expiry, active-scope lookup, and bounded local audit history.
- **DelegationSnapshot.java** — Provides immutable record and event collections.
- **DelegationQuery.java** — Matches delegation records by participant and status.
- **DelegationFormatter.java** — Formats a concise delegation summary.
- **DelegationFilterService.java** — Filters records using a query and returns an immutable result.

**Scope:** Expands the original record-list scaffold into a local delegation request and lifecycle model. Delegation does not itself grant Alpha permissions: the default policy denies every operation, and a future host adapter must consult the existing authoritative permission system. Example scope strings are labels only, not a rank or permission mapping. Storage and audit history are in-memory only. No UI, Forge hooks, persistence, Supabase, network activity, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included. Compilation and runtime behavior have not been verified.


## Auto Sprint

Folder: `AutoSprint/`

- **AutoSprintMod.java** — Compatibility facade with the enabled flag, evaluation entry point and service access.
- **AutoSprintInput.java** — Immutable caller-supplied snapshot of tick, client, module, screen and movement state.
- **AutoSprintDecision.java** — Immutable timestamped result and convenience eligibility check.
- **AutoSprintDecisionCode.java** — Explicit reason codes for accepted and blocked decisions.
- **AutoSprintValidator.java** — Rejects null input, non-finite forward movement and food values outside 0–20.
- **AutoSprintDecisionEngine.java** — Applies the original tick, client, module, screen, riding, sneaking, item-use, collision, forward-input and food-above-six gates in order.
- **AutoSprintSettings.java** — Represents the source food threshold and validates its range.
- **AutoSprintService.java** — Coordinates validation, decision evaluation and bounded history.
- **AutoSprintClock.java** — Injectable time-source contract for future deterministic tests.
- **SystemAutoSprintClock.java** — System clock implementation.
- **AutoSprintHistory.java** — Decision-history storage contract.
- **InMemoryAutoSprintHistory.java** — Synchronized bounded in-memory history with defensive snapshots.
- **AutoSprintSnapshot.java** — Immutable enabled-state and decision-history view.
- **AutoSprintFormatter.java** — Plain-text diagnostic formatter.
- **AutoSprintQuery.java** — Optional decision-code filter.
- **AutoSprintHistoryFilter.java** — Returns immutable filtered history.
- **AutoSprintEvent.java** — Local event wrapper around one decision.
- **AutoSprintEventType.java** — Local decision/history event categories.
- **AutoSprintResult.java** — Typed acceptance result carrying the decision code.
- **AutoSprintModuleState.java** — Host-supplied module found/enabled/unlocked flags; no registry lookup.
- **AutoSprintMovementState.java** — Host-supplied movement and food facts.
- **AutoSprintTickContext.java** — Groups state required by a future host adapter.

**Scope:** This engine-neutral prototype preserves the original AutoSprint tick guard conditions and separates state input, validation, decision logic, history and formatting. It does not register a Forge tick handler or apply sprint to the Minecraft player. A future adapter must capture real state and apply the decision through the existing module lifecycle. No production module registration, GUI, persistent settings, Supabase, network activity, telemetry, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included. Compilation, automated tests, Forge integration and in-game behavior have not been verified.


## Auto Hide HUD

Folder: `AutoHideHud/`

- **AutoHideHud.java** — Compatibility facade retaining the original disabled flag, HUD/accessibility category and default style; exposes rule management, snapshots and evaluation.
- **HudVisibilitySettings.java** — Immutable settings snapshot for enablement and the original category/style metadata.
- **HudVisibilityRule.java** — Immutable caller-defined rule mapping a signal key and expected boolean state to a hide-HUD decision.
- **HudVisibilityRuleValidator.java** — Rejects missing rules, blank IDs, blank signal keys and blank descriptions.
- **HudVisibilityRuleStore.java** — Storage contract for rule lookup, listing, insertion, update and removal.
- **InMemoryHudVisibilityRuleStore.java** — Synchronized process-local ordered store with defensive list snapshots; no disk or remote persistence.
- **HudVisibilitySignal.java** — Carries one externally supplied boolean condition signal without reading game state.
- **HudVisibilityContext.java** — Immutable evaluation input containing a timestamp and a defensive copy of caller-supplied signals.
- **HudVisibilityDecisionCode.java** — Defines distinct outcomes for hide, show/no-match, disabled feature and invalid input.
- **HudVisibilityDecision.java** — Immutable decision result with matched rule ID, timestamp and a convenience hide predicate.
- **HudVisibilityDecisionEngine.java** — Evaluates enabled configured rules against supplied signals; hides only on an explicit match and invents no default trigger.
- **HudVisibilityResultCode.java** — Enumerates rule-management outcomes.
- **HudVisibilityResult.java** — Carries typed rule-management status and explanatory text.
- **HudVisibilityEventType.java** — Defines local rule lifecycle, evaluation and rejection diagnostic categories.
- **HudVisibilityEvent.java** — Timestamped local diagnostic event model; it does not publish to an event bus.
- **HudVisibilityService.java** — Coordinates validation, rule CRUD, evaluation and a bounded in-memory diagnostic history.
- **HudVisibilitySnapshot.java** — Immutable snapshot of settings, configured rules and local events.
- **HudVisibilityQuery.java** — Represents optional text, signal-key and enabled-state filters.
- **HudVisibilityFilter.java** — Filters rule lists by enabled state, exact signal key and case-insensitive ID/description text.
- **HudVisibilityFormatter.java** — Formats decisions and rules as readable plain-text diagnostics.

**Integration required:** the original idea is explicitly a configuration/state-only scaffold and supplies no trigger conditions or runtime behavior. This prototype therefore requires caller-defined rules and externally supplied boolean signals. It produces a decision model only; it does not hide or render the Minecraft HUD, inspect Minecraft/Forge state, or define default hide conditions. No GUI, keybind, Forge event hooks, HUD renderer, file persistence, Supabase, network activity, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included. Compilation, automated tests, Forge compatibility and in-game behavior have not been verified.


## Auto Hide HUD — file inventory

Folder: `src/main/java/com/alpharip/staffmod/Prototypes/AutoHideHud/`

- `AutoHideHud.java`
- `HudVisibilitySettings.java`
- `HudVisibilityRule.java`
- `HudVisibilityRuleValidator.java`
- `HudVisibilityRuleStore.java`
- `InMemoryHudVisibilityRuleStore.java`
- `HudVisibilitySignal.java`
- `HudVisibilityContext.java`
- `HudVisibilityDecisionCode.java`
- `HudVisibilityDecision.java`
- `HudVisibilityDecisionEngine.java`
- `HudVisibilityResultCode.java`
- `HudVisibilityResult.java`
- `HudVisibilityEventType.java`
- `HudVisibilityEvent.java`
- `HudVisibilityService.java`
- `HudVisibilitySnapshot.java`
- `HudVisibilityQuery.java`
- `HudVisibilityFilter.java`
- `HudVisibilityFormatter.java`
- `README.md`


## Air Movement Analyzer

Folder: `AirMovementAnalyzer/`

- **AirMovementAnalyzer.java** — Compatibility facade preserving addObservation(double), getObservations(), getObservationCount(), getAverage() and clear(); delegates to the expanded service.
- **AirMovementObservation.java** — Immutable raw numeric sample with insertion sequence and timestamp; no unit or physical meaning is assigned.
- **AirMovementObservationValidator.java** — Rejects NaN and infinite values, matching the original finite-number acceptance rule.
- **AirMovementObservationStore.java** — Replaceable storage contract for append, list, clear and count operations.
- **InMemoryAirMovementObservationStore.java** — Synchronized bounded process-local store with defensive snapshots and configurable capacity; defaults to 10,000 retained observations.
- **AirMovementStatistics.java** — Immutable descriptive-statistics result containing count, average, minimum, maximum, variance and standard deviation.
- **AirMovementStatisticsCalculator.java** — Calculates descriptive statistics from supplied samples and reports an explicit unavailable state for empty input.
- **AirMovementDelta.java** — Represents a numeric difference between two observation sequence positions without assuming units.
- **AirMovementTrend.java** — Labels a simple first-to-last comparison as increasing, decreasing, flat or insufficient data.
- **AirMovementTrendAnalyzer.java** — Performs a caller-thresholded first-to-last comparison; it is not predictive and does not issue detection verdicts.
- **AirMovementWindow.java** — Immutable collection representing a selected subset of observations.
- **AirMovementWindowSelector.java** — Selects the latest N observations or observations within an inclusive timestamp interval.
- **AirMovementQuery.java** — Carries optional numeric bounds, timestamp bounds and result limit for querying samples.
- **AirMovementFilter.java** — Filters observations by numeric and timestamp bounds and optionally retains the latest requested number.
- **AirMovementResultCode.java** — Defines accepted, invalid-value rejection and clear operation result codes.
- **AirMovementResult.java** — Carries typed ingestion outcome and explanatory text.
- **AirMovementEventType.java** — Defines local accepted, rejected and cleared diagnostic event categories.
- **AirMovementEvent.java** — Timestamped local diagnostic event model with a concise message.
- **AirMovementAnalysisSnapshot.java** — Immutable combined view of observations, statistics, simple trend and recent diagnostic events.
- **AirMovementAnalysisService.java** — Coordinates finite-value validation, sequence assignment, storage, statistics, snapshots, trend calculation and bounded local diagnostics.
- **AirMovementFormatter.java** — Formats statistics and snapshots into readable plain-text summaries.

**Integration required:** the original idea accepts finite numeric observations but does not define their unit, source, sampling cadence, coordinate system, or meaning. The prototype preserves the values as opaque caller-provided numbers. It provides descriptive statistics, bounded storage, selection and filtering, and a simple first-to-last trend label only. It does not collect Minecraft movement data, interpret physics, detect cheating, or produce an anti-cheat verdict. No Forge hooks, packet listeners, GUI/HUD, persistence, Supabase, network activity, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included. Compilation, automated tests, Forge compatibility and in-game behavior have not been verified.


## Air Movement Analyzer — file inventory

Folder: `src/main/java/com/alpharip/staffmod/Prototypes/AirMovementAnalyzer/`

- `AirMovementAnalyzer.java`
- `AirMovementObservation.java`
- `AirMovementObservationValidator.java`
- `AirMovementObservationStore.java`
- `InMemoryAirMovementObservationStore.java`
- `AirMovementStatistics.java`
- `AirMovementStatisticsCalculator.java`
- `AirMovementDelta.java`
- `AirMovementTrend.java`
- `AirMovementTrendAnalyzer.java`
- `AirMovementWindow.java`
- `AirMovementWindowSelector.java`
- `AirMovementQuery.java`
- `AirMovementFilter.java`
- `AirMovementResultCode.java`
- `AirMovementResult.java`
- `AirMovementEventType.java`
- `AirMovementEvent.java`
- `AirMovementAnalysisSnapshot.java`
- `AirMovementAnalysisService.java`
- `AirMovementFormatter.java`
- `README.md`


## Alpha Cheat Investigation Suite

Folder: `src/main/java/com/alpharip/staffmod/Prototypes/AlphaCheatInvestigationSuite/`

- **AlphaCheatInvestigationSuite.java** — Compatibility facade preserving the original addCase(String), getCases() and clear() methods while delegating to the case workflow service.
- **InvestigationCase.java** — Immutable case record containing identifier, reference, title, description, creator, assignee, status and timestamps; includes copy-style status and assignee updates.
- **InvestigationCaseStatus.java** — Defines OPEN, IN_REVIEW, ON_HOLD and CLOSED workflow states.
- **InvestigationCaseStore.java** — Storage contract for adding, finding, listing, updating and clearing case records.
- **InMemoryInvestigationCaseStore.java** — Synchronized process-local case store keyed by case ID, returning defensive list snapshots.
- **InvestigationCaseValidator.java** — Validates non-empty case references, bounded text fields and non-null statuses.
- **InvestigationCaseResultCode.java** — Typed outcomes for creation, updates, missing cases and invalid input.
- **InvestigationCaseResult.java** — Carries a typed operation result, optional case record and explanatory message.
- **InvestigationNote.java** — Immutable staff-entered note associated with a case, including author and creation timestamp.
- **InvestigationEvidenceReference.java** — Stores a supplied evidence pointer and descriptive metadata without fetching or validating the referenced resource.
- **InvestigationActivity.java** — Represents a timestamped case activity with actor, action and details.
- **InvestigationCaseQuery.java** — Carries optional status, assignee and text criteria for case searches.
- **InvestigationCaseFilter.java** — Filters case snapshots by status, assignee and text across reference, title and description.
- **InvestigationIdGenerator.java** — Creates opaque UUID identifiers for locally created case, note and evidence-reference records.
- **InvestigationAuditLog.java** — Maintains a bounded process-local activity history; explicitly not a tamper-proof security audit system.
- **InvestigationNoteStore.java** — Storage contract for adding notes and retrieving notes belonging to a case.
- **InMemoryInvestigationNoteStore.java** — Synchronized process-local note storage with per-case retrieval.
- **InvestigationEvidenceStore.java** — Storage contract for adding and retrieving evidence-reference records.
- **InMemoryInvestigationEvidenceStore.java** — Synchronized process-local evidence-reference storage with per-case retrieval.
- **InvestigationService.java** — Coordinates case creation, status changes, assignment, staff notes, evidence references, searching and activity recording.
- **InvestigationReportFormatter.java** — Formats one case's metadata into a plain-text summary; does not generate findings or conclusions.

**Scope and limitations:** The original idea only stores case-reference strings. This prototype expands that into a local case-management scaffold: status, assignment, staff notes, evidence pointers, search and activity records. It does not detect cheats, inspect game behavior, validate evidence contents, decide guilt, or trigger enforcement. Stores are in-memory only. No Forge hooks, packet inspection, GUI, persistent storage, Supabase, network activity, telemetry, production registration, Core/development, Alpha Launcher or rank/permission changes are included. Compilation, tests and in-game behavior have not been verified.


## Alpha Cheat Investigation Suite — file inventory

- `AlphaCheatInvestigationSuite.java`
- `InvestigationCase.java`
- `InvestigationCaseStatus.java`
- `InvestigationCaseStore.java`
- `InMemoryInvestigationCaseStore.java`
- `InvestigationCaseValidator.java`
- `InvestigationCaseResultCode.java`
- `InvestigationCaseResult.java`
- `InvestigationNote.java`
- `InvestigationEvidenceReference.java`
- `InvestigationActivity.java`
- `InvestigationCaseQuery.java`
- `InvestigationCaseFilter.java`
- `InvestigationIdGenerator.java`
- `InvestigationAuditLog.java`
- `InvestigationNoteStore.java`
- `InMemoryInvestigationNoteStore.java`
- `InvestigationEvidenceStore.java`
- `InMemoryInvestigationEvidenceStore.java`
- `InvestigationService.java`
- `InvestigationReportFormatter.java`
- `README.md`


## Alpha Combat Core

Folder: `src/main/java/com/alpharip/staffmod/Prototypes/AlphaCombatCore/`

- **AlphaCombatCore.java** — Compatibility facade preserving the original feature constants, enabled toggle, string options, record(), getRecords(), searchRecords() and clearRecords() methods.
- **CombatCoreSettings.java** — Thread-safe local enabled state and key/value preferences with defensive option-map snapshots.
- **CombatRecord.java** — Immutable caller-supplied text record with identifier, category, source label and timestamp.
- **CombatRecordStore.java** — Storage contract for adding, listing, clearing and counting combat records.
- **InMemoryCombatRecordStore.java** — Synchronized bounded in-memory record store with configurable capacity and defensive list snapshots.
- **CombatRecordValidator.java** — Rejects null and blank text records.
- **CombatRecordCategory.java** — Defines broad record categories for callers that choose to classify entries.
- **CombatRecordQuery.java** — Carries optional text, category, timestamp range and result-limit criteria.
- **CombatRecordFilter.java** — Filters supplied records by category, timestamp range, case-insensitive text and optional latest-result limit.
- **CombatStatistic.java** — Immutable named numeric metric with caller-defined unit and timestamp.
- **CombatStatisticValidator.java** — Validates non-empty metric names and finite numeric values.
- **CombatStatisticStore.java** — Storage contract for caller-supplied numeric metrics.
- **InMemoryCombatStatisticStore.java** — Synchronized process-local statistic store with defensive snapshots.
- **CombatStatisticSummary.java** — Immutable aggregate containing sample count, average, minimum and maximum for a name/unit group.
- **CombatStatisticAggregator.java** — Groups supplied metrics by name and unit and calculates descriptive summaries without interpreting their meaning.
- **CombatSession.java** — Immutable manually managed session metadata with start/end timestamps and a close operation.
- **CombatSessionManager.java** — Starts and stops caller-managed sessions and exposes defensive session-list snapshots.
- **CombatCoreEvent.java** — Timestamped local diagnostic event model.
- **CombatCoreEventLog.java** — Maintains a bounded in-memory diagnostic event list.
- **CombatCoreSnapshot.java** — Immutable combined snapshot of enabled state, options, records, metrics and sessions.
- **CombatCoreService.java** — Coordinates local settings, text records, caller-provided metrics, filtering, sessions, snapshots and diagnostic events.
- **CombatCoreFormatter.java** — Formats metric summaries and session metadata as plain text.

**Scope and limitations:** The original source aggregates text records and string preferences. This prototype preserves that API and adds caller-supplied numeric metrics, descriptive aggregation, manual session metadata, filtering and local snapshots. It does not collect combat events, measure CPS, inspect Minecraft state or packets, render a HUD, or make anti-cheat decisions. No Forge hooks, GUI, persistent storage, Supabase, network activity, telemetry, production registration, Core/development, Alpha Launcher or rank/permission changes are included. Compilation, tests and in-game behavior have not been verified.


## Alpha Combat Core — file inventory

- `AlphaCombatCore.java`
- `CombatCoreSettings.java`
- `CombatRecord.java`
- `CombatRecordStore.java`
- `InMemoryCombatRecordStore.java`
- `CombatRecordValidator.java`
- `CombatRecordCategory.java`
- `CombatRecordQuery.java`
- `CombatRecordFilter.java`
- `CombatStatistic.java`
- `CombatStatisticValidator.java`
- `CombatStatisticStore.java`
- `InMemoryCombatStatisticStore.java`
- `CombatStatisticSummary.java`
- `CombatStatisticAggregator.java`
- `CombatSession.java`
- `CombatSessionManager.java`
- `CombatCoreEvent.java`
- `CombatCoreEventLog.java`
- `CombatCoreSnapshot.java`
- `CombatCoreService.java`
- `CombatCoreFormatter.java`
- `README.md`


## Automatic Minecraft Username Updates

Folder: `Prototypes/AutomaticMinecraftUsernameUpdates/`

- **AutomaticMinecraftUsernameUpdates.java** — Preserves the original feature constants, enablement, string settings, free-form entry API, search and clear methods; adds caller-driven username observation access.
- **UsernameUpdateSettings.java** — Stores the local enabled state and string options with synchronized operations and immutable defensive map snapshots.
- **UsernameUpdateContext.java** — Carries an opaque account key, caller-supplied username and observation timestamp without performing account lookup.
- **UsernameIdentity.java** — Represents the latest username observed for one caller-defined account key.
- **UsernameUpdateRecord.java** — Stores an immutable username transition with generated ID, account key, previous and current names, and change timestamp.
- **UsernameUpdateStatus.java** — Defines broad initialization, unchanged, updated, disabled and invalid-input lifecycle categories.
- **UsernameUpdateResultCode.java** — Defines typed result codes for baseline initialization, unchanged values, detected changes, disabled state and validation failures.
- **UsernameUpdateResult.java** — Carries one typed observation outcome, optional change record and explanatory message; exposes a convenience change predicate.
- **UsernameUpdateValidator.java** — Rejects missing or blank account keys, missing or blank usernames and negative observation timestamps.
- **UsernameUpdateRepository.java** — Defines the replaceable storage contract for current observed identities and username-change records.
- **InMemoryUsernameUpdateRepository.java** — Implements synchronized process-local identity and history storage and returns defensive list snapshots.
- **UsernameUpdateIdGenerator.java** — Creates UUID-based identifiers for locally recorded username transitions.
- **UsernameUpdateQuery.java** — Carries optional account-key, text-substring and inclusive timestamp-range criteria.
- **UsernameUpdateFilter.java** — Filters records by exact account key, case-insensitive old/new username or account-key text, and inclusive time bounds.
- **UsernameUpdateEvent.java** — Models a timestamped local diagnostic event containing result code, account key and message.
- **UsernameUpdateEventLog.java** — Maintains a bounded, synchronized in-memory diagnostic list and supports defensive snapshots and clearing.
- **UsernameUpdateSnapshot.java** — Combines immutable defensive copies of current identity values, change records and local diagnostics.
- **UsernameUpdateService.java** — Coordinates validation, baseline initialization, unchanged observations, transition creation, current-identity updates, filtering and bounded diagnostics.
- **UsernameUpdateFormatter.java** — Formats a transition as readable previous-to-current text with account key and timestamp.

**Integration required:** an approved external source must supply trusted account identifiers and current usernames. The prototype does not query Mojang/Microsoft, poll for changes, hook into Minecraft login events, send notifications, or persist data. The original source does not specify those behaviors, so no interval or remote source is invented. No GUI, Supabase, network activity, telemetry, production registration, Core/development, Alpha Launcher or rank/permission changes are included. Compilation and in-game behavior have not been verified.

## Automatic Ready Message Prototype

Location: `src/main/java/com/alpharip/staffmod/Prototypes/AutomaticReadyMessage/`. Caller-driven ready-message prototype with mode-specific templates, placeholder formatting, validation, cooldown, duplicate suppression, state tracking, and bounded in-memory history. Chat output is delegated to an interface; no activity detection or Minecraft chat integration is included. See its README for details.

## Automatic Session Journal Prototype

Location: `src/main/java/com/alpharip/staffmod/Prototypes/AutomaticSessionJournal/`. Caller-driven session journal with lifecycle tracking, typed event records, chronological validation, category/text search, structured filters, session summaries, event statistics, bounded in-memory retention, and plain-text export. The original `enabled`, `filter`, and `searchQuery` public fields are preserved. No automatic Minecraft/Forge event capture or persistent storage is included. See the prototype README for the complete Java-file inventory and usage.

## Alpha Detection Core Prototype

Location: `src/main/java/com/alpharip/staffmod/Prototypes/AlphaDetectionCore/`. Expanded component registry preserving the original string-based registration API. Adds descriptor-based components, category metadata, validation, enable/disable state, lifecycle callbacks, bounded registry event history, observer notifications, immutable snapshots, and readable diagnostics. This is registry infrastructure only: it does not implement cheat detection, packet analysis, or automatic Minecraft event capture. See the prototype README for the complete Java-file inventory and usage.


## AutoClickPatternDetector Prototype

Location: `src/main/java/com/alpharip/staffmod/Prototypes/AutoClickPatternDetector/`. Caller-driven click-timing analysis preserving the original interval and average methods. Adds validation, descriptive interval statistics, short-interval burst grouping, neutral timing classifications, sample-sufficiency reporting, bounded local history, filtering and diagnostic formatting. It does not collect clicks or determine whether a player is cheating. See the prototype README for the complete 20-file inventory and usage.


## AverageCombatCps Prototype

Location: `src/main/java/com/alpharip/staffmod/Prototypes/AverageCombatCps/`. Preserves the original caller-driven click counter and average CPS API, and adds validated sample aggregation, weighted overall CPS, per-session distribution statistics, caller-defined session summaries, pre-bucketed timeline data, bounded local history, filtering and diagnostic report formatting. It does not detect combat or collect clicks. See the prototype README for the complete 21-file inventory and usage.


## BehaviorAnomalyDetector Prototype

Location: `src/main/java/com/alpharip/staffmod/Prototypes/BehaviorAnomalyDetector/`. Preserves the original expected-range API and adds caller-defined metric definitions, numeric observation batches, validation, range evaluation, descriptive severity metadata, findings, summaries, bounded process-local history, filtering and report formatting. It does not collect game telemetry or determine cheating. See the prototype README for the complete 24-file inventory and usage.


## BlockBreakAnalyzer Prototype

Location: `src/main/java/com/alpharip/staffmod/Prototypes/BlockBreakAnalyzer/`. Preserves the original event collector API and adds caller-driven batch validation, duration and block-type statistics, timeline aggregation, repeated-coordinate summaries, bounded process-local history, filtering and report formatting. It does not collect live Minecraft events or make anti-cheat verdicts. See the prototype README for the complete 27-file inventory and usage.


## BlockPlacementAnalyzer prototype

- **Location:** `src/main/java/com/alpharip/staffmod/Prototypes/BlockPlacementAnalyzer/`
- **Java files:** 28
- **README:** `src/main/java/com/alpharip/staffmod/Prototypes/BlockPlacementAnalyzer/README.md`
- **Scope:** preserved compatibility facade; caller-supplied placement validation, aggregate and per-type statistics, timeline buckets, repeated-coordinate analysis, in-memory repository/history, filtering and text reports.
- **Not included:** live Forge collection, world or packet inspection, automated anti-cheat decisions, persistence, Supabase or production registration.
- **Verification:** repository structure and documentation checked; compilation and in-game behavior not verified.


## ClickAnalyzer prototype

- **Location:** `src/main/java/com/alpharip/staffmod/Prototypes/ClickAnalyzer/`
- **Java files:** 29
- **README:** `src/main/java/com/alpharip/staffmod/Prototypes/ClickAnalyzer/README.md`
- **Scope:** preserved timestamp collector API; validation, CPS and interval statistics, distribution buckets, rhythm variability, descriptive burst windows, in-memory session repository/history, search and text reports.
- **Boundaries:** caller-supplied timestamps only; no live mouse/Forge input, packet capture, cheat verdicts, punishment, persistence or production registration.
- **Verification:** repository structure and documentation checked; compilation and in-game behavior not verified.


## ClickBurstAnalyzer

Folder: `Prototypes/ClickBurstAnalyzer/`

Created a modular timestamp-based click-burst analysis prototype with 29 Java files and a dedicated README. The original source was a generic non-negative sample collector; because its sample unit is unspecified, the original facade retains that meaning while the new analysis pipeline accepts explicit millisecond timestamps through a separate session model.

### Java files created

- **ClickBurstAnalyzer.java** — Preserves the original generic non-negative sample collector and all five public methods; legacy samples are not assumed to be timestamps.
- **ClickBurstSettings.java** — Stores the timestamp-window width, minimum click count, minimum CPS threshold, maximum session size and bounded history limit.
- **ClickBurstSession.java** — Carries an immutable session ID, ordered caller-supplied millisecond timestamps and capture timestamp.
- **ClickBurstValidationIssue.java** — Describes one invalid field or sample index with a readable explanation.
- **ClickBurstValidationResult.java** — Exposes an immutable issue list and a single validity check.
- **ClickBurstValidator.java** — Checks session identity, settings, sample limits, non-negative timestamps, null values, non-decreasing timestamp order and capture time.
- **ClickBurstIntervalStatistics.java** — Stores interval count, minimum, maximum, mean, median, standard deviation and interval-derived average CPS.
- **ClickBurstStatistics.java** — Stores total click count, interval count, elapsed duration and whole-session average CPS.
- **ClickBurstWindow.java** — Describes one qualifying high-rate window, including sample indexes, count, start/end timestamps and calculated CPS.
- **ClickBurstDetection.java** — Packages all detected windows together with the exact configured thresholds.
- **ClickBurstDetector.java** — Scans ordered timestamps with a sliding window and records windows meeting both configured count and CPS thresholds.
- **ClickBurstDistributionBucket.java** — Represents the click count in one half-open timeline bucket.
- **ClickBurstDistribution.java** — Provides an immutable ordered collection of timeline buckets.
- **ClickBurstAnalysis.java** — Combines session totals, interval statistics, burst detection and timeline distribution.
- **ClickBurstAnalyzerEngine.java** — Calculates interval statistics, whole-session CPS, timeline buckets and qualifying burst windows from a validated session.
- **ClickBurstResultCode.java** — Defines typed outcomes for successful and rejected analysis operations.
- **ClickBurstResult.java** — Returns the operation code, explanation and optional analysis payload.
- **ClickBurstRepository.java** — Defines the replaceable save/find/list/remove/clear session-storage contract.
- **InMemoryClickBurstRepository.java** — Implements synchronized, insertion-ordered process-local session storage with defensive list snapshots.
- **ClickBurstQuery.java** — Carries an optional normalized session-ID substring query.
- **ClickBurstFilter.java** — Filters session snapshots case-insensitively without mutating repository data.
- **ClickBurstHistoryEntry.java** — Associates an analysis result with the caller-supplied analysis timestamp.
- **ClickBurstHistory.java** — Defines the add/list/clear contract for analysis history.
- **InMemoryClickBurstHistory.java** — Maintains a synchronized, newest-first analysis history with a configured retention limit.
- **ClickBurstEventType.java** — Defines local analyzed, rejected and history-cleared diagnostic event categories.
- **ClickBurstEvent.java** — Stores one immutable local diagnostic event with session ID, message and timestamp.
- **ClickBurstEventLog.java** — Maintains a synchronized bounded in-memory diagnostic event list.
- **ClickBurstReportFormatter.java** — Formats session totals and each detected burst window into readable plain text.
- **ClickBurstService.java** — Coordinates validation, analysis, optional repository storage, history, diagnostics, filtering and report formatting.

**Integration required:** supply timestamp sessions from an approved input adapter before analysis can be used with live gameplay. The prototype does not collect mouse events or Forge input, inspect packets, identify players, issue cheat verdicts or punishments. All storage and diagnostics are in memory. No GUI, persistent storage, Supabase, telemetry, production registration, Core/development, Alpha Launcher or rank/permission changes are included. Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.


## ClickConsistencyAnalyzer Prototype

Folder: `Prototypes/ClickConsistencyAnalyzer/`

Created a 32-file Java prototype that expands the original generic sample collector into a caller-driven click-timing consistency analysis pipeline. The original source did not define the unit of its sample values, so the compatibility facade preserves the original generic non-negative sample behavior and the new timestamp analysis uses a separate session model.

### Java files created

- **ClickConsistencyAnalyzer.java** — Preserves the original generic non-negative sample collector and all five public methods; the original sample unit remains unspecified.
- **ClickConsistencySettings.java** — Defines immutable session-size, history-retention, rolling-window and change-threshold settings with bounded values.
- **ClickConsistencySession.java** — Carries an immutable session identifier, caller-supplied millisecond timestamps and capture timestamp.
- **ClickConsistencyValidationIssue.java** — Identifies one invalid session field or timestamp index with an explanatory message.
- **ClickConsistencyValidationResult.java** — Exposes immutable validation issues and a validity check.
- **ClickConsistencyValidator.java** — Validates required IDs, configured sample limits, non-negative non-null timestamps, non-decreasing timestamp order and capture time.
- **ClickIntervalSample.java** — Represents the elapsed duration and source indexes of one adjacent-click interval.
- **ClickConsistencyBand.java** — Defines neutral variability bands, including an insufficient-data state; these do not classify player intent.
- **ClickConsistencyStatistics.java** — Stores session click count, interval count, elapsed time and whole-session average CPS.
- **ClickIntervalStatistics.java** — Stores interval minimum, maximum, mean, median, standard deviation, coefficient of variation, median absolute deviation and interval-derived CPS.
- **ClickConsistencyScore.java** — Provides a bounded descriptive regularity index derived from interval variability and its neutral variability band.
- **ClickConsistencyWindow.java** — Stores interval count, time boundaries, mean interval and coefficient of variation for one rolling window.
- **ClickConsistencyChange.java** — Describes the absolute variability change between adjacent rolling windows.
- **ClickConsistencyChangeDetector.java** — Finds adjacent rolling windows whose coefficient-of-variation difference meets the configured threshold.
- **ClickIntervalDistributionBucket.java** — Represents the number of intervals in one duration range.
- **ClickIntervalDistribution.java** — Exposes an immutable interval histogram.
- **ClickConsistencyAnalysis.java** — Combines session totals, interval statistics, descriptive score, rolling windows, change markers and histogram.
- **ClickConsistencyAnalyzerEngine.java** — Builds adjacent intervals and calculates aggregate metrics, median absolute deviation, variability, rolling windows, change markers and interval distribution.
- **ClickConsistencyResultCode.java** — Defines typed accepted and rejected analysis/session operation outcomes.
- **ClickConsistencyResult.java** — Returns a typed operation code, explanation and optional analysis payload.
- **ClickConsistencyRepository.java** — Defines the replaceable save/find/list/remove/clear session-storage contract.
- **InMemoryClickConsistencyRepository.java** — Implements synchronized insertion-ordered process-local session storage and defensive list snapshots.
- **ClickConsistencyQuery.java** — Carries an optional normalized session-ID substring.
- **ClickConsistencyFilter.java** — Filters session snapshots case-insensitively without mutating repository contents.
- **ClickConsistencyHistoryEntry.java** — Associates an analysis with the caller-supplied analysis timestamp.
- **ClickConsistencyHistory.java** — Defines add/list/clear operations for analysis history.
- **InMemoryClickConsistencyHistory.java** — Maintains synchronized newest-first analysis history with a configured retention limit.
- **ClickConsistencyEventType.java** — Defines local accepted, rejected and history-cleared diagnostic event categories.
- **ClickConsistencyEvent.java** — Stores one immutable local diagnostic event with session ID, message and timestamp.
- **ClickConsistencyEventLog.java** — Maintains a synchronized bounded process-local diagnostic log.
- **ClickConsistencyReportFormatter.java** — Formats session totals, interval variability, score, rolling windows and detected changes into readable text.
- **ClickConsistencyService.java** — Coordinates validation, analysis, optional repository storage, filtering, bounded history, diagnostics and report formatting.

**Integration required:** an approved input adapter must supply ordered click timestamps before the analysis can be used with live gameplay. The prototype does not collect mouse input, inspect Minecraft/Forge events or packets, identify players, issue automated cheat verdicts or apply punishments. The score and variability bands are descriptive mathematical summaries, not evidence of cheating. Storage and diagnostics are in memory. No GUI, persistence, Supabase, production registration, Core/development, Alpha Launcher or rank/permission changes are included. Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.


## ClickDistributionAnalyzer Prototype

Folder: `Prototypes/ClickDistributionAnalyzer/`

Created a 32-file Java prototype expanding the original finite-double sample collector into a caller-driven numeric distribution-analysis pipeline. The original source did not define the unit or meaning of its values, so the compatibility facade preserves its generic numeric behavior and the new analysis treats inputs as generic finite observations.

### Java files created

- **ClickDistributionAnalyzer.java** — Compatibility facade preserving addValue, getCount, getValues, getMean and clear, including rejection of NaN and infinite inputs.
- **ClickDistributionSettings.java** — Immutable maximum dataset size, history limit, histogram bucket count and top-frequency limit, with bounded defaults.
- **ClickDistributionDataset.java** — Immutable named dataset containing a defensive copy of numeric observations and a caller-supplied capture timestamp.
- **ClickDistributionValidationIssue.java** — Identifies an invalid dataset field or observation index with an explanation.
- **ClickDistributionValidationResult.java** — Exposes an immutable collection of validation issues and a validity check.
- **ClickDistributionValidator.java** — Checks dataset identity, configuration, sample limits, capture time and each observation for null, NaN or infinity.
- **DistributionPercentile.java** — Small immutable percentile/value pair model for future percentile-specific presentation.
- **DistributionQuantiles.java** — Stores minimum, first quartile, median, third quartile, maximum and interquartile range.
- **DistributionStatistics.java** — Stores count, unique-value count, sum, mean, population variance and standard deviation, minimum, maximum, range, skewness and excess kurtosis.
- **DistributionBucket.java** — Represents one histogram interval, count and whether its upper edge is included.
- **DistributionHistogram.java** — Wraps ordered histogram buckets in an immutable collection.
- **DistributionFrequency.java** — Represents one exact numeric value and its occurrence count.
- **DistributionFrequencyTable.java** — Provides an immutable ranking of the most frequent exact values.
- **DistributionOutlier.java** — Identifies an observation outside a Tukey 1.5-IQR fence and retains its original source index.
- **DistributionOutlierAnalysis.java** — Stores lower/upper Tukey fences and an immutable list of statistical outlier flags.
- **DistributionShape.java** — Defines neutral distribution-shape labels based on skewness, including insufficient data.
- **DistributionAnalysis.java** — Combines dataset identity, aggregate statistics, quantiles, histogram, frequency ranking, outlier analysis and shape.
- **DistributionResultCode.java** — Defines typed accepted, invalid, duplicate and not-found operation outcomes.
- **DistributionResult.java** — Returns a typed result, explanatory message and optional analysis payload.
- **DistributionAnalyzerEngine.java** — Sorts observations and computes online population moments, interpolated quartiles, configurable histogram buckets, exact-value frequencies, Tukey outliers and a neutral skewness label.
- **DistributionRepository.java** — Defines a replaceable dataset save/find/list/remove/clear storage contract.
- **InMemoryDistributionRepository.java** — Implements synchronized insertion-ordered process-local dataset storage and immutable list snapshots.
- **DistributionQuery.java** — Carries an optional normalized dataset-ID substring.
- **DistributionFilter.java** — Filters dataset snapshots case-insensitively without mutating repository contents.
- **DistributionHistoryEntry.java** — Associates an analysis with the caller-supplied analysis timestamp.
- **DistributionHistory.java** — Defines add/list/clear operations for bounded analysis history.
- **InMemoryDistributionHistory.java** — Maintains synchronized newest-first process-local history with a configured retention limit.
- **DistributionEventType.java** — Defines local accepted, rejected and dataset-removed diagnostic categories.
- **DistributionEvent.java** — Stores one immutable diagnostic event with dataset ID, message and timestamp.
- **DistributionEventLog.java** — Maintains a synchronized bounded process-local diagnostic log and defensive snapshots.
- **DistributionReportFormatter.java** — Formats sample counts, central tendency, spread, quartiles, skewness, kurtosis, outlier count and histogram size into readable text.
- **DistributionService.java** — Coordinates validation, analysis, optional repository storage, filtering, bounded history, diagnostics and report formatting.

**Integration required:** an approved caller must supply the dataset and define the domain-specific meaning and units of its values. The prototype does not collect live input, inspect Minecraft/Forge events or packets, infer CPS, identify players, issue cheat verdicts or apply punishments. Outlier flags and distribution-shape labels are descriptive statistics only. Storage and history are in memory. No GUI, persistence, Supabase, production registration, Core/development, Alpha Launcher or rank/permission changes are included. Compilation, tests, Java 8/Forge compatibility and in-game behavior have not been verified.


## ClickIntervalAnalyzer Prototype

Folder: `Prototypes/ClickIntervalAnalyzer/`

Created a 31-file Java prototype expanding the original finite-double collector into a separate, caller-driven timestamp interval-analysis pipeline. The original source did not define the unit or meaning of its stored doubles. Its five public methods and finite-value behavior are preserved by the compatibility facade; click timing is analyzed only through an explicit session of millisecond timestamps.

### Java files created

- **ClickIntervalAnalyzer.java** — Preserves the original `addValue(double)`, `getCount()`, `getValues()`, `getMean()` and `clear()` API. It continues to accept finite doubles only, returns an immutable defensive copy, returns `0.0D` for an empty mean, and adds a separate timestamp-session analysis entry point without reinterpreting legacy values.
- **ClickIntervalSettings.java** — Defines immutable, bounded limits for timestamp count, histogram bucket count, retained history and interval-window size, with a default configuration.
- **ClickIntervalSession.java** — Holds a session identifier, a defensive immutable copy of caller-supplied millisecond timestamps, and the capture timestamp.
- **ClickIntervalValidationIssue.java** — Identifies a validation field, optional timestamp index and human-readable reason.
- **ClickIntervalValidationResult.java** — Exposes an immutable issue list and a single validity check.
- **ClickIntervalValidator.java** — Rejects missing sessions/IDs/timestamp lists, fewer than two timestamps, oversized sessions, null or negative timestamps, timestamps out of chronological order, and negative capture times.
- **ClickIntervalSample.java** — Represents one interval between adjacent timestamps, including source indexes, start/end timestamps and elapsed milliseconds.
- **ClickIntervalQuantiles.java** — Stores minimum, first quartile, median, third quartile, maximum and interquartile range.
- **ClickIntervalStatistics.java** — Stores interval count, minimum/maximum/mean/median duration, population standard deviation, coefficient of variation, median absolute deviation and the descriptive event rate per second.
- **ClickIntervalBucket.java** — Represents one histogram bucket with lower/upper millisecond boundaries, count and upper-bound inclusion metadata.
- **ClickIntervalHistogram.java** — Provides an immutable ordered list of histogram buckets.
- **ClickIntervalOutlier.java** — Records an interval index and duration flagged outside the statistical Tukey fences.
- **ClickIntervalOutlierAnalysis.java** — Stores the lower/upper 1.5-IQR fences and an immutable list of flagged interval observations.
- **ClickIntervalWindow.java** — Stores the starting interval index, interval count and average duration for one consecutive analysis window.
- **ClickIntervalTrend.java** — Represents the comparison between early and later window means as insufficient data, stable, increasing or decreasing, with both means and their difference.
- **ClickIntervalAnalysis.java** — Immutable aggregate containing session identity, timestamp/interval totals, elapsed time, individual intervals, statistics, quantiles, histogram, outlier analysis, windows and trend.
- **ClickIntervalAnalyzerEngine.java** — Converts adjacent timestamps into intervals and calculates interpolated quartiles, population spread, CV, MAD, event rate, equal-width histogram buckets, Tukey outliers, fixed-size windows and a descriptive first-half/second-half trend.
- **ClickIntervalResultCode.java** — Defines accepted, invalid-session, duplicate-session, not-found, removed and cleared operation outcomes.
- **ClickIntervalResult.java** — Carries a typed result code, explanation and optional analysis payload.
- **ClickIntervalRepository.java** — Defines the replaceable save/find/list/remove/clear contract for session records.
- **InMemoryClickIntervalRepository.java** — Implements synchronized insertion-ordered process-local session storage and immutable list snapshots; duplicate or blank IDs are rejected.
- **ClickIntervalQuery.java** — Normalizes an optional session-ID substring filter using `Locale.ROOT`.
- **ClickIntervalFilter.java** — Filters session snapshots by case-insensitive ID substring without mutating repository contents.
- **ClickIntervalHistoryEntry.java** — Wraps one immutable analysis as a history record.
- **ClickIntervalHistory.java** — Defines add/list-newest-first/clear operations for analysis history.
- **InMemoryClickIntervalHistory.java** — Implements synchronized newest-first in-memory analysis history with a configured retention cap and defensive snapshots.
- **ClickIntervalEventType.java** — Defines local analysis-accepted, analysis-rejected, session-removed and history-cleared diagnostic categories.
- **ClickIntervalEvent.java** — Stores one immutable local diagnostic event with type, optional session ID, message and caller-supplied timestamp.
- **ClickIntervalEventLog.java** — Maintains a synchronized, bounded, newest-first diagnostic log with immutable snapshots.
- **ClickIntervalReportFormatter.java** — Produces a readable text report containing session totals, elapsed time, interval statistics, variability, rate, outlier count, histogram size and trend direction.
- **ClickIntervalService.java** — Coordinates validation, analysis, optional repository storage, duplicate checks, history, local events, filtering, removal and report formatting.

**Integration required:** an approved input adapter must supply ordered click timestamps before this can analyze live gameplay. The prototype does not collect mouse input, subscribe to Minecraft/Forge events, inspect packets, identify players, issue automated cheat verdicts or apply punishments. Tukey outliers and trend labels are descriptive statistical outputs, not proof of automation or misconduct. Repository, history and diagnostics are process-local only. No GUI, disk/database persistence, Supabase, network activity, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher or rank/permission changes are included. Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.


## ClickRhythmAnalyzer Prototype

Folder: `Prototypes/ClickRhythmAnalyzer/`

Created a 32-file Java prototype expanding the original non-negative `long` sample collector into a separate, caller-driven timestamp rhythm-analysis pipeline. The original sample API and its behavior are retained. Because the original source did not define the meaning or unit of a sample, existing samples remain opaque values and are never treated as timestamps.

### Java files created

- **ClickRhythmAnalyzer.java** — Preserves record/getCount/getSamples/getAverage/clear and non-negative sample acceptance; adds a separate explicit millisecond-timestamp analysis entry point without reinterpreting legacy samples.
- **RhythmSettings.java** — Defines bounded timestamp, histogram, history and window limits plus configurable CV bands and relative pattern tolerance.
- **RhythmSession.java** — Stores an immutable defensive copy of caller-supplied timestamps, session ID and capture timestamp.
- **RhythmValidationIssue.java** — Represents one validation finding with field, optional timestamp index and readable explanation.
- **RhythmValidationResult.java** — Exposes immutable validation findings and an overall validity check.
- **RhythmValidator.java** — Validates session identity, capture time, timestamp count, null/negative values and strict chronological ordering.
- **RhythmInterval.java** — Represents elapsed milliseconds between adjacent timestamp samples and retains the source interval index.
- **RhythmStatistics.java** — Stores count, minimum, maximum, mean, median, population standard deviation, coefficient of variation, median absolute deviation and descriptive rate.
- **RhythmQuantiles.java** — Stores interpolated minimum, first quartile, median, third quartile, maximum and IQR.
- **RhythmBucket.java** — Represents one histogram range, count and upper-edge inclusion.
- **RhythmHistogram.java** — Wraps ordered histogram buckets in an immutable collection.
- **RhythmWindow.java** — Stores one consecutive interval window's start index, count, mean and population standard deviation.
- **RhythmTrend.java** — Describes early-versus-late window behavior as insufficient, stable, slowing or speeding.
- **RhythmPatternClass.java** — Defines SHORT, ON_BEAT and LONG relative interval categories; descriptive labels only.
- **RhythmPatternPoint.java** — Associates an interval with its relative deviation from the session median and its pattern category.
- **RhythmPatternSummary.java** — Aggregates the immutable interval classification sequence, category totals and adjacent repeated-category count.
- **RhythmAnalysis.java** — Combines session totals, interval samples, statistics, quantiles, histogram, pattern summary, windows and trend.
- **RhythmAnalyzerEngine.java** — Derives adjacent intervals and calculates population spread, CV, MAD, interpolated quantiles, histogram, relative pattern labels, window summaries and coarse trend.
- **RhythmResultCode.java** — Defines accepted, invalid, duplicate, not-found, removed and cleared operation statuses.
- **RhythmResult.java** — Carries a typed operation status, readable message, optional analysis and validation result.
- **RhythmRepository.java** — Defines a replaceable save/find/list/remove/clear contract for analyzed sessions.
- **InMemoryRhythmRepository.java** — Implements synchronized insertion-ordered process-local storage with immutable list snapshots and duplicate-ID rejection.
- **RhythmHistoryEntry.java** — Associates an immutable analysis with the caller-supplied history timestamp.
- **RhythmHistory.java** — Defines add/list-newest-first/clear operations for replaceable analysis history.
- **InMemoryRhythmHistory.java** — Maintains synchronized newest-first in-memory history with bounded retention.
- **RhythmEventType.java** — Defines local accepted, rejected, removed and history-cleared diagnostic categories.
- **RhythmEvent.java** — Stores one immutable local diagnostic event with type, optional session ID, message and timestamp.
- **RhythmEventLog.java** — Maintains a synchronized bounded newest-first process-local event log with defensive snapshots.
- **RhythmQuery.java** — Normalizes an optional session-ID substring filter using Locale.ROOT.
- **RhythmFilter.java** — Filters analysis snapshots by case-insensitive session ID without mutating repository contents.
- **RhythmReportFormatter.java** — Formats validation findings and analysis metrics into readable plain text and explicitly disclaims cheat verdicts.
- **RhythmService.java** — Coordinates validation, analysis, duplicate checks, optional repository/history storage, local events, filtering, removal and report formatting.

**Integration required:** an approved caller must provide ordered click timestamps in milliseconds. The prototype calculates descriptive interval statistics, variability, median-relative rhythm classes, histogram buckets, window summaries and an early-versus-late trend. It does not collect mouse input, subscribe to Minecraft/Forge events, inspect packets, identify players, issue cheat verdicts or apply punishments. Rhythm classes and regularity are not proof of automation. Repository, history and diagnostics are in-memory only. No GUI, persistence, Supabase, network activity, telemetry, production registration, Core/development, Alpha Launcher or rank/permission changes are included. Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.


## DectectionCenter — Combined Detection Center Prototype

Added `src/main/java/com/alpharip/staffmod/Prototypes/DectectionCenter/` containing 54 separate feature prototypes, each with its own folder, nine Java files and dedicated README. Eighteen shared Core Java files provide the bounded event bus, registry, common validation, basic privacy redaction, cross-feature workspace, and two coordinated workflows.

- **Signal-to-alert workflow:** `DetectionCenter.getWorkflow().processSignal(...)` coordinates event capture, blacklist/optional whitelist/ignore checks, SHA-256 event deduplication, per-identifier cooldown, score severity, configurable repeat escalation, suppression, routing, alert creation, history, aggregation, timeline, logging and investigation records.
- **Investigation preparation workflow:** `DetectionCenter.getInvestigationWorkflow().prepare(request)` joins case evidence, replay references, screenshot-reference validation, timeline filtering, configurable privacy redaction, checklist progress, replay interpolation, review-mode checks and in-memory CSV preparation.

The original idea classes retain their existing public APIs and in-memory behavior in isolated packages. The original 54 source files have been removed from `staffops/ideas/` after migration.

This remains a prototype framework. Inputs and policies are caller-supplied. It does not collect live Minecraft/Forge events, inspect packets, identify players, issue automated cheat verdicts or punishments, capture screenshots, fetch replay data, write export files, or add persistence, networking, Supabase or GUI functionality. The default policy is permissive, does not require a whitelist, and does not apply repeat-count escalation until the caller supplies thresholds. Permission state is caller-supplied; Alpha rank and permission rules are unchanged. Privacy redaction is basic, not a complete security guarantee. Compilation and tests have not been verified.
