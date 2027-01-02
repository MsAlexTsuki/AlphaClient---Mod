# Alpha StaffMod Prototype Implementation Guide

### Recent prototype maintenance
- Added `Prototypes/ChatFilter/` with 23 Java files for grouped, priority-ordered chat rules, five matching strategies, four actions, validation, search and export formatting.
- Added `Prototypes/ChatEvidenceSnippetCutter/` with 20 Java files for bounded caller-driven chat transcript capture, snippet selection by index or time, context lines, search and plain-text formatting.
- Added the `ChatDetectedEventTimers expansion` folder with 16 dedicated `ChatEventTimers*.java` files for manual named countdown management; the existing chat-detection prototype remains separate and unchanged.
- Moved the SafeLogoutAdvisor prototype into `Kitmap & HCF/HCF/` without changing its 17 Java source files.
- Reformatted AttackRestrictionSettings and InteractionConfig for readable, explicit settings access.
- Expanded BlockCounterHud inventory models with section-aware filtering, retained threshold alerts, and snapshots that include bounded history and alerts; the original Forge HUD class was left unchanged.
- Replaced the BlockCounterHud README inventory with file-specific descriptions for all 44 Java files.
- Hardened BestMomentMarker snapshot validation and guarded revision overflow in mark, remove, and clear operations.
- Hardened BedwarsOverlay stored-state restoration and guarded revision overflow; reformatted its snapshot, validation, result, and in-memory store classes.
- Hardened anticheat prototype threshold validation so similarity and clustering reject `NaN` and infinite values instead of silently returning misleading results or creating arbitrary clusters.
- Standardized Combat, Movement and Packet anomaly history queries to return newest-first results whether or not a filter is supplied.
- Kept Movement and Packet dashboard entry lists aligned with their configured bounded event histories, preventing the dashboard view from growing after old events are evicted.

## ChatFilter prototype

Folder: `Prototypes/ChatFilter/`

- **ChatFilter.java** — Compatibility facade preserving the original keyword API, case-insensitive substring matching, hideNonMatches behavior and immutable keyword snapshot.
- **ChatFilterAction.java** — Defines SHOW, HIDE, HIGHLIGHT and REPLACE actions for matched rules.
- **ChatFilterController.java** — Provides UI-neutral rule/group management, evaluation and snapshot operations.
- **ChatFilterDecision.java** — Carries immutable status, action, original/output text and matched-rule metadata.
- **ChatFilterExportFormatter.java** — Formats rules as escaped tab-separated text without file-system or clipboard access.
- **ChatFilterGroup.java** — Defines an immutable named group with an enable state.
- **ChatFilterGroupRepository.java** — Defines group insertion/replacement, lookup, removal and snapshot operations.
- **ChatFilterMatch.java** — Stores the matched rule and the original-text start/end offsets.
- **ChatFilterMatchMode.java** — Defines substring, exact, prefix, suffix and regular-expression matching.
- **ChatFilterRequest.java** — Carries caller-supplied chat text, optional source label and receive timestamp.
- **ChatFilterResultCode.java** — Defines stable outcomes for matched, unmatched, disabled and invalid evaluations.
- **ChatFilterRule.java** — Defines an immutable pattern rule with group, action, priority, replacement and enable/case flags.
- **ChatFilterRuleMatcher.java** — Implements five matching strategies and returns the first matching text range.
- **ChatFilterRuleRepository.java** — Defines rule insertion/replacement, lookup, removal, snapshot, count and clear operations.
- **ChatFilterRuleSearchQuery.java** — Defines bounded rule-search text and case-sensitivity options.
- **ChatFilterRuleSearchService.java** — Searches rule IDs, patterns and group IDs without mutating stored rules.
- **ChatFilterService.java** — Coordinates validation, rule/group management, priority ordering and first-match decisions.
- **ChatFilterSettings.java** — Defines global enable state and limits for rule count, input length and pattern length.
- **ChatFilterSettingsValidation.java** — Provides an immutable list of settings validation errors.
- **ChatFilterSettingsValidator.java** — Validates rule, input and pattern limits before service creation.
- **ChatFilterSnapshot.java** — Provides an immutable view of current settings, rules and groups.
- **InMemoryChatFilterGroupRepository.java** — Implements synchronized insertion-ordered process-local group storage.
- **InMemoryChatFilterRuleRepository.java** — Implements synchronized insertion-ordered process-local rule storage with defensive snapshots.

The prototype provides caller-driven rule evaluation with five matching strategies, four actions, optional groups, deterministic priority order, validation, search and text export. Existing `ChatWordFilter`, `StaffChatFilter`, `StaffChatSearch` and `ChatTriage` files were inspected and left unchanged. No Forge listener or live chat UI integration is included; compilation and runtime behavior remain unverified.

---

## ChatEvidenceSnippetCutter prototype

Folder: `Prototypes/ChatEvidenceSnippetCutter/`

- **ChatEvidenceSnippetCutter.java** — Preserves the original constants, constructors, caller-driven append method, zero-based end-exclusive cut behavior, immutable text snapshot and invalid-range exception while exposing the expanded service.
- **EvidenceLine.java** — Immutable transcript line with sequence number, text, optional source label and capture timestamp.
- **EvidenceSnippet.java** — Immutable selected transcript fragment with capture time, selection description, plain-text conversion and line count.
- **EvidenceSnippetRequest.java** — Selects by zero-based index range or inclusive timestamp range, with optional context lines before and after the selected range.
- **EvidenceSnippetResult.java** and **EvidenceSnippetStatus.java** — Represent immutable selection outcomes and stable status codes for invalid input, empty ranges and configured limits.
- **EvidenceSnippetSettings.java**, **EvidenceSnippetSettingsValidation.java** and **EvidenceSnippetSettingsValidator.java** — Define and validate enable state, rolling capacity, line length, snippet length and source-label retention.
- **EvidenceSnippetRepository.java** and **InMemoryEvidenceSnippetRepository.java** — Define and implement ordered, synchronized process-local transcript storage with defensive snapshots.
- **EvidenceSnippetClock.java** and **SystemEvidenceSnippetClock.java** — Provide an injectable clock boundary and its system-clock implementation.
- **EvidenceSnippetSearchQuery.java**, **EvidenceSnippetSearchMatch.java** and **EvidenceSnippetSearchService.java** — Provide bounded case-sensitive or case-insensitive transcript search, optionally including retained source labels.
- **EvidenceSnippetExportFormatter.java** — Formats selected snippets with optional timestamps and source labels; it does not write files or access the clipboard.
- **EvidenceSnippetSnapshot.java** — Exposes an immutable transcript view with enabled state, configured capacity and current lines.
- **EvidenceSnippetService.java** — Coordinates caller-driven capture, rolling retention, index/time selection, context expansion, bounded search, line removal and snapshots.
- **EvidenceSnippetController.java** — Exposes UI-neutral capture, snippet creation, search, formatting, removal and clear operations.

The prototype stores transcript lines in memory and requires a caller to supply chat content. It does not install a Forge listener, capture chat automatically, submit evidence, enforce ranks or integrate with AlphaClient Core. Compilation and in-game behavior remain unverified.

---

## Prototype location — required folder

**All standalone prototypes belong in `src/main/java/com/alpharip/staffmod/Prototypes/`.**

This README is stored directly beside `staffops/` in `src/main/java/com/alpharip/staffmod/`. When creating, extending, or inspecting a prototype, use `Prototypes/` first. Do not create a new prototype beside `staffops/` and do not place a prototype under `staffops/ideas/` unless the user explicitly asks for an idea note there. Keep `staffops/` for its separate ideas/done workflow. The package-root files, including `StaffMod.java`, are not prototype folders.

The previous repository-root `Prototypes/` directory has been moved into `src/main/java/com/alpharip/staffmod/Prototypes/`. The existing prototype folders were retained during the move; their contents were not rewritten. The `CHANGELOG.md`, `staffops/`, `Prototypes/`, and this README are now grouped under `src/main/java/com/alpharip/staffmod/`.

This document is the implementation checklist for Java prototype source in `src/main/java/com/alpharip/staffmod/Prototypes/` on branch `mod-ideas`.

- Scope inspected: the complete `src/main/java/com/alpharip/staffmod/Prototypes/` tree on `mod-ideas`.
- Current inventory: **5,352 Java files across 163 top-level prototype folders** in `src/main/java/com/alpharip/staffmod/Prototypes/`, counted from the current recursive Git tree.
- Current branch source inventory: **7,030 Java files** — 5,329 in `Prototypes/`, 1,220 in `staffops/ideas/`, and 458 in `staffops/done/`. No Java files are present directly at the `staffmod/` package root.
- This is a prototype roadmap, not a claim that these modules are production-ready.
- The existing source idea files under `staffops/ideas/` are not included in this inventory.
- Do not copy these prototypes into AlphaClient Core or `development` unless that work is separately and explicitly authorized.
- Do not change Alpha Launcher unless the user explicitly authorizes that exact scope.
- Do not add Supabase calls, schemas, migrations, credentials, or remote persistence unless the user explicitly authorizes that exact scope.
- Keep existing features and the established Alpha rank/permission rules unchanged. Staff Dashboard screens must use the real staff authorization layer when that integration is separately approved; local prototype data must never grant permissions.
- Target environment: Minecraft 1.8.9, Forge 11.15.1.2318, Java 8 / current project ForgeGradle setup. Confirm the actual build configuration before selecting APIs.

## AlphaCoinsSystem — payment-method and authenticated wallet prototype

Prototype folder: `Prototypes/AlphaModules/AlphaCoinsSystem/`

### Existing local payment-method flow

- `AlphaCoinsSystem.java` — exposes the AlphaCoins payment method and local provider/service.
- `AlphaCoinsBalanceProvider.java` — local/provider boundary for balance read, debit, and credit operations.
- `AlphaCoinsPaymentRequest.java` — validates request ID, account ID, item ID, and positive amount.
- `AlphaCoinsPaymentService.java` — local checkout validation, balance check, provider debit, receipt creation, and instance-scoped retry handling.
- `AlphaCoinsPaymentReceipt.java` — local checkout receipt model.
- `AlphaCoinsPaymentStatus.java` — local checkout outcome states.
- `InMemoryAlphaCoinsBalanceProvider.java` — process-local test provider; data is lost when the process ends.

### Authenticated shared-wallet payment flow

- `AlphaCoinsSessionProvider.java` — boundary for the signed-in Alpha Account UUID and access token. The prototype does not assume or implement the Core login integration.
- `AlphaCoinsAccountService.java` — reads the authenticated wallet, loads recent ledger transactions, and submits purchase requests to the Supabase RPC endpoints `get_my_alpha_coins_wallet`, `get_my_alpha_coins_transactions`, and `spend_alpha_coins`. It validates the session/account UUID, item ID, positive amount, UUID request ID, and description length; checks the returned account identity; and uses bounded HTTP timeouts.
- `AlphaCoinsWalletSnapshot.java` — immutable wallet balance/account snapshot.
- `AlphaCoinsTransaction.java` — immutable transaction-ledger row model.
- `AlphaCoinsPaymentResult.java` — retained the existing local prototype result API and was extended to carry authenticated RPC result status, transaction/account/item IDs, amount, and returned balance. No duplicate result class was added.

### Boundaries and verification

- The authenticated flow relies on backend RPC functions and policies already being deployed and correctly enforcing authentication, atomic debit, and durable request idempotency. Client-side checks do not replace backend enforcement.
- The prototype does not include backend SQL/migrations, a concrete `AlphaCoinsSessionProvider` implementation, Store checkout wiring, or AlphaClient Core integration.
- The local in-memory provider is not suitable for real purchases or production rewards.
- Compilation, RPC connectivity, backend policy behavior, and in-game checkout behavior have not been verified.

## Safe Logout Advisor

Folder: `Kitmap & HCF/HCF/SafeLogoutAdvisor/`

- **SafeLogoutAdvisor.java** — Preserves the original idea's enabled flag and record-management API while exposing the module metadata. Connect its enabled state to the module configuration before production use.
- **SafeLogoutConfig.java** — Holds the enable state, estimated combat-tag duration, and nearby-enemy warning radius. The duration is a client-side estimate and must match the target server's actual combat-tag rules before it can be treated as reliable.
- **CombatTagTracker.java** and **CombatTagState.java** — Track the timestamp of observed combat activity and calculate the remaining estimated tag duration. Connect combat observations to the correct client events; this does not read an authoritative server combat tag.
- **CombatTagSource.java** and **NearbyEnemySource.java** — Define adapters for combat-tag observations and already-classified nearby enemies. Implement these against the approved client/server context; do not infer enemy/faction status from proximity alone.
- **NearbyPlayer.java** — Carries a candidate player's name, distance, and externally determined enemy flag. Verify distance inputs and enemy classification in the adapter.
- **LogoutRiskType.java**, **LogoutRisk.java**, and **LogoutRiskSnapshot.java** — Represent immutable risk reasons and an assessment snapshot. Verify ordering and display behavior with multiple simultaneous risks.
- **LogoutRiskEvaluator.java** — Combines active estimated combat tags and nearby-enemy candidates using the configured radius. Test duration boundaries, disabled state, and empty input.
- **SafeLogoutAdvisorService.java** — Collects adapter data and creates a risk snapshot. Handle unavailable/stale sources and world/server transitions before production integration.
- **DisconnectDecision.java**, **DisconnectAction.java**, and **SafeLogoutController.java** — Decide whether to proceed immediately or request confirmation, while keeping the original disconnect action behind an explicit callback.
- **SafeLogoutConfirmationGui.java** — Displays detected reasons and offers Cancel or Disconnect. Verify layout at small resolutions and ensure the callback invokes the original disconnect action only after explicit confirmation.
- **SafeLogoutGuiHook.java** — Provides the entry point for an approved disconnect-button hook. It does not install a Mixin, patch the vanilla GUI, or register itself automatically; production hook integration remains required.

The prototype is local-only and uses no Supabase or remote persistence. Combat-tag timing is estimated from client-observed activity, and enemy classification must be supplied by an adapter. No automatic logout prevention beyond the confirmation screen is implemented.

---

## Safe Point Pointer

Folder: `Prototypes/SafePointPointer/`

- **SafePoint.java** — Stores the selected world and integer destination coordinates.
- **PlayerPosition.java** — Carries a validated player position, world identity, and view yaw supplied by a client adapter.
- **SafePointSnapshot.java** — Exposes the destination, absolute bearing, 3D distance, horizontal distance, and relative HUD direction.
- **SafePointConfig.java** — Holds local enable, distance/coordinate display, and HUD-position settings.
- **SafePointRepository.java** and **InMemorySafePointRepository.java** — Define and provide the active destination repository.
- **PlayerPositionSource.java** — Defines the adapter boundary for reading the current player/world position.
- **SafePointNavigation.java** — Preserves the original +X-based bearing and 3D distance calculations, adds horizontal distance, and converts the bearing to a player-relative HUD direction.
- **SafePointPointerService.java** — Coordinates the selected point, configuration, and immutable navigation snapshots.
- **SafePointStorage.java** — Saves and loads one versioned local properties file. The caller must supply the file path; no default path is assumed.
- **SafePointPointerController.java** — Provides UI operations to set the current block position, clear the point, retrieve navigation state, and explicitly save/load local data.
- **SafePointPointerGui.java** — Provides an initial in-game screen to set the current position as the destination or clear it.
- **SafePointHudRenderer.java** — Draws destination details and a player-relative arrow when invoked by a HUD render callback.
- **SafePointHudHook.java** — Defines the overlay integration boundary; it is not registered automatically and does not install a Mixin.
- **SafePointPointer.java** — Preserves the original public constants, nested `Point` shape, and `setTarget`, `getTarget`, `clear`, `bearingDegrees`, and `distance` methods.

The prototype includes local-only persistence with an explicitly supplied file path. The current GUI does not expose save/load controls. A concrete Minecraft player-position adapter, approved menu entry, and registered HUD overlay hook are still required. No Supabase, remote persistence, server integration, or AlphaClient Core/`development` integration is included. Compilation, storage recovery, coordinate/yaw behavior in-game, and HUD rendering have not been verified.

---


## Craftability Tooltip

Folder: `Prototypes/CraftabilityTooltip/`

- **CraftabilityTooltip.java** — Owns the standalone module lifecycle, retains the original enabled/missing-ingredient/storage settings, and registers the Forge tooltip listeners when explicitly started.
- **CraftabilitySettings.java** and **CraftabilitySettingsStorage.java** — Hold and persist local settings in `config/alphaclient/craftability-tooltip.properties`.
- **CraftabilityRecipeCatalog.java** and **CraftabilityRecipeExtractor.java** — Index recipe outputs and extract ingredients from vanilla shaped/shapeless and Forge 1.8.9 OreDictionary shaped/shapeless recipes.
- **CraftabilityRecipe.java** and **CraftabilityIngredient.java** — Represent supported recipe outputs and ingredient choices, including OreDictionary alternatives.
- **CraftabilityInventoryScanner.java** — Counts the player's main inventory. The optional storage setting also reads non-player inventory slots in the currently open container; it does not scan nearby world chests.
- **CraftabilityCalculator.java**, **CraftabilityResult.java**, and **CraftabilityIngredientStatus.java** — Allocate available stacks to recipe slots and report which ingredients are available or missing.
- **CraftabilityTooltipHandler.java** — Adds recipe status and ingredient rows while hovering items in container/inventory screens.
- **CraftabilityTooltipRenderer.java**, **CraftabilityTooltipKey.java**, **TooltipRenderPlan.java**, and **TooltipIconRow.java** — Match the tooltip text and render events and draw small item icons beside the ingredient rows.
- Dynamic special recipes and mod-specific recipe classes without a stable exposed ingredient list are skipped rather than guessed.
- The prototype is local-only. It does not craft items, move inventory stacks, use Supabase, or modify Easy Craft.
- Call `start()` and `stop()` from an approved module lifecycle. No AlphaClient Core integration, Mixin, or menu entry is installed automatically.
- Compilation, Forge event compatibility, tooltip layout, recipe coverage, storage counting, and in-game behavior have not been verified.



## Searchable Items (SI)

Folder: `Prototypes/SearchableItems/`

- **SearchableItems.java** — Owns the standalone SI lifecycle, builds the item and recipe catalogues, and exposes an explicit `open()` entry point.
- **SIItemRegistry.java** and **SIItemEntry.java** — Build item-variant entries and precompute registry, mod, tooltip, OreDictionary, and creative-tab search metadata.
- **SIItemSearchQuery.java** and **SIItemSearchService.java** — Provide name/registry search, `@mod`, `#tooltip`, `$ore`, and `%tab` filters, AND matching within a query group, OR groups separated by `|`, and a bounded result cache.
- **SIItemCategoryService.java**, **SIItemGridLayout.java**, and **SIController.java** — Provide creative-tab filtering, browser state, paging, item selection, and favourite actions.
- **SIRecipe.java**, **SIRecipeIngredient.java**, **SIRecipeType.java**, **SIRecipeExtractor.java**, **SIRecipeIndex.java**, and **SIRecipeViewModel.java** — Normalize and index supported vanilla shaped/shapeless crafting, Forge 1.8.9 OreDictionary crafting, and vanilla furnace smelting recipes. Reverse ingredient lookups power the Uses view.
- **SIGuiScreen.java**, **SIGuiRenderer.java**, and **SIRecipePanelRenderer.java** — Render the standalone item browser, item/mod details, search syntax, and recipe/ingredient previews.
- **SIFavoritesStore.java**, **SIConfig.java**, and **SIConfigStorage.java** — Store display preferences and NBT-sensitive favourites locally; the favourites reader remains compatible with the earlier ID-and-metadata format.
- JEI 1.8.9 search/filter and furnace-indexing patterns were researched as design references. SI retains its own classes, query model, rendering, storage, and recipe model. No JEI source file, asset, or runtime dependency is included. See `Prototypes/SearchableItems/THIRD_PARTY_NOTICES.md`.
- The prototype is read-only: it does not move stacks, craft items, or alter player inventories. It uses no Supabase or remote persistence.
- Call `start()` and `stop()` from an approved module lifecycle and expose `open()` through an approved UI/keybind entry. No AlphaClient Core/development integration or automatic keybind registration is included.
- Mod-specific dynamic recipes, brewing recipes, and fuel information are not currently indexed.
- Compilation, Forge API compatibility, search correctness, item variant coverage, recipe correctness, GUI layout, persistence recovery, and in-game behavior have not been verified.

## BanDurationReview — Ban Duration Review Prototype

Folder: `Prototypes/BanDurationReview/`

Expanded the original string-record foundation into a standalone, caller-driven proposal and manual-review workflow with 24 Java files and a dedicated README.

- **BanDurationReview.java** — Preserves the original public class and `addRecord`, `getRecords`, `isEnabled`, `setEnabled`, and `clear` methods, including null/blank filtering, accepted-string retention, unmodifiable defensive-copy retrieval, and the default enabled state. Exposes the structured service as an additional API.
- **BanDuration.java** — Represents temporary positive durations in seconds and permanent durations explicitly, without overloading a numeric sentinel.
- **BanDurationUnit.java** — Converts positive seconds, minutes, hours, days, and weeks with overflow-safe multiplication.
- **BanDurationProposal.java** — Stores proposal identity, target identity/display name, reason code/details, requested duration, proposer identity, and creation timestamp.
- **BanDurationGuideline.java** — Defines an optional caller-authored minimum/recommended/maximum reference and whether permanent duration is allowed; no default policy values are supplied.
- **BanDurationGuidelineSet.java** — Provides immutable lookup of supplied guidelines by reason code.
- **BanDurationGuidelineAssessment.java** — Reports no guideline, within-guideline, or outside-guideline status without making an approval decision.
- **BanDurationReviewStatus.java** — Defines pending, approved, rejected, and changes-requested workflow states.
- **BanDurationReviewDecision.java** — Stores reviewer identity, decision status, note, and decision timestamp.
- **BanDurationReviewRecord.java** — Combines one immutable proposal with its current status and ordered decision history.
- **BanDurationReviewSettings.java** — Configures open-queue capacity, history capacity, and whether reviewer notes are mandatory.
- **BanDurationReviewIssue.java** — Provides stable validation/error codes and readable messages.
- **BanDurationReviewValidation.java** — Exposes an immutable set of validation issues and an overall validity flag.
- **BanDurationReviewValidator.java** — Checks proposal identity and reason fields, duration presence, timestamps, reviewer identity, valid final decision status, and required notes.
- **BanDurationReviewSnapshot.java** — Provides an immutable point-in-time copy of the review queue.
- **BanDurationReviewEntry.java** — Associates a review state with its capture timestamp.
- **BanDurationReviewHistory.java** — Defines a replaceable add/snapshot/clear history boundary.
- **InMemoryBanDurationReviewHistory.java** — Implements bounded, synchronized, newest-first process-local history.
- **BanDurationReviewQuery.java** — Defines optional exact-match filters for status, target ID, reason code, and proposer ID.
- **BanDurationReviewFilter.java** — Applies those filters to a snapshot without mutating stored records.
- **BanDurationReviewSummary.java** — Aggregates total, pending, approved, rejected, changes-requested, and permanent-request counts.
- **BanDurationReviewResult.java** — Carries operation success, message, optional record, and validation details.
- **BanDurationReviewService.java** — Coordinates proposal submission, duplicate-ID rejection, open-review limits, manual decisions, self-review prevention, immutable snapshots, summaries, optional history capture, and optional guideline assessment. Approved and rejected proposals are final; changes-requested proposals can be reviewed again.
- **BanDurationReviewReportFormatter.java** — Formats queue summaries and individual proposals with their review history as readable text.

The original `staffops/ideas/BanDurationReview.java` was removed after its public API and behavior were retained in the prototype facade. The structured workflow is process-local and does not apply bans. No default offence/duration policy, automatic recommendation, server event hook, command, Staff Dashboard UI, reviewer authentication, rank/permission integration, durable storage, Supabase, AlphaClient Core, `development`, or Alpha Launcher integration is included. Production permission enforcement must use the existing authoritative staff permission layer. Compilation, tests, and runtime behavior are unverified.

## How to use this checklist

For each file, the note describes its current responsibility as indicated by the source and the work required before a production integration. A model/enum/DTO may need only validation, tests, and wiring; a GUI or event adapter usually needs more. Do not rewrite a file just because it appears in this list.

**Status meanings**
- **Present in prototype:** a Java source file exists and already contains the named model, calculation, GUI, or adapter boundary.
- **Integration required:** the file still needs to be connected to real Minecraft/Forge events, an approved module entry point, a menu, or another production source.
- **Verify:** compile and behavior have not been established by this inventory. Never mark a feature tested without running the relevant checks.

---

## Access Review Reminder

Folder: `AccessReviewReminder/`

- **AccessReviewEntry.java** — Represents one staff member's review record (identity/name, rank, last-reviewed date, review interval, next-review date, and status). Complete date/interval validation, stable identity handling, and status-boundary tests; ensure due/upcoming calculations use one consistent clock and timezone.
- **AccessReviewReminder.java** — Owns the reminder instance and entry operations (load, list, add, update, mark reviewed, remove, due count, upcoming count). Finish the lifecycle and error handling around loading; connect it only to an approved local storage path and authorized staff data source.
- **AccessReviewReminderGui.java** — Displays and manages review reminders. Complete selection, add/edit/remove/mark-reviewed interactions, empty/loading/error states, scrolling, and screen navigation; register it only through an approved Staff Dashboard entry and apply the real staff permission checks.
- **AccessReviewStorage.java** — Handles reminder persistence. Verify its serialization format, malformed-file handling, safe writes, directory creation, and compatibility/versioning; test save/load round trips and recovery from a corrupt or missing file.

## Accessibility Theme

Folder: `AccessibilityTheme/`

- **AccessibilityThemeGui.java** — Provides the prototype settings screen. Replace placeholder records with concrete accessibility controls and preview each setting; wire the controls to the client rendering/font/color systems only after the intended options and defaults are specified.
- **AccessibilityThemeSettings.java** — Holds local accessibility settings and records. Define the actual theme model (for example, text scale, contrast, color choices, and readable UI states) before adding fields; validate ranges and ensure settings can be applied consistently. The current file explicitly leaves the actual options undefined.

## Adjustable Third Person

Folder: `AdjustThirdPerson/`

- **AdjustableThirdPersonCameraDistance.java** — Stores rear/front camera distance settings and local configuration. Validate minimum/maximum values, load/save behavior, defaults, and malformed config recovery; expose settings to the actual camera calculation without changing vanilla behavior when disabled.
- **ThirdPersonOptionsGui.java** — Provides the standalone third-person options screen. Finish live slider/value feedback, reset/default behavior, bounds, and return navigation; make sure the layout works at supported resolutions.
- **ThirdPersonOptionsHooks.java** — Defines the hook methods for adding/opening the third-person options entry. Connect these methods to the actual Minecraft Options screen through the project's approved hook/transformer mechanism; prevent duplicate buttons and verify navigation. The source currently describes this hook as a prototype boundary, not an installed hook.

## Analytics — Combo Analysis

Folder: `anticheat-clientside/Combo Analysis/`

- **ComboAnalysisAfterFight.java** — Records hit timestamps and derives combo lengths from the configured hit-gap rule. Connect it to the correct combat hit events, define fight/session boundaries, handle duplicate/out-of-order timestamps, and test empty, single-hit, and long-gap cases.
- **ComboConfig.java** — Holds the maximum allowed gap between hits. Validate the configured range and define the exact boundary rule (equal to the threshold versus greater than it); expose approved settings if a GUI is added.
- **ComboResult.java** — Carries one completed combo analysis result. Verify that the result is immutable and contains the timestamps/statistics needed by the display or history; test duration and hit-count edge cases.
- **ComboSession.java** — Manages a live combo session (record hit, finish, cancel, finished state). Connect it to fight lifecycle events, prevent recording after completion, and ensure finish/cancel cannot create duplicate results.
- **ComboStats.java** — Calculates summary values such as hit count, combo count, longest combo, average interval, and largest gap. Verify denominator/empty-data handling and test the calculations against known timestamp sequences.

## Analytics — Target Switch

Folder: `anticheat-clientside/Target/`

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

## Cooldowns

Folder: `Kitmap & HCF/HCF/Cooldowns/`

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

**Integration boundary:** This is an independent prototype folder inside `Prototypes/`. It does not modify the existing `development` AimAssist, AlphaClient Core, rank permissions, or Alpha Launcher. No Supabase, remote persistence, attacks, or packet sending are included. Compile and in-game behavior have not been verified.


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

**Prototype boundary:** This is an independent Singleplayer prototype folder inside `Prototypes/`. It does not change AlphaClient Core, `development`, the normal player inventory GUI, Alpha Launcher, rank/permission rules, or Supabase. The book button is a hook component, not yet injected into the live Crafting Table screen. The adapter that safely transfers ingredients through the vanilla `ContainerWorkbench` and performs the requested craft is not implemented yet; the Craft button delegates to that adapter contract. The recipe catalog reads registered vanilla/Forge recipes, but custom recipe ingredient extraction may need additional adapters. Favorites are local-only. No compile, automated test, or in-game test is claimed because this branch contains no build configuration in the inspected tree and no runtime test was run.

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

**Private implementation pieces:** \`split(..)\` separates host and optional port; \`isDnsName(..)\` prevents colon-containing literals from being treated as DNS names; the private \`Address\` value holder carries host and port.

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
  - Uses \`ServerAddressNormalizer.matches(..)\` for compatibility.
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
- Uses \`Properties.store(..)\` with the comment \`Alpha Client - Auto Loading Server Profiles\`.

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
3. It supplies the loaded records to \`ServerProfileRegistry.replaceAll(..)\`.
4. A future Forge/Minecraft connection adapter detects a successful server connection and obtains the actual connected address.
5. That adapter calls \`ServerProfileAutoLoadController.onServerConnected(address)\` on the correct client thread.
6. The controller asks \`ServerProfileMatcher\` to select the best enabled binding.
7. The controller delegates the selected profile ID to \`ServerProfileActivationPort\`.
8. The production adapter validates and activates the existing AlphaClient profile.
9. When a binding is created, edited, enabled, disabled, or removed, the owning settings/lifecycle component saves \`registry.getAll()\` through \`ServerProfileStore.save(..)\`.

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
- The Launcher has a Minecraft-account linking data path. The inspected migration creates \`public.alpha_minecraft_accounts\` and an authenticated \`link_minecraft_uuid(..)\` flow to associate Minecraft UUIDs with an Alpha community profile.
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

The following counts are taken from the current `mod-ideas` Git tree. There are **63 top-level sibling directories** inside `Prototypes/`; all 63 contain Java source files, including the `Donator Modules/` collection. The counts do not imply that any folder is a complete or tested feature.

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
| `AlphaCoinsSystem/` | 8 |
| `AlphaCrashReporter/` | 33 |
| `anticheat-clientside/` | 1923 |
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
| `kitmap & HCF/` | 2 |
| `Customization/` | 33 |
| `Donator Modules/` | 18 |
| `gui/` | 1 |
| `hitbox/` | 4 |
| `Indicators/` | 7 |
| `Kitmap & HCF/` | 21 |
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
| **Total in prototype folders inside `Prototypes/`** | **679** |

## Historical Java Source Inventory Manifest

Snapshot: an older `mod-ideas` tree, commit/tree `ba25bc56f7196c3cb9f3b9d7cc74932469d4ac56`.
Historical count: **679 Java files across 62 prototype folders inside `Prototypes/`, plus 1 root-level Java file (680 total)**.
This manifest is retained as a historical snapshot and is not the current branch inventory. It excludes everything under `staffops/` and excludes non-Java files. A listed file being present does not mean it compiles, is registered, or has been tested. Use the current inventory figures at the top of this README instead.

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

- `AlphaCoinsBalanceProvider.java`
- `AlphaCoinsPaymentReceipt.java`
- `AlphaCoinsPaymentRequest.java`
- `AlphaCoinsPaymentResult.java`
- `AlphaCoinsPaymentService.java`
- `AlphaCoinsPaymentStatus.java`
- `AlphaCoinsSystem.java`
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

### `anticheat-clientside/`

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

### BuildSymmetryGuides/

- BlockCoordinates.java
- BuildSymmetryGuideConfig.java
- BuildSymmetryGuideStorage.java
- BuildSymmetryGuides.java
- BuildSymmetryGuidesEventHandler.java
- BuildSymmetryGuidesGui.java
- BuildSymmetryGuidesRenderer.java
- SymmetryAxis.java
- SymmetryCalculator.java
- SymmetryGuideColor.java
- SymmetryGuidePoint.java
- SymmetryGuideSnapshot.java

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

### `Kitmap & HCF/HCF/Cooldowns/`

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

Folder: `AlphaClans/` (a inside `Prototypes/`).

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

Folder: `MinecraftWindowAlphaClient/` (a inside `Prototypes/`).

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

Folder: `togglesneak/` (a inside `Prototypes/`).

- **ToggleSneak.java** — Holds local enabled/toggled state for sneak. It starts enabled but not toggled; disabling the module clears its active state.
- **ToggleSprint.java** — Holds local enabled/toggled state for sprint. It starts enabled but not toggled; disabling the module clears its active state.
- **ToggleMovementKeyBindings.java** — Registers separate user-configurable activation keybindings. Both default to unbound so the prototype does not take over an existing control.
- **ToggleMovementKeyHandler.java** — Consumes the activation key presses on client ticks and applies the states to Minecraft's existing vanilla sneak/sprint key bindings. It preserves physical keyboard/mouse input when a toggle is off, and releases movement keys while a GUI is open or the game is unfocused.
- **ToggleMovementRuntime.java** — Owns the two state models and event handler with explicit start/stop methods. It is not started automatically by AlphaClient Core.
- **assets/alphaclient/lang/en_US.lang** — Supplies the movement category and keybinding labels.

**Current status:** The standalone state models, configurable activation bindings, client-tick adapter, explicit runtime lifecycle, and English keybinding labels are present in source. Both modules start enabled with their toggled movement state off; assign activation keys in Options → Controls.

**Still missing / not verified:** The runtime is not wired into a client lifecycle or module menu, and no settings GUI or persistence is included. Forge compilation and Minecraft 1.8.9 in-game behavior have not been verified. No AlphaClient Core, `development`, Alpha Launcher, or Supabase integration is included.


## Build Symmetry Guides

Folder: `src/main/java/com/alpharip/staffmod/Prototypes/BuildSymmetryGuides/`.

- **BuildSymmetryGuides.java** — Standalone module facade with explicit Forge event registration/unregistration, target snapshot ownership, local settings loading/saving, and a settings-screen entry point. It is not registered automatically by AlphaClient Core.
- **BuildSymmetryGuideConfig.java** — Holds the enable state, X/Z/BOTH mirror-plane selection, origin coordinates, preview toggles, guide distance, opacity, and color.
- **SymmetryAxis.java** — Defines reflection across the X plane, Z plane, or both planes.
- **BlockCoordinates.java** — Immutable integer block-coordinate value object.
- **SymmetryGuidePoint.java** — Represents one reflected destination and its reflection label.
- **SymmetryCalculator.java** — Calculates X, Z, and combined reflections around the center of the configured origin block. It preserves Y and filters source-position and duplicate destinations; it never changes the world.
- **SymmetryGuideSnapshot.java** — Provides immutable render-ready state for the current targeted block.
- **SymmetryGuideColor.java** — Defines the local overlay color palette.
- **BuildSymmetryGuidesEventHandler.java** — Samples the targeted block on client ticks and delegates world rendering through Forge events.
- **BuildSymmetryGuidesRenderer.java** — Draws horizontal mirror-plane guide lines, source-to-mirror connection lines, and wireframe outlines at reflected destination coordinates.
- **BuildSymmetryGuidesGui.java** — Provides controls for enablement, mirror plane, preview, axis and connection lines, guide distance, opacity, color, and precise one-block X/Z origin adjustment or setting the origin to the player's current position.
- **BuildSymmetryGuideStorage.java** — Loads and saves settings in a local properties file under the Minecraft config directory.

**Mirror behavior:** X reflects the X coordinate, Z reflects the Z coordinate, and BOTH calculates the X reflection, Z reflection, and combined reflection. The mirror planes pass through the center of the configured origin block. Y is unchanged. The renderer only draws guides; it does not place or modify blocks.

**Current status:** The standalone calculation model, immutable snapshot, event adapter, world overlay, settings GUI with one-block origin adjustment and connection-line controls, and local properties persistence are present in source. The original staffops/ideas/BuildSymmetryGuides.java idea stub is removed after moving its concept into this prototype folder.

**Still missing / not verified:** AlphaClient Core/module-menu integration, an approved way to open the settings GUI, compilation against the exact ForgeGradle setup, and Minecraft 1.8.9 runtime/render verification. No Supabase, Alpha Launcher, or development changes are included.


## Fishing Bite Alarm

Folder: `src/main/java/com/alpharip/staffmod/Prototypes/FishingBiteAlarm/`.

- **FishingBiteAlarm.java** — Standalone module facade with explicit Forge event registration/unregistration, settings ownership, local persistence, and a settings-screen entry point. It is not started or registered automatically by AlphaClient Core.
- **FishingBiteAlarmSettings.java** — Holds the enable state, minimum alert interval, and sound volume with validated bounds. The original 60-second interval default is retained.
- **FishingHookSample.java** — Captures an immutable snapshot of the local player's active fishing hook, including entity identity, Y position, vertical motion, and water state.
- **FishingBiteDetector.java** — Detects a sharp downward bobber-motion impulse while the hook is in water. This is a client-side heuristic, not a server-confirmed bite event.
- **FishingBiteAlarmEventHandler.java** — Samples the local player's fishing hook at the end of client ticks and resets detection when no valid hook is active.
- **FishingBiteNotifier.java** — Plays the vanilla `random.orb` sound locally and enforces the configured minimum interval between alerts.
- **FishingBiteAlarmGui.java** — Exposes enablement, alert interval, volume, test sound, save, and return controls.
- **FishingBiteAlarmStorage.java** — Loads and saves settings locally under `config/alphaclient/fishing_bite_alarm.properties`.

**Interval interpretation:** The original `staffops/ideas/FishingBiteAlarm.java` contained only `enabled = true` and `intervalSeconds = 60`; it did not define the interval's meaning. This prototype interprets it as the minimum time between alarm notifications and preserves the 60-second default.

**Current status:** The standalone source structure, client-tick adapter, motion-based detector, local sound notifier, settings GUI, and local properties persistence are present. The original idea file is removed after moving its concept into this prototype.

**Still missing / not verified:** AlphaClient Core/module-menu registration, an approved GUI access route, confirmation that the motion heuristic detects real fishing bites reliably, compilation against the exact ForgeGradle setup, and Minecraft 1.8.9 in-game verification. No Supabase, Alpha Launcher, or `development` changes are included.


## Chunk Borders

Folder: `src/main/java/com/alpharip/staffmod/Prototypes/ChunkBorders/`

- **ChunkBorders.java** — Standalone module facade with explicit Forge event registration/unregistration, settings access, GUI entry point, and local persistence. It is not automatically registered or enabled by AlphaClient Core.
- **ChunkBordersSettings.java** — Holds the disabled-by-default state, preserved default style, chunk render radius, vertical/horizontal line toggles, current-chunk highlight toggle, and opacity with bounded setters.
- **ChunkBorderStyle.java** — Defines the supported visual styles and their render colors/line widths.
- **ChunkBordersSnapshot.java** — Immutable render-time copy of the active settings and player chunk coordinates.
- **ChunkBordersRenderer.java** — Draws chunk grid boundaries and vertical corner pillars in the world render pass, using camera-relative coordinates and restoring the OpenGL state it changes.
- **ChunkBordersEventHandler.java** — Receives Forge world-render events and delegates rendering only while the standalone module is running and enabled.
- **ChunkBordersGui.java** — Exposes module enablement, style, radius, vertical/horizontal lines, current-chunk highlight, opacity, save, and return controls.
- **ChunkBordersStorage.java** — Loads and saves settings locally under `config/alphaclient/chunk_borders.properties`.

**Preserved defaults:** The original `staffops/ideas/ChunkBorders.java` had `enabled = false`, `category = "World/diagnostics"`, and `style = "default"`. The disabled state and default style are retained. The category remains descriptive documentation; this standalone prototype does not register itself into the production World category.

**Current status:** The standalone settings model, style definitions, render snapshot, Forge world-render adapter, OpenGL chunk-boundary renderer, settings GUI, and local properties persistence are present.

**Still missing / not verified:** AlphaClient Core/module-menu registration and an approved GUI access route. Compilation against the exact ForgeGradle setup, rendering behavior in Minecraft 1.8.9, OpenGL state interaction with other overlays, performance at larger radii, GUI behavior at different resolutions, and settings save/load round trips have not been verified. No Supabase, Alpha Launcher, or `development` changes are included.


## Builder Grid & Ruler Overlay

Folder: `src/main/java/com/alpharip/staffmod/Prototypes/BuilderGridAndRulerOverlay/`

- **BuilderGridAndRulerOverlay.java** — Standalone module facade with explicit Forge event lifecycle, settings access, anchor management, snap calculation, and GUI entry point. It is not automatically registered or enabled by AlphaClient Core.
- **BuilderGridSettings.java** — Holds the independent grid/ruler toggles, grid spacing, and visible build-area radius. The original defaults (both overlays enabled and spacing 1) are preserved.
- **BuilderGridAnchor.java** — Stores the world-coordinate origin used to position the guide area and measure offsets.
- **BuilderGridSnapshot.java** — Immutable render-time copy of the anchor, player block position, and active settings.
- **BuilderGridCalculator.java** — Calculates grid-aligned world coordinates using the original nearest-multiple snapping rule and generates bounded grid-line coordinates.
- **BuilderGridRenderer.java** — Renders the horizontal build grid and X/Z ruler axes with per-block tick marks, using camera-relative coordinates and restoring the OpenGL state it changes.
- **BuilderGridRulerHudRenderer.java** — Displays the current X/Z offset from the saved anchor and the active grid spacing while the ruler is enabled.
- **BuilderGridEventHandler.java** — Receives Forge world-render and HUD overlay events and delegates only while the standalone module is running.
- **BuilderGridGui.java** — Provides independent grid/ruler toggles, spacing and area-radius controls, anchor capture, save, and return navigation.
- **BuilderGridStorage.java** — Loads and saves local settings and anchor coordinates under `config/alphaclient/builder_grid_ruler.properties`.

**Preserved defaults:** The original idea used `gridEnabled = true`, `rulerEnabled = true`, and `gridSpacing = 1`. All three defaults are retained. The original spacing clamp of 1–64 and nearest-multiple snap behavior are retained.

**Current status:** The standalone settings model, saved world-coordinate anchor, grid snapping/calculation, world grid and ruler rendering, ruler offset HUD, settings GUI, and local properties persistence are present.

**Still missing / not verified:** AlphaClient Core/module-menu registration and an approved GUI access route. Compilation against the exact ForgeGradle setup, rendering behavior in Minecraft 1.8.9, OpenGL state interaction with other overlays, measurement appearance at different angles/heights, GUI behavior at different resolutions, and settings save/load round trips have not been verified. No Supabase, Alpha Launcher, or `development` changes are included.

## Risk Mitigation Board

Folder: `RiskMitigationBoard/`

- **RiskCategory.java**, **RiskSeverity.java**, and **RiskStatus.java** — Define the supported risk classifications, severity levels, and lifecycle states.
- **RiskRecord.java** — Holds the risk description, owner, due date, timestamps, status, mitigation actions, and notes.
- **RiskMitigationAction.java** and **RiskNote.java** — Represent actionable mitigation work and timestamped staff notes.
- **RiskBoard.java** — Maintains the in-memory risk register and exposes record snapshots.
- **RiskBoardService.java** — Provides validated create/update/status/action/note operations, filtering, and dashboard summary calculations.
- **RiskBoardFilter.java** and **RiskBoardSort.java** — Support filtering by status, severity, category, owner, and text, plus severity/date sorting.
- **RiskBoardSummary.java** — Exposes total, lifecycle, critical, overdue, and incomplete-action counts.
- **RiskBoardStorage.java** — Saves and loads a versioned JSON snapshot locally. No remote service or Supabase integration is included.
- **RiskBoardExport.java** — Exports a local CSV snapshot for manual review.
- **RiskBoardAccess.java** and **RiskBoardController.java** — Define the authorization boundary and access-checked controller. A real adapter to the established StaffMods authorization layer is still required; this prototype does not grant permissions.
- **RiskMitigationBoardGui.java** — Provides the first Alpha-styled in-game risk-register screen with record creation, summary counts, status cycling, and removal.

**Current status:** The standalone data model, in-memory register, service operations, filtering/sorting helpers, summary model, local JSON persistence, CSV export, access boundary, controller, and first GUI screen are present.

**Still missing / not verified:** Full GUI editing for category/severity/due dates, mitigation-action and note management controls, a concrete StaffMods authorization adapter and approved dashboard entry, production-safe persistence recovery, compilation against the exact ForgeGradle setup, and in-game behavior. No AlphaClient Core or `development` integration is included.



## Audit Findings Board

Folder: `AuditFindingsBoard/`

- **AuditFinding.java** — Stores one finding with title, description, category, severity, status, owner, due date, timestamps, assignments, notes, actions, evidence references, resolution, and history.
- **AuditFindingCategory.java**, **AuditFindingSeverity.java**, and **AuditFindingStatus.java** — Define finding classification, severity, and workflow states.
- **AuditFindingAssignment.java** — Records assignment history, including assignee, assigning staff member, and timestamp.
- **AuditFindingNote.java** — Stores timestamped internal review notes.
- **AuditFindingAction.java** — Tracks follow-up actions, assignees, and completion state.
- **AuditFindingHistoryEntry.java** — Records local changes as timestamped audit-trail entries.
- **AuditFindingResolution.java** — Captures the resolution outcome, rationale, actor, and timestamp.
- **AuditFindingEvidenceReference.java** — Stores evidence labels and references as metadata only; it does not copy, upload, or verify evidence files.
- **AuditFindingsRegistry.java** — Maintains the in-memory findings collection and safe list snapshots.
- **AuditFindingsFilter.java** and **AuditFindingsSort.java** — Define queue filters and ordering by creation, severity, due date, or recent update.
- **AuditFindingsSummary.java** — Exposes total, workflow-state, critical, overdue, and unfinished-action counts.
- **AuditFindingsValidator.java** — Validates required fields and input length limits.
- **AuditFindingsService.java** — Provides finding creation/update, status changes, assignment, notes, follow-up actions, evidence references, resolution, removal, filtering, sorting, and summary calculations.
- **AuditFindingsStorage.java** — Saves and loads a versioned local JSON snapshot with temporary-file and backup replacement handling.
- **AuditFindingsExport.java** — Exports a findings snapshot to CSV for manual review.
- **AuditFindingsAccess.java** and **AuditFindingsController.java** — Define an access boundary and access-checked operations. A real adapter to the established StaffMods authorization layer is still required; this prototype does not grant permissions.
- **AuditFindingsBoard.java** — Provides the standalone board facade and preserves the original enabled flag and string-record API while exposing the structured findings service.
- **AuditFindingsGui.java** — Provides an initial in-game queue with finding creation, category/severity selection, status cycling, removal, and summary counts.

**Current status:** The structured finding model, workflow enums, assignment/note/action/evidence/resolution records, local history, registry, service, validation, filtering/sorting, summary calculations, local JSON persistence, CSV export, access boundary, controller, and initial GUI are present in source. The original basic enabled flag and string-record operations are retained in the new facade.

**Still missing / not verified:** A concrete StaffMods authorization adapter, dashboard/menu registration, full GUI screens for editing findings and managing assignments/notes/actions/evidence/resolutions, configurable due-date input, and integration with a real audit-event source. Evidence references are metadata only. No Supabase, remote persistence, or server integration is included. Compilation, persistence recovery, permission enforcement, and Minecraft 1.8.9 in-game behavior have not been verified.

## Appeal Review Workspace

Folder: `Prototypes/AppealReviewWorkspace/`

- **AppealCase.java**, **AppealStatus.java**, and **AppealDecisionType.java** — Define an appeal record, its lifecycle, and decision actions.
- **AppealEvidence.java** — Stores evidence labels and references as metadata only; it does not copy, upload, or verify evidence files.
- **AppealReviewNote.java** — Stores reviewer notes with author and timestamp.
- **AppealReviewerAssignment.java** — Represents reviewer assignment history.
- **AppealDecisionRecord.java** — Records decision type, reviewer, rationale, and timestamp.
- **AppealEscalationRecord.java** — Records escalation reason, actor, target, and timestamp.
- **AppealReopenRequest.java** — Tracks reopen requests and their pending/accepted/rejected state.
- **AppealReviewFilter.java** and **AppealReviewSort.java** — Define queue filters and ordering.
- **AppealReviewSummary.java** — Exposes queue totals by workflow status.
- **AppealReviewBoard.java** — Manages appeal records and related evidence, notes, decisions, assignments, escalations, and reopen requests in memory.
- **AppealReviewService.java** — Provides submission, assignment, status changes, evidence/note entry, decisions, escalation, reopen-request handling, filtering, and summary operations.
- **AppealReviewStorage.java** — Saves and loads a versioned local JSON snapshot. Only base appeal records are persisted; related records remain memory-only.
- **AppealReviewAccess.java** — Defines an authorization adapter boundary. It does not grant ranks or permissions; connect it to the established StaffMods authorization layer before production use.
- **AppealReviewController.java** — Coordinates the board, service, local storage, and supplied access adapter.
- **AppealReviewWorkspaceGui.java** — Provides an initial in-game queue with submission, status cycling, removal, and summary counts. Dedicated evidence, notes, reviewer assignment, decision, escalation, and reopen-request screens are not exposed yet.

The prototype is local-only: no Supabase calls, remote persistence, server integration, or automatic appeal ingestion are included. Compilation, production integration, permission enforcement through the real StaffMods layer, persistence recovery, and in-game behavior remain unverified.


## Incident PostMortem Board

Folder: `Prototypes/IncidentPostMortemBoard/`

- **IncidentRecord.java** — Stores incident details, reporter/owner, category, severity, status, timestamps, impact, root cause, timeline, assignments, corrective actions, and lessons learned.
- **IncidentCategory.java**, **IncidentSeverity.java**, and **IncidentStatus.java** — Define incident classification, severity, and lifecycle states.
- **IncidentTimelineEntry.java** — Records timestamped events and the responsible staff member.
- **IncidentRootCause.java** — Captures the primary cause, contributing factors, analyst, and review timestamp.
- **IncidentImpact.java** — Records affected systems/users, impact description, and a bounded impact score.
- **IncidentAction.java** — Tracks corrective/preventive work, assignee, and completion state.
- **IncidentLesson.java** — Stores lessons learned and their author/category.
- **IncidentAssignment.java** — Records ownership assignment history.
- **IncidentPostMortemBoard.java** — Maintains the incident register and preserves the original enabled flag and string-record API.
- **IncidentPostMortemFilter.java** and **IncidentPostMortemSort.java** — Support queue filtering and ordering.
- **IncidentPostMortemSummary.java** — Exposes workflow totals, critical incidents, and unfinished-action counts.
- **IncidentPostMortemValidator.java** — Validates required fields and input limits.
- **IncidentPostMortemService.java** — Provides creation, status changes, assignments, timeline, root cause, impact, actions, lessons, filtering, sorting, and summaries.
- **IncidentPostMortemStorage.java** — Saves and loads a versioned local JSON snapshot with temporary-file and backup replacement handling.
- **IncidentPostMortemExport.java** — Exports incident summaries to CSV.
- **IncidentPostMortemAccess.java** and **IncidentPostMortemController.java** — Define an authorization boundary and coordinate board, service, and storage. A real StaffMods authorization adapter is still required; this prototype does not grant permissions.
- **IncidentPostMortemGui.java** — Provides an initial in-game incident queue with record creation, status cycling, removal, and summary counts.

**Current status:** The structured incident model, timeline, root-cause and impact records, assignment history, corrective-action and lessons-learned models, service, validation, filtering/sorting, summary, local JSON persistence, CSV export, access boundary, controller, and initial GUI are present in source. The original enabled flag and string-record methods are retained.

**Still missing / not verified:** Full GUI workflows for editing impact/root-cause details and managing timelines, assignments, actions, and lessons; due-date/overdue support; a concrete StaffMods authorization adapter and dashboard registration; a live incident-event source; and integration with existing staff operations. The prototype is local-only, with no Supabase, remote persistence, or server integration. Compilation, persistence recovery, permission enforcement, and Minecraft 1.8.9 in-game behavior have not been verified.


## Rule Reference Overlay

Folder: `RuleReferenceOverlay/`

- **RuleCategory.java** — Defines chat, combat, build, and general rule categories. Verify labels against the approved rules taxonomy.
- **RuleSeverity.java** — Defines informational through critical severity labels.
- **RuleEntry.java** — Immutable rule record containing title, description, source, category, severity, and search tags. Connect approved rule content and validate its provenance before production use.
- **RuleContext.java** — Carries the report category and contextual text used for matching. Connect it to the real report model.
- **RuleMatch.java** and **RuleReferenceResult.java** — Carry scored matches and immutable result snapshots; verify ranking and empty-result behavior.
- **RuleRepository.java** and **InMemoryRuleRepository.java** — Define and provide a local in-memory rule source. Populate it with approved rules; no remote source is connected.
- **RuleSearchQuery.java** — Holds category and text filters. Add tests for empty and partial queries.
- **RuleMatcher.java** — Scores rules by category, tags, and title matches. This is basic keyword matching, not semantic classification; tune and test against representative reports.
- **RuleReferenceCache.java** — Provides a session-local category cache. Disk persistence and remote synchronization are not implemented.
- **RuleReferenceConfig.java** — Holds enable state and result limit; connect approved local settings persistence if required.
- **RuleReferenceService.java** — Performs matching, limits results, and filters manual searches. Verify ranking, duplicate handling, and result limits.
- **RuleReferenceAccess.java** — Defines the authorization adapter boundary. Connect it to the existing StaffMods permission layer; this interface grants no access itself.
- **RuleReferenceController.java** — Applies the access boundary before exposing rule results.
- **RuleReferenceOverlay.java** — Preserves the original enabled flag and record-management API as a compatibility facade.
- **RuleReferenceOverlayGui.java** — Provides an initial category-based in-game reference panel. Complete report-context integration, scrolling, rule details, and empty/loading/error states before production use.

The prototype is local-only. It contains no Supabase calls, remote synchronization, or live report integration. Rule content must be supplied through an approved repository adapter. Compilation, permission integration, and in-game behavior have not been verified.


## Staff Command Palette

Folder: `Prototypes/StaffCommandPalette/`

- **PaletteCommand.java** — Stores immutable command metadata, category, aliases, usage hints, permission key, enabled state, and an explicit action callback.
- **PaletteCommandCategory.java** — Defines command groups: Moderation, Players, Investigations, Server, Utility, and Custom. Categories do not grant rank permissions.
- **PaletteCommandAction.java** and **PaletteCommandContext.java** — Define the trusted callback contract and caller-supplied execution context.
- **PaletteCommandRegistry.java** — Registers trusted command definitions by unique id. Search text is never interpreted as an executable command.
- **PaletteCommandAccess.java** — Defines the adapter boundary for the existing StaffMods authorization layer. The production adapter must check the actual staff permission system; this interface grants no access itself.
- **PaletteCommandExecutor.java** and **PaletteCommandResult.java** — Check palette access, command enabled state, and command-specific permission before invoking a registered callback; return explicit success, rejected, or failed results.
- **PaletteSearchQuery.java**, **PaletteSearchEngine.java**, and **PaletteSearchResult.java** — Search titles, descriptions, ids, usage hints, and aliases with optional category/favorites filters, result limits, and alphabetical ordering.
- **PaletteFavoriteStore.java** — Manages favorite command ids.
- **PaletteHistoryEntry.java** and **PaletteHistoryStore.java** — Keep a bounded, newest-first history of successful command executions.
- **PaletteConfig.java** — Holds local enable, favorites-only, result-limit, and history-limit settings.
- **PaletteStorage.java** — Saves and loads favorites and recent command ids/timestamps to a caller-supplied local file path. Command definitions and permissions are not persisted.
- **PaletteController.java** — Coordinates search, authorization checks, execution, favorites, and recent history.
- **PaletteKeybindHook.java** — Defines the keybind integration boundary; no key is registered automatically.
- **PaletteGui.java** — Provides an initial in-game searchable picker with category selection, favorites-only filtering, favorite toggles, and registered-action execution.
- **StaffCommandPalette.java** — Preserves the original enabled flag and string-record API while exposing the new registry, stores, configuration, search engine, and controller factory.

The prototype is local-only and contains no Supabase calls, remote persistence, server integration, or AlphaClient Core/development integration. Command definitions must be registered by trusted integration code. The real StaffMods permission adapter, command catalog, menu/keybind registration, and concrete command callbacks remain to be supplied. The storage caller must provide an explicit file path. Compilation, permission enforcement, storage recovery, and in-game behavior have not been verified.


---


## Staff Quiet Hours

Folder: `Prototypes/StaffQuietHours/`

- **StaffQuietHours.java** — Preserves the original idea metadata and public `configure(LocalTime, LocalTime, ZoneId)`, `disable()`, and `isQuiet(Instant)` API; also retains a small local string-record compatibility surface.
- **QuietHoursConfig.java** — Holds the enabled state, start/end times, timezone, active weekdays, and critical-notification exception setting as an immutable configuration.
- **QuietHoursSchedule.java** — Evaluates daily windows, selected weekdays, full-day windows (equal start/end), and intervals crossing midnight. For an after-midnight segment, the previous day's selection determines whether the interval remains active.
- **QuietHoursNotification.java**, **QuietHoursDecision.java**, and **QuietHoursPolicy.java** — Represent notification metadata and determine whether a notification should be delivered or suppressed. Critical notifications can bypass quiet hours when the setting allows it.
- **QuietHoursController.java** and **QuietHoursService.java** — Coordinate configuration, evaluation, snapshots, persistence, and a notification-pipeline adapter. The service only forwards a policy decision; it does not own the notification transport.
- **QuietHoursStorage.java** and **QuietHoursStorageException.java** — Save/load versioned local properties using a caller-supplied path and temporary-file replacement. No default file location is assumed.
- **QuietHoursSnapshot.java** and **QuietHoursGuiModel.java** — Expose immutable runtime state and UI-ready editable settings.
- **QuietHoursAccess.java**, **QuietHoursNotificationSink.java**, and **QuietHoursGuiAdapter.java** — Define integration boundaries for established StaffMods authorization, notification delivery/muting, and the future Minecraft screen. They do not register UI, grant access, or mute notifications by themselves.

The prototype is local-only and contains no Supabase calls, remote persistence, or server integration. The original source only evaluated a daily time window; weekday selection, local settings persistence, and critical-notification bypass are prototype-level extensions. A concrete StaffMods permission adapter, actual Minecraft 1.8.9 GUI/rendering and menu registration, and a notification-system adapter still need to be connected. Compilation, time-boundary/DST behavior, persistence recovery, permission enforcement, and in-game notification behavior have not been verified.

## Team Roster Overview

Folder: `Prototypes/TeamRosterOverview/`

- **TeamRosterMember.java** — Immutable roster entry retaining the source fields: ID, name, team, and role. Team and role are supplied values; the prototype does not infer rank hierarchy or assign staff to teams.
- **TeamRosterRepository.java** and **InMemoryTeamRosterRepository.java** — Define and provide a thread-safe local repository with stable-ID updates, removals, and snapshots.
- **TeamRosterQuery.java**, **TeamRosterSort.java**, and **TeamRosterSearch.java** — Support text search across ID/name/team/role, exact team filtering, and sorting by name, team, or role.
- **TeamRosterStats.java** and **TeamRosterSnapshot.java** — Provide total staff count, team count, per-team counts, and immutable snapshots.
- **TeamRosterConfig.java** and **TeamRosterValidator.java** — Hold local enabled state and validate required fields. Configuration is not an authorization source.
- **TeamRosterAccess.java** — Defines separate view/manage permission checks for an adapter to established StaffMods authorization. The interface grants no access itself.
- **TeamRosterProvider.java**, **TeamRosterImporter.java**, and **TeamRosterImportResult.java** — Define explicit import from a caller-supplied existing staff data source. No source is queried automatically and no rank/team mapping is assumed.
- **TeamRosterStorage.java** and **TeamRosterStorageException.java** — Save/load versioned local properties using a caller-supplied path and temporary-file replacement.
- **TeamRosterCsvExporter.java** — Exports the four source roster fields as escaped CSV.
- **TeamRosterService.java** and **TeamRosterController.java** — Coordinate roster operations and enforce supplied view/manage access checks.
- **TeamRosterGuiModel.java** — Exposes permission-gated roster results and summary counts to a UI.
- **TeamRosterOverviewGui.java** — Provides an initial in-game searchable screen with add/update-by-ID, remove, team/role display, summary counts, and mouse-wheel scrolling.
- **TeamRosterMenuHook.java** — Defines the future menu-registration boundary; it does not register a StaffMods entry automatically.
- **TeamRosterOverview.java** — Preserves the original metadata, nested `Member` fields, and `put`, `byTeam`, and `snapshot` API.
- **StaffRosterManager.java** — Preserves the second source file's enabled flag and string-record API.

The prototype is local-only. It contains no Supabase calls, remote persistence, automatic staff-data ingestion, or AlphaClient Core/`development` integration. A concrete provider for the existing staff data source, real StaffMods authorization adapter, GUI construction/registration, and approved menu entry still need to be connected. No rank order, team assignment, or permission mapping is invented. Compilation, persistence recovery, permission enforcement, and in-game behavior have not been verified.

---


## Block Guide

Folder: `Prototypes/BlockGuide/`

- **BlockGuide.java** — Owns the standalone module lifecycle, settings, HUD event registration, settings screen entry point, and local persistence.
- **BlockGuideSettings.java** — Holds the enabled state, visible information rows, maximum drop entries, and HUD offsets. The enabled default remains `true`, matching the original idea file.
- **BlockGuideDataProvider.java** — Reads the block under the crosshair and obtains its localized name, registry ID, hardness, harvest tool, harvest level, local-player harvestability, and drop list.
- **BlockGuideSnapshot.java** and **BlockGuideDrop.java** — Carry an immutable block-information snapshot and defensive copies of possible drop stacks.
- **BlockGuideDropResolver.java** — Requests the block's Forge/vanilla drops with fortune level 0. This is a possible-drop list, not a drop-rate calculation; some modded blocks may require server context.
- **BlockGuideFormatter.java** — Formats hardness, tool, and harvest-level labels.
- **BlockGuideRenderer.java** — Draws the WAILA-style HUD panel and possible-drop item icons.
- **BlockGuideEventHandler.java** — Displays the information panel from the Forge HUD overlay event while the module is running, enabled, and a block is targeted.
- **BlockGuideOverlayHook.java** — Provides an explicit forwarding boundary for an external owner that already handles HUD overlay events.
- **BlockGuideGui.java** — Provides toggles for the module and each information row.
- **BlockGuideStorage.java** — Persists settings in a versioned local properties file.

The original `staffops/ideas/BlockGuideWithHardnessToolsAndDrops.java` was removed after the standalone prototype was created. The prototype is local-only and does not use Supabase, remote persistence, or AlphaClient Core/`development` integration. Its Forge listener is registered only when `start()` is called; an owning module lifecycle and approved UI route still need to invoke the module and settings screen. Compilation, Forge 1.8.9 API compatibility, in-game rendering, modded-block drop behavior, and persistence recovery have not been verified.

---



## Alpha Level System

Folder: `Prototypes/AlphaModules/AlphaLevelSystem/`
Branch: `mod-ideas`

This prototype defines a separate, account-bound Alpha progression system for the future Alpha Launcher and AlphaClient experience. It is not the Pixel Garden progression system and is separate from the AlphaCoins payment-method prototype.

### Files and responsibilities

- **AlphaLevelSystem.java** — Composes the supplied XP ledger, level curve, challenge service, and playtime tracker. It does not register itself with Minecraft or the Launcher.
- **AccountLevelProfile.java** — Represents an Alpha account's stable account identifier and total XP.
- **XpSource.java** and **XpAward.java** — Identify XP sources and represent uniquely identified XP transactions.
- **XpLedger.java** and **InMemoryXpLedger.java** — Define the ledger boundary and provide a session-local implementation with duplicate-award protection. The in-memory implementation is for previews only.
- **LevelCurve.java** and **ConfiguredLevelCurve.java** — Define the XP requirement for each next level. Requirements must be supplied by configuration; no level cap, XP curve, or XP values have been assumed.
- **LevelSnapshot.java** and **LevelProgressionService.java** — Calculate the current level, total XP, progress within the level, and progress toward the next level.
- **PlaytimeXpConfig.java** and **PlaytimeXpTracker.java** — Convert caller-confirmed active playtime intervals into idempotent XP awards. The caller must pass cumulative elapsed seconds for the same session ID; actual playtime event wiring and anti-idle rules are not included.
- **ChallengeCategory.java**, **ChallengeCadence.java**, and **ChallengeDefinition.java** — Define configurable challenge categories, cadence, metric key, target, and XP reward. No challenge catalog or reward values are preselected.
- **ChallengeProgress.java**, **ChallengeProgressStore.java**, and **InMemoryChallengeProgressStore.java** — Represent challenge completion and provide a session-local progress store.
- **ChallengeService.java** — Applies metric events to configured challenges and awards XP once per completed challenge instance. Daily/weekly period keys and repeatable-instance keys must be supplied by the caller.
- **AlphaLevelGui.java** — Provides an initial Minecraft 1.8.9 preview screen for the level summary and supplied challenge progress.

### Prototype boundary and outstanding work

- The intended product is shared Alpha account progression: AlphaClient supplies verified playtime/gameplay challenge events, while Alpha Launcher can display the same account's level and XP after an approved account-data integration.
- This repository prototype contains only the Client-side Java model and preview GUI. **Alpha Launcher has not been inspected or changed as part of this prototype.**
- No Supabase calls, schema, credentials, remote persistence, account synchronization, or production API have been added. The storage interfaces are boundaries only; the in-memory stores do not survive restart or synchronize between devices.
- The stable Alpha account ID must be supplied by an approved account adapter. Minecraft usernames must not be used as the durable account identity.
- Playtime must be counted by a trusted active-session source. AFK/idle detection, reconnect/session handling, offline accrual, and anti-abuse validation remain unspecified.
- Challenge event adapters, the actual challenge catalog, daily/weekly reset clock and timezone, XP values, level curve, maximum level, rewards, and level-up presentation remain to be defined.
- No rank, StaffMods permission, Founder/Owner behavior, or existing rank rule is modified by this prototype.
- No production module registration, Launcher UI, menu entry, or Core/`development` integration is included.
- Compilation and in-game behavior have not been verified. The branch does not expose a root Gradle build file in the inspected tree, so no build was run.

## Senior Coaching Board

Prototype folder: `Prototypes/SeniorCoachingBoard/`

- **SeniorCoachingBoard.java** — Preserves the original idea's enabled-state and string-record API inside the prototype folder; the structured workflow is implemented by the separate coaching classes.
- **CoachingAccess.java** — Defines a deny-by-default boundary for the future real Alpha staff permission and module-toggle adapter. It does not define or change rank rules.
- **CoachingRecord.java** — Immutable validated record with staff member, coach, topic, observation, action plan, follow-up date, outcome, status, and timestamps.
- **CoachingRecordFactory.java** — Creates new records and updates existing ones while preserving their ID and creation timestamp.
- **CoachingRecordQuery.java** — Combines status filtering with text search across record fields.
- **CoachingRecordSummary.java / CoachingBoardSnapshot.java** — Provide status and overdue totals with an immutable filtered record snapshot.
- **CoachingRecordFormatter.java** — Produces bounded row text for the board GUI.
- **CoachingStorage.java** — Reads/writes versioned local JSON, rejects invalid/unsupported data without overwriting the source, and uses temporary-file replacement for saves.
- **CoachingRecordManager.java** — Loads records, enforces the 500-record limit, filters and sorts follow-ups, and commits memory changes only after successful storage writes.
- **SeniorCoachingBoardModule.java** — Standalone controller and access gate. It requires an explicitly supplied local file path and access adapter; construction does not register anything in AlphaClient Core.
- **CoachingKeyHandler.java** — Optional unbound key binding, registered only through the explicit module method.
- **GuiSeniorCoachingBoard.java** — Provides searchable/status-filtered record listing, summary counts, details, scrolling, and confirmed deletion.
- **GuiCoachingEditor.java** — Provides create/edit fields, topic/status selection, validation, and unsaved-change confirmation.

**Scope and boundaries:** The coaching workflow is inferred from the idea name and the original foundation, not from a detailed product specification. The prototype does not hardcode a staff rank. `CoachingAccess.DENY_ALL` is the default; real rank/permission integration must be supplied separately and must preserve Alpha's existing rules. The prototype uses local JSON only and has no Supabase, remote synchronization, network access, production module registration, AlphaClient Core changes, or Alpha Launcher changes. Compilation, GUI behavior, storage recovery, and in-game operation have not been verified.


## PlayerPingViewer

Prototype folder: `Prototypes/PlayerPingViewer/`

- **PlayerPingViewer.java** — Preserves the original idea's `update(String, int, long)`, `hasPingValue()`, and getter API while exposing a separate standalone `open()` entry point.
- **PingViewerSettings.java** — Validates the refresh interval and initial sort mode; defaults to a 20-tick refresh and highest-ping sorting.
- **PlayerPingSource.java / PingSnapshot.java / MinecraftPlayerPingSource.java** — Define the source boundary and immutable snapshot; the Minecraft adapter reads the existing client tab-list player-info map and sends no packets.
- **PlayerPing.java / PingQuality.java / PingSortMode.java / PingStatistics.java** — Represent player ping values, display-only quality bands, sort modes, and summary statistics. Negative ping is unknown; zero remains known to preserve the original API semantics.
- **PlayerNameSanitizer.java / PlayerNameFilter.java / PingSorter.java / PingStatisticsCalculator.java / RefreshTimer.java / PingViewController.java** — Provide name cleanup, search, sorting, statistics, refresh cadence, and view state.
- **PingFormatter.java / PingScrollState.java / PingListRenderer.java / GuiPlayerPingViewer.java** — Format values and render the searchable, sortable, scrollable screen with player count, average, and highest ping.

**Scope and boundaries:** Reads server-reported tab-list ping values; it does not independently measure latency or send packets. It refreshes every 20 client ticks while its screen is open. The original update/getter operations are preserved in the prototype facade. Standalone only: no key binding, command, StaffMods/Core registration, permission check, persistent settings, ping history, alerts, Supabase, remote persistence, telemetry, `development` integration, or Alpha Launcher changes. Compilation and in-game behavior have not been verified.



## Alpha Detection Laboratory

Folder: `Prototypes/anticheat-clientside/AlphaDetectionLaboratory/`

- **ExperimentStatus.java** — Defines draft, ready, running, completed, failed, and disabled lifecycle vocabulary.
- **ExperimentSettings.java** — Stores the laboratory enable flag, record and observation limits, and local string options with synchronized access.
- **ExperimentDefinition.java** — Immutable experiment identity, name, description, creation timestamp, and enabled state.
- **ExperimentObservation.java** — Immutable caller-supplied named numeric observation with optional label and timestamp.
- **ExperimentMetric.java** — Immutable named numeric result metric with an optional unit.
- **ExperimentEvaluation.java** — Carries evaluator success, human-readable summary, and an immutable metric list.
- **ExperimentValidator.java** — Validates definitions, observation limits and values, timestamps, summaries, and evaluator metrics.
- **ExperimentEvaluator.java** — Defines the explicit pluggable evaluator boundary; no detector or game telemetry is implicitly invoked.
- **ExperimentRepository.java** — Defines local storage operations for experiment definitions and run history.
- **InMemoryExperimentRepository.java** — Provides synchronized process-local definition and run storage with defensive list snapshots.
- **ExperimentQuery.java** — Carries optional text, enabled/disabled status, and result-limit criteria.
- **ExperimentFilter.java** — Filters experiment definitions by ID/name text and enabled state and applies a result limit.
- **ExperimentRun.java** — Immutable record of one evaluator invocation, including timing, result, summary, metrics, and observation count.
- **ExperimentRunResult.java** — Returns structured acceptance, result code, message, and optional completed run.
- **ExperimentStatistics.java** — Aggregates run totals, successful/failed counts, total observations, and success ratio.
- **ExperimentSnapshot.java** — Combines immutable definition/run snapshots and calculated run statistics.
- **ExperimentEvent.java** — Immutable timestamped event for experiment creation, state changes, and evaluation outcomes.
- **ExperimentEventLog.java** — Maintains a synchronized bounded in-memory event history.
- **ExperimentFormatter.java** — Formats experiment runs and timestamps into readable diagnostic text.
- **ExperimentService.java** — Coordinates definition creation, validation, explicit evaluator execution, run storage, filtering, state changes, snapshots, and diagnostics.
- **AlphaDetectionLaboratory.java** — Compatibility facade preserving addRecord, getRecords, isEnabled, setEnabled, and clear while exposing the local experiment service, settings, and event log.

The prototype preserves the original string-record API and adds caller-defined experiments, timestamped numeric observations, an explicit evaluator boundary, structured run history, filters, statistics, immutable snapshots, and bounded diagnostics. It does not collect live Minecraft data or implement cheat detection. See the prototype README for the usage example and boundaries.

Updated branch inventory after this transfer: **4,275 Java files** across **283 Java-containing folders**.


## Daily Best Kill Streak

Prototype folder: `Prototypes/DailyBestKillStreak/`

Expanded the original daily streak counter into a standalone service-oriented prototype. The original `startDay(LocalDate)`, `recordKill()`, `recordDeath()` and getter API is preserved in a compatibility copy. The service tracks records by caller-supplied subject ID and calendar date, retaining previous days.

### Java files
- **DailyBestKillStreakPrototype.java** — Composition root wiring settings, repository, history, diagnostics, date provider and service.
- **DailyBestKillStreak.java** — Compatibility copy of the original public API and behavior.
- **KillStreakSettings.java** — Immutable subject, history and diagnostic retention limits.
- **KillStreakDateProvider.java** and **SystemKillStreakDateProvider.java** — Injectable date boundary and JVM-local default.
- **DailyKillStreak.java** — Immutable per-subject/per-date state with current/best streak and kill/death totals.
- **KillStreakSession.java** — Internal mutable event accumulator converted to immutable daily state.
- **KillStreakRecord.java** — Immutable individual kill/death history record.
- **KillStreakValidationIssue.java**, **KillStreakValidationResult.java** and **KillStreakValidator.java** — Field-specific findings, immutable validation result and shared input checks.
- **KillStreakResultCode.java** and **KillStreakResult.java** — Typed operation outcomes and optional daily snapshot.
- **KillStreakRepository.java** and **InMemoryKillStreakRepository.java** — Replaceable storage contract and synchronized process-local implementation.
- **KillStreakHistory.java**, **KillStreakHistoryEntry.java** and **InMemoryKillStreakHistory.java** — Bounded newest-first event history with local sequence numbers.
- **KillStreakStatistics.java** and **KillStreakAnalytics.java** — Aggregate model and calculation of kills/deaths, highest daily best/current streak and average daily best.
- **KillStreakSnapshot.java** — Immutable subject-level view of daily records and statistics.
- **KillStreakQuery.java** and **KillStreakFilter.java** — Case-insensitive subject filter and bounded result selection.
- **KillStreakEventType.java**, **KillStreakEvent.java** and **KillStreakEventLog.java** — Typed diagnostic categories, immutable events and bounded local log.
- **KillStreakFormatter.java** — Human-readable daily and aggregate summaries.
- **KillStreakCsvExporter.java** — In-memory CSV text generation; no file is written.
- **DailyKillStreakService.java** — Coordinates validation, per-day state updates, kill/death counting, best-streak preservation, storage, history, diagnostics, snapshots and explicit daily removal.

### Behavior and boundaries
A kill increments current streak and daily kills and updates the daily best when exceeded. A death resets current streak, increments daily deaths and leaves best unchanged. Records are separate per subject/date. All observations are caller-supplied; no Minecraft/Forge collection, packet inspection, server-side inference or punishments are added. Storage is in memory; no GUI, keybind, command, Supabase, network, production registration, Core/`development`, Alpha Launcher or rank/permission changes. Compilation, tests, Java 8/Forge compatibility and in-game behavior have not been verified.


## Daily Missions

Prototype folder: `Prototypes/DailyMissions/`

- **DailyMissions.java** — Compatibility copy preserving the original enabled flag, option map, record/search methods, progress map and day-key reset API.
- **DailyMissionsPrototype.java** — Composition root for settings, repository, history, diagnostics, day provider and service.
- **MissionSettings.java** — Immutable limits for mission definitions, per-mission progress and history retention.
- **MissionDayProvider.java / SystemMissionDayProvider.java** — Injectable daily boundary with JVM-local date as the default.
- **MissionDefinition.java** — Immutable caller-defined mission ID, title, description, target and enabled state.
- **MissionProgress.java / MissionProgressKey.java** — Immutable mission/day progress snapshot and composite repository key.
- **MissionRecord.java** — Immutable record of a progress change.
- **MissionResultCode.java / MissionResult.java** — Typed operation outcome and optional progress snapshot.
- **MissionRepository.java / InMemoryMissionRepository.java** — Definition and progress storage contract plus synchronized in-memory implementation.
- **MissionHistory.java / InMemoryMissionHistory.java** — Bounded newest-first progress history.
- **MissionEvent.java / MissionEventLog.java** — Bounded diagnostic events, distinct from gameplay events.
- **MissionStatistics.java / MissionAnalytics.java** — Daily completion totals and completion ratio.
- **MissionFormatter.java** — Readable mission and summary formatting.
- **DailyMissionService.java** — Registers definitions, validates progress requests, caps progress at targets, records completion, exposes daily state/statistics and supports explicit current-day clearing.

The prototype keeps progress in separate mission/day records. The default day key uses the JVM-local calendar date; a custom provider can represent a server reset boundary. Progress is caller-supplied: no live Minecraft event collection, automatic rewards, GUI, keybind, command, persistent storage, Supabase, network, production registration or rank/permission integration is included. Compilation and runtime behavior have not been verified. See the prototype README for the usage example and full boundaries.


## Back — generic record-management prototype

Prototype folder: \`Prototypes/Back/\`

The original \`Back.java\` only defined an enabled flag and a string-record list. Because it did not define what “Back” means, this prototype deliberately expands only the existing generic record-management behavior instead of guessing at a back/undo, backup, teleport or command feature.

- **Back.java** — Compatibility copy preserving the original package, enabled flag and \`isEnabled\`, \`setEnabled\`, \`addRecord\`, \`getRecords\` and \`clearRecords\` API.
- **BackPrototype.java** — Composition root wiring settings, repository, diagnostic event log and service.
- **BackSettings.java** — Immutable maximum record count, record text length and search-result count.
- **BackRecord.java** — Immutable record identity, text and creation timestamp.
- **BackResultCode.java / BackResult.java** — Typed outcomes and optional record payload.
- **BackValidator.java** — Rejects null, blank and over-limit text before storage.
- **BackRepository.java** — Defines add/find/list/remove/clear storage operations.
- **InMemoryBackRepository.java** — Synchronized process-local implementation with capacity enforcement and immutable list snapshots.
- **BackQuery.java** — Immutable normalized text query and result limit.
- **BackFilter.java** — Case-insensitive substring search without mutating stored records.
- **BackStatistics.java** — Record count, total character count and oldest/newest timestamps.
- **BackSnapshot.java** — Immutable point-in-time record list and statistics.
- **BackEventType.java / BackEvent.java / BackEventLog.java** — Typed diagnostic categories, immutable timestamped events and bounded newest-first event storage.
- **BackAnalytics.java** — Calculates basic record-storage statistics without interpreting content.
- **BackFormatter.java** — Formats records and summary statistics for a future presentation layer.
- **BackCsvExporter.java** — Produces CSV text in memory and doubles embedded quotes; it does not write files.
- **BackService.java** — Coordinates validation, add/remove/clear operations, search, snapshots, statistics and diagnostics.

**Boundaries:** Records remain generic caller-supplied text. Storage is in memory only. No UI, Minecraft/Forge hooks, command, keybind, backup/restore, undo, teleport behavior, Supabase, network integration, production registration, rank or permission integration is included. Compilation, tests and in-game behavior have not been verified. See the prototype README for usage and detailed boundaries.


## BackgroundFPSLimit — background frame-cap policy prototype

Prototype folder: \`Prototypes/BackgroundFPSLimit/\`

The original idea specifies an enabled flag, a default FPS value of 30 and a 1–240 clamp for a cap intended to apply while the game window is unfocused. The prototype expands this into a policy/timing layer without claiming to connect to the Minecraft render loop.

- **BackgroundFPSLimit.java** — Compatibility copy preserving the original API and clamp.
- **BackgroundFPSLimitPrototype.java** — Composition root.
- **BackgroundFpsSettings.java** — Thread-safe enabled/background/foreground target settings.
- **FpsWindowState.java** — Focused, unfocused and unknown states.
- **FpsClock.java / SystemFpsClock.java** — Injectable monotonic clock and system implementation.
- **FpsLimitDecision.java / FpsPolicyResult.java** — Typed policy decision and immutable result.
- **FpsPolicy.java** — Selects the background cap only when unfocused; focused and unknown states use the foreground target; disabled mode also uses the foreground target.
- **FpsWindowStateProvider.java / MutableFpsWindowStateProvider.java** — Future focus-source adapter contract and a mutable test/manual state provider.
- **FpsLimiter.java** — Calculates target frame intervals and remaining nanosecond delay; it does not wait or throttle a render thread.
- **FpsTimingSample.java** — Immutable timing sample.
- **FpsEventType.java / FpsEvent.java / BackgroundFpsEventLog.java** — Typed diagnostic events and bounded synchronized history.
- **FpsPolicyStatistics.java / FpsPolicyMetrics.java** — Counts policy selections; these are not measured frame rates.
- **FpsSnapshot.java** — Immutable policy and metrics snapshot.
- **BackgroundFpsService.java** — Coordinates policy evaluation, state-change events, timing samples and metrics.
- **FpsSettingsFormatter.java** — Formats settings and policy decisions for future display.

**Boundaries:** No actual window-focus detection, Minecraft/Forge render-loop hook, frame pacing, FPS enforcement, persistence, GUI or network integration is connected. Compilation, tests and in-game behavior have not been verified. See the prototype README for the full behavior description.


## Back Up Minecraft Options — option snapshot and restore prototype

Folder: `Prototypes/backup/BackUpMinecraftOptions/`

The source idea contains only `enabled = true` and `mode = "default"` and explicitly says runtime integration is absent. This prototype expands the named backup concept over caller-supplied string key/value data; it does not read or write Minecraft's live options file.

- **BackUpMinecraftOptions.java** — Compatibility copy preserving original public fields and defaults.
- **BackupPrototype.java** — Composition root and dependency-injection entry point.
- **BackupSettings.java** — Immutable limits for backup count, option count, key/value lengths and name length.
- **BackupOption.java / OptionSnapshot.java** — Validated key/value object and immutable sorted snapshot.
- **BackupRecord.java** — Immutable backup identity, name, snapshot, checksum and timestamp.
- **BackupResultCode.java / BackupResult.java** — Typed operation outcomes and result payload.
- **BackupValidator.java / BackupChecksum.java** — Input validation and deterministic length-prefixed SHA-256.
- **BackupRepository.java / InMemoryBackupRepository.java** — Storage contract and bounded synchronized process-local implementation.
- **BackupHistoryEntry.java / BackupHistory.java** — Bounded newest-first operation history.
- **BackupEventType.java / BackupEvent.java / BackupEventLog.java** — Typed diagnostic events and bounded history.
- **BackupDiff.java** — Added, changed and removed option comparison.
- **RestoreMode.java / RestorePlan.java** — Explicit MERGE/REPLACE modes and immutable preview.
- **RestoreTarget.java / InMemoryRestoreTarget.java** — Restore adapter boundary and isolated in-memory target.
- **BackupCodec.java** — Versioned Base64 text codec; no filesystem access.
- **BackupFormatter.java** — Backup metadata and diff summaries.
- **BackupService.java** — Coordinates creation, validation, checksum, list/remove, import/export, comparison, restore planning and explicit target application.

The default repository is in-memory only. A real Minecraft options adapter, GUI/confirmation, durable storage, safe file replacement and runtime hooks remain absent. Compatibility fields are not wired into the service. Compilation, tests, Java 8/Forge compatibility and in-game behavior have not been verified. See the prototype README for full details.


## Backup prototypes — organized folder

Backup-related prototypes are grouped under `Prototypes/backup/` to keep them separate from unrelated prototype folders.

- `backup/BackUpMinecraftOptions/` — Generic Minecraft-option snapshot, backup, comparison, import/export and restore-planning prototype. Its existing Java sources and module README were relocated without changing their contents.
- `backup/autosave/` — Existing AutoSave prototype, including `AutoSave.java`, `AutoSaveEventHandler.java`, `AutoSaveFormatter.java`, `AutoSaveGui.java`, `AutoSaveHud.java`, `AutoSaveSettings.java`, `AutoSaveState.java` and `AutoSaveStorage.java`. These files were relocated without changing their contents.
- `backup/README.md` — Folder index for both grouped prototypes.

The relocation does not connect either prototype to live Minecraft runtime behavior or change its implementation status.


## BackupRestoreTest — archive validation and isolated restore-test prototype

Folder: `Prototypes/backup/BackupRestoreTest/`

This prototype expands the original Security idea, which only checked whether a string was present, into a versioned text-archive validator and an isolated in-memory restore test. It is separate from the Back Up Minecraft Options prototype: it focuses on validating backup payload structure and exercising a restore path without touching real files.

- **BackupRestoreTest.java** — Main facade; retains the original `inspect(String)` call shape and exposes detailed archive inspection and restore testing.
- **BackupTestSettings.java** — Configurable payload, entry-count, path-length and per-entry content limits.
- **BackupTestStatus.java** — Distinguishes PASSED, FAILED, REJECTED and NOT_RUN outcomes.
- **BackupTestIssue.java** — Stable diagnostic code/message pair for each finding.
- **BackupTestReport.java** — Immutable result containing status, issues and inspected-entry count.
- **BackupArchiveEntry.java** — Immutable archive entry with logical path, text content and expected SHA-256 digest.
- **BackupArchive.java** — Immutable parsed archive version, identifier, entries and archive digest.
- **BackupArchiveChecksum.java** — UTF-8 SHA-256 generation and checksum comparison.
- **BackupArchiveCodec.java** — Encodes and decodes the version 1 `ALPHA_BACKUP_ARCHIVE` text format using Base64 fields; it performs no file I/O.
- **BackupArchivePathPolicy.java** — Rejects absolute paths, drive prefixes, backslashes, empty path segments and dot/traversal segments.
- **BackupArchiveValidator.java** — Validates payload size, header, supported version, archive ID, entry count, path safety, duplicate paths, entry size, per-entry checksums and archive checksum.
- **BackupRestoreTarget.java** — Adapter interface separating restore-test logic from its target implementation.
- **InMemoryBackupRestoreTarget.java** — Synchronized map-backed target used to isolate restore tests from user data.
- **BackupRestoreExecutor.java** — Validates an archive, applies its entries to the injected target, compares the resulting state and restores the target's previous in-memory snapshot.
- **BackupRestoreTestCase.java** — Named payload fixture for repeatable validation scenarios.
- **BackupRestoreTestSuite.java** — Runs multiple validation fixtures and returns immutable reports.
- **BackupTestHistory.java** — Bounded in-memory history of reports.
- **BackupTestEvent.java** — Immutable diagnostic event with type, message and timestamp.
- **BackupTestEventLog.java** — Bounded synchronized event history.
- **BackupTestFormatter.java** — Converts reports and issue details into readable text.
- **BackupRestoreTestService.java** — Coordinates archive inspection, restore tests, report history and diagnostic events.
- **BackupRestoreTestPrototype.java** — Composition root providing safe in-memory defaults.

**Boundaries:** The prototype accepts text supplied by its caller. It does not open, extract, create, overwrite or delete files. Restore tests use an in-memory adapter and do not modify Minecraft options, worlds or other user data. SHA-256 checksums detect content changes but do not authenticate the archive's origin; Base64 is encoding, not encryption. No live Minecraft/Forge adapter, filesystem sandbox, GUI, command, keybind, automatic scheduling, persistent history, Supabase or network integration is included. Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified. See the prototype README for the format and detailed limitations.


## Client-side anti-cheat detection collection

**Category folder:** `Prototypes/anticheat-clientside/`

This category groups the existing client-side cheat-detection and analysis prototypes in one place. The move preserves the existing Java blob contents; it is an organizational relocation, not a rewrite or a claim that the modules are production-ready.

### Prototype groups relocated

- **Aim Pattern Library/** — 9 existing files relocated.
- **AimAccelerationAnalyzer/** — 21 existing files relocated.
- **AccelerationAnalyzer/** — 21 existing files relocated.
- **AimAnalyzer/** — 24 existing files relocated.
- **AimChangeAnalyzer/** — 24 existing files relocated.
- **AimDecelerationAnalyzer/** — 23 existing files relocated.
- **AimSequenceAnalyzer/** — 22 existing files relocated.
- **AimSmoothnessAnalyzer/** — 22 existing files relocated.
- **AirMovementAnalyzer/** — 22 existing files relocated.
- **AlphaCombatCore/** — 23 existing files relocated.
- **AlphaDetectionCore/** — 21 existing files relocated.
- **AlphaDetectionLaboratory/** — 22 existing files relocated.
- **AutoClickPatternDetector/** — 21 existing files relocated.
- **AverageCombatCps/** — 22 existing files relocated.
- **BehaviorAnomalyDetector/** — 25 existing files relocated.
- **BlockBreakAnalyzer/** — 28 existing files relocated.
- **BlockPlacementAnalyzer/** — 29 existing files relocated.
- **ClickAnalyzer/** — 30 existing files relocated.
- **ClickBurstAnalyzer/** — 30 existing files relocated.
- **ClickConsistencyAnalyzer/** — 33 existing files relocated.
- **ClickDistributionAnalyzer/** — 33 existing files relocated.
- **ClickIntervalAnalyzer/** — 32 existing files relocated.
- **ClickRhythmAnalyzer/** — 33 existing files relocated.
- **DectectionCenter/** — 560 existing files relocated.

The collection includes click/CPS pattern analysis, aim and rotation analysis, combat analysis, movement analysis, block-break and block-placement analysis, detection infrastructure, and the complete `DectectionCenter` prototype.

### Original client-side anti-cheat idea files

The complete existing `staffops/ideas/anticheat Client-Side/` folder (63 files, including its README) was relocated without rewriting its contents to `Prototypes/anticheat-clientside/SourceIdeas/anticheat Client-Side/`. These remain source-idea files; they are not represented as fully integrated detection modules.

### Boundaries

- Existing source contents and package declarations were preserved during relocation.
- No detection thresholds, algorithms, event hooks, runtime behavior, GUI, ranks, permissions, or staff access rules were changed.
- No production integration, build, compilation, automated tests, Java 8/Forge compatibility, or in-game behavior is claimed as verified by this organization change.


## ClickSequenceAnalyzer — caller-driven click sequence prototype
Folder: `Prototypes/anticheat-clientside/ClickSequenceAnalyzer/`
- **ClickSequenceAnalyzer.java** — Preserves the original five-method collector API and adds analysis.
- **ClickSequenceInput.java** — Immutable ID and caller-supplied timestamps.
- **ClickSequenceSettings.java** — Configures input bounds and burst-gap limit.
- **ClickSequenceValidator.java** — Validates identity, timestamps, order and input size.
- **ClickSequenceStatistics.java** and **ClickSequenceAnalyzerEngine.java** — Calculate interval statistics.
- **ClickSequenceResult.java** — Bundles validation and statistics.
- **ClickSequenceService.java** — Coordinates validation and analysis.

Only caller-supplied timestamps are analyzed. No live input capture, Forge hooks, packet interception or cheat verdicts. Compilation and in-game behavior have not been verified.


## CombatAwareDetection — combat context prototype
Folder: `Prototypes/anticheat-clientside/CombatAwareDetection/`
- **CombatAwareDetection.java** — Preserves the original put/get/snapshot/clear map API and adds optional rule evaluation.
- **CombatContext.java** — Provides an immutable normalized context map.
- **CombatContextBuilder.java** — Builds contexts through fluent insertion and removal.
- **CombatContextSnapshot.java** — Pairs an immutable context with a caller-provided timestamp.
- **CombatContextOperator.java** — Defines existence, string and numeric comparison operators.
- **CombatContextRule.java** — Defines a named comparison against one context key.
- **CombatContextMatch.java** — Stores the outcome and diagnostic for one rule.
- **CombatContextEvaluator.java** — Evaluates one rule against a supplied context.
- **CombatContextResult.java** — Aggregates immutable rule outcomes and match counts.
- **CombatContextService.java** — Coordinates evaluation of a supplied rule list.
- **CombatContextReportFormatter.java** — Formats outcomes and states that they are not cheat verdicts.

Only caller-supplied context is evaluated. No live Minecraft combat data collection or cheat verdicts are implemented. Compilation and in-game behavior have not been verified.


## CombatPacketAnalyzer — combat packet summary prototype
Folder: `Prototypes/anticheat-clientside/CombatPacketAnalyzer/`
- **CombatPacketAnalyzer.java** — Preserves the original nested event type and recordEvent/getEvents/clear API; adds optional analysis.
- **CombatPacketEvent.java** — Provides a separate immutable normalized event-summary model.
- **PacketEventValidator.java** — Checks missing lists, null records, negative timestamps, empty event types and timestamp ordering.
- **PacketValidationResult.java** — Carries immutable validation diagnostics and a validity flag.
- **PacketEventFilter.java** — Matches optional event-type and target identifiers.
- **PacketEventQuery.java** — Defines an inclusive timestamp window with an optional filter.
- **PacketEventStatistics.java** — Summarizes recorded/matched counts, unique event types/targets and observed time span.
- **PacketEventWindow.java** — Represents a bounded time-window selection of supplied events.
- **PacketEventAnalysis.java** — Combines validation, selected events and descriptive statistics.
- **PacketEventAnalyzer.java** — Validates and filters supplied event summaries without interpreting packet payloads.
- **PacketEventService.java** — Coordinates the analysis pipeline.
- **PacketEventReportFormatter.java** — Formats validation findings and descriptive statistics into readable text.

The prototype analyzes caller-supplied packet-event summaries only. It does not intercept live network packets or make cheat verdicts. Compilation and in-game behavior have not been verified.


## CombatPatternAnalyzer — combat event pattern prototype

Folder: `Prototypes/anticheat-clientside/CombatPatternAnalyzer/`

- **CombatPatternAnalyzer.java** — Preserves the original Event constructor and add/getEvents/clear collector API; adds an analysis entry point.
- **CombatPatternStep.java** — Defines one required event type and an optional case-insensitive detail substring.
- **CombatPatternMode.java** — Defines contiguous ordered, ordered-with-gaps and unordered matching modes.
- **CombatPatternDefinition.java** — Stores a named pattern, description, mode and immutable step list.
- **CombatPatternSettings.java** — Defines event/pattern count limits and maximum timing bounds, with default settings.
- **CombatPatternValidationResult.java** — Carries immutable validation diagnostics and an explicit validity flag.
- **CombatPatternValidator.java** — Checks missing inputs, size limits, null records, negative timestamps, empty types, event ordering, duplicate IDs, missing modes and invalid steps.
- **CombatPatternMatch.java** — Stores each pattern outcome, supporting event indexes, time bounds and diagnostic.
- **CombatPatternMatcher.java** — Matches supplied events using the selected sequence mode and configured total-duration limit.
- **CombatPatternStatistics.java** — Summarizes event/pattern counts, matched/unmatched totals and observed time span.
- **CombatPatternAnalysis.java** — Combines validation, per-pattern outcomes and aggregate statistics.
- **CombatPatternService.java** — Coordinates validation and runs matching only when all input is valid.
- **CombatPatternReportFormatter.java** — Formats validation findings, matched event references and summary statistics.

The prototype evaluates caller-defined sequences against manually supplied event labels and timestamps. It does not capture live combat data or issue cheat verdicts. Compilation, tests and in-game behavior have not been verified.


## ContainerInteractionAnalyzer — container interaction analysis prototype

Folder: `Prototypes/anticheat-clientside/ContainerInteractionAnalyzer/`

- **ContainerInteractionAnalyzer.java** — Preserves the original Action model, constructor, getters and synchronized add/getActions/clear collector API; adds an optional analysis entry point.
- **ContainerInteractionFilter.java** — Adds optional case-insensitive container/action filters, an optional slot filter and an inclusive timestamp range.
- **ContainerInteractionSettings.java** — Defines maximum input size, rapid-interval threshold and burst-window configuration with defaults.
- **ContainerInteractionValidationResult.java** — Stores immutable validation diagnostics and an explicit validity state.
- **ContainerInteractionValidator.java** — Checks missing settings or action lists, action-count limits, null records, negative timestamps, empty container/action labels and timestamp ordering.
- **ContainerInteractionStatistics.java** — Calculates recorded and selected action counts, unique container/action/slot counts, slot transitions, repeated-slot transitions, rapid intervals, bursts, largest burst, average interval and observed duration.
- **ContainerInteractionTimeline.java** — Provides an immutable list of actions selected by the filter.
- **ContainerInteractionAnalysis.java** — Combines validation, the filtered timeline and aggregate statistics.
- **ContainerInteractionAnalyzerEngine.java** — Validates the supplied records and builds a filtered timeline and statistics only for valid input.
- **ContainerInteractionService.java** — Provides the service entry point and coordinates the analysis engine.
- **ContainerInteractionReportFormatter.java** — Formats validation findings and interaction statistics into a readable text report.

The prototype filters and summarizes caller-supplied container action records. It does not read live Minecraft containers, capture inventory events, move items or issue cheat verdicts. Compilation, tests and in-game behavior have not been verified.


## ContainerTimingAnalyzer — container timing analysis prototype

Folder: `Prototypes/anticheat-clientside/ContainerTimingAnalyzer/`

- **ContainerTimingAnalyzer.java** — Preserves the original record/getCount/getSamples/getAverage/clear API and adds an optional analysis entry point.
- **ContainerTimingSample.java** — Represents one immutable sample with its sequence index and unit-agnostic numeric value.
- **ContainerTimingSettings.java** — Defines minimum/maximum sample counts, histogram bucket width and IQR outlier multiplier with validation and defaults.
- **ContainerTimingValidationResult.java** — Stores immutable validation issues and an explicit validity flag.
- **ContainerTimingValidator.java** — Checks missing input/settings, configured sample-count bounds, null samples and negative values.
- **ContainerTimingStatistics.java** — Calculates minimum, maximum, mean, median, population standard deviation, coefficient of variation, quartiles, interquartile range, P90, P95 and range.
- **ContainerTimingBucket.java** — Represents one histogram interval and its sample count.
- **ContainerTimingDistribution.java** — Groups samples into immutable, configurable-width histogram buckets.
- **ContainerTimingOutlier.java** — Stores the source index, value and reason for one IQR outlier candidate.
- **ContainerTimingOutlierDetector.java** — Identifies values outside configurable Tukey-style IQR fences; findings are statistical candidates, not cheat flags.
- **ContainerTimingTrend.java** — Represents a coarse first-half versus second-half trend and its direction.
- **ContainerTimingTrendAnalyzer.java** — Compares the average of the first and second halves of the supplied sequence.
- **ContainerTimingAnalysis.java** — Bundles validation, indexed samples, statistics, distribution, outlier candidates and trend.
- **ContainerTimingAnalyzerEngine.java** — Coordinates validation and computes the analysis result only for valid input.
- **ContainerTimingService.java** — Provides the service-level analysis entry point.
- **ContainerTimingReportFormatter.java** — Formats validation, statistical measures, outlier count, trend and distribution size into a readable report.

The original collector API is preserved. Samples remain unit-agnostic because the source does not define a measurement unit. The prototype analyzes caller-supplied values only; it does not capture live Minecraft container events or issue cheat verdicts. Compilation, tests and in-game behavior have not been verified.


## ContextAwareDetection — context-aware rule evaluation prototype

Prototype folder: `Prototypes/anticheat-clientside/ContextAwareDetection/`

- **ContextAwareDetection.java** — Preserves the original `put`, `get`, `snapshot`, and `clear` API; synchronizes map access and adds an evaluation entry point.
- **ContextSnapshot.java** — Creates an immutable, normalized copy of caller-supplied context attributes.
- **ContextRuleOperator.java** — Defines existence, missing-key, string comparison, and numeric comparison operators.
- **ContextRule.java** — Stores a rule identifier, description, context key, operator, and expected value.
- **ContextRuleValidation.java** — Stores immutable validation issues and validity state.
- **ContextRuleValidator.java** — Checks missing inputs, maximum rule count, null rules, empty or duplicate identifiers, empty keys, missing operators, required values, and invalid numeric expected values.
- **ContextRuleResult.java** — Stores one rule's match state, observed value, and diagnostic.
- **ContextEvaluation.java** — Bundles validation and individual results and exposes matched/unmatched counts.
- **ContextRuleEvaluator.java** — Evaluates one validated condition against the immutable context snapshot.
- **ContextAwareDetectionService.java** — Coordinates snapshot creation, validation, and evaluation; invalid rule collections are not evaluated and runtime comparison errors become diagnostics.
- **ContextReportFormatter.java** — Formats validation findings, rule outcomes, and aggregate counts while explicitly distinguishing rule matches from cheat verdicts.

The prototype evaluates caller-supplied context attributes only. It does not collect Minecraft/Forge events, inspect live player/world/packet state, calibrate thresholds, issue cheat verdicts, or trigger alerts or punishments. No persistence, Supabase, GUI, Core, development, Alpha Launcher, rank, or permission integration is included. Compilation, automated tests, Java 8/Forge compatibility, concurrency behavior, numeric edge cases, and in-game behavior have not been verified.


## DamageMovementAnalyzer — generic numeric observation analysis

Prototype folder: `Prototypes/anticheat-clientside/DamageMovementAnalyzer/`

- **DamageMovementAnalyzer.java** — Preserves the original `record`, `size`, `snapshot`, `mean`, and `reset` API; synchronizes collector access and adds an analysis entry point.
- **DamageMovementSettings.java** — Configures the maximum sample count and optional significant consecutive-delta threshold.
- **DamageMovementValidation.java** — Stores immutable validation diagnostics and validity state.
- **DamageMovementValidator.java** — Checks missing inputs, invalid limits, excessive sample counts, null values, and non-finite numeric values.
- **DamageMovementStatistics.java** — Stores sample count, minimum, maximum, mean, median, population standard deviation, positive/negative/unchanged change counts, total change, mean absolute change, and significant-change count.
- **DamageMovementTrend.java** — Defines increasing, decreasing, mixed, flat, and insufficient-data sequence classifications.
- **DamageMovementResult.java** — Stores each sample's insertion index, value, delta from the previous sample, and significant-delta flag.
- **DamageMovementAnalysis.java** — Bundles validation, per-sample results, statistics, and trend classification.
- **DamageMovementEngine.java** — Validates input and calculates descriptive statistics while preserving sample insertion order for sequential comparisons.
- **DamageMovementService.java** — Provides the analysis service entry point.
- **DamageMovementReportFormatter.java** — Formats validation, statistics, trend, and change counts while documenting that no damage/movement semantics or cheat verdicts are inferred.

The original source stores generic finite doubles and does not define their physical meaning. The prototype therefore analyzes generic numeric sequences only. It does not collect Minecraft/Forge events, inspect entities or packets, model knockback, calibrate cheat thresholds, issue verdicts, or trigger alerts or punishments. No persistence, Supabase, GUI, or runtime/Core integration is included. Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, and in-game behavior have not been verified.


## DecelerationAnalyzer — client-side anti-cheat observation prototype

Prototype folder: `Prototypes/anticheat-clientside/DecelerationAnalyzer/`

- **DecelerationAnalyzer.java** — Preserves the original `addObservation`, `getObservations`, `getObservationCount`, `getAverage`, and `clear` API; synchronizes collection access, returns defensive unmodifiable snapshots, and adds an optional analysis entry point.
- **DecelerationSettings.java** — Configures the maximum observation count and optional minimum decrease threshold.
- **DecelerationValidation.java** — Stores immutable validation diagnostics and an explicit validity state.
- **DecelerationValidator.java** — Checks missing inputs, invalid configuration, observation-count limits, null values, and non-finite observations.
- **DecelerationSample.java** — Represents each supplied observation with its insertion index and numeric value.
- **DecelerationStep.java** — Stores each sample's value, first discrete difference, second discrete difference, and decrease/significance flags.
- **DecelerationTrend.java** — Defines increasing, decreasing, flat, mixed, and insufficient-data sequence classifications.
- **DecelerationStatistics.java** — Stores sample count, minimum, maximum, mean, total change, mean change per sample interval, mean absolute change, mean second discrete difference, largest decrease, and direction counts.
- **DecelerationAnalysis.java** — Bundles validation, indexed samples, per-step calculations, aggregate statistics, and trend classification.
- **DecelerationEngine.java** — Validates input and calculates first/second discrete differences and descriptive metrics while preserving sample order.
- **DecelerationService.java** — Provides the service-level analysis entry point.
- **DecelerationReportFormatter.java** — Produces a readable report and explicitly states that sample-index differences do not establish physical deceleration or a cheat verdict.

The original source contains only finite numeric observations; it provides no timestamps, units, movement vectors, entity identity, or event types. The prototype therefore uses unit-agnostic discrete differences rather than claiming physical acceleration/deceleration. It does not collect Minecraft/Forge movement events, read player velocity, measure elapsed time, account for movement states, detect knockback, calibrate cheat thresholds, issue verdicts, or trigger alerts/punishments. No persistence, Supabase, GUI, runtime/Core, Alpha Launcher, rank, or permission integration was added. Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, concurrency stress testing, and in-game behavior have not been verified.


## DetectionCalibration — sample sufficiency and optional stability prototype

Prototype folder: `Prototypes/anticheat-clientside/DetectionCalibration/`

- **DetectionCalibration.java** — Preserves the original `addSample(double)`, `getSampleCount()`, `getMean()`, `isCalibrated(long)`, and `reset()` API. Adds synchronized access, defensive snapshots, an online mean/variance update, and an extended analysis entry point.
- **DetectionCalibrationSettings.java** — Defines minimum and maximum sample counts plus an optional maximum sample-standard-deviation limit. A value of -1 disables the optional stability check.
- **DetectionCalibrationValidation.java** — Stores immutable validation diagnostics and an explicit validity state.
- **DetectionCalibrationValidator.java** — Checks missing inputs, minimum/maximum sample configuration, invalid deviation limits, excessive sample counts, null observations, and non-finite values.
- **DetectionCalibrationStatistics.java** — Stores sample count, minimum, maximum, mean, median, sample variance, and sample standard deviation.
- **DetectionCalibrationStatus.java** — Defines INVALID_INPUT, INSUFFICIENT_SAMPLES, CALIBRATED, STABLE, and UNSTABLE outcomes.
- **DetectionCalibrationResult.java** — Combines validation, descriptive statistics, required sample count, and the resulting calibration state.
- **DetectionCalibrationEngine.java** — Calculates descriptive statistics and evaluates sample sufficiency. Applies a stability classification only when the caller explicitly configures a deviation limit.
- **DetectionCalibrationService.java** — Provides the service entry point for calibration analysis.
- **DetectionCalibrationReportFormatter.java** — Produces readable reports containing status, validation findings, sample counts, and descriptive statistics, with explicit interpretation boundaries.

The prototype evaluates only caller-supplied finite numeric observations. It does not know what the samples represent, collect Minecraft/Forge events, learn player-specific cheat thresholds, optimize detection sensitivity, measure false-positive rates, validate detectors against labelled datasets, or issue cheat verdicts. The optional deviation limit is caller-supplied and is not automatically learned. No persistence, Supabase, GUI, runtime/Core, Alpha Launcher, rank, or permission integration was added. Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, concurrency stress testing, and in-game behavior have not been verified.


## DetectionConfidenceCalibration — confidence-observation analysis prototype

Prototype folder: `Prototypes/anticheat-clientside/DetectionConfidenceCalibration/`

- **DetectionConfidenceCalibration.java** — Preserves the original `record(double)`, `snapshot()`, `size()`, `average()`, and `clear()` API, including silently ignoring NaN and infinite values. Adds synchronized access, online mean tracking, and an optional analysis entry point.
- **DetectionConfidenceCalibrationSettings.java** — Configures minimum/maximum sample counts and an optional maximum sample-standard-deviation limit.
- **DetectionConfidenceCalibrationValidation.java** — Stores immutable validation diagnostics and an explicit validity state.
- **DetectionConfidenceCalibrationValidator.java** — Checks missing inputs, invalid sample-count settings, invalid deviation limits, excessive sample counts, null entries, and non-finite values.
- **DetectionConfidenceCalibrationStatistics.java** — Stores count, minimum, maximum, arithmetic mean, median, range, sample variance, and sample standard deviation.
- **DetectionConfidenceCalibrationStatus.java** — Defines invalid-input, insufficient-sample, calibrated, stable, and variable states.
- **DetectionConfidenceCalibrationResult.java** — Combines validation, descriptive statistics, required sample count, and calibration status.
- **DetectionConfidenceCalibrationEngine.java** — Computes distribution statistics and evaluates sample sufficiency and optional caller-defined dispersion limits.
- **DetectionConfidenceCalibrationService.java** — Provides the service-level analysis entry point.
- **DetectionConfidenceCalibrationReportFormatter.java** — Produces readable reports and explicitly limits what the numeric statistics establish.

The original source defines no score range, unit, detector meaning, labelled outcome, probability semantics, or expected distribution. The prototype therefore does not perform probability calibration, learn detection thresholds, compare predictions with ground-truth labels, measure false-positive/false-negative rates, collect Minecraft/Forge events, or issue cheat verdicts. No persistence, Supabase, GUI, runtime/Core, Alpha Launcher, rank, or permission integration was added. Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, concurrency stress testing, and in-game behavior have not been verified.


## DetectionCorrelationEngine
Folder: `Prototypes/anticheat-clientside/DetectionCorrelationEngine/`

- **DetectionCorrelationEngine.java** — Preserves the original `addSignal`, `getSignals`, and `clearKey` API and its trim/reject/duplicate behavior; adds synchronized access, immutable snapshots and optional analysis.
- **DetectionCorrelationSettings.java** — Configures maximum group and signal counts for analysis.
- **DetectionCorrelationValidation.java** — Stores immutable validation diagnostics and validity.
- **DetectionCorrelationValidator.java** — Checks settings, group/signal limits, keys, lists and labels.
- **DetectionCorrelationGroup.java** — Represents one immutable key and ordered label collection.
- **DetectionCorrelationStatistics.java** — Stores group count, signal count, distinct-label count, repeated label occurrences and largest group size.
- **DetectionCorrelationResult.java** — Combines validation, immutable groups and aggregate statistics.
- **DetectionCorrelationAnalyzer.java** — Validates snapshots and calculates descriptive grouping statistics.
- **DetectionCorrelationService.java** — Exposes the service-level snapshot-analysis entry point.
- **DetectionCorrelationReportFormatter.java** — Formats diagnostics and statistics with an explicit interpretation boundary.

The correlation key is supplied by the caller. The prototype groups labels but does not establish causal or statistical correlation, collect live Minecraft/Forge events, generate signals, learn thresholds, issue cheat verdicts, or trigger alerts/punishments. No persistence, Supabase, GUI, runtime/Core, Alpha Launcher, rank or permission integration was added. Compilation, automated tests, Java 8/Forge compatibility, concurrency stress testing and in-game behavior have not been verified.


## DetectionEventCorrelator
Folder: `Prototypes/anticheat-clientside/DetectionEventCorrelator/`

- **DetectionEventCorrelator.java** — Preserves `add`, `snapshot`, and `clear`; rejects only null, retains empty strings unchanged and returns immutable insertion-ordered defensive snapshots. Adds synchronized access and optional analysis.
- **DetectionEventCorrelationSettings.java** — Configures the maximum entry count for optional analysis.
- **DetectionEventCorrelationValidation.java** — Stores immutable validation messages and validity.
- **DetectionEventCorrelationValidator.java** — Checks missing inputs, invalid limits, excessive entry counts and null elements in supplied snapshots.
- **DetectionEventCorrelationStatistics.java** — Stores total entries, distinct exact strings, duplicate occurrences and empty-string count.
- **DetectionEventCorrelationResult.java** — Combines validation and aggregate statistics.
- **DetectionEventCorrelationAnalyzer.java** — Calculates descriptive exact-string counts without interpreting event content.
- **DetectionEventCorrelationService.java** — Provides a service facade for collector snapshot analysis.
- **DetectionEventCorrelationReportFormatter.java** — Formats validation and count output with an explicit interpretation boundary.

The source defines only an ordered list of opaque strings. It does not define event identity, timestamps, event types, correlation keys or a correlation algorithm. The prototype therefore does not correlate events, collect Minecraft/Forge events, inspect packets, infer causation, issue cheat verdicts, or trigger alerts/punishments. No persistence, Supabase, GUI, runtime/Core, Alpha Launcher, rank or permission integration was added. Compilation, automated tests, Java 8/Forge compatibility, concurrency stress testing and in-game behavior have not been verified.


## DetectionEvidenceBuilder
Folder: `Prototypes/anticheat-clientside/DetectionEvidenceBuilder/`

- **DetectionEvidenceBuilder.java** — Preserves `add`, `getEvidence`, `clear`, nested `EvidenceItem`, its public fields and null-to-empty behavior; adds synchronized access and optional review.
- **DetectionEvidenceReviewSettings.java** — Configures maximum note count and optional non-empty category/description requirements.
- **DetectionEvidenceReviewValidation.java** — Stores immutable validation diagnostics and validity.
- **DetectionEvidenceReviewValidator.java** — Checks missing inputs, invalid limits, oversized lists, null items and optional blank-field requirements.
- **DetectionEvidenceReviewStatistics.java** — Stores item/category counts, empty-field counts, timestamp decreases in insertion order and timestamp range.
- **DetectionEvidenceTimeline.java** — Exposes an immutable timestamp-sorted view retaining original insertion indexes.
- **DetectionEvidenceReviewResult.java** — Combines validation, statistics and timeline.
- **DetectionEvidenceReviewAnalyzer.java** — Validates notes, calculates descriptive statistics and creates a stable chronological view without changing collector order.
- **DetectionEvidenceReviewService.java** — Provides a service facade over defensive snapshots.
- **DetectionEvidenceReviewReportFormatter.java** — Formats diagnostics, statistics and chronological notes with interpretation limitations.

Notes remain caller-supplied. The prototype does not authenticate evidence, verify timestamps, collect live Minecraft/Forge events, establish causation, generate confidence scores, issue cheat verdicts or trigger alerts/punishments. No persistence, Supabase, GUI, runtime/Core, Alpha Launcher, rank or permission integration was added. Compilation, tests, Java 8/Forge compatibility, concurrency and in-game behavior are unverified.


## DetectionSensitivity
Folder: `Prototypes/anticheat-clientside/DetectionSensitivity/`

- **DetectionSensitivity.java** — Preserves default 0.5, both constructors, `getValue()`, finite-value rejection and clamping to [0,1]; adds synchronized access and immutable snapshots.
- **DetectionSensitivitySnapshot.java** — Holds an immutable validated normalized value.
- **DetectionSensitivityValidation.java** — Stores raw-input validation state, normalized value and diagnostic.
- **DetectionSensitivityValidator.java** — Rejects non-finite values and reports whether finite values require clamping.
- **DetectionSensitivityRange.java** — Defines finite ordered numeric ranges.
- **DetectionSensitivityThresholdMapper.java** — Maps normalized values linearly into caller-defined ranges without assigning threshold semantics.
- **DetectionSensitivityProfile.java** — Combines a named snapshot and caller-defined range.
- **DetectionSensitivityProfileSet.java** — Stores named profiles in an insertion-ordered in-memory registry.
- **DetectionSensitivityReportFormatter.java** — Formats value/profile reports and warns that sensitivity is not a probability or cheat score.

The source defines only a normalized scalar setting; no detector presets or gameplay semantics were present. No persistence, Supabase, GUI, live Minecraft/Forge hooks, production Core, Alpha Launcher, rank or permission integration. Compilation, tests, Java 8/Forge compatibility, concurrency and in-game behavior remain unverified.


## DetectionThresholdProfiles
Folder: `Prototypes/anticheat-clientside/DetectionThresholdProfiles/`

- **DetectionThresholdProfiles.java** — Preserves original `set`, `get`, and defensive unmodifiable `snapshot` behavior; adds synchronized access, clear, detailed snapshot and review methods.
- **DetectionThresholdProfile.java** — Represents one immutable named finite threshold.
- **DetectionThresholdProfileSnapshot.java** — Holds an immutable defensive map copy.
- **DetectionThresholdProfileValidation.java** — Stores immutable validation diagnostics.
- **DetectionThresholdProfileValidator.java** — Checks missing snapshots, blank keys, null values and non-finite values without inventing allowed ranges.
- **DetectionThresholdProfileStatistics.java** — Stores profile count, minimum, maximum and average.
- **DetectionThresholdProfileResult.java** — Combines validation and statistics.
- **DetectionThresholdProfileService.java** — Reviews snapshots and computes descriptive aggregates.
- **DetectionThresholdProfileReportFormatter.java** — Formats stored values and review output with detector-specific interpretation warnings.

The source defines a generic finite numeric registry only; it defines no units, detector mapping, safe ranges or enforcement policy. No persistence, Supabase, GUI, live Minecraft/Forge hooks, production Core, Alpha Launcher, rank or permission integration. Compilation, tests, Java 8/Forge compatibility, concurrency and in-game behavior remain unverified.


## EnvironmentAwareDetection — caller-supplied environment context prototype

Folder: `Prototypes/anticheat-clientside/EnvironmentAwareDetection/`

- `EnvironmentAwareDetection.java` preserves the original `put`, `get`, `snapshot`, and `clear` API and its null/blank handling, key trimming, unchanged values, replacement, and defensive snapshot behavior. It adds synchronized access, a detailed immutable snapshot, and optional structural review.
- `EnvironmentAwareDetectionSnapshot.java` provides an immutable defensive map copy.
- `EnvironmentAwareDetectionSettings.java` defines a review-only maximum attribute count (default 256); collection itself remains uncapped.
- `EnvironmentAwareDetectionValidation.java` stores immutable validation diagnostics.
- `EnvironmentAwareDetectionValidator.java` checks missing inputs, invalid limits, excessive entry counts, and null keys/values in supplied snapshots.
- `EnvironmentAwareDetectionStatistics.java` stores attribute, empty-value, and key/value character-length statistics.
- `EnvironmentAwareDetectionResult.java` combines validation and optional statistics.
- `EnvironmentAwareDetectionAnalyzer.java` calculates structural statistics only after validation.
- `EnvironmentAwareDetectionService.java` exposes the analysis facade.
- `EnvironmentAwareDetectionReportFormatter.java` formats review output and warns that structural counts are not environment verification or cheat evidence.

The prototype accepts caller-supplied strings only. It does not collect Minecraft/Forge environment state, define trusted environment fields, infer risk, or issue cheat verdicts. No Core, GUI, persistence, Supabase, Alpha Launcher, rank, or permission integration is included. Compilation and runtime behavior are unverified.


## EvidenceDetectionMarker — detection marker prototype

Folder: `Prototypes/anticheat-clientside/EvidenceDetectionMarker/`

- `EvidenceDetectionMarker.java` preserves `setDetection(String,String,double,long)` and the four original getters. It retains null-to-empty text conversion, the original confidence clamp expression (including NaN propagation), unchanged timestamps, and replacement of the current marker. Adds synchronized access, immutable snapshots, and optional structural review.
- `EvidenceDetectionMarkerSnapshot.java` provides an immutable point-in-time marker.
- `EvidenceDetectionMarkerValidation.java` stores immutable structural diagnostics.
- `EvidenceDetectionMarkerValidator.java` checks missing snapshots and explicitly reports NaN confidence without changing the source behavior.
- `EvidenceDetectionMarkerStatistics.java` stores label/description lengths, confidence finiteness/range, and timestamp sign information.
- `EvidenceDetectionMarkerResult.java` combines validation and optional statistics.
- `EvidenceDetectionMarkerAnalyzer.java` performs structural review only.
- `EvidenceDetectionMarkerService.java` provides the review facade.
- `EvidenceDetectionMarkerReportFormatter.java` formats the marker and review details, warning that metadata/confidence are not proof of cheating.

The marker is caller-supplied metadata. No detector execution, confidence calibration, probability semantics, evidence authentication, Minecraft/Forge collection, enforcement, Core, GUI, persistence, Supabase, Alpha Launcher, rank, or permission integration is included. Compilation and runtime behavior are unverified.


## FastBreakAnalyzer — block-break duration analysis prototype

Folder: `Prototypes/anticheat-clientside/FastBreakAnalyzer/`

- `FastBreakAnalyzer.java` preserves `recordBreakDuration(long)`, `getBreakDurationsMillis()`, `getShortestBreakDurationMillis()`, and `clear()`. Negative durations remain ignored; zero and positive values are retained in insertion order; the getter remains an unmodifiable defensive copy; and an empty collection still returns `-1L` for the shortest duration. Adds synchronized access, immutable snapshots, and optional analysis.
- `FastBreakSnapshot.java` provides an immutable defensive sample list.
- `FastBreakAnalysisSettings.java` defines a review-only maximum sample count (default 10,000), without limiting legacy recording.
- `FastBreakValidation.java` stores immutable diagnostics.
- `FastBreakValidator.java` checks missing inputs, invalid limits, excessive sample counts, and invalid values in externally supplied snapshots.
- `FastBreakStatistics.java` stores sample count, zero count, minimum, maximum, mean, median, nearest-rank 95th percentile, and population standard deviation in milliseconds.
- `FastBreakResult.java` combines validation and optional statistics.
- `FastBreakDistribution.java` provides a sorted immutable distribution, median, and nearest-rank percentile calculations.
- `FastBreakAnalyzerEngine.java` calculates descriptive statistics without applying detection thresholds.
- `FastBreakAnalysisService.java` provides the analysis facade.
- `FastBreakReportFormatter.java` formats results and distinguishes duration statistics from cheat evidence.

The prototype only reviews durations supplied by a caller. It does not collect block events, know block/tool/material context, model vanilla break speed, or classify a player. Compilation and runtime behavior are unverified.


## FastPlaceAnalyzer — block-placement interval analysis prototype

Folder: `Prototypes/anticheat-clientside/FastPlaceAnalyzer/`

- `FastPlaceAnalyzer.java` preserves the original fully qualified package and public methods: `recordPlacement(long)`, `getPlacementTimestamps()`, `getLastPlacementIntervalMillis()`, and `clear()`. It retains every supplied timestamp verbatim and in insertion order, returns an unmodifiable defensive copy, returns `-1L` when fewer than two timestamps exist, and uses the original newest-minus-previous Java long subtraction for the last interval. Adds synchronized access, immutable snapshots, and optional analysis.
- `FastPlaceSnapshot.java` provides an immutable ordered timestamp copy.
- `FastPlaceAnalysisSettings.java` defines a review-only timestamp limit, default 10,000.
- `FastPlaceValidation.java` stores immutable structural diagnostics.
- `FastPlaceValidator.java` checks missing inputs, invalid limits, excessive sample counts, and nulls in externally constructed snapshots. Negative and out-of-order timestamps remain accepted.
- `FastPlaceIntervalDistribution.java` supplies sorted adjacent intervals, median, and nearest-rank percentiles.
- `FastPlaceStatistics.java` stores timestamp/interval counts, negative/zero counts, minimum, maximum, mean, median, 95th percentile, and population standard deviation.
- `FastPlaceResult.java` combines validation and statistics.
- `FastPlaceAnalyzerEngine.java` derives adjacent intervals in insertion order and calculates descriptive statistics without detection thresholds.
- `FastPlaceAnalysisService.java` provides the analysis facade.
- `FastPlaceReportFormatter.java` formats review output without declaring cheating.

The prototype only analyzes caller-supplied timestamps. It does not collect Minecraft block-placement events or define legitimate placement rates. Compilation and runtime behavior are unverified.


## FirstHitReactionTime — first-hit reaction-time prototype

Folder: `Prototypes/anticheat-clientside/FirstHitReactionTime/`

- `FirstHitReactionTime.java` preserves the original package, class, and five public methods: `startObservation(long)`, `recordFirstHit(long)`, `getFirstHitReactionMillis()`, `hasFirstHit()`, and `reset()`. It preserves the `-1L` sentinels, timestamp acceptance/rejection rules, first-hit-only behavior, and elapsed-time calculation. Adds synchronized access, immutable snapshots, and optional analysis.
- `FirstHitReactionTimeSnapshot.java` provides an immutable observation state and idle/pending/completed helpers.
- `FirstHitReactionTimeValidation.java` stores immutable structural diagnostics.
- `FirstHitReactionTimeValidator.java` checks missing snapshots and invalid sentinel/state combinations without imposing human reaction-time thresholds.
- `FirstHitReactionTimeStatistics.java` stores observation availability, first-hit availability, start timestamp, and measured duration.
- `FirstHitReactionTimeResult.java` combines validation and summary data and identifies pending observations.
- `FirstHitReactionTimeAnalyzer.java` converts validated snapshots into descriptive idle, pending, or completed results.
- `FirstHitReactionTimeAnalysisService.java` provides a snapshot-analysis facade.
- `FirstHitReactionTimeReportFormatter.java` formats review output without declaring cheating.

The prototype only stores and reviews caller-reported observation and hit timestamps. It does not collect combat events or define human reaction baselines. Compilation and runtime behavior are unverified.


## FlyAnalyzer — flight-observation review prototype

Folder: `Prototypes/anticheat-clientside/FlyAnalyzer/`

- `FlyAnalyzer.java` preserves the original package, nested `Observation` class, constructor/getters, and `add`, `getObservations`, and `clear` methods. Null additions remain ignored; non-null observations are retained verbatim and in insertion order. Adds snapshots and optional analysis.
- `FlyObservationSnapshot.java` provides an immutable insertion-ordered copy.
- `FlyAnalysisSettings.java` provides a default 10,000-observation analysis limit without restricting recording.
- `FlyValidation.java` stores immutable structural diagnostics.
- `FlyValidator.java` checks missing inputs, invalid limits, over-limit snapshots, and null snapshot entries without imposing flight heuristics.
- `FlyMovementStatistics.java` stores grounded/airborne counts, finite/non-finite vertical-delta counts, finite min/max/mean, and descending adjacent timestamp-pair count.
- `FlyAnalysisResult.java` combines validation and optional statistics.
- `FlyAnalysisEngine.java` calculates descriptive metrics in insertion order.
- `FlyAnalysisService.java` provides default and configured analysis entry points.
- `FlyReportFormatter.java` formats review output without declaring flight cheating.

This is a caller-data review prototype, not a live detector. No Minecraft movement hooks, physics thresholds, or enforcement behavior are implemented. Compilation and runtime behavior are unverified.


## GroundMovementAnalyzer — numeric observation review prototype

Folder: `Prototypes/anticheat-clientside/GroundMovementAnalyzer/`

- `GroundMovementAnalyzer.java` preserves the original non-final class, package, and five public methods. It retains finite-value filtering, insertion order, defensive-copy getter, empty average of `0.0D`, and insertion-order double summation. Adds synchronized access, snapshots, and optional analysis.
- `GroundMovementSnapshot.java` provides an immutable ordered copy.
- `GroundMovementAnalysisSettings.java` sets an analysis-only default limit of 10,000 observations.
- `GroundMovementValidation.java` stores immutable structural diagnostics.
- `GroundMovementValidator.java` checks missing inputs, invalid limits, over-limit snapshots, nulls, and non-finite values in externally created snapshots.
- `GroundMovementStatistics.java` stores sample counts, negative/zero/positive counts, minimum, maximum, average, and median.
- `GroundMovementAnalysisResult.java` combines validation and statistics.
- `GroundMovementAnalysisEngine.java` calculates descriptive statistics while retaining original-order average arithmetic and sorting only a copy for median.
- `GroundMovementAnalysisService.java` provides default and configurable analysis entry points.
- `GroundMovementReportFormatter.java` formats review output without inferring ground contact or cheating.

The source does not define the meaning or units of its doubles. This prototype does not interpret them as coordinates, velocity, displacement, or ground-state evidence. No live movement hooks or detection rules are implemented. Compilation and runtime behavior are unverified.


## HitAccuracyPercentage — hit-outcome percentage review prototype

Folder: `Prototypes/anticheat-clientside/HitAccuracyPercentage/`

- `HitAccuracyPercentage.java` preserves the original non-final class, package, and four public methods. It retains per-call attempt increments, success-only hit increments, the zero-attempt `0.0` result, and the original percentage expression. Adds synchronized access, immutable snapshots, and optional analysis.
- `HitAccuracySnapshot.java` provides immutable attempt/hit counter values.
- `HitAccuracyValidation.java` stores immutable structural diagnostics.
- `HitAccuracyValidator.java` checks missing snapshots, negative counters, and hit totals greater than attempts.
- `HitAccuracyStatistics.java` stores attempts, hits, derived misses, and percentage.
- `HitAccuracyAnalysisResult.java` combines validation and statistics.
- `HitAccuracyAnalysisEngine.java` validates counts, derives misses, and uses the original percentage formula.
- `HitAccuracyAnalysisService.java` provides the analysis facade.
- `HitAccuracyReportFormatter.java` formats descriptive reports without making aim or cheat judgments.

The percentage represents caller-supplied attempt outcomes only. No Minecraft combat event collection, aim analysis, thresholds, or enforcement behavior is implemented. Compilation and runtime behavior are unverified.


## HitDelayIndicator — hit-interval review prototype

Folder: `Prototypes/anticheat-clientside/HitDelayIndicator/`

- `HitDelayIndicator.java` — Preserves the original non-final class, package, and three public methods. Retains the `-1L` last-timestamp sentinel, zero initial interval, per-call hit counter increment, conditional interval calculation only when the previous timestamp is non-negative, `Math.max(0L, timestampMillis - lastHitMillis)`, timestamp replacement, and Java long/int arithmetic behavior. Adds synchronized access, immutable snapshots, and optional analysis.
- `HitDelaySnapshot.java` — Immutable copy of the latest timestamp, interval, hit count, and interval availability.
- `HitDelayValidation.java` — Immutable structural validation diagnostics.
- `HitDelayValidator.java` — Checks missing snapshots, interval availability with fewer than two recorded hits, and negative stored intervals. Negative timestamps remain accepted.
- `HitDelayStatistics.java` — Describes the hit count and availability/value of the last timestamp and interval without inventing an average or distribution.
- `HitDelayAnalysisResult.java` — Combines validation and optional statistics.
- `HitDelayAnalysisEngine.java` — Converts a validated snapshot into descriptive state; no normal/suspicious timing classification is applied.
- `HitDelayAnalysisService.java` — Provides the snapshot-analysis facade.
- `HitDelayReportFormatter.java` — Formats valid/invalid reports and clearly labels unavailable timing data.

The source accepts caller-supplied timestamps and retains only the latest timestamp, latest calculated interval, and number of calls. No combat event source, timing threshold, human baseline, latency compensation, or cheat verdict is defined. Compilation and runtime behavior are unverified.


## IceMovementAnalyzer — numeric observation review prototype

Folder: `Prototypes/anticheat-clientside/IceMovementAnalyzer/`

- `IceMovementAnalyzer.java` — Preserves the original non-final class, package, and five public methods: `record(double)`, `size()`, `snapshot()`, `mean()`, and `reset()`. Retains finite-value filtering, insertion-order storage, the unmodifiable defensive-copy snapshot, zero for an empty mean, insertion-order double summation, and clearing behavior. Adds synchronized access, immutable analysis snapshots, and an optional analysis entry point.
- `IceMovementSnapshot.java` — Holds an immutable defensive copy of observations in their original order.
- `IceMovementAnalysisSettings.java` — Defines a configurable analysis-only maximum sample count (default 10,000); it does not cap recording.
- `IceMovementValidation.java` — Stores immutable structural diagnostics and validity.
- `IceMovementValidator.java` — Checks missing inputs, invalid analysis limits, sample-limit overflow, null values, and non-finite values in externally constructed snapshots.
- `IceMovementStatistics.java` — Stores count, negative/zero/positive counts, mean, minimum, maximum, and median.
- `IceMovementAnalysisResult.java` — Combines validation and optional descriptive statistics.
- `IceMovementAnalysisEngine.java` — Calculates descriptive statistics, retaining insertion-order summation for the mean and sorting only a separate copy for the median.
- `IceMovementAnalysisService.java` — Exposes default and caller-configurable snapshot analysis.
- `IceMovementReportFormatter.java` — Formats valid/invalid summaries and explicitly avoids assigning units, ice contact, movement physics, or cheat meaning to the unlabelled values.

The source stores finite caller-supplied doubles only. It does not define units, coordinate meaning, ice-contact state, or an event source. No movement physics or cheat-detection rule is inferred. Compilation and runtime behavior are unverified.


## InteractionAnalyzer — client-side anti-cheat prototype

Location: `Prototypes/anticheat-clientside/InteractionAnalyzer/` (10 Java files plus README).

The prototype preserves the original `com.alpharip.staffmod.staffops.ideas.InteractionAnalyzer` class, nested `Interaction` constructor/getters, and `add`, `getInteractions`, and `clear` methods. It retains null-event rejection, null-to-empty trimmed actor/target/kind values, insertion order, and unmodifiable defensive-copy retrieval. The expanded workflow adds immutable snapshots, analysis-only limits, structural validation, exact-label frequency maps for actors/targets/kinds, timestamp extrema, adjacent timestamp-regression counts, a result/service layer, and a readable report formatter. All events remain caller-supplied; this is not live interaction capture or a cheat verdict. Compilation and runtime behavior are unverified.


## InteractionTimingAnalyzer — client-side anti-cheat prototype

Location: `Prototypes/anticheat-clientside/InteractionTimingAnalyzer/` (10 Java files plus README).

Preserves the original `com.alpharip.staffmod.staffops.ideas.InteractionTimingAnalyzer` public non-final class and five methods: `record(long)`, `getCount()`, `getSamples()`, `getAverage()`, and `clear()`. Retains non-negative-only recording, insertion order, unmodifiable defensive-copy retrieval, zero for an empty average, and insertion-order double summation for non-empty averages. Adds immutable snapshots, configurable analysis-only bounds, validation, min/max/mean/median, nearest-rank P90/P95, population standard deviation, histogram distribution, adjacent sample comparison, a result/service layer, and readable reports. Samples are still caller-supplied and unit-agnostic. No live event capture, timing baseline, or cheat classification is included. Compilation and runtime behavior are unverified.


## InventoryInteractionAnalyzer — client-side anti-cheat analysis prototype

Folder: `Prototypes/anticheat-clientside/InventoryInteractionAnalyzer/`

- **InventoryInteractionAnalyzer.java** — Preserves the original final class, nested `Action` constructor/getters, `add`, `getActions` and `clear` methods, including string trimming/null normalization, ignored null records, acceptance of all timestamp/slot integers, insertion order and unmodifiable defensive list copies. Adds snapshot and default analysis entry points.
- **InventoryInteractionSnapshot.java** — Creates an immutable defensive copy of caller-supplied action records.
- **InventoryInteractionSettings.java** — Configures the analysis-only maximum record count (default 10,000); recording remains unrestricted by this setting.
- **InventoryInteractionValidation.java** — Stores immutable validation messages and validity state.
- **InventoryInteractionValidator.java** — Checks missing inputs, invalid analysis limits, excessive snapshots and null records without changing the source collector's accepted timestamp/slot behavior.
- **InventoryInteractionStatistics.java** — Stores action totals, distinct type/slot counts, blank fields, out-of-order timestamp transitions, adjacent exact duplicates, first/last/minimum/maximum timestamps and immutable frequency maps.
- **InventoryInteractionAnalysisResult.java** — Combines validation with optional statistics.
- **InventoryInteractionAnalysisEngine.java** — Calculates descriptive counts in insertion order without mutating or sorting source records.
- **InventoryInteractionAnalysisService.java** — Coordinates validation and descriptive analysis using default or injected components.
- **InventoryInteractionQuery.java** — Defines optional exact action-type, slot and inclusive timestamp filters.
- **InventoryInteractionFilter.java** — Selects matching records and returns an immutable list without modifying the snapshot.
- **InventoryInteractionReportFormatter.java** — Formats validation errors or descriptive statistics and explicitly avoids cheat verdicts.
- Added a dedicated README documenting preserved API/behavior, each Java file, usage, interpretation boundaries and verification status.
- Updated the central StaffMod README and client-side anti-cheat category README; remaining source ideas in this category now total 33 Java files.
- Removed the original `SourceIdeas/anticheat Client-Side/InventoryInteractionAnalyzer.java` after preserving its public API and behavior in the prototype facade.
- No live inventory reading, GUI/event hooks, packet interception, player identity, persistence, networking, Supabase, staff alerts, punishments, AlphaClient Core, `development`, Alpha Launcher, rank or permission integration was added. Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.


## InventoryTimingAnalyzer — client-side anti-cheat analysis prototype

Folder: `Prototypes/anticheat-clientside/InventoryTimingAnalyzer/` (10 Java files plus README).

- **InventoryTimingAnalyzer.java** — Preserves the original public non-final class and five methods: `record(long)`, `getCount()`, `getSamples()`, `getAverage()`, and `clear()`. Retains non-negative-only recording, insertion order, unmodifiable defensive-copy retrieval, zero for an empty average and insertion-order double summation. Adds snapshot and default analysis methods.
- **InventoryTimingSnapshot.java** — Immutable defensive copy of recorded values.
- **InventoryTimingSettings.java** — Analysis-only maximum sample and histogram bucket settings, defaulting to 10,000 and 10; recording remains unchanged.
- **InventoryTimingValidation.java** — Immutable validation messages and validity state.
- **InventoryTimingValidator.java** — Checks missing inputs, invalid limits, excessive snapshots and null/negative values in externally constructed snapshots.
- **InventoryTimingStatistics.java** — Adds count, zero/positive counts, min/max/average/median, nearest-rank P90/P95, population standard deviation, adjacent rise/fall/equality counts, average absolute adjacent difference, histogram counts and sorted sample copy.
- **InventoryTimingAnalysisResult.java** — Combines validation with optional statistics.
- **InventoryTimingAnalysisEngine.java** — Calculates descriptive metrics using original order for average and adjacent comparisons and a separate sorted copy for distribution statistics; does not mutate samples.
- **InventoryTimingAnalysisService.java** — Coordinates validation and analysis with default or injected dependencies.
- **InventoryTimingReportFormatter.java** — Formats validation diagnostics or descriptive statistics and explicitly states that no units, baselines, thresholds or cheat verdicts are defined.
- Added a dedicated README documenting preserved API/behavior, all ten Java files, example usage, interpretation boundaries and verification status.
- Updated the central StaffMod README and anti-cheat category README. Remaining source ideas in this category: 29 Java files.
- Removed the original `SourceIdeas/anticheat Client-Side/InventoryTimingAnalyzer.java` after preserving its public API and behavior.
- No live inventory hooks, packet interception, input capture, persistence, networking, Supabase, staff alerts, punishments, AlphaClient Core, production `development`, Alpha Launcher, rank or permission integration was added. Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.


## Expanded source idea: InvestigationDetectionRules
Expanded the original local investigation-rule definition collector into a 12-Java-file standalone prototype under `Prototypes/anticheat-clientside/InvestigationDetectionRules/`. Preserves the original public final class, nested `Rule` constructor/getters, and `add`, `removeAt`, `getRules`, and `clear` methods. Retains null-to-empty trimmed text fields, ignored null additions, duplicate retention, synchronized collection access, invalid-index removal behavior, and unmodifiable defensive-copy retrieval. Adds immutable snapshots, analysis-only limits, structural validation, descriptive field-frequency and duplicate statistics, exact-match filtering, a service layer, and report formatting. The definitions remain caller-provided text; no rule execution, live Minecraft collection, or cheat verdict is implemented. Compilation and runtime behavior are unverified.


## Expanded source idea: JumpAnalyzer
Expanded the original caller-driven jump record collector into a 12-Java-file standalone prototype under `Prototypes/anticheat-clientside/JumpAnalyzer/`. Preserves the original public final class, nested Jump model, constructor/getters, duration expression, synchronized add/get/clear API, null rejection, insertion order, and unmodifiable defensive-copy retrieval. Adds immutable snapshots, analysis-only limits, structural validation, descriptive duration and finite-height statistics, inclusive range filtering, a service facade, and report formatting. Only caller-supplied records are analyzed; no live movement capture or cheat verdict is implemented. Compilation and runtime behavior are unverified.


## Expanded source idea: KnockbackAnalyzer
Expanded the original caller-driven response collector into a 12-Java-file standalone prototype under `Prototypes/anticheat-clientside/KnockbackAnalyzer/`. Preserves the original public final class, nested Response model, constructor/getters, exact observed-minus-expected difference calculation, synchronized add/get/clear API, null rejection, insertion order, and unmodifiable defensive-copy retrieval. Adds immutable snapshots, analysis-only limits, structural validation, finite-pair descriptive statistics, timestamp-order observations, inclusive range filtering, a service facade, and report formatting. Only caller-supplied measurements are analyzed; no live combat capture or cheat verdict is implemented. Compilation and runtime behavior are unverified.


## Expanded source idea: KnockbackMovementAnalyzer
Expanded the original finite scalar observation store into a 12-Java-file standalone prototype under `Prototypes/anticheat-clientside/KnockbackMovementAnalyzer/`. Preserves the original non-final public class and all five public methods, finite-only recording, ignored non-finite inputs, insertion order, unmodifiable defensive-copy snapshot, empty mean of 0.0, insertion-order mean summation, and reset behavior. Adds immutable analysis snapshots, validation, distribution and adjacent-sequence statistics, inclusive value/sign filtering, a service facade, and report formatting. The source does not define the scalar's unit or physical meaning; no live movement capture or cheat verdict is implemented. Remaining SourceIdeas Java files: 28. Compilation and runtime behavior are unverified.


## Knockback Tracking

Folder: `Prototypes/anticheat-clientside/KnockbackTracking/` — 14 Java files plus a dedicated README.

- **KnockbackTracking.java** — Preserves the original final public class, public feature constants, enabled-state API, option API, record API, search behavior, and clear behavior. Null/blank option keys remain ignored; null option values remove entries; null records remain ignored; blank records and duplicates remain accepted; retrieval remains insertion-ordered and unmodifiable through defensive copies. Search remains case-insensitive substring matching using `Locale.ROOT`. Clearing records does not clear options or reset enabled state. Adds snapshot and analysis entry points.
- **KnockbackTrackingSnapshot.java** — Adds an immutable defensive copy of enabled state, options, and records, plus size, empty-state, and insertion-ordered distinct-record accessors.
- **KnockbackTrackingSettings.java** — Adds an analysis-only maximum record count, defaulting to 10,000. It does not cap the original recording API.
- **KnockbackTrackingValidation.java** — Adds immutable validation state and diagnostic messages.
- **KnockbackTrackingValidator.java** — Checks missing inputs, non-positive analysis limits, oversized snapshots, and null records in externally constructed snapshots.
- **KnockbackTrackingStatistics.java** — Adds total, distinct, duplicate-occurrence, and blank-record counts, plus exact-string frequency data.
- **KnockbackTrackingAnalysisResult.java** — Combines structural validation with optional descriptive statistics.
- **KnockbackTrackingAnalysisEngine.java** — Calculates exact-string frequencies and duplicate summaries without parsing record contents as knockback measurements.
- **KnockbackTrackingAnalysisService.java** — Coordinates validation and analysis using default or injected dependencies.
- **KnockbackTrackingQuery.java** — Defines optional case-sensitive or case-insensitive substring criteria.
- **KnockbackTrackingFilter.java** — Filters immutable snapshots without mutating the source.
- **KnockbackTrackingReportFormatter.java** — Formats validation and record statistics while explicitly limiting interpretation.
- **KnockbackTrackingOption.java** — Adds an immutable key/value representation for export-oriented callers.
- **KnockbackTrackingRecordSearch.java** — Adds reusable case-insensitive search over immutable snapshots.
- Added a dedicated README documenting the preserved API, all fourteen Java files, example usage, scope boundaries, and verification status.
- Updated the central StaffMod README and this anti-cheat category README. Remaining SourceIdeas Java files: 27.
- Removed the original `SourceIdeas/anticheat Client-Side/KnockbackTracking.java` after preserving its public API and behavior.

The original description mentions measured horizontal and vertical knockback values, but the original API stores only opaque strings. It defines no structured record schema, units, coordinate system, timestamps, capture source, measurement method, expected physics, player/environment context, or legitimate thresholds. No parsing assumptions, measurement calculations, or cheat classifications were introduced. No Minecraft/Forge hooks, packet capture, persistence, networking, Supabase, GUI/HUD, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank, or permission integration was added. The original collector is not synchronized; its threading contract was not changed. Compilation, automated tests, Java 8/Forge compatibility, concurrent access, and in-game behavior have not been verified.


## Knockback Tracking

Folder: `Prototypes/anticheat-clientside/KnockbackTracking/` — 14 Java files plus a dedicated README.

- **KnockbackTracking.java** — Preserves the original final public class, constants, enabled-state and option APIs, record/search/clear APIs, null handling, insertion order, duplicate and blank-record acceptance, defensive-copy retrieval, and case-insensitive `Locale.ROOT` search. Clearing records leaves options and enabled state unchanged. Adds snapshot and analysis entry points.
- **KnockbackTrackingSnapshot.java** — Immutable defensive copy of enabled state, options, and records, with size and distinct-record accessors.
- **KnockbackTrackingSettings.java** — Analysis-only maximum record count, default 10,000; does not limit recording.
- **KnockbackTrackingValidation.java** — Immutable validation status and diagnostics.
- **KnockbackTrackingValidator.java** — Checks missing inputs, invalid limits, excessive snapshots, and null records in externally constructed snapshots.
- **KnockbackTrackingStatistics.java** — Total, distinct, duplicate, blank, and exact-string frequency statistics.
- **KnockbackTrackingAnalysisResult.java** — Combines validation and optional statistics.
- **KnockbackTrackingAnalysisEngine.java** — Computes exact-string frequencies without interpreting opaque record contents.
- **KnockbackTrackingAnalysisService.java** — Coordinates validation and analysis with injectable dependencies.
- **KnockbackTrackingQuery.java** — Optional case-sensitive or case-insensitive substring criteria.
- **KnockbackTrackingFilter.java** — Filters snapshots without mutation.
- **KnockbackTrackingReportFormatter.java** — Formats validation and statistics with explicit interpretation limits.
- **KnockbackTrackingOption.java** — Immutable key/value option representation.
- **KnockbackTrackingRecordSearch.java** — Reusable case-insensitive search over snapshots.
- Added a dedicated README documenting preserved behavior, every Java file, example usage, boundaries, and verification status.
- Updated the central StaffMod README and this anti-cheat category README. Remaining SourceIdeas Java files: 27.
- Removed the original `SourceIdeas/anticheat Client-Side/KnockbackTracking.java` after preserving its API and behavior.

The original description mentions horizontal and vertical knockback values, but the original API stores opaque strings only. It defines no structured record schema, units, coordinate system, timestamps, capture source, measurement method, physics model, environmental context, or thresholds. No parsing assumptions or cheat classifications were introduced. No Minecraft/Forge hooks, packet capture, persistence, networking, Supabase, GUI/HUD, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank, or permission integration was added. The original collector is unsynchronized; that threading contract was not changed. Compilation, automated tests, Java 8/Forge compatibility, concurrent access, and in-game behavior have not been verified.


## LadderMovementAnalyzer

Folder: `Prototypes/anticheat-clientside/LadderMovementAnalyzer/` — 12 Java files plus a dedicated README.

- **LadderMovementAnalyzer.java** — Preserves the original non-final public class and all five methods: `record(double)`, `size()`, `snapshot()`, `mean()`, and `reset()`. Preserves finite-value acceptance, NaN/infinity rejection, insertion order, unmodifiable defensive snapshots, empty mean of 0.0, insertion-order summation, and reset behavior. Retains the original unsynchronized threading contract. Adds `createSnapshot()` and `analyze()`.
- **LadderMovementSnapshot.java** — Adds an immutable defensive copy with insertion order, sample count, and empty-state accessors.
- **LadderMovementSettings.java** — Adds an analysis-only maximum sample count, default 10,000; does not limit recording.
- **LadderMovementValidation.java** — Adds immutable validation state and diagnostics.
- **LadderMovementValidator.java** — Checks missing inputs, invalid limits, oversized snapshots, and null/non-finite values in externally constructed snapshots.
- **LadderMovementStatistics.java** — Adds sample/sign counts, adjacent rising/falling/equal transitions, minimum, maximum, mean, median, nearest-rank P90/P95, population standard deviation, and average absolute adjacent change.
- **LadderMovementAnalysisResult.java** — Combines validation with optional statistics.
- **LadderMovementAnalysisEngine.java** — Calculates distribution and sequence statistics while preserving source order; sorts a separate copy for distribution metrics and does not mutate the snapshot.
- **LadderMovementAnalysisService.java** — Coordinates validation and analysis with default or injected dependencies.
- **LadderMovementQuery.java** — Defines optional inclusive minimum/maximum bounds and negative/zero/positive sign selection.
- **LadderMovementFilter.java** — Filters immutable snapshots without changing source observations.
- **LadderMovementReportFormatter.java** — Produces readable validation and statistical reports with explicit interpretation boundaries.
- Added a dedicated README documenting the preserved API, every Java file, example usage, scope boundaries, and verification status.
- Updated the central StaffMod README and this anti-cheat category README. Remaining SourceIdeas Java files: 26.
- Removed the original `SourceIdeas/anticheat Client-Side/LadderMovementAnalyzer.java` after preserving its public API and behavior.

The original source stores finite scalar doubles but does not define whether a value represents vertical velocity, displacement, distance, a normalized score, or another measurement. It does not define units, coordinate system, sample interval, ladder-contact state, capture point, player/environment context, potion/effect modifiers, server correction behavior, or thresholds. No ladder physics or cheat classifications were invented. No Minecraft/Forge hooks, live movement capture, packet interception, persistence, networking, Supabase, GUI/HUD, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank, or permission integration was added. Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, concurrency behavior, and in-game behavior have not been verified.


## LiquidMovementAnalyzer

Folder: `Prototypes/anticheat-clientside/LiquidMovementAnalyzer/` — 12 Java files plus a dedicated README.

## LiquidMovementAnalyzer — Expanded Scalar Liquid-Movement Analysis Prototype

Created `Prototypes/anticheat-clientside/LiquidMovementAnalyzer/` as a standalone prototype containing twelve Java files and a dedicated README.

- **LiquidMovementAnalyzer.java** — Preserved the original non-final public class and all five public methods: record(double), size(), snapshot(), mean(), and reset(). Preserved finite-value acceptance, NaN/infinity rejection, insertion order, unmodifiable defensive snapshots, empty mean of 0.0, insertion-order summation, and reset behavior. Retained the original unsynchronized threading contract. Added createSnapshot() and analyze() entry points.
- **LiquidMovementSnapshot.java** — Added an immutable defensive copy of scalar observations, preserving insertion order and exposing count and empty-state accessors.
- **LiquidMovementSettings.java** — Added an analysis-only maximum sample count, defaulting to 10,000; it does not restrict original recording.
- **LiquidMovementValidation.java** — Added immutable validation state and an unmodifiable list of diagnostic messages.
- **LiquidMovementValidator.java** — Added checks for missing snapshots/settings, non-positive limits, oversized snapshots, and null/non-finite values in externally constructed snapshots.
- **LiquidMovementStatistics.java** — Added immutable sample/sign counts, adjacent rising/falling/equal counts, minimum, maximum, mean, median, population standard deviation, and average absolute adjacent change.
- **LiquidMovementAnalysisResult.java** — Added an immutable result combining validation with optional statistics.
- **LiquidMovementAnalysisEngine.java** — Added descriptive scalar distribution and sequence aggregation. Retains source order for mean and adjacent comparisons, sorts a separate copy for median, and does not mutate the snapshot.
- **LiquidMovementAnalysisService.java** — Added a facade coordinating validation and analysis with default or injected validator, engine, and settings.
- **LiquidMovementQuery.java** — Added optional inclusive minimum/maximum criteria and negative/zero/positive sign selection.
- **LiquidMovementFilter.java** — Added filtering over immutable snapshots by numeric bounds and sign; returns an unmodifiable list without changing source observations.
- **LiquidMovementReportFormatter.java** — Added readable validation and statistical reports with explicit semantic limitations.
- Added a dedicated README documenting the preserved API, every Java file, example usage, scope boundaries and verification status.
- Updated the central StaffMod README and client-side anti-cheat category README.
- Updated the remaining SourceIdeas Java-file count from 26 to 25.
- Removed the original `SourceIdeas/anticheat Client-Side/LiquidMovementAnalyzer.java` after preserving its public API and collection behavior.

The original source stores finite scalar doubles only. It does not define whether values represent liquid movement speed, vertical velocity, displacement, distance, or another measurement. It defines no units, coordinate system, sample interval, water/lava state, player/environment context, capture point, modifiers, server correction behavior, or thresholds. No liquid physics or cheat classifications were invented. No Minecraft/Forge hooks, live movement capture, packet interception, persistence, networking, Supabase, GUI/HUD, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank or permission integration was added. Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, concurrency behavior and in-game behavior have not been verified.


## MovementAnalyzer

Folder: `Prototypes/anticheat-clientside/MovementAnalyzer/` — 15 Java files plus a dedicated README.

- **MovementAnalyzer.java** — Preserves the original synchronized collector and nested Sample API, null rejection, insertion order and defensive-copy retrieval. Adds snapshot and analysis entry points.
- **MovementSnapshot.java** — Immutable ordered sample copy.
- **MovementSettings.java** — Analysis-only sample limit and optional monotonic timestamp validation.
- **MovementValidation.java** and **MovementValidator.java** — Immutable diagnostics and checks for missing inputs, limits, null samples, non-finite coordinates and optional timestamp ordering.
- **MovementVector.java** and **MovementTransition.java** — Immutable displacement and adjacent-sample transition models, including elapsed time, distances and speed.
- **MovementStatistics.java** — Sample/transition counts, invalid intervals, vertical direction counts, distance totals and speed distribution.
- **MovementAnalysisResult.java**, **MovementAnalysisEngine.java** and **MovementAnalysisService.java** — Validation-aware pairwise analysis, statistics and service orchestration.
- **MovementQuery.java** and **MovementTransitionFilter.java** — Optional speed-bound query and immutable transition filtering.
- **MovementReportFormatter.java** — Readable analysis report with interpretation boundaries.
- **MovementSampleWindow.java** — Inclusive timestamp-window selection.
- Added a dedicated README and updated the anti-cheat category README and changelog. Remaining SourceIdeas Java files: 24.

Only caller-supplied timestamps and coordinates are available. Units, timestamp origin, sampling guarantees, game state and movement physics are unspecified; no cheat verdict or live capture is implemented. Compilation and runtime behavior have not been verified.


## MovementBaselineEngine — Client-side Anti-Cheat Prototype

Added `Prototypes/anticheat-clientside/MovementBaselineEngine/` with twelve Java files and a dedicated README. The original `MovementBaselineEngine` collector API and behavior are preserved: finite observations only, insertion-order storage, unmodifiable defensive-copy retrieval, an empty average of 0.0, insertion-order average calculation, and clear behavior. The collector remains unsynchronized and unbounded. The additional classes provide immutable snapshots, analysis-only limits, validation diagnostics, descriptive statistics, an analysis service/result, optional numeric/sign filtering and readable reporting. The scalar's physical meaning and units are unspecified, so the prototype does not infer a movement model or cheat verdict. It is caller-fed and is not wired to live Minecraft events. Compilation and runtime behavior are unverified.


## MovementConsistencyScore — Client-side Anti-Cheat Prototype

Added `Prototypes/anticheat-clientside/MovementConsistencyScore/` with twelve Java files and a dedicated README. Preserves the original collector's five public methods, finite-value acceptance, insertion-order storage, unmodifiable defensive-copy retrieval, empty mean of 0.0D and clear behavior. The collector remains unsynchronized and unbounded. Added immutable snapshots, analysis-only sample limits, validation diagnostics, descriptive statistics, an analysis service/result, optional numeric/sign filtering and readable reporting. The original source does not define units or what the values measure, so no normalized consistency score, movement threshold or cheat classification is inferred. The component remains caller-fed and is not connected to live Minecraft movement. Compilation and runtime behavior are unverified.


## MovementPacketAnalyzer — Client-side Anti-Cheat Prototype

Added `Prototypes/anticheat-clientside/MovementPacketAnalyzer/` with fourteen Java files and a dedicated README. Preserves the original nested `PositionSample` API and the `recordPosition`, `getSamples`, and `clear` methods, including acceptance of caller-supplied values, insertion order, unmodifiable defensive-copy retrieval, and the original unsynchronized/unbounded collector contract. Adds immutable snapshots, analysis-only sample limits, validation diagnostics, adjacent XYZ displacement and transition models, descriptive distance and speed metrics, a result/service facade, optional transition filtering, and report formatting. The source does not specify coordinate units, timestamp origin, packet types, movement state, environmental modifiers, or legitimate thresholds. No live packet capture or cheat classification is included. Compilation and runtime behavior are unverified.


## MovementPatternLibrary — Client-side Anti-Cheat Prototype

Added `Prototypes/anticheat-clientside/MovementPatternLibrary/` with fourteen Java files and a dedicated README. Preserves the original public `MovementPatternLibrary` class and `addObservation`, `getObservations`, `getObservationCount`, `getAverage`, and `clear` methods, including rejection of non-finite values, insertion-order storage, unmodifiable defensive-copy retrieval, and the empty-average result of 0.0D. Adds immutable snapshots, analysis-only limits, validation diagnostics, descriptive distribution statistics, exact-value frequencies, a profile/result/service, optional range filtering and report formatting. The source defines no observation units or movement semantics; no pattern classification, threshold or cheat verdict is inferred. No live Minecraft integration is included. Compilation and runtime behavior are unverified.


## MovementSequenceAnalyzer — Client-side Anti-Cheat Prototype

Added `Prototypes/anticheat-clientside/MovementSequenceAnalyzer/` with sixteen Java files and a dedicated README. Preserves the original public `MovementSequenceAnalyzer` class and `record`, `size`, `snapshot`, `mean`, and `reset` methods, including finite-value acceptance, NaN/infinity rejection, insertion order, unmodifiable defensive-copy snapshots, zero for an empty mean, and the original unsynchronized collector behavior. Adds immutable snapshots, analysis-only limits, validation, descriptive scalar distribution and adjacent-transition statistics, nearest-rank percentiles, transition models, index-window selection, range filtering, a service/result facade, and report formatting. The source defines no units or movement semantics; no pattern classification or cheat verdict is inferred. No live Minecraft integration is included. Compilation and runtime behavior are unverified.


## NoFallAnalyzer — Client-side Anti-Cheat Prototype

Added `Prototypes/anticheat-clientside/NoFallAnalyzer/` with sixteen Java files and a dedicated README. Preserves the original final public class, nested `FallObservation` constructor/getters, synchronized `add`, `getObservations`, and `clear` methods, null rejection, insertion order and unmodifiable defensive-copy retrieval. Adds immutable snapshots, analysis-only limits, validation, aggregate landed/damage flag counts, optional finite-distance summaries, timestamp/distance/status filtering, insertion-order timeline models, inclusive time-window selection, a service/result facade and report formatting. Raw flag combinations are descriptive only and do not establish a NoFall violation. No live Minecraft integration is included. Compilation and runtime behavior are unverified.


## PacketBurstDetector — Client-side Anti-Cheat Prototype

Added `Prototypes/anticheat-clientside/PacketBurstDetector/` with sixteen Java files and a dedicated README. Preserves the original public class and all four methods, non-negative count acceptance, ignored negative counts, insertion order, unmodifiable defensive-copy retrieval, strict `packetCount > threshold` comparison and original unsynchronized/unbounded collection behavior. Adds immutable snapshots, analysis-only limits, validation, per-window threshold results, aggregate exceedance and distribution statistics, count/outcome filtering, index-window selection, an analysis service and report formatting. The source defines no window duration, packet types, capture point or legitimate burst criteria; no adaptive threshold or cheat verdict is inferred. No live packet capture or Minecraft integration is included. Compilation and runtime behavior are unverified.


## PacketCounter — Client-side Anti-Cheat Prototype

Added `Prototypes/anticheat-clientside/PacketCounter/` with sixteen Java files and a dedicated README. Preserves the original enabled flag and ordered string-entry store, including all original methods, trimmed nonblank keys/queries, null-to-empty value normalization, case-insensitive Locale.ROOT substring search, defensive-copy snapshot and unsynchronized behavior. Adds immutable snapshots and entry views, analysis-only limits, validation, descriptive entry/value-length statistics, snapshot search, snapshot comparison/diff and report formatting. Despite its name, the original source does not count packets or calculate rates; no packet capture, timing, threshold or cheat verdict is invented. Compilation and runtime behavior are unverified.


## PacketGapAnalyzer — Client-side Anti-Cheat Prototype

Added `Prototypes/anticheat-clientside/PacketGapAnalyzer/` with sixteen Java files and a dedicated README. Preserves the original four-method textual observation collector, including ignored null/blank inputs, trimming, insertion order, unmodifiable defensive-copy snapshots and unsynchronized/unbounded storage. Adds immutable snapshots and indexed observations, analysis-only limits, validation, duplicate detection, descriptive string-length statistics, substring filtering, index-window selection, an analysis service and report formatting. The source does not parse values, record timestamps, define time units or calculate network gaps; no timing or cheat verdict is invented. Compilation and runtime behavior are unverified.


## PacketOrderAnalyzer — Client-side Anti-Cheat Prototype

Added `Prototypes/anticheat-clientside/PacketOrderAnalyzer/` with seventeen Java files and a dedicated README. Preserves the original four-method long-sequence collector, including acceptance of negative and duplicate identifiers, insertion order, unmodifiable defensive-copy retrieval, strict decrease detection (equal adjacent values are allowed), and unsynchronized/unbounded storage. Adds immutable snapshots, validation and analysis-only limits, indexed transition details with overflow-safe BigInteger deltas, increasing/equal/decreasing statistics, index-window selection, transition filtering, before/after comparison, an analysis service and report formatting. The source defines no packet capture, protocol, identifier authenticity or wraparound rules; no cheat verdict is inferred. Compilation and runtime behavior are unverified.


## PacketSequenceAnalyzer — Client-side Anti-Cheat Prototype

Added `Prototypes/anticheat-clientside/PacketSequenceAnalyzer/` with sixteen Java files and a dedicated README. Preserves the original four-method textual collector, including ignored null/blank input, trimming, insertion order, unmodifiable defensive-copy snapshots and unsynchronized/unbounded storage. Adds immutable snapshots and indexed entries, analysis-only limits, validation, exact label-frequency statistics, exact/substring filters, index-window selection, sequence equality/common-prefix comparison, an analysis service and reporting. The source stores caller-supplied strings; it does not capture packets, decode protocol packets or validate network sequence numbers. No packet-loss or cheat verdict is inferred. Compilation and runtime behavior are unverified.


## PacketTimingAnalyzer — Client-side Anti-Cheat Prototype

Added `Prototypes/anticheat-clientside/PacketTimingAnalyzer/` with seventeen Java files and a dedicated README. Preserves the original four-method timestamp collector, including acceptance of all long values, insertion order, unmodifiable defensive-copy retrieval, the `-1L` result for fewer than two timestamps, original long-subtraction behavior, and unsynchronized/unbounded storage. Adds immutable snapshots, analysis-only validation and limits, exact BigInteger adjacent deltas, positive/zero/negative interval statistics, index-window selection, direction filtering, before/after comparison, an analysis service and report formatting. The source does not define a clock source, packet capture point, protocol, latency model or cheat verdict. Compilation and runtime behavior are unverified.


## PacketTimingDistribution — Client-side Anti-Cheat Prototype

Added `Prototypes/anticheat-clientside/PacketTimingDistribution/` with eighteen Java files and a dedicated README. The original source is a string collector, not an implemented numeric distribution analyzer. Preserved `add(String)`, `snapshot()`, `size()`, and `clear()`, including null/blank filtering, trimming, duplicate and insertion-order retention, immutable defensive-copy snapshots, and unsynchronized/unbounded collection. Added an optional analysis pipeline with BigDecimal parsing, indexed parse diagnostics, descriptive min/max/sum/mean/median/quartile/range statistics, raw-string frequencies and IQR outlier observations. No units, packet capture semantics or cheat verdict are inferred. Compilation and runtime behavior are unverified.


## PingAwareDetection — Client-side Anti-Cheat Prototype

Added `Prototypes/anticheat-clientside/PingAwareDetection/` with seventeen Java files and a dedicated README. Preserves the original ping collector API and behavior: finite non-negative values only, insertion-order storage, unmodifiable defensive-copy snapshots, zero average for an empty collector, original double summation and unsynchronized/unbounded storage. Adds indexed analysis snapshots, validation and analysis-only limits, descriptive mean/median/P95/P99/standard-deviation statistics, configurable high-side statistical flags, index-window selection, before/after mean comparison and report formatting. The source does not define units or measurement endpoints. No latency compensation or cheat verdict is inferred. Compilation and runtime behavior are unverified.


## ReachAnalyzer — Client-side Anti-Cheat Prototype

Added `Prototypes/anticheat-clientside/ReachAnalyzer/` with nineteen Java files and a dedicated README. Preserves the original public class and nested `Measurement` API, Euclidean distance method, synchronized measurement insertion/retrieval, null filtering, insertion order and unmodifiable defensive-copy retrieval. Adds immutable snapshots, explicit caller-configured distance and tolerance, analysis-only validation and sample limits, indexed timestamped samples, descriptive statistics, per-sample configured-limit assessments, summary counts, timestamp-window selection, before/after distribution comparison and report formatting. No default reach threshold is invented. The source accepts caller-supplied coordinates and measurements; it does not inspect attack packets, player/entity hitboxes or live game state. Above-limit values are not proof of cheating. Compilation and runtime behavior are unverified.


## RotationAnalyzer — Client-side Anti-Cheat Prototype

Added `Prototypes/anticheat-clientside/RotationAnalyzer/` with seventeen Java files and a dedicated README. Preserves the original nested `Delta` model and synchronized collector API, including null filtering, insertion order and unmodifiable defensive-copy retrieval. Adds immutable snapshots, explicit analysis-only settings, validation, indexed yaw/pitch samples, combined-delta magnitude statistics, configured-limit assessments, timestamp-window selection, before/after comparison, an analysis service and report formatting. The source does not define angle units, sampling cadence, input provenance or legitimate rotation thresholds. No aim/cheat verdict or live Minecraft/Forge integration is implemented. Compilation and runtime behavior are unverified.


## RotationConsistencyScore — Client-side Anti-Cheat Prototype

Added `Prototypes/anticheat-clientside/RotationConsistencyScore/` with eighteen Java files and a dedicated README. Preserves the original public class and all five methods (`record`, `size`, `snapshot`, `mean`, `reset`), including finite-value filtering, insertion order, immutable defensive-copy snapshots, zero for an empty mean and the original arithmetic mean behavior. Adds immutable snapshots, bounded analysis settings, validation, indexed observations, descriptive distribution statistics, adjacent-value changes, index-window selection, comparison, immutable results, an analysis service and report formatting. The source does not define the score scale, formula or interpretation; no threshold or cheat verdict is invented. No live Minecraft/Forge integration is included. Compilation and runtime behavior are unverified.


## RotationPacketAnalyzer — Client-side Anti-Cheat Prototype

Expanded `RotationPacketAnalyzer` into `Prototypes/anticheat-clientside/RotationPacketAnalyzer/` with nine Java files and a dedicated README. Preserves the original collector class, nested `RotationSample` model, public fields/constructor and `recordRotation`, `getSamples`, `clear` methods, including acceptance of caller values, insertion order, unmodifiable defensive-copy retrieval and unsynchronized collection. Adds immutable snapshots, bounded analysis settings, validation, indexed observations, raw adjacent yaw/pitch/timestamp deltas, descriptive channel and magnitude statistics, index-window selection, comparison, immutable result aggregation, an analysis service and report formatting. No angle convention, yaw-wrap correction, packet interception, threshold or cheat verdict is assumed. Compilation and runtime behavior are unverified.


## SlimeMovementAnalyzer — Client-side Anti-Cheat Prototype

Expanded `SlimeMovementAnalyzer` into `Prototypes/anticheat-clientside/SlimeMovementAnalyzer/` with ten Java files and a dedicated README. Preserves the original five-method finite-double collector API, including NaN/infinity filtering, insertion order, unmodifiable defensive-copy snapshots, empty mean of zero and reset behavior. Adds immutable snapshots, bounded analysis settings, validation, indexed observations, descriptive statistics, adjacent-value differences, immutable results, a service layer and report formatting. The source does not define the meaning or units of its numeric values; no slime-block physics, movement threshold or cheat verdict is assumed. Compilation and runtime behavior are unverified.


## SpeedAnalyzer — Client-side Anti-Cheat Prototype

Expanded `SpeedAnalyzer` into `Prototypes/anticheat-clientside/SpeedAnalyzer/` with ten Java files and a dedicated README. Preserves the original public final class and exact scalar `blocksPerSecond` behavior, including returning zero for non-positive elapsed milliseconds and otherwise using 3D Euclidean distance converted to blocks per second. Adds timestamped position samples, immutable snapshots, bounded analysis settings, input validation, per-interval speed measurements, descriptive statistics, immutable result aggregation, an analysis service and readable reports. The source does not collect player coordinates or define legitimate movement limits; no game-context adjustments, thresholds or cheat verdicts are assumed. Compilation and runtime behavior are unverified.


## StrafePatternAnalyzer — Client-side Anti-Cheat Prototype

Expanded `StrafePatternAnalyzer` into `Prototypes/anticheat-clientside/StrafePatternAnalyzer/` with ten Java files and a dedicated README. Preserves the original finite-double collector behavior and all five public methods: non-finite values are ignored, insertion order is retained, observations are returned as an unmodifiable defensive copy, an empty average returns 0.0, and clear empties the collector. Adds immutable snapshots, analysis bounds, validation diagnostics, indexed samples, adjacent scalar differences, descriptive distribution statistics, immutable results and a report service. The source does not define value units, timestamps, movement axes, strafe physics or thresholds; the prototype does not invent these semantics or produce cheat verdicts. Compilation and runtime behavior are unverified.


## TeleportMovementAnalyzer — Client-side Anti-Cheat Prototype

Expanded `TeleportMovementAnalyzer` into `Prototypes/anticheat-clientside/TeleportMovementAnalyzer/` with eleven Java files and a dedicated README. Preserves the original five-method finite-double collector API and behavior: non-finite values are ignored, insertion order is retained, snapshots are unmodifiable defensive copies, an empty mean returns 0.0, the original sum-then-divide mean calculation is retained, and reset clears the collector. Adds immutable snapshots, bounded analysis settings, validation diagnostics, indexed observations, raw adjacent-value differences, descriptive distribution statistics, immutable results, a validation-gated analysis service and readable reports. The source defines no coordinates, timestamps, teleport-event types, distance semantics or thresholds, so no teleport physics or cheat verdict is invented. No live Minecraft/Forge integration is included. Compilation and runtime behavior are unverified.


## VehicleMovementAnalyzer — Client-side Anti-Cheat Prototype

Expanded `VehicleMovementAnalyzer` into `Prototypes/anticheat-clientside/VehicleMovementAnalyzer/` with eleven Java files and a dedicated README. Preserves the original five-method finite-double collector API and behavior: non-finite values are ignored, insertion order is retained, snapshots are unmodifiable defensive copies, an empty mean returns 0.0, the original sum-then-divide calculation is retained, and reset clears all observations. Adds immutable snapshots, bounded analysis settings, validation diagnostics, indexed observations, raw adjacent-value differences, descriptive distribution statistics, immutable results, a validation-gated analysis service and readable reports. The source defines no vehicle entity, coordinates, timestamps, motion model, units or thresholds; values remain opaque numeric observations. No live Minecraft/Forge integration or cheat verdict is included. Compilation and runtime behavior are unverified.


## VelocityAnalyzer — Client-side Anti-Cheat Prototype

Expanded `VelocityAnalyzer` into `Prototypes/anticheat-clientside/VelocityAnalyzer/` with eleven Java files and a dedicated README. Preserves the original nested `Observation` API, timestamp/vector getters, Euclidean magnitude calculation and synchronized `add`, `getObservations` and `clear` behavior. The collector still ignores only null observations; timestamp and coordinate values are not filtered at collection time. Adds immutable snapshots, bounded analysis settings, validation diagnostics, indexed vector samples, adjacent vector-change intervals, descriptive magnitude statistics, immutable results and a report service. Analysis separately requires finite vector components and strictly increasing timestamps. The source does not define coordinate units, vector provenance, tick rate or legitimate velocity limits. No live Minecraft/Forge capture or cheat verdict is included. Compilation and runtime behavior are unverified.


## BanManager — Staff Operations Prototype

Added `Prototypes/BanManager/` with twenty Java files and a dedicated README. The prototype expands the original string-only record holder into caller-driven local ban-record management: permanent/temporary duration values, immutable requests and records, ACTIVE/REVOKED/EXPIRED lifecycle states, validation diagnostics, a replaceable repository interface, bounded in-memory storage, local audit entries, exact-match queries, snapshots, summary counts, operation results and plain-text reporting. The compatibility facade remains in the original `com.alpharip.staffmod.staffops.ideas` package and preserves the original enabled flag and all five public methods, including null/blank filtering and defensive-copy retrieval. The service does not execute server bans or unbans. No live Minecraft/Forge integration, permissions, commands, GUI, persistence, Supabase, Core, `development` or Alpha Launcher integration is included. Compilation and runtime behavior are unverified.


## BasicGamepadSupport — Gamepad Input Prototype

Added `Prototypes/BasicGamepadSupport/` with twenty Java files and a dedicated README. The prototype expands the original two-field configuration stub into a backend-independent input-processing foundation with immutable raw frames, caller-defined mapping profiles, logical controls, configurable deadzone/sensitivity processing, validation, stale-frame rejection, immutable mapped snapshots, a source adapter boundary, a deterministic in-memory source and plain-text reporting. The compatibility facade remains in the original package and preserves the public `enabled` and `mode` fields with their original defaults. No physical controller backend, device discovery, Forge keybind registration, Minecraft input injection, GUI, automatic polling, persistence, Supabase, Core, `development` or Alpha Launcher integration is included. Compilation and runtime behavior are unverified.


## BeaconBeamSettings — beacon beam visibility and thickness preferences

Folder: `Prototypes/BeaconBeamSettings/`

- **BeaconBeamSettings.java** — Preserves the original class/package and all five public methods, including defaults and the original thickness clamp. Adds snapshot and service access.
- **BeaconBeamConfiguration.java** and **BeaconBeamSettingsSnapshot.java** — Immutable configuration and point-in-time settings state with a local revision.
- **BeaconBeamSettingsIssue.java**, **BeaconBeamSettingsValidation.java**, and **BeaconBeamSettingsValidator.java** — Structured diagnostics and validation of finite thickness within the source-defined 0.05–1.0 range.
- **BeaconBeamSettingsResult.java** and **BeaconBeamSettingsService.java** — Synchronized local state, atomic validated replacement, result reporting, and change revisions.
- **BeaconBeamRenderState.java** and **BeaconBeamRenderStateFactory.java** — Renderer-neutral visibility/thickness decision data without beam geometry or drawing.

The source defines only hidden state and thickness. No color, animation, geometry, OpenGL, Minecraft/Forge hook, GUI, persistence, Supabase, Core, `development`, Alpha Launcher, or rank/permission integration is included. Compilation, tests, Java 8/Forge compatibility, and in-game rendering have not been verified.


## BedStatusHUD — bed status HUD settings foundation

Folder: `Prototypes/BedStatusHUD/`

- **BedStatusHUD.java** — Preserves the original package, public `enabled`, `style`, and `targetId` fields, and their defaults; adds an immutable snapshot method.
- **BedStatusHUDConfiguration.java** and **BedStatusHUDSnapshot.java** — Immutable settings representation and point-in-time snapshot with a local revision.
- **BedStatusHUDIssue.java** and **BedStatusHUDValidation.java** — Structured validation diagnostics and immutable validation results.
- **BedStatusHUDValidator.java** — Performs only null-configuration validation; source-defined string fields remain unconstrained and uninterpreted.
- **BedStatusHUDResult.java** and **BedStatusHUDSettingsService.java** — Optional synchronized process-local configuration updates, validation outcomes, and revision tracking.
- **BedStatusHUDRenderData.java** and **BedStatusHUDRenderDataFactory.java** — Renderer-neutral transfer data for the original settings; no HUD rendering or bed-state detection.
- **BedStatusHUDReport.java** — Human-readable settings and render-data diagnostics.

The original idea defines only three configuration fields. No bed detection, target ID semantics, style catalogue, visual design, Minecraft/Forge hooks, GUI, persistence, Supabase, Core, `development`, Alpha Launcher, or rank/permission integration is included. Compilation, tests, Java 8/Forge compatibility, and in-game behavior have not been verified.


## BehaviorBaselineTracker — caller-supplied behavior baseline prototype

Folder: `Prototypes/anticheat-clientside/BehaviorBaselineTracker/`

Expanded the original numeric observation collector into a 12-Java-file local baseline data prototype while preserving the original three-method API and its input/retrieval behavior.

- **BehaviorBaselineTracker.java** — Keeps the original package and `record`, `getObservations`, and `clear` methods. Delegates to the structured service and adds an optional snapshot method.
- **BehaviorObservation.java** — Represents one immutable observation with player ID, metric name, numeric value, capture timestamp, and insertion sequence.
- **BehaviorMetricSeries.java** — Groups an ordered immutable list of observations for one exact player/metric pair.
- **BehaviorBaselineSnapshot.java** — Captures all series in an immutable snapshot with a local revision and capture timestamp.
- **BehaviorBaselineStatistics.java** — Stores count, minimum, maximum, arithmetic mean, median, and population standard deviation.
- **BehaviorBaselineCalculator.java** — Calculates descriptive statistics from finite numeric observations without inventing detection thresholds or cheat classifications.
- **BehaviorBaselineComparison.java** — Represents a caller-supplied current value compared with the historical mean, including its difference and standard-deviation distance when available.
- **BehaviorBaselineStore.java** — Defines the storage boundary used by the service.
- **InMemoryBehaviorBaselineStore.java** — Implements synchronized process-local observation storage with defensive-copy reads.
- **BehaviorBaselineQuery.java** — Supports optional exact-match filtering by player ID and metric name.
- **BehaviorBaselineService.java** — Validates caller input, records observations, preserves exact-key retrieval semantics, builds immutable snapshots, applies filters, calculates statistics, compares values, and tracks local revisions.
- **BehaviorBaselineReportFormatter.java** — Formats snapshots and statistical summaries as readable plain-text diagnostics.

- Added a dedicated README describing the original API, every Java file, data flow, and implementation boundaries.
- Updated the central StaffMod README with the complete prototype inventory and limitations.
- Removed the original `staffops/ideas/BehaviorBaselineTracker.java` after retaining its public API and behavior in the compatibility facade.

The prototype still requires caller-supplied observations. It does not collect gameplay data, detect cheats, define detection thresholds, or issue alerts or punishments. Storage is process-local. No Minecraft/Forge hooks, Mixin, GUI, Supabase, AlphaClient Core, `development`, Alpha Launcher, or rank/permission integration was added. Compilation, automated tests, Java 8/Forge compatibility, and runtime behavior have not been verified.


## BehaviorClusterer — caller-defined behavior label clusters

Folder: `Prototypes/anticheat-clientside/BehaviorClusterer/`

Expanded the original behavior-label grouping utility into an 11-Java-file structured cluster prototype while preserving its original public API and grouping semantics.

- **BehaviorClusterer.java** — Preserves the original package and the public `add(String, String)`, `getBehaviors(String)`, and `clear()` methods. Delegates to the new service and adds an optional snapshot method.
- **BehaviorClusterEntry.java** — Stores each accepted cluster/label occurrence as an immutable record with insertion sequence and capture time.
- **BehaviorCluster.java** — Represents one cluster as an immutable ordered entry collection and exposes a derived immutable label list.
- **BehaviorClusterSnapshot.java** — Captures all clusters as an immutable point-in-time view with a local revision and capture timestamp.
- **BehaviorClusterValidation.java** — Provides structured validation status, stable error codes, and readable messages.
- **BehaviorClusterValidator.java** — Preserves rejection of null/blank names and labels and trims accepted input exactly as the original utility did.
- **BehaviorClusterStore.java** — Defines a storage boundary for ordered cluster entries.
- **InMemoryBehaviorClusterStore.java** — Provides synchronized process-local storage and defensive-copy reads.
- **BehaviorClusterQuery.java** — Adds optional exact cluster-name and label-substring filtering for inspection.
- **BehaviorClusterService.java** — Coordinates validation, insertion, exact cluster retrieval, duplicate retention, ordered snapshots, queries, counts, and revision tracking.
- **BehaviorClusterReportFormatter.java** — Formats cluster snapshots and their ordered labels as readable diagnostic text.

- Added a dedicated README describing the original API, every Java file, data flow, and implementation boundaries.
- Updated the central StaffMod README with the full prototype inventory and limitations.
- Removed the original `staffops/ideas/BehaviorClusterer.java` after preserving its public API and behavior in the compatibility facade.

This remains a caller-driven label-grouping utility. It does not infer behavior, automatically collect gameplay data, implement a clustering or machine-learning algorithm, detect cheats, or issue alerts or punishments. Storage is process-local. No Minecraft/Forge hooks, Mixins, GUI, Supabase, AlphaClient Core, `development`, Alpha Launcher, or rank/permission integration was added. Compilation, automated tests, Java 8/Forge compatibility, and runtime behavior have not been verified.


## Additional client-side anticheat prototype folders

The following ten source ideas were expanded under Prototypes/anticheat-clientside/.

Each folder contains the original compatibility facade, four supporting Java types, and a dedicated README. Original public APIs and behavior are retained. The supporting types establish snapshot, validation, storage-boundary, and diagnostic-report structures; they do not imply live event integration.

- **BehaviorPatternLibrary/** — Retains trimmed nonblank label insertion, insertion order, defensive unmodifiable snapshots, size and clear.
- **BehaviorSequenceEngine/** — Retains trimmed nonblank labels, ordered insertion, defensive unmodifiable snapshots, size and clear.
- **BehaviorSimilarityEngine/** — Retains Jaccard similarity over supplied sets, including null-input 0.0 and empty-union 1.0.
- **ScaffoldPatternDetector/** — Retains the nested PlacementSample data shape, synchronized sample insertion, defensive unmodifiable retrieval and clear.
- **TimerPatternAnalyzer/** — Retains non-negative interval recording, defensive unmodifiable retrieval, arithmetic mean and clear.
- **PlayerBehaviorClustering/** — Retains explicit cluster assignment, blank-input rejection, trimmed keys/IDs and defensive unmodifiable player-set retrieval.
- **TargetAcquisitionAnalyzer/** — Retains finite-double filtering, count, defensive unmodifiable values, arithmetic mean and clear. No target-acquisition algorithm is invented.
- **CombatAnomalyDashboard/** — Retains normalized anomaly keys, increment/addCount/getCount, defensive unmodifiable snapshot and clear.
- **MovementAnomalyDashboard/** — Retains enabled state, nonblank entry collection, defensive unmodifiable retrieval and clear.
- **PacketAnomalyDashboard/** — Retains enabled state, nonblank entry collection, defensive unmodifiable retrieval and clear.

All ten remain caller-driven prototype foundations. No automatic Minecraft event capture, production cheat verdict, punishment, Supabase, or AlphaClient Core integration was added. Compilation and automated tests have not been performed.


## BedwarsOverlay — BedWars match overlay prototype

Folder: `Prototypes/BedwarsOverlay/`

Expanded `staffops/ideas/BedwarsOverlay.java` into a 14-Java-file standalone prototype while preserving the original compatibility facade byte-for-byte.

- **BedwarsOverlay.java** — Preserves the original package, `FEATURE_NAME`, enabled flag, bed-count getters and setters, unknown value `-1`, 1000-count cap, match start and elapsed-time behavior, kill/final-kill counters, team-status normalization, and reset behavior without source edits.
- **BedwarsOverlayConfig.java** — Adds immutable display switches for enablement, match time, bed counts, kill counts, and team status.
- **BedwarsOverlayMatchStatus.java** — Defines not-started, active, finished, and unknown match states.
- **BedwarsOverlaySnapshot.java** — Captures immutable match values, timestamps, and a local revision.
- **BedwarsOverlayIssue.java** and **BedwarsOverlayValidation.java** — Represent structured validation diagnostics as an immutable collection.
- **BedwarsOverlayValidator.java** — Checks snapshot presence, count ranges, final-kill consistency, and non-negative timestamps.
- **BedwarsOverlayResult.java** — Standardizes update outcomes with a result code, validation details, and resulting snapshot.
- **BedwarsOverlayStore.java** and **InMemoryBedwarsOverlayStore.java** — Define and implement process-local latest-snapshot storage.
- **BedwarsOverlayService.java** — Adds caller-driven enable, start, bed-count update, kill recording, team-status update, finish, reset, snapshot, and retrieval operations. Accepted updates are validated, revisioned, and stored.
- **BedwarsOverlayViewModel.java** and **BedwarsOverlayViewModelFactory.java** — Provide renderer-neutral visibility and display strings, elapsed-time formatting, unknown-count display, and per-section display switches.
- **BedwarsOverlayReportFormatter.java** — Produces readable diagnostics and identifies the data source as caller-supplied.
- **README.md** — Documents the original API, every Java file, data flow, example, boundaries, and unverified integration requirements.

- Removed the original `staffops/ideas/BedwarsOverlay.java` only after preserving it byte-for-byte in the prototype folder.
- Kept the existing `BedStatusHUD` prototype separate because it contains settings only and does not model BedWars match statistics.
- No automatic match detection, server parsing, scoreboard/chat observation, team identification, bed/kill event collection, Forge/Mixin integration, HUD rendering, GUI, keybind, persistence, Supabase, AlphaClient Core, `development`, Alpha Launcher, rank, or permission integration was added.
- Compilation and automated tests have not been performed; Java 8/Forge compatibility and in-game behavior remain unverified.


## BestMomentMarker — user-marked moment timestamps

Folder: `Prototypes/BestMomentMarker/`

Expanded `staffops/ideas/BestMomentMarker.java` into a 13-Java-file standalone prototype while preserving the original compatibility class byte-for-byte.

- **BestMomentMarker.java** — Preserves the original package and public API, insertion-order list, default label behavior, immutable list-copy return, index-removal result, and clear behavior.
- **MomentMarkerEntry.java** — Adds immutable marker records with prototype-local identifiers, original timestamps, normalized labels, and insertion sequence.
- **MomentMarkerSnapshot.java** — Captures an immutable marker collection and revision.
- **MomentMarkerIssue.java** and **MomentMarkerValidation.java** — Represent structured validation diagnostics.
- **MomentMarkerValidator.java** — Validates entry presence, positive identifiers/sequences, and non-empty labels without imposing timestamp or gameplay assumptions.
- **MomentMarkerStore.java** and **InMemoryMomentMarkerStore.java** — Define and implement process-local snapshot storage.
- **MomentMarkerResult.java** — Standardizes operation outcomes and exposes the latest snapshot.
- **MomentMarkerService.java** — Adds thread-safe caller-driven marking, removal by ID/index, clearing, snapshots, latest-snapshot retrieval, and inclusive timestamp-range lookup.
- **MomentMarkerViewModel.java** and **MomentMarkerViewModelFactory.java** — Provide renderer-neutral display rows for marker ID, timestamp, label, and display text.
- **MomentMarkerExportFormatter.java** — Produces escaped tab-separated text without performing file or network I/O.
- **README.md** — Documents all 13 Java files, preserved behavior, data flow, example usage, boundaries, and unverified integration requirements.

- Removed the original `staffops/ideas/BestMomentMarker.java` only after preserving it byte-for-byte in the prototype folder.
- No automatic highlight detection, gameplay event observation, replay/recorder integration, clip or screenshot capture, Forge/Mixin integration, HUD/GUI, keybind, persistent storage, Supabase, AlphaClient Core, `development`, Alpha Launcher, rank, or permission integration was added.
- Compilation and automated tests have not been performed; Java 8 compatibility and runtime integration remain unverified.


## BiomeSpecificAmbientMusic — biome-based ambient music configuration

Folder: `Prototypes/BiomeSpecificAmbientMusic/`

Expanded `staffops/ideas/BiomeSpecificAmbientMusic.java` into a 16-Java-file standalone prototype while preserving the original compatibility class byte-for-byte.

- **BiomeSpecificAmbientMusic.java** — Preserves the original package, public class, enabled flag, and volume field unchanged.
- **AmbientMusicTrack.java** — Defines immutable track metadata, resource identifier, display name, and weighted-selection value.
- **BiomeMusicProfile.java** — Stores an immutable track list and per-biome enablement and volume settings.
- **BiomeMusicConfig.java** — Defines global enablement, master volume, and deterministic selection seed.
- **BiomeMusicIssue.java** and **BiomeMusicValidation.java** — Represent structured validation results.
- **BiomeMusicValidator.java** — Checks volume bounds, biome identifiers, track IDs/resources, duplicate track IDs, and positive weights without requiring Minecraft classes.
- **BiomeMusicSnapshot.java** — Captures immutable global settings and biome profiles with revision tracking.
- **BiomeMusicStore.java** and **InMemoryBiomeMusicStore.java** — Define and implement process-local snapshot storage.
- **BiomeMusicResult.java** — Standardizes service operation results.
- **BiomeMusicSelector.java** — Resolves a deterministic weighted track from a supplied seed.
- **BiomeMusicService.java** — Supports caller-driven configuration, profile updates/removal, track resolution, and snapshot retrieval.
- **BiomeMusicViewModel.java** and **BiomeMusicViewModelFactory.java** — Expose renderer/audio-engine-neutral selected-track metadata and effective volume.
- **BiomeMusicReportFormatter.java** — Produces readable reports of global settings, profiles, tracks, and weights.
- **README.md** — Documents every Java file, preserved source behavior, data flow, example usage, limitations, and verification status.

- Removed the original `staffops/ideas/BiomeSpecificAmbientMusic.java` after preserving it byte-for-byte in the prototype folder.
- No world/biome lookup, sound asset registration, resource existence check, audio playback, crossfade, music scheduling, Forge/Mixin integration, HUD/GUI, keybind, persistent storage, Supabase, AlphaClient Core, `development`, or Alpha Launcher integration was added.
- Compilation and automated tests have not been performed; Java 8 compatibility and runtime integration remain unverified.


## BlockAttacks — CoreGuard attack restriction prototype

Folder: `Prototypes/BlockAttacks/`

Expanded the original `staffops/ideas/BlockAttacks.java` into a standalone attack-policy prototype with 37 Java files.

- **BlockAttacks.java** — Preserves the original source byte-for-byte, including its original package and public API.\n- **AttackType.java** — Defines melee, projectile, magic, explosion, environmental, and unknown attack categories.\n- **AttackContext.java** — Carries attacker/target/world/source identifiers, attack type, player flags, and timestamp.\n- **AttackDecision.java** — Defines explicit ALLOW and BLOCK outcomes.\n- **AttackBlockReason.java** — Provides machine-readable reasons for evaluation outcomes.\n- **AttackRestrictionRule.java** — Defines the common contract for enabled, prioritized allow/block rules.\n- **AttackRule.java** — Implements immutable matching filters for participants, world, source, attack type, and player roles.\n- **AttackRuleBuilder.java** — Provides fluent construction of restriction rules.\n- **AttackRuleValidation.java** — Carries rule validation errors.\n- **AttackRuleValidator.java** — Validates required rule identifiers, decisions, and explanations.\n- **AttackRestrictionRegistry.java** — Registers, replaces, removes, and priority-sorts rules with duplicate-ID protection.\n- **AttackRestrictionSettings.java** — Controls global enablement, default behavior, audit switches, and maximum history size.\n- **AttackRestrictionRecord.java** — Stores structured details for one evaluated attack.\n- **AttackRestrictionHistory.java** — Maintains a synchronized, bounded audit history.\n- **AttackRestrictionResult.java** — Returns decision, reason, matched rule, message, and optional audit record.\n- **AttackRestrictionEvaluator.java** — Evaluates rules in priority order with first-match-wins behavior and configurable default decisions.\n- **AttackRestrictionService.java** — Coordinates rule evaluation, audit recording, history access, and snapshots.\n- **AttackRestrictionSnapshot.java** — Captures immutable settings, ordered rules, history, and sequence state.\n- **AttackRestrictionStore.java** — Defines the persistence boundary.\n- **InMemoryAttackRestrictionStore.java** — Implements process-local snapshot storage.\n- **AttackRestrictionPersistenceService.java** — Coordinates snapshot save/load through the store interface.\n- **AttackRestrictionStatistics.java** — Aggregates allowed and blocked totals by attack type.\n- **AttackRestrictionQuery.java** — Defines history filters by decision, attack type, and participant.\n- **AttackRestrictionHistoryQuery.java** — Applies history filters and returns immutable results.\n- **AttackRestrictionReportFormatter.java** — Formats settings, counts, and audit records into a readable report.\n- **AttackPermission.java** — Defines management and bypass permission checks.\n- **DefaultAttackPermission.java** — Provides a deny-by-default permission adapter.\n- **AttackRestrictionAdminService.java** — Enforces management permissions before rule registration or removal.\n- **AttackEventAdapter.java** — Defines conversion from a game event to AttackContext and event cancellation.\n- **AttackEventBridge.java** — Runs policy evaluation for supplied events and requests cancellation for BLOCK outcomes.\n- **AttackCooldownTracker.java** — Tracks optional per-attacker cooldown windows.\n- **AttackRestrictionRuleSet.java** — Groups rules into an immutable set.\n- **AttackRestrictionProfile.java** — Defines named reusable restriction profiles.\n- **AttackRestrictionProfileManager.java** — Manages profile registration, lookup, and removal.\n- **AttackRestrictionDiagnostics.java** — Reports current enablement, rule count, and history size.\n- **AttackRestrictionDefaults.java** — Provides opt-in example rules without silently enabling them.\n- **AttackRestrictionModule.java** — Acts as the composition root for the service, profile manager, persistence, and reports.

- Added a dedicated README describing every Java file, end-to-end processing flow, example use, and integration boundaries.
- Updated the central StaffMod README and expanded this changelog with individual file responsibilities.
- Removed the original `staffops/ideas/BlockAttacks.java` only after preserving it byte-for-byte in the prototype directory.
- A concrete Forge/Minecraft event adapter, server-authoritative event registration, real permission provider, durable persistence, and production GUI are not included. The event adapter contract and bridge are present, but game cancellation is not connected.
- Compilation and automated tests have not been performed; Java 8 compatibility and runtime integration remain unverified.


## BlockBreaking — CoreGuard block-breaking restriction prototype

Folder: `Prototypes/BlockBreaking/`

Expanded the original `staffops/ideas/BlockBreaking.java` into a standalone policy prototype containing 37 Java files.

- **BlockBreaking.java** — Preserves the original source byte-for-byte, including its original package and public API.
- **BlockBreakContext.java** — Immutable player, world, block, tool, dimension, coordinate, and event facts.
- **BlockBreakDecision.java** — Explicit ALLOW/BLOCK outcome.
- **BlockBreakReason.java** — Structured reason for a decision.
- **BlockBreakRule.java** — Contract for enabled, prioritized block-break rules.
- **BlockBreakRuleType.java** — Categories for player, block, tool, world, dimension, region, coordinate, rate, and custom rules.
- **BlockBreakRestriction.java** — Immutable rule with player/block/tool/world/dimension and Y-range filters.
- **BlockBreakRuleBuilder.java** — Fluent construction of restriction rules.
- **BlockBreakRuleValidation.java** — Validation outcome and errors.
- **BlockBreakRuleValidator.java** — Validates rule ID, decision, and reason.
- **BlockBreakRuleRegistry.java** — Thread-safe rule registration, removal, duplicate protection, and priority ordering.
- **BlockBreakSettings.java** — Global enablement, default decision, audit flags, and history limit.
- **BlockBreakResult.java** — Decision, reason, matched rule, explanation, and optional record.
- **BlockBreakRecord.java** — Structured audit record with player, block, tool, world, coordinates, and decision.
- **BlockBreakHistory.java** — Synchronized bounded history.
- **BlockBreakEvaluator.java** — Evaluates protected-region context and prioritized rules.
- **BlockBreakService.java** — Coordinates evaluation and audit recording.
- **BlockBreakPermission.java** — Management and bypass permission contract.
- **DefaultBlockBreakPermission.java** — Deny-by-default permission adapter.
- **BlockBreakAdminService.java** — Permission-gated rule administration.
- **BlockBreakEventAdapter.java** — Game-event translation and cancellation contract.
- **BlockBreakEventBridge.java** — Runs policy for incoming event objects and requests cancellation for BLOCK.
- **BlockBreakSnapshot.java** — Immutable configuration/rule/history snapshot.
- **BlockBreakStore.java** — Persistence boundary.
- **InMemoryBlockBreakStore.java** — Process-local snapshot storage.
- **BlockBreakPersistenceService.java** — Snapshot save/load orchestration.
- **BlockBreakStatistics.java** — Allowed/blocked totals and counts grouped by block identifier.
- **BlockBreakHistoryQuery.java** — Filters history by player, block, and decision.
- **BlockBreakReportFormatter.java** — Readable configuration and audit report.
- **BlockBreakRateLimiter.java** — Optional per-player minimum-interval limiter.
- **BlockBreakRegion.java** — Axis-aligned world region with coordinate containment checks.
- **BlockBreakRegionRegistry.java** — Manages named protected regions.
- **BlockBreakProfile.java** — Named reusable set of rules.
- **BlockBreakProfileManager.java** — Profile registration, lookup, and removal.
- **BlockBreakDiagnostics.java** — Reports service state and counts.
- **BlockBreakDefaults.java** — Opt-in example deny-all and height-based restrictions.
- **BlockBreakModule.java** — Composition root wiring service, profiles, regions, persistence, reports, and admin service.

- Added a dedicated README documenting every Java file, the event-to-decision flow, an example, neighboring prototypes, and integration boundaries.
- Updated the central StaffMod README with the complete prototype inventory.
- Removed the original `staffops/ideas/BlockBreaking.java` after preserving it byte-for-byte in the prototype folder.
- The concrete Forge/Minecraft event adapter and registration are not connected. Region state must be supplied by integration; rate limiting is available but not automatically applied. The included permission provider denies management and bypass by default. Storage is in-memory only.
- Compilation and automated tests have not been performed; Java 8 compatibility and runtime integration remain unverified.


## BlockContainerAccess — CoreGuard container access policy prototype

Folder: Prototypes/BlockContainerAccess/

- `BlockContainerAccess.java` — Exact unchanged copy of the original public class and record API.
- `ContainerAccessAction.java` — Enumerates OPEN, VIEW, INSERT, EXTRACT, INTERACT, CONFIGURE, and BREAK.
- `ContainerAccessAdminService.java` — Permission-gated rule registration and removal.
- `ContainerAccessAuditEntry.java` — Structured record of actor, container, coordinates, action, result, reason, and rule.
- `ContainerAccessAuditLog.java` — Append, snapshot, and clear contract for access history.
- `ContainerAccessContext.java` — Combines subject, target, action, timestamp, and server tick with structural validation.
- `ContainerAccessDecision.java` — Defines ALLOW, DENY, and evaluator-only ABSTAIN.
- `ContainerAccessDefaults.java` — Opt-in sample restrictions, not auto-registered.
- `ContainerAccessDiagnostics.java` — Policy state and rule, audit, and region counts.
- `ContainerAccessEvaluation.java` — Resolved decision, reason, matched rule ID, and explanation.
- `ContainerAccessEvaluator.java` — First-match-wins evaluation with a configurable fallback.
- `ContainerAccessEventAdapter.java` — Contract for converting a game event and cancelling it.
- `ContainerAccessEventBridge.java` — Connects an approved adapter to policy evaluation and denial cancellation.
- `ContainerAccessHistoryQuery.java` — Filters history by actor, container, action, decision, and time range.
- `ContainerAccessModule.java` — Composition root wiring the complete local prototype.
- `ContainerAccessPermission.java` — Separate rule-management and bypass authorization boundary.
- `ContainerAccessPersistenceService.java` — Save/load/clear orchestration through the store interface.
- `ContainerAccessPolicy.java` — Global enablement, fallback decision, audit switch, and history limit.
- `ContainerAccessProfile.java` — Named reusable collection of access rules.
- `ContainerAccessProfileManager.java` — Profile registration, lookup, listing, and removal.
- `ContainerAccessRateLimiter.java` — Optional per-actor/container/action minimum-interval guard.
- `ContainerAccessReason.java` — Stable decision reason codes for invalid input, disabled policy, bypass, rule, and fallback.
- `ContainerAccessRegion.java` — World- and dimension-bound cuboid containment model.
- `ContainerAccessRegionRegistry.java` — Registers, removes, lists, and resolves named cuboid regions.
- `ContainerAccessReportFormatter.java` — Readable policy, rule, and audit-count report.
- `ContainerAccessRequest.java` — Manual request for a specific container action.
- `ContainerAccessRequestService.java` — Unique request tracking and one-way pending-to-final state transitions.
- `ContainerAccessRequestStatus.java` — Pending, approved, and rejected request states.
- `ContainerAccessResult.java` — Combines the evaluation and optional audit record.
- `ContainerAccessRule.java` — Immutable prioritized access rule and all supported matching criteria.
- `ContainerAccessRuleBuilder.java` — Fluent construction API for rule scope and decision metadata.
- `ContainerAccessRuleMatcher.java` — Applies populated criteria conjunctively and group/role alternatives disjunctively.
- `ContainerAccessRuleRegistry.java` — Thread-safe registration, replacement, removal, duplicate protection, and deterministic priority ordering.
- `ContainerAccessRuleValidation.java` — Immutable rule validation result and error list.
- `ContainerAccessRuleValidator.java` — Rejects incomplete, ambiguous, or unrestricted rules.
- `ContainerAccessService.java` — Coordinates bypass, evaluation, auditing, snapshots, restoration, and statistics.
- `ContainerAccessSnapshot.java` — Captures policy, rules, audit records, and sequence state.
- `ContainerAccessStatistics.java` — Aggregates allowed/denied totals and counts per action.
- `ContainerAccessStore.java` — Replaceable snapshot storage contract.
- `ContainerAccessSubject.java` — Immutable actor identity and externally supplied groups and roles.
- `ContainerAccessTarget.java` — Immutable container identity, type, world, dimension, coordinates, owner, and region.
- `DenyByDefaultContainerAccessPermission.java` — Safe default that grants no management or bypass permissions.
- `InMemoryContainerAccessAuditLog.java` — Synchronized bounded process-local audit history.
- `InMemoryContainerAccessStore.java` — Process-local snapshot store; not durable across restarts.

- Added a dedicated README describing the full decision flow, matching semantics, example, neighboring container tools, integration boundaries, and verification status.
- The original source is preserved byte-for-byte in the prototype; its staffops/ideas entry is removed after verification.
- This is a separate access-policy system, not an inventory inspector or behavior/timing analyzer. Existing neighboring modules were not changed.
- Manual request decisions are also gated by the configured management permission provider. A null event conversion is ignored by the event bridge rather than treated as a denied action.
- No production Forge event registration, Mixin, server-authoritative identity provider, GUI, keybind, durable storage, Supabase, AlphaClient Core, development, or Launcher integration is included. Compilation and tests have not been performed.


## BlockCounterHud — Inventory block counter prototype

Folder: `Prototypes/BlockCounterHud/`

Expanded the original block-counter idea into a 44-file standalone inventory aggregation and HUD presentation model.

- `BlockCounterAggregate.java` — Immutable totals by item and category, including total items, unique types and full stacks.
- `BlockCounterAggregator.java` — Applies the selected filter and calculates saturated per-item/per-category totals from a snapshot.
- `BlockCounterAlert.java` — Immutable threshold warning with item ID, message, count and timestamp.
- `BlockCounterAlertService.java` — Detects a count crossing from above the warning threshold to at/below it.
- `BlockCounterCategory.java` — Defines high-level block display categories.
- `BlockCounterColor.java` — Stores ARGB colors and supplies white/warning presets.
- `BlockCounterDefaults.java` — Provides standard, compact and category-focused presets.
- `BlockCounterDiagnostics.java` — Captures enablement, visibility, aggregate counts and history size.
- `BlockCounterDisplayMode.java` — Selects total, unique types, full stacks, combined or category display.
- `BlockCounterEventAdapter.java` — Contract for external inventory capture, visibility, screen metrics and drawing.
- `BlockCounterEventHandler.java` — Coordinates tick refresh and overlay render callbacks through the adapter.
- `BlockCounterFilter.java` — Filters item IDs, categories, block-only entries and hotbar/main/armor/offhand sections.
- `BlockCounterFormatter.java` — Converts aggregates into display rows for the selected mode and sort order.
- `BlockCounterHistory.java` — Maintains bounded synchronized history and supports validated restoration.
- `BlockCounterHistoryEntry.java` — Immutable refresh summary with timestamp, totals, player and world.
- `BlockCounterHud.java` — Original Forge overlay class preserved unchanged; still draws its basic main-inventory block total independently of the expanded service pipeline.
- `BlockCounterHudRenderer.java` — Applies visibility policy and creates a render model or an explicit hidden model.
- `BlockCounterInventorySection.java` — Defines HOTBAR, MAIN, ARMOR, OFFHAND and OTHER inventory origins.
- `BlockCounterInventorySnapshot.java` — Captures player/world identity, timestamp, tick and immutable item entries.
- `BlockCounterInventorySource.java` — Minimal inventory snapshot provider contract.
- `BlockCounterItem.java` — Stores item data and inventory section; retains the original constructor with MAIN-section default.
- `BlockCounterLine.java` — Immutable display key, label and count.
- `BlockCounterModule.java` — Composes settings, service, event handler and local snapshot store.
- `BlockCounterPosition.java` — Defines supported HUD anchor positions.
- `BlockCounterRefreshController.java` — Enforces tick refresh cadence and handles tick rollback.
- `BlockCounterRenderModel.java` — Immutable positioned render rows and visibility/dimensions.
- `BlockCounterRenderModelFactory.java` — Builds rows, warning colors, line limits and screen positioning.
- `BlockCounterRenderRow.java` — Immutable text, ARGB color and warning state.
- `BlockCounterReportFormatter.java` — Formats settings, aggregate totals and history size for diagnostics.
- `BlockCounterService.java` — Coordinates aggregation, settings, bounded history, retained alerts and snapshot restore.
- `BlockCounterSettings.java` — Immutable display, visibility, layout, refresh, threshold, color and filter settings.
- `BlockCounterSettingsBuilder.java` — Fluent builder for all HUD settings.
- `BlockCounterSettingsService.java` — Validates and stores valid settings replacements.
- `BlockCounterSettingsStore.java` — Settings load/save contract.
- `BlockCounterSettingsValidator.java` — Checks numeric ranges and required fields; separates errors from warnings.
- `BlockCounterSnapshot.java` — Captures settings, inventory, aggregate, sequence, bounded history and alerts; retains the earlier constructor.
- `BlockCounterSortMode.java` — Defines count, name and category sorting modes.
- `BlockCounterSorter.java` — Deterministically sorts display rows.
- `BlockCounterStore.java` — Snapshot load/save/clear contract.
- `BlockCounterValidation.java` — Immutable validation result with separate errors and warnings.
- `BlockCounterVisibilityContext.java` — Supplies player/world/debug/screen/module/unlock facts.
- `BlockCounterVisibilityPolicy.java` — Determines whether the HUD may render.
- `InMemoryBlockCounterSettingsStore.java` — Process-local settings store.
- `InMemoryBlockCounterStore.java` — Process-local snapshot store.

The expanded pipeline assigns inventory sections to entries, applies item/category/section filters, aggregates counts, formats and sorts rows, checks visibility, and retains threshold alerts and bounded history. History and alerts are included in snapshots. Legacy six-argument `BlockCounterItem` construction remains compatible and defaults to MAIN inventory.

The original `BlockCounterHud.java` is not wired to the expanded pipeline. A concrete adapter and registration are still required for the new service/render model. No new Forge event registration, concrete expanded-pipeline Minecraft adapter, custom GUI, keybind, durable persistence, Supabase, AlphaClient Core, `development`, or AlphaLauncher integration was added. Compilation and automated tests remain unverified.


## BlockInteractions — CoreGuard block interaction policy prototype

Folder: `Prototypes/BlockInteractions/`

Expanded the original interaction-record foundation into a 62-file standalone rule-driven policy system. The original `BlockInteractions.java` is preserved byte-for-byte, with its original package and enabled/record API.

- `BlockInteractions.java` — Original compatibility class, unchanged.
- `DenyByDefaultInteractionPermission.java` — Denies management and bypass until an external provider is supplied.
- `InMemoryInteractionAuditLog.java` — Stores newest-first entries in a bounded synchronized in-memory log.
- `InMemoryInteractionConfigStore.java` — Process-local settings store.
- `InMemoryInteractionStore.java` — Process-local policy snapshot store.
- `InteractionAction.java` — Defines right-click, left-click, open, toggle, item-on-block and generic interaction actions.
- `InteractionActor.java` — Stores normalized actor ID, display name and immutable external group facts.
- `InteractionAdminService.java` — Permission-gates rule registration, bulk replacement and removal.
- `InteractionAuditEntry.java` — Captures event, actor, target, action, decision, reason, matched rule and timestamp.
- `InteractionAuditExport.java` — Exports audit entries as CSV-style lines.
- `InteractionAuditLog.java` — Defines append, snapshot and clear operations.
- `InteractionAuditQueryService.java` — Exposes filtered history and action statistics.
- `InteractionAuditRetention.java` — Applies a positive bounded retention limit and returns an immutable list.
- `InteractionConfig.java` — Thread-safe holder for immutable settings.
- `InteractionConfigStore.java` — Settings load/save contract.
- `InteractionContext.java` — Combines and validates event, actor, target, action and timestamp facts.
- `InteractionController.java` — Direct service entry point for normalized contexts.
- `InteractionDecision.java` — Defines ALLOW and DENY.
- `InteractionDefaults.java` — Supplies default enabled settings, audit flags, 1,000-entry history and ALLOW fallback.
- `InteractionDiagnostics.java` — Reports missing dependencies and enabled policy without rules.
- `InteractionEvaluator.java` — Applies ordered first-match-wins rules or the configured fallback.
- `InteractionEventAdapter.java` — Converts neutral event DTOs into validated contexts.
- `InteractionEventBridge.java` — Adapts neutral event data and routes it to the service; no Forge hook is registered.
- `InteractionEventData.java` — Framework-neutral event input for actor, target, action and timestamp data.
- `InteractionEventOutcome.java` — Exposes the result and future vanilla-cancellation recommendation.
- `InteractionHistoryQuery.java` — Filters history by actor, block, decision and action.
- `InteractionManagementFacade.java` — Combines permission-gated administration with audit queries.
- `InteractionModule.java` — Composes rules, permission, service, event bridge, profiles, requests, audit and snapshot persistence.
- `InteractionOwnershipPolicy.java` — Compares actor identity with externally supplied target ownership.
- `InteractionPermission.java` — Defines management and bypass permission contracts.
- `InteractionPersistenceService.java` — Saves and restores module snapshots through a store boundary.
- `InteractionPolicyService.java` — Requires management permission before activating a stored profile through atomic rule replacement.
- `InteractionProfile.java` — Immutable named collection of rules.
- `InteractionProfileApplier.java` — Applies a profile only when all rules validate.
- `InteractionProfileManager.java` — Registers and retrieves named profiles.
- `InteractionProfileValidator.java` — Validates profile metadata and nested rules.
- `InteractionRateLimiter.java` — Applies per-actor/world/block/action cooldown and rejects timestamp rollback.
- `InteractionReason.java` — Machine-readable reasons for disabled, invalid, bypass, limited, matched and fallback outcomes.
- `InteractionRegion.java` — World-bound cuboid region and coordinate containment check.
- `InteractionRegionRegistry.java` — Registers, retrieves, removes and lists named regions.
- `InteractionReportFormatter.java` — Formats aggregate statistics and individual audit entries.
- `InteractionRequest.java` — Stores requester, block, action, reason and creation time.
- `InteractionRequestService.java` — Tracks pending requests and permission-gates reviewer removal.
- `InteractionResult.java` — Carries decision, reason, matched rule ID and explanation.
- `InteractionRule.java` — Immutable actor/group/world/dimension/block/region/action policy rule.
- `InteractionRuleBuilder.java` — Fluent builder for immutable rules.
- `InteractionRuleExplanation.java` — Formats rule identity, priority, action, decision and reason.
- `InteractionRuleFactory.java` — Creates common allow and deny rules.
- `InteractionRuleImportService.java` — Validates a complete set before registry replacement.
- `InteractionRuleMatcher.java` — Matches all populated criteria conjunctively.
- `InteractionRuleRegistry.java` — Validates unique rules, atomically replaces complete sets and orders by priority then ID.
- `InteractionRuleSet.java` — Immutable named rule collection for import/export.
- `InteractionRuleSetValidator.java` — Validates set identity, nested rules and duplicate IDs.
- `InteractionRuleValidation.java` — Immutable validation errors and validity flag.
- `InteractionRuleValidator.java` — Checks identity, action, decision, optional text criteria and meaningful scope.
- `InteractionService.java` — Coordinates enablement, bypass, cooldown, evaluation, settings updates and audit logging.
- `InteractionSettings.java` — Immutable enablement, audit, fallback, history and cooldown settings.
- `InteractionSnapshot.java` — Captures settings, rules and audit history.
- `InteractionStatistics.java` — Aggregates allowed/denied outcomes and action counts.
- `InteractionStatusService.java` — Null-safe policy status and diagnostics summary.
- `InteractionStore.java` — Snapshot load/save contract.
- `InteractionTarget.java` — Stores world, dimension, block ID, coordinates, owner and region metadata.

Rules are evaluated by descending priority then rule ID. Populated criteria are conjunctive; the first matching rule decides. If no rule matches, the configured fallback applies (ALLOW by default). Management and profile activation use the supplied permission provider. The prototype does not resolve actual ranks, group membership, ownership or region membership itself.

No concrete Forge/Minecraft event registration, Mixin, GUI, keybind, durable persistence, Supabase, AlphaClient Core, `development`, AlphaLauncher or production permission integration was added. Compilation and automated tests remain unverified.


## BlockItemDrop — CoreGuard Item Drop Policy Prototype

Folder: `Prototypes/BlockItemDrop/`

Expanded the original item-drop record foundation into a standalone policy prototype containing 65 Java files.

- `BlockItemDrop.java` — Original source preserved byte-for-byte, including its original package, enable flag, and record API.
- `DenyByDefaultDropPermission.java` — Denies management and bypass unless a trusted permission provider replaces it.
- `DropAction.java` — Defines manual drop, throw, Q-drop, command, death, and plugin-originated drop actions.
- `DropActor.java` — Stores validated actor identity, display name, immutable external group membership, and game mode.
- `DropAdminService.java` — Validates dependencies and requires management permission before registering, replacing, or removing drop rules.
- `DropAmountPolicy.java` — Provides reusable positive-stack and inclusive amount-range validation.
- `DropAuditEntry.java` — Captures event identity, actor, item and amount, world/region/coordinates, action/cause, decision, reason, and rule ID.
- `DropAuditExport.java` — Exports audit entries as CSV rows with quoted and escaped field values, skipping null entries.
- `DropAuditLog.java` — Defines append, snapshot, and clear operations for drop audit storage.
- `DropAuditQueryService.java` — Exposes filtered history and aggregate statistics from the audit log.
- `DropCause.java` — Separates the cause of a drop from the action used to initiate it.
- `DropConfig.java` — Holds the current settings object and rejects null replacements.
- `DropConfigStore.java` — Defines a replaceable settings load/save contract.
- `DropContext.java` — Combines event, actor, item, location, action, cause, and timestamp and validates required data.
- `DropController.java` — Validates its service dependency and handles normalized drop contexts.
- `DropDecision.java` — Implements the DropDecision component of the item-drop policy system.
- `DropDefaults.java` — Provides enabled defaults, audit enabled for both outcomes, ALLOW fallback, 1,500-entry history, and zero cooldown.
- `DropDiagnostics.java` — Reports missing policy dependencies and warns when enabled policy has no configured rules.
- `DropEvaluator.java` — Evaluates ordered rules and returns the first match or configured fallback.
- `DropEventAdapter.java` — Converts event DTO fields into the internal actor, item, location, and context models.
- `DropEventBridge.java` — Forwards adapted event contexts to the policy service; it does not register Forge hooks.
- `DropEventData.java` — Defines the Minecraft-independent event adapter input, including player, item, amount, location, game mode, action, and cause.
- `DropEventOutcome.java` — Exposes the policy result and whether a future event adapter should cancel vanilla drop handling.
- `DropGameMode.java` — Defines the game modes available as optional rule criteria.
- `DropHistoryQuery.java` — Filters audit history by optional actor, item, decision, and action.
- `DropItem.java` — Models item registry ID, display name, category, stack amount, and metadata.
- `DropItemCategory.java` — Defines item categories that rules can target without requiring a specific item registry ID.
- `DropItemClassifier.java` — Offers a simple registry-ID heuristic for categorization; production classification must come from the Minecraft item adapter.
- `DropLocation.java` — Stores world, dimension, coordinates, and externally resolved region ID for the drop location.
- `DropManagementFacade.java` — Combines permission-gated rule administration with audit history and statistics.
- `DropModule.java` — Composes policy evaluation, management, audit queries, requests, profiles, event bridge, persistence, and validated snapshot restoration.
- `DropPermission.java` — Defines separate management and runtime bypass permission checks.
- `DropPersistenceService.java` — Saves and restores complete validated module snapshots through a storage abstraction.
- `DropProfile.java` — Stores a named immutable collection of item-drop rules.
- `DropProfileApplier.java` — Replaces active rules with the selected profile's rule set.
- `DropProfileManager.java` — Registers unique profiles and provides synchronized retrieval, removal, and immutable listing.
- `DropProfileService.java` — Requires management permission and validates profiles before atomic activation.
- `DropProfileValidator.java` — Validates profile identity, contained rules, and duplicate rule IDs.
- `DropRateLimiter.java` — Applies a configurable per-actor/item/action interval, rejects timestamp rollback, and resets when its interval changes.
- `DropReason.java` — Implements the DropReason component of the item-drop policy system.
- `DropReportFormatter.java` — Formats summary statistics and individual drop audit entries for staff-readable reports.
- `DropRequest.java` — Represents a pending staff review request for an item-drop restriction.
- `DropRequestService.java` — Tracks unique pending requests and permission-gates staff review/removal.
- `DropResult.java` — Carries the final allow/deny decision, reason code, matched rule, and explanation.
- `DropRule.java` — Immutable policy definition with actor/group/world/dimension/item/region/category/game-mode/action/cause and amount-range criteria.
- `DropRuleBuilder.java` — Provides fluent construction for immutable item-drop rules.
- `DropRuleConflictResolver.java` — Resolves a supplied rule collection using the same priority and ID ordering as the registry.
- `DropRuleExplanation.java` — Produces a readable summary of rule scope, amount range, priority, decision, and reason.
- `DropRuleFactory.java` — Creates common deny-all-action, deny-category, and allow-specific-item rule templates.
- `DropRuleImportService.java` — Replaces the active registry only after the entire imported rule set validates.
- `DropRuleMatcher.java` — Matches every configured criterion conjunctively against a drop context.
- `DropRuleRegistry.java` — Validates unique rules, supports removal and replacement, and orders rules by priority then ID.
- `DropRuleSet.java` — Groups rules under an identifier for import/export workflows.
- `DropRuleSetValidator.java` — Validates a complete rule set and rejects duplicate rule IDs before import.
- `DropRuleValidation.java` — Returns immutable validation errors and a validity flag.
- `DropRuleValidator.java` — Checks rule identity, decision, amount bounds, and that at least one matching criterion exists.
- `DropService.java` — Coordinates module state, bypass permissions, cooldown/rate limiting, rule evaluation, and outcome-specific audit logging.
- `DropSettings.java` — Stores enablement, audit switches, fallback decision, audit capacity, and cooldown duration.
- `DropSnapshot.java` — Captures settings, rules, and audit history in immutable snapshot lists.
- `DropStatistics.java` — Aggregates allowed and denied outcomes and counts audit events by item ID.
- `DropStatusService.java` — Reports enablement, rule count, audit count, and diagnostics, including a safe missing-dependency result.
- `DropStore.java` — Defines the persistence boundary for complete policy snapshots.
- `InMemoryDropAuditLog.java` — Implements bounded, synchronized, newest-first audit history in memory.
- `InMemoryDropConfigStore.java` — Implements process-local settings storage for development and tests.
- `InMemoryDropStore.java` — Provides process-local snapshot save/load behavior only.

The runtime-neutral pipeline normalizes drop event data, checks module state and external bypass permission, applies configurable cooldowns, evaluates amount-aware prioritized rules, applies the no-match fallback, and records configured outcomes in bounded audit history. Profiles, import validation, staff requests, snapshots, configuration contracts, reports, exports, and diagnostics are included.

The module is distinct from `BlockBreaking`, `BlockInteractions`, and anticheat interaction analyzers. No live Forge/Minecraft hooks, Mixin, concrete inventory adapter, trusted identity/group/game-mode/region provider, durable persistence, Supabase, AlphaClient Core, `development`, AlphaLauncher, or rank/permission integration is included. Default no-match behavior is ALLOW. Compilation and runtime tests have not been performed.


## BlockItemUse — CoreGuard Item Use Policy Prototype

Folder: `Prototypes/BlockItemUse/`

Expanded the original item-use record foundation into a standalone policy prototype containing 73 Java files.

- `BlockItemUse.java` — Original source preserved byte-for-byte, including its original package and enable/record API.
- `DenyByDefaultUsePermission.java` — Denies management and bypass unless an external provider is supplied.
- `InMemoryUseAuditLog.java` — Provides bounded synchronized in-memory audit history.
- `InMemoryUseConfigStore.java` — Provides process-local configuration storage.
- `InMemoryUseStore.java` — Provides process-local snapshot storage.
- `UseAction.java` — Defines item-use and interaction actions.
- `UseActionClassifier.java` — Maps basic runtime observations to normalized actions.
- `UseActor.java` — Stores actor identity, external groups, display name, and game mode.
- `UseAdminService.java` — Permission-gates rule creation and removal.
- `UseAuditEntry.java` — Captures an item-use decision and event context for audit.
- `UseAuditExport.java` — Exports audit entries as CSV-style records.
- `UseAuditLog.java` — Defines audit history storage operations.
- `UseAuditQueryService.java` — Exposes history queries and aggregate statistics.
- `UseAuditRetention.java` — Filters audit records by retention cutoff.
- `UseConfig.java` — Holds the current validated settings reference.
- `UseConfigStore.java` — Defines a settings persistence contract.
- `UseContext.java` — Combines event details into a validated policy context.
- `UseContextValidator.java` — Provides detailed context validation errors.
- `UseController.java` — Provides a narrow entry point for normalized contexts.
- `UseCooldownKey.java` — Creates stable actor/item/action/hand cooldown keys.
- `UseCooldownRegistry.java` — Tracks cooldown timestamps independently.
- `UseDecision.java` — Defines policy outcomes.
- `UseDefaults.java` — Provides default settings with ALLOW fallback and bounded audit history.
- `UseDiagnostics.java` — Reports missing dependencies and fallback risks.
- `UseEvaluator.java` — Evaluates rules in deterministic priority order.
- `UseEventAdapter.java` — Converts event data into normalized policy context.
- `UseEventBridge.java` — Bridges normalized event data to policy evaluation.
- `UseEventData.java` — Defines runtime-neutral input data for item-use event adapters.
- `UseEventOutcome.java` — Exposes the policy result and future vanilla cancellation recommendation.
- `UseGameMode.java` — Defines game-mode criteria.
- `UseHand.java` — Distinguishes main-hand and off-hand use.
- `UseHistoryQuery.java` — Filters audit history by actor, item, decision, and action.
- `UseItem.java` — Captures item ID, category, stack count, metadata, durability, and state.
- `UseItemCategory.java` — Defines reusable item categories.
- `UseItemStatePolicy.java` — Validates reusable item-state conditions.
- `UseManagementFacade.java` — Combines permission-gated administration and audit queries.
- `UseModule.java` — Composition root wiring settings, rules, evaluator, audit, service, and event bridge.
- `UseModuleDiagnostics.java` — Provides diagnostics for the assembled module.
- `UsePermission.java` — Defines management and runtime bypass permission checks.
- `UsePersistenceService.java` — Coordinates snapshots and rule restoration.
- `UsePhase.java` — Models phases of multi-stage item use.
- `UseProfile.java` — Stores a named immutable rule collection.
- `UseProfileApplier.java` — Replaces active rules with a selected profile.
- `UseProfileManager.java` — Manages named policy profiles.
- `UseProfileService.java` — Validates profiles before activation.
- `UseProfileValidator.java` — Validates profile identity, nested rules, and duplicate IDs.
- `UseRateLimiter.java` — Limits repeated item-use attempts per actor, item, action, and hand.
- `UseReason.java` — Defines machine-readable decision reasons.
- `UseReportFormatter.java` — Formats staff-readable reports and audit entries.
- `UseRequest.java` — Represents a pending item-use policy request.
- `UseRequestService.java` — Tracks requests and permission-gates staff removal.
- `UseResult.java` — Carries policy decision, reason, matched rule, and explanation.
- `UseRule.java` — Immutable rule model covering actor, item, target, action, hand, phase, location, and amount.
- `UseRuleBuilder.java` — Readable fluent builder for immutable item-use rules across all supported criteria.
- `UseRuleConflictResolver.java` — Resolves conflicts using priority and rule ID ordering.
- `UseRuleExplanation.java` — Creates readable explanations of configured rules.
- `UseRuleFactory.java` — Creates common deny-item, deny-action, and allow-item rules.
- `UseRuleImportService.java` — Applies a rule set only after full validation.
- `UseRuleMatcher.java` — Explicitly matches every populated criterion conjunctively, including amount bounds.
- `UseRuleRegistry.java` — Validates, stores, replaces, and priority-sorts rules.
- `UseRuleSet.java` — Stores an immutable named rule collection and validates its required constructor inputs.
- `UseRuleSetValidator.java` — Validates complete rule sets before import.
- `UseRuleValidation.java` — Immutable rule validation result.
- `UseRuleValidator.java` — Validates rule identity, decision, amount bounds, and match criteria.
- `UseService.java` — Coordinates module state, bypass, rate limiting, evaluation, and auditing.
- `UseSettings.java` — Stores validated enablement, audit, fallback, history, and cooldown settings.
- `UseSnapshot.java` — Captures immutable settings, rules, and audit history.
- `UseStatistics.java` — Aggregates allow/deny totals and counts by item and action.
- `UseStatusService.java` — Provides a compact operational status summary.
- `UseStore.java` — Defines snapshot persistence boundary.
- `UseTarget.java` — Captures target and location context.
- `UseTargetPolicy.java` — Provides target type and identifier matching.
- `UseTargetType.java` — Classifies the item-use target.

The runtime-neutral pipeline normalizes item-use event data, checks module state and external bypass permission, applies configurable rate limits, evaluates prioritized rules against item, actor, target, action, hand, phase, location, and amount criteria, applies the no-match fallback, and records configured outcomes in bounded audit history. Profiles, rule-set import validation, staff requests, snapshots, configuration contracts, reports, exports, cooldown helpers, and diagnostics are included.

The module is distinct from item-drop restrictions, block-breaking rules, and anticheat interaction analysis. No live Forge/Minecraft hooks, Mixin, concrete item/player/target adapter, trusted identity/group/game-mode/region provider, durable persistence, Supabase, AlphaClient Core, `development`, AlphaLauncher, or rank/permission integration is included. Default no-match behavior is ALLOW. Compilation and runtime tests have not been performed.


## Client-side anticheat analysis prototype expansions

The following client-side anticheat folders now contain caller-driven analysis services in addition to their original compatibility facades. These services consume explicitly supplied observations; they do not capture live gameplay or issue automatic cheat verdicts.

- **BehaviorPatternLibrary/** — `BehaviorPatternDefinition.java` models validated ordered-label patterns; `BehaviorPatternMatch.java` reports match positions; `BehaviorPatternMatcher.java` finds contiguous occurrences; `BehaviorPatternLibraryService.java` coordinates definitions and bounded observations.
- **BehaviorSequenceEngine/** — `BehaviorSequenceEvent.java` validates player-scoped observations; `BehaviorSequenceMatch.java` represents repeated sequences; `BehaviorSequenceAnalyzer.java` counts contiguous subsequences; `BehaviorSequenceEngineService.java` maintains bounded per-player streams and rejects timestamp rollback.
- **BehaviorSimilarityEngine/** — `BehaviorSimilarityProfile.java` stores normalized player features; `BehaviorSimilarityResult.java` reports pairwise scores and shared features; `BehaviorSimilarityCalculator.java` computes Jaccard similarity; `BehaviorSimilarityEngineService.java` stores profiles and ranks similar candidates.
- **CombatAnomalyDashboard/** — `CombatAnomalyEvent.java` models validated observations; `CombatAnomalyQuery.java` filters history; `CombatAnomalyStatistics.java` summarizes event types and players; `CombatAnomalyDashboardService.java` maintains bounded event history and statistics.
- **MovementAnomalyDashboard/** — `MovementAnomalyEvent.java` captures observed/baseline movement metrics; `MovementAnomalyQuery.java` filters history; `MovementAnomalyStatistics.java` reports metric counts and deviation; `MovementAnomalyDashboardService.java` maintains bounded observations.
- **PacketAnomalyDashboard/** — `PacketAnomalyEvent.java` captures observed/expected packet metrics; `PacketAnomalyQuery.java` filters history; `PacketAnomalyStatistics.java` reports packet-type counts and deviation; `PacketAnomalyDashboardService.java` maintains bounded observations without packet interception.
- **PlayerBehaviorClustering/** — `PlayerBehaviorProfile.java` stores normalized player features; `PlayerClusterAssignment.java` reports assignment similarity; `PlayerBehaviorCluster.java` represents membership; `PlayerBehaviorClusteringService.java` performs deterministic greedy Jaccard clustering and reclusters when profiles change.
- **ScaffoldPatternDetector/** — `ScaffoldPatternAnalysis.java` exposes descriptive placement metrics; `ScaffoldPatternDetectorService.java` validates timestamped samples, bounds history, and calculates intervals, same-column ratio, and distance metrics.
- **TargetAcquisitionAnalyzer/** — `TargetAcquisitionStatistics.java` models reaction-time distribution; `TargetAcquisitionAnalyzerService.java` validates and bounds samples and calculates descriptive statistics.
- **TimerPatternAnalyzer/** — `TimerPatternStatistics.java` models interval distribution and coefficient of variation; `TimerPatternAnalyzerService.java` validates and bounds interval samples and calculates descriptive consistency metrics.

These remain standalone Java prototypes. Forge/Mixin capture, live packet or movement hooks, HUD rendering, production persistence, automated enforcement, and AlphaClient Core integration are not included or verified.


## BlockPlacementLog

Folder: `Prototypes/BlockPlacementLog/`

- `BlockPlacementLog.java` — Original source preserved byte-for-byte, including original package and state fields.
- `PlacementPosition.java` — Stores world, dimension and integer block coordinates.
- `PlacementActor.java` — Stores player identity and display name supplied by an adapter.
- `PlacementRecord.java` — Immutable audit record with player, block, position, time and source.
- `PlacementObservation.java` — Normalized placement input before validation.
- `PlacementValidator.java` — Checks required event, actor, block, position and timestamp fields.
- `PlacementFilter.java` — Defines optional player, block, world, dimension, time and text filters.
- `PlacementRepository.java` — Defines append, snapshot and clear storage operations.
- `InMemoryPlacementRepository.java` — Provides bounded synchronized history and duplicate event-ID rejection.
- `PlacementHistoryService.java` — Applies filters and returns newest-first history results.
- `PlacementLogService.java` — Validates observations, creates records and stores accepted events.
- `PlacementEventData.java` — Neutral event DTO for future Minecraft adapters.
- `PlacementEventAdapter.java` — Converts event DTOs into normalized observations.
- `PlacementEventBridge.java` — Forwards adapted observations; it does not register Forge hooks.
- `PlacementExportFormatter.java` — Formats records as correctly escaped CSV.
- `PlacementLogModule.java` — Wires repository, validation, history and event adapter.

This is a runtime-neutral placement audit/history module, separate from the BlockPlacing restriction idea and the existing BlockPlacementAnalyzer and placement-timing prototypes. No Forge hooks, GUI, durable persistence, Supabase, AlphaClient Core, `development` or AlphaLauncher integration were added. Compilation and in-game behavior have not been verified.


## BlockPlacing — CoreGuard Block Placement Policy Prototype

Folder: `Prototypes/BlockPlacing/`

Contains 34 Java files: the original idea source plus 33 supporting files.

### Java file-by-file implementation

- **BlockPlacing.java** — Original source preserved byte-for-byte, including original package and enabled/record API.
- **BlockPlacingModule.java** — Composition root wiring the rule registry, evaluator, service, permission boundary, event bridge and history.
- **DenyByDefaultPlacementPermission.java** — Denies management and bypass until an approved external permission provider is connected.
- **InMemoryPlacementAuditLog.java** — Implements bounded synchronized newest-first process-local audit history.
- **PlacementAction.java** — Defines normalized placement operation types.
- **PlacementActor.java** — Carries actor identity, display name, game mode and externally resolved groups.
- **PlacementAuditEntry.java** — Pairs a normalized placement context with its policy result.
- **PlacementAuditLog.java** — Defines append and snapshot operations for audit storage.
- **PlacementContext.java** — Validates and combines actor, item, location, action, event ID and timestamp.
- **PlacementCsvExporter.java** — Exports audit entries as CSV with escaped fields.
- **PlacementDecision.java** — Defines ALLOW and DENY policy outcomes.
- **PlacementDefaults.java** — Provides explicit defaults with ALLOW fallback and bounded audit capacity.
- **PlacementDiagnostics.java** — Reports disabled state, empty rules, fallback behavior and missing runtime integration.
- **PlacementEvaluator.java** — Evaluates rules in priority order and applies the configured fallback when none match.
- **PlacementEventAdapter.java** — Converts runtime-neutral event DTO fields into normalized policy context.
- **PlacementEventBridge.java** — Provides caller-driven event processing without registering Forge listeners.
- **PlacementEventData.java** — Defines a runtime-neutral event DTO for a future Minecraft adapter.
- **PlacementEventOutcome.java** — Exposes the policy result and whether a future adapter should cancel placement.
- **PlacementHistoryService.java** — Queries newest-first audit history by actor, item and decision.
- **PlacementItem.java** — Carries block/item registry ID, category, metadata and amount.
- **PlacementLocation.java** — Carries world, dimension, block coordinates and externally resolved region.
- **PlacementManagementService.java** — Permission-gates rule creation and removal.
- **PlacementPermission.java** — Defines external management and runtime-bypass authorization boundaries.
- **PlacementProfile.java** — Groups an immutable collection of placement rules under a profile ID.
- **PlacementProfileManager.java** — Stores named profiles without activating them implicitly.
- **PlacementReportFormatter.java** — Formats readable staff-facing placement reports.
- **PlacementResult.java** — Carries the final decision, matched rule ID and explanation.
- **PlacementRule.java** — Defines immutable actor/group/world/region/item/category/game-mode/dimension/height/action criteria, decision and priority.
- **PlacementRuleBuilder.java** — Provides fluent construction of placement rules.
- **PlacementRuleMatcher.java** — Matches every configured criterion against one placement context.
- **PlacementRuleRegistry.java** — Stores unique rules and orders them by descending priority then stable ID.
- **PlacementService.java** — Coordinates module enablement, bypass checks, cooldown, evaluation and outcome-specific auditing.
- **PlacementSettings.java** — Stores enablement, audit switches, fallback decision, audit capacity and cooldown.

### Architecture and behavior

- Added a rule-driven block-placement policy engine with explicit ALLOW/DENY outcomes and configurable fallback behavior.
- Added matching criteria for actor identity, externally supplied groups, world, region, block/item ID, category, game mode, dimension, Y-coordinate range and placement action.
- Added rule construction, matching, unique registration and deterministic priority ordering. The first matching rule wins.
- Added external management and bypass permission contracts. The supplied default provider denies both.
- Added module enablement, outcome-specific audit switches, bounded in-memory history and optional actor/item/action cooldown handling.
- Added normalized actor, item, location, context and runtime-neutral event DTO models, plus an adapter, bridge and cancellation recommendation.
- Added named profiles, permission-gated management, filtered audit history, decision statistics, readable reports, CSV export and diagnostics.
- Added a composition root that wires the evaluator, service, permission boundary, event bridge and history services.
- Added the dedicated README with all Java files, processing flow, example configuration and integration boundaries.
- Preserved the original source byte-for-byte and removed the original idea file after copying it.

### Explicit limits

- No Forge/Minecraft listener, Mixin, concrete game adapter, real event cancellation, GUI, HUD, keybind or lifecycle registration is included.
- Identity, groups, game mode and region are supplied by the caller; no production provider is included.
- The default unmatched-placement behavior is ALLOW; no restrictions are active until rules are configured.
- Audit history is process-local. No durable storage, Supabase, AlphaClient Core, `development`, AlphaLauncher or rank/staff permission integration was changed.
- Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.

## BlockStateViewer — Block State Inspection Prototype

Folder: `Prototypes/BlockStateViewer/`

Contains 22 Java files: the original idea source plus 21 supporting files.

### Java file-by-file implementation

- **BlockStateViewer.java** — Exact copy of the original idea class, retaining its original package, public fields and defaults.
- **BlockStateProperty.java** — Immutable name/value pair with validation, equality, hashing and readable output.
- **BlockStateSnapshot.java** — Immutable capture of registry ID, display name, world/dimension, coordinates, metadata, hardness, light, timestamp and sorted properties.
- **BlockStateSelection.java** — Represents the selected block ID and world coordinates.
- **BlockStateQuery.java** — Performs case-insensitive free-text matching against block IDs, display names and property names/values.
- **BlockStateFilter.java** — Applies optional exact registry-ID, world and dimension filters.
- **BlockStateComparison.java** — Compares two snapshots and reports changed block IDs, metadata and property values, including added or removed properties.
- **BlockStateHistoryEntry.java** — Associates a monotonically increasing sequence with a captured snapshot.
- **BlockStateHistoryStore.java** — Defines the history storage contract.
- **InMemoryBlockStateHistoryStore.java** — Provides bounded, synchronized, newest-first process-local history.
- **BlockStateSettings.java** — Holds viewer enablement, display toggles, history recording and property/history limits; includes explicit defaults.
- **BlockStateValidation.java** — Returns immutable validation errors.
- **BlockStateValidator.java** — Validates required inputs and maximum property count before inspection.
- **BlockStateSearchService.java** — Searches a caller-provided snapshot collection with text and exact filters.
- **BlockStateFormatter.java** — Formats a snapshot as readable multi-line output according to display settings.
- **BlockStateDiffFormatter.java** — Formats comparison results for staff-facing inspection.
- **BlockStateExporter.java** — Exports snapshot data and properties to CSV with quoted/escaped text cells.
- **BlockStateViewerService.java** — Coordinates validation, enabled-state checks, current snapshot, history and comparisons.
- **BlockStateViewerModule.java** — Composition root wiring the default settings, in-memory history and formatter/search/export services.
- **BlockStateCapture.java** — Runtime-neutral data-transfer object for primitive block capture information.
- **BlockStatePropertyReader.java** — Adapter contract for extracting properties from a runtime-specific block-state object.
- **BlockStateAdapter.java** — Combines capture data with a property reader to create a domain snapshot.

### Architecture and behavior

- Added an immutable snapshot model for block registry identity, display name, world and dimension, coordinates, metadata, hardness, light level, capture timestamp and normalized state properties.
- Added a runtime-neutral adapter boundary. A future Minecraft/Forge adapter must supply the primitive capture DTO and a property reader; domain classes do not import Minecraft types.
- Added text search across registry IDs, display names, property names and property values, plus optional exact registry/world/dimension filters.
- Added property-level comparison, including changes to registry ID, metadata and added, removed or changed properties.
- Added configurable presentation of position, metadata, hardness, light and state properties.
- Added validation, bounded in-memory history, readable formatting and CSV export.
- Added a composition root and a dedicated README describing the full file inventory, processing flow, sample use and integration limits.
- Preserved the original `BlockStateViewer.java` source byte-for-byte and removed the original idea file after preserving it.

### Explicit limits

- No live crosshair targeting, Forge event listener, Minecraft block-state/property extraction implementation, GUI, HUD or keybind is registered.
- `BlockStateSelection` models a selection; it does not read or control the Minecraft crosshair.
- Property reading requires a future implementation of `BlockStatePropertyReader`; no assumptions are made about block-specific properties.
- History is in-memory only. No disk persistence, Supabase, AlphaClient Core, `development`, AlphaLauncher or rank/staff permission integration was changed.
- Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.


## BookmarkStickers — Bookmark Sticker Collection Prototype

Folder: `Prototypes/BookmarkStickers/`

Contains 34 Java files: the original idea source plus 33 supporting files.

### Java file-by-file implementation

- **BookmarkStickers.java** — Preserves the original source byte-for-byte, including its original package, `FEATURE_NAME`, `CATEGORY`, `STATUS`, and the existing `setSticker`, `removeSticker`, `getSticker`, and `all` methods.
- **StickerRarity.java** — Defines Common, Uncommon, Rare, Epic, Legendary, and Mythic rarity labels.
- **StickerCategory.java** — Defines General, Community, Event, Seasonal, Supporter, Staff, and Custom sticker categories.
- **StickerDefinition.java** — Stores immutable sticker identity, display metadata, asset key, rarity, category, and enabled state.
- **StickerCatalog.java** — Registers unique sticker definitions and returns immutable catalogue snapshots and enabled entries.
- **StickerCatalogSearchService.java** — Searches enabled stickers by case-insensitive ID/name/description text and optional category or rarity.
- **BookmarkRecord.java** — Models bookmark ID, owner ID, label, target, and creation timestamp.
- **BookmarkRepository.java** — Defines bookmark save, lookup, owner listing, and removal operations.
- **InMemoryBookmarkRepository.java** — Implements synchronized process-local bookmark storage.
- **StickerOwnership.java** — Records owner, sticker ID, acquisition source, and acquisition timestamp.
- **StickerOwnershipStore.java** — Defines ownership lookup, grant, revoke, and per-owner collection operations.
- **InMemoryStickerOwnershipStore.java** — Implements synchronized ownership storage and rejects duplicate grants.
- **StickerOwnershipService.java** — Grants only registered and enabled stickers and exposes ownership and revoke operations.
- **StickerAssignment.java** — Models one sticker assignment to one bookmark, including owner and timestamp.
- **AssignmentStatus.java** — Defines stable outcomes for assignment, removal, invalid input, missing bookmark/sticker, ownership mismatch, disabled/unowned sticker, and conflicts.
- **AssignmentResult.java** — Carries the status, optional assignment, readable message, and success indicator.
- **BookmarkStickerRepository.java** — Defines lookup, one-per-bookmark assignment, removal, and immutable snapshot operations.
- **InMemoryBookmarkStickerRepository.java** — Provides synchronized assignment storage and prevents a second assignment from replacing an existing one.
- **StickerAssignmentValidator.java** — Validates bookmark existence and ownership, sticker registration/enabled state, and optional player ownership.
- **StickerAssignmentService.java** — Coordinates validation, assignment, removal, duplicate handling, and history recording.
- **StickerHistoryEntry.java** — Stores assignment/removal action, bookmark, owner, sticker, and timestamp.
- **StickerHistoryStore.java** — Defines append and newest-first history retrieval.
- **InMemoryStickerHistoryStore.java** — Implements bounded synchronized process-local history.
- **StickerHistoryService.java** — Records assignment/removal events and exposes history snapshots.
- **StickerCollectionSnapshot.java** — Exposes immutable owned/assigned sticker sets and catalogue/unowned counts.
- **StickerCollectionService.java** — Builds owner collection snapshots and lists enabled stickers not currently owned.
- **BookmarkStickerFilter.java** — Holds optional owner, sticker, and text criteria.
- **BookmarkStickerQueryService.java** — Searches assignments using owner, sticker ID, bookmark label, and bookmark ID criteria.
- **StickerSettings.java** — Defines ownership requirement, replacement preference, history recording preference, and history capacity settings.
- **StickerExportFormatter.java** — Exports assignment and history records to quoted CSV with escaped text cells.
- **StickerDiagnostics.java** — Reports missing repositories, missing settings, or an empty/missing catalogue without mutating state.
- **StickerViewModel.java** — Provides a UI-neutral bookmark sticker view model.
- **BookmarkStickerController.java** — Exposes assignment, removal, and bookmark sticker view operations for a future UI layer.
- **BookmarkStickersModule.java** — Wires the catalogue, in-memory repositories, ownership/assignment/history/collection services, query service, controller, and export formatter.

### Architecture and behavior

- Expanded the original bookmark-to-sticker map concept into separate catalogue, bookmark, ownership, assignment, collection, history, query, export, and controller layers.
- Added immutable sticker definitions with stable IDs, display names, descriptions, asset keys, rarity, category, and enabled/disabled state.
- Added explicit player ownership records and a service that grants only registered, enabled catalogue stickers.
- Added bookmark ownership validation before assignment and optional sticker-ownership validation.
- Enforced one current sticker assignment per bookmark; the current service returns a conflict rather than silently replacing an existing sticker.
- Added removal, bounded newest-first process-local history, collection summaries, missing-sticker listing, catalogue search, assignment filtering, CSV export, and dependency diagnostics.
- Added a composition root and a dedicated README with all Java files, processing flow, sample use, and integration boundaries.
- Preserved the original idea source byte-for-byte in the prototype folder and removed the original `staffops/ideas/BookmarkStickers.java` after preserving it.

### Explicit limits

- All repositories are in-memory only; data is lost when the process ends.
- The original `CATEGORY = "Donator Scout"` value is retained as source metadata only. No rank or entitlement rules were added or changed.
- No real bookmark provider, player identity provider, cosmetic inventory, asset renderer, GUI, HUD, keybind, Forge/Mixin hook, AlphaClient Core, Supabase, `development`, or AlphaLauncher integration was added.
- `StickerSettings.allowReplacement` and `recordHistory` are represented but are not yet wired into the assignment service; current behavior rejects replacement and records history.
- Sticker asset keys are metadata only; no sticker image assets are included.
- Compilation, automated tests, Java 8/Forge compatibility, persistence, and in-game behavior have not been verified.


## BorderlessFullscreenMode — Window Mode Prototype

Folder: `Prototypes/BorderlessFullscreenMode/`

Contains 31 Java files: the original idea source plus 30 supporting files.

### Java file-by-file implementation

- **BorderlessFullscreenMode.java** — Preserves the original source byte-for-byte, including its original package and public enabled/style fields.
- **WindowMode.java** — Defines the WINDOWED, BORDERLESS_FULLSCREEN, and EXCLUSIVE_FULLSCREEN modes.
- **WindowStyle.java** — Defines DEFAULT, BORDERLESS, and MINIMAL decoration styles for a future native backend.
- **WindowBounds.java** — Models immutable window coordinates and validates positive dimensions.
- **DisplayInfo.java** — Models a display's ID, name, desktop bounds, primary status, and supported modes.
- **WindowState.java** — Captures immutable mode, style, display, bounds, and visibility state.
- **WindowRequest.java** — Carries a requested mode, style, target display, and optional windowed bounds.
- **WindowTransitionStatus.java** — Provides explicit result codes for validation, backend, rollback, and success outcomes.
- **WindowTransitionResult.java** — Returns status, previous/current state, message, and a success predicate.
- **DisplayProvider.java** — Defines the display discovery and lookup adapter boundary.
- **StaticDisplayProvider.java** — Provides a deterministic in-memory display registry for prototype runs.
- **WindowBackend.java** — Defines native-window read/apply/restore operations without binding to a platform.
- **InMemoryWindowBackend.java** — Simulates mode changes and controlled backend rejection without changing the operating-system window.
- **WindowProfile.java** — Stores a named reusable window request.
- **WindowProfileStore.java** — Defines profile save/get/remove/list operations.
- **InMemoryWindowProfileStore.java** — Implements process-local profile storage and defensive list snapshots.
- **WindowProfileService.java** — Applies stored profiles through the shared transition service.
- **WindowSettings.java** — Defines enablement, exclusive-mode policy, rollback preference, and default mode/style.
- **WindowSettingsValidator.java** — Detects contradictory default-mode and exclusive-mode settings.
- **WindowTransitionValidator.java** — Validates request, display, supported mode, policy, and windowed geometry requirements.
- **WindowTransitionRecord.java** — Records attempted mode, display, status, timestamp, and message.
- **WindowHistoryStore.java** — Defines append and newest-first history retrieval.
- **InMemoryWindowHistoryStore.java** — Stores bounded, synchronized, process-local transition history.
- **WindowTransitionService.java** — Coordinates validation, display lookup, backend application, optional rollback, result creation, and history.
- **WindowRecoveryService.java** — Restores a previously captured window state through the backend boundary.
- **WindowModePolicy.java** — Builds requests from configured defaults and checks mode policy.
- **WindowDiagnostics.java** — Reports missing dependencies and display availability without mutating state.
- **WindowStateFormatter.java** — Formats a captured window state for diagnostics.
- **WindowTransitionListener.java** — Defines notifications for successful mode transitions.
- **WindowTransitionCoordinator.java** — Coordinates transition requests and notifies registered listeners on success.
- **BorderlessFullscreenModule.java** — Wires settings, simulated display/backend, profile, history, transition, recovery, and policy components.

### Architecture and behavior

- Expanded the original two-field configuration idea into a layered window-mode model covering windowed, borderless fullscreen, and exclusive fullscreen.
- Added display metadata, supported-mode validation, explicit window bounds, immutable state/request/result objects, and a platform-neutral backend contract.
- Added a simulated display provider and backend for deterministic prototype execution without changing the actual desktop window.
- Added settings and policy validation, named profiles, transition coordination, optional rollback, explicit recovery, and bounded transition history.
- Added diagnostics, state formatting, listener notifications, and a composition root.
- Added a dedicated README with all Java files, processing flow, example use, related-idea notes, and integration boundaries.
- Preserved the original source byte-for-byte and removed `staffops/ideas/BorderlessFullscreenMode.java` after copying it.

### Explicit limits

- `WindowedAndBorderlessToggle.java` remains in `staffops/ideas/` and was not modified or removed.
- The backend and display provider are simulated/in-memory. No GLFW/LWJGL, Forge, Minecraft, or operating-system calls are implemented.
- Profile and transition history storage is process-local.
- Native display enumeration, refresh-rate selection, hot-plug handling, focus/minimize behavior, and real borderless-window behavior are not implemented.
- No compilation or automated tests were run. Java 8/Forge compatibility and in-game behavior remain unverified.


## BountyBoardParser — Configurable KitMap Bounty Board Prototype

Folder: `Prototypes/BountyBoardParser/`

Contains 10 Java files: the original idea source plus 9 supporting files.

### Java file-by-file implementation

- **BountyBoardParser.java** — Exact original source copy, retaining original package, constants, nested Bounty type and synchronized API.
- **BountyAmount.java** — Raw bounty amount and optional decimal interpretation.
- **BountyPattern.java** — Named prioritized regex with player/amount capture contract.
- **BountyPatternRegistry.java** — Synchronized pattern registry with stable priority ordering.
- **BountyParseResult.java** — Structured parser outcome and extracted values.
- **BountyChatParser.java** — Parses only explicitly configured chat formats.
- **BountyBoardSettings.java** — Enablement, history/source bounds and replacement policy.
- **BountyEntry.java** — Immutable current bounty, normalized player key, timestamps, source and revision.
- **BountyBoardStore.java** — Current-board repository plus bounded history events and snapshots.
- **BountyBoardService.java** — Update, replacement, removal, clear, history, filtering and sorting orchestration.

### Architecture and behavior

- Expanded the initial regex parser into a configurable, prioritized parser.
- Added case-insensitive player identity, current bounty state, first-detected/updated timestamps and revisions.
- Added explicit add/update/unchanged/rejected outcomes, configurable replacement, bounded local history, filtering and sorting.
- Preserved the original class and package; support classes use a dedicated prototype package.
- Added a dedicated README and documented every Java file in the central README and CHANGELOG.
- Preserved the original source byte-for-byte and removed the original idea after copying it.

### Explicit limits

- No Forge/Minecraft listener, Mixin, GUI, HUD, keybind, lifecycle integration or server-specific patterns.
- Board and history are process-local only.
- Amounts remain raw strings; numeric operations work only for plain decimal values. No currency or locale semantics are inferred.
- No Supabase, AlphaClient Core, `development`, AlphaLauncher or rank/staff permission integration.
- Compilation, tests, Java 8/Forge compatibility, regex performance and in-game behavior have not been verified.



## Breadcrumb Path Recorder

Folder: `Prototypes/BreadcrumbPathRecorder/`

Expanded the original configuration-only idea into a standalone route recorder with 32 Java files and a dedicated README.

- **BreadcrumbPathRecorder.java** — Exact byte-for-byte original idea copy; original package, public fields and defaults remain unchanged.
- **BreadcrumbPosition.java** — Immutable finite x/y/z player position.
- **BreadcrumbWorldContext.java** — Server key, dimension and world identity; prevents mixed-world recordings.
- **BreadcrumbPoint.java** — Sequenced timestamped position sample.
- **BreadcrumbRecordingStatus.java** — Explicit idle, recording, paused, completed and discarded lifecycle states.
- **BreadcrumbRecorderSettings.java** — Immutable validated enablement, point cap, minimum distance and time interval settings.
- **BreadcrumbSettingsValidator.java** — Validates and adapts the original mutable idea settings into typed settings.
- **BreadcrumbDistanceCalculator.java** — Shared 3D and horizontal Euclidean distance calculations.
- **BreadcrumbSampleDecision.java** — Explicit reasons for accepted and rejected observations.
- **BreadcrumbSampleResult.java** — Sampling outcome, current point count and measured distance.
- **BreadcrumbPointBuffer.java** — Bounded FIFO buffer that evicts oldest samples at capacity.
- **BreadcrumbRecordingSession.java** — Session metadata, lifecycle transitions, bounded samples and counters.
- **BreadcrumbPath.java** — Immutable completed route and metadata.
- **BreadcrumbSessionSnapshot.java** — Immutable view of a live or closed session.
- **BreadcrumbPathStatistics.java** — Point count, total and horizontal distance, largest segment and duration.
- **BreadcrumbPathStore.java** — Storage contract for completed paths.
- **InMemoryBreadcrumbPathStore.java** — Synchronized process-local store; not durable across restarts.
- **FileBreadcrumbPathStore.java** — Versioned local Properties persistence with validation, rollback on failed writes and atomic replacement; caller supplies the file path.
- **FileBreadcrumbPathStore.java** — Versioned local Properties persistence with validation, defensive loading and atomic replacement; the caller supplies the file path.
- **BreadcrumbClock.java** — Injectable time-source boundary.
- **SystemBreadcrumbClock.java** — Default system wall-clock implementation.
- **BreadcrumbPositionSource.java** — Adapter contract for player position and world context.
- **BreadcrumbRecorderEvent.java** — Typed lifecycle and sampling notifications.
- **BreadcrumbRecorderListener.java** — Observer contract for recorder events.
- **BreadcrumbRecorderService.java** — Coordinates lifecycle, sample filtering, world isolation, event dispatch and persistence.
- **BreadcrumbRecorderController.java** — Caller-facing operations using the supplied position source.
- **BreadcrumbPathQuery.java** — Optional server, dimension and name-substring filters.
- **BreadcrumbPathQueryService.java** — Read-only filtering of stored paths.
- **BreadcrumbPathSimplifier.java** — Ramer-Douglas-Peucker simplification without mutating saved paths.
- **BreadcrumbExportFormat.java** — CSV and GPX format identifiers.
- **BreadcrumbPathExporter.java** — Common path export contract.
- **BreadcrumbCsvExporter.java** — Exports ordered samples as CSV.
- **BreadcrumbGpxExporter.java** — Exports GPX track XML with UTC timestamps; Minecraft coordinates are placeholders, not GPS coordinates.
- **BreadcrumbRecorderModule.java** — Composition root wiring settings, service, controller, store and clock.

The recorder preserves the original 500-point / 2-block defaults. It accepts a first sample immediately, filters later observations by distance and optional interval, rejects server/world/dimension changes, supports pause/resume/complete/discard, and stores immutable completed paths. The cap evicts oldest points first. Existing `staffops/done/WayPoints` files are not changed: WayPoints continues to handle named destinations and manually connected waypoint routes; this prototype records continuous movement.

The store is in-memory only. No Forge tick registration, concrete Minecraft adapter, command, keybind, GUI, HUD renderer, durable persistence, automatic route detection, server upload, Supabase, AlphaClient Core, `development`, AlphaLauncher, rank or staff-permission integration is included. Compilation and in-game behavior have not been verified.


## Break-Glass Action Request

Folder: `Prototypes/BreakGlassActionRequest/`

Expanded the original local emergency-review request into a standalone workflow with 31 Java files and a dedicated README.

### Java file-by-file inventory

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

### Workflow and security boundary

The module validates and stores requests, records audit events, supports reviewer decisions, requester cancellation, filtering and CSV export. Reviewer authorization is a separate trusted adapter and the safe default denies all reviewers. A review approval is not an access grant: this prototype contains no privilege mutation, access token, emergency session or enforcement hook. Request and audit stores are in-memory only. Supabase, trusted server enforcement, MFA, UI, Forge hooks, AlphaClient Core, `development`, AlphaLauncher and rank/permission integration are not included. No compilation or automated tests were run.


## Break Reminder After Configurable Duration

Folder: `Prototypes/BreakReminderAfterConfigurableDuration/`

Expanded the original settings-only idea into a configurable break reminder with 35 Java files and a dedicated README.

### Java file-by-file inventory

- **BreakReminderAfterConfigurableDuration.java** — Exact byte-for-byte copy of the original idea class, retaining its original package and four public configuration fields.
- **BreakReminderClock.java** — Defines a monotonic millisecond clock boundary for elapsed session timing.
- **SystemBreakReminderClock.java** — Provides monotonic elapsed time from System.nanoTime rather than wall-clock time.
- **BreakReminderSettings.java** — Immutable settings for enablement, reminder interval, snooze duration/count, daily schedule, file path and post-reminder reset behavior.
- **BreakReminderSettingsIssue.java** — Represents a field-specific settings validation problem.
- **BreakReminderSettingsValidation.java** — Provides an immutable list of validation issues and a validity result.
- **BreakReminderSettingsValidator.java** — Checks interval, snooze, snooze-count and schedule syntax limits.
- **BreakReminderScheduleWindow.java** — Models one daily time window, including windows that cross midnight.
- **BreakReminderSchedule.java** — Evaluates whether the current local time is within any configured window; an empty schedule means always active.
- **BreakReminderScheduleParser.java** — Parses semicolon-separated HH:mm-HH:mm daily schedule windows.
- **BreakReminderScheduleClock.java** — Separates local schedule time from monotonic elapsed-time measurement.
- **SystemBreakReminderScheduleClock.java** — Reads the host's current local time for schedule checks.
- **BreakReminderSessionStatus.java** — Defines idle, running, paused and stopped session states.
- **BreakReminderSession.java** — Tracks elapsed active time, pause/resume transitions and session timestamps.
- **BreakReminderTimerState.java** — Immutable timer snapshot for UI display and diagnostics.
- **BreakReminderEventType.java** — Enumerates session and reminder lifecycle events.
- **BreakReminderEvent.java** — Carries immutable event type, timestamp and message data.
- **BreakReminderListener.java** — Observer interface for host UI and logging integrations.
- **BreakReminderNotification.java** — Represents a UI-neutral break notification payload.
- **BreakReminderNotificationSink.java** — Defines the adapter boundary for launcher, HUD or desktop notifications.
- **BreakReminderHistoryEntry.java** — Records when a reminder was shown, snoozed or dismissed and the elapsed session duration.
- **BreakReminderHistoryStore.java** — Defines history append and snapshot operations.
- **InMemoryBreakReminderHistoryStore.java** — Provides bounded, synchronized in-memory history storage.
- **BreakReminderTimerEngine.java** — Implements deterministic session timing, schedule gating, due detection, snoozing, dismissal and settings updates.
- **BreakReminderService.java** — Coordinates timer transitions, tick-driven notifications, listener events and history records; it starts no thread.
- **BreakReminderSettingsStore.java** — Defines settings load/save persistence operations.
- **InMemoryBreakReminderSettingsStore.java** — Provides a process-local settings store with validation.
- **PropertiesBreakReminderSettingsStore.java** — Persists validated settings in a caller-selected local Properties file using a temporary replacement file.
- **BreakReminderDiagnostics.java** — Reports invalid settings and missing notification, persistence or host scheduler integrations.
- **BreakReminderModule.java** — Composes settings, timer, service and history components using injected notification output.
- **BreakReminderSettingsController.java** — Validates, saves and applies settings through one explicit update operation.
- **BreakReminderHistoryQuery.java** — Carries an optional reminder-action filter.
- **BreakReminderHistoryService.java** — Filters reminder history and provides action counts.
- **BreakReminderHistoryCsvExporter.java** — Exports history as CSV with escaped text values.
- **BreakReminderFacade.java** — Offers a compact UI-neutral API for host integrations.

### Implemented prototype behavior

- Added immutable validated settings, configurable reminder/snooze intervals and semicolon-separated daily time windows, including windows crossing midnight.
- Added monotonic active-session timing with start, pause, resume and stop states.
- Added tick-driven reminder delivery, snooze limits, dismiss/reset behavior, listener events and reminder history.
- Added in-memory stores, local Properties settings persistence, history filtering, CSV export and integration diagnostics.
- Added a UI-neutral facade and composition module. No scheduler or background thread is started; the host must call `tick()`.

### Explicit limits

No Forge/Minecraft hooks, launcher/HUD notification adapter, sound, real gameplay monitoring, weekday calendar, persistent history, Supabase, AlphaClient Core, `development`, AlphaLauncher or rank/staff integration was added. No compilation or automated tests were run; Java 8/Forge compatibility and runtime behavior are unverified.


## Budget Request Tracker

Folder: `Prototypes/BudgetRequestTracker/`

Expanded the original request-state tracker into a standalone budget request, review, allocation and expenditure workflow. Added 39 Java files and a dedicated README. The original source is preserved byte-for-byte and removed from `staffops/ideas/` after the prototype copy was committed.

### Java file-by-file inventory

- **BudgetRequestTracker.java** — Exact byte-for-byte copy of the original idea class, retaining its original package, constants, nested Request API and synchronized add/review/snapshot methods.
- **BudgetMoney.java** — Represents monetary values with BigDecimal and a normalized currency code; arithmetic and comparisons reject mixed currencies.
- **BudgetCategory.java** — Defines the request classification categories used by filters and reports.
- **BudgetRequestStatus.java** — Defines the explicit pending, review, changes, approved, rejected and cancelled workflow states.
- **BudgetRequest.java** — Immutable request aggregate containing requester, description, amount, category, timestamps and review metadata.
- **BudgetRequestDraft.java** — Carries untrusted submission fields before validation and persistence.
- **BudgetValidationIssue.java** — Represents one field-specific validation failure.
- **BudgetValidationResult.java** — Provides an immutable collection of validation issues.
- **BudgetRequestValidator.java** — Validates required request fields, non-negative amounts and category selection.
- **BudgetRequestRepository.java** — Defines insert, update, lookup and listing operations for request storage.
- **InMemoryBudgetRequestRepository.java** — Provides synchronized in-memory storage and rejects duplicate request IDs.
- **BudgetApprovalPolicy.java** — Defines the policy boundary for checking whether a request can be approved against available funds.
- **DefaultBudgetApprovalPolicy.java** — Requires a positive request amount, matching currency and sufficient available budget.
- **BudgetReviewerAuthorizer.java** — Delegates review and budget-management authorization to a host permission provider.
- **DenyAllBudgetReviewerAuthorizer.java** — Secure default that refuses every review or budget-management action until a real provider is supplied.
- **BudgetTransitionPolicy.java** — Restricts requests to explicit legal state transitions and prevents reopening terminal decisions.
- **BudgetAuditAction.java** — Enumerates request, review, allocation and expenditure audit event types.
- **BudgetAuditEntry.java** — Stores immutable actor, subject, action, detail and timestamp information for audit history.
- **BudgetAuditRepository.java** — Defines append-only audit storage.
- **InMemoryBudgetAuditRepository.java** — Stores audit records in process memory and returns defensive snapshots.
- **BudgetAllocation.java** — Tracks one budget's limit, reserved approvals, recorded spending and available balance.
- **BudgetAllocationRepository.java** — Defines budget allocation lookup and save operations.
- **InMemoryBudgetAllocationRepository.java** — Provides synchronized in-memory budget allocation storage.
- **BudgetRequestResult.java** — Returns operation success, message, request and optional validation report.
- **BudgetRequestService.java** — Validates submissions, rejects duplicate IDs, creates pending requests and records creation audit events.
- **BudgetReviewService.java** — Authorizes reviewers, enforces legal transitions, validates approvals against available budget, reserves funds and audits decisions.
- **BudgetAdministrationService.java** — Creates and adjusts budget limits after host authorization and records audit events.
- **BudgetExpenditureService.java** — Converts reserved budget into recorded spending after authorization and balance checks.
- **BudgetRequestQuery.java** — Carries optional status, category, requester and currency filters.
- **BudgetRequestQueryService.java** — Filters request snapshots without exposing mutable repository collections.
- **BudgetStatistics.java** — Holds request counts and monetary totals for a single currency.
- **BudgetStatisticsService.java** — Aggregates requested and approved totals by currency without implicit currency conversion.
- **BudgetAuditQueryService.java** — Filters append-only audit records by subject and actor.
- **BudgetCsvExporter.java** — Exports request details in CSV format with escaped text cells.
- **BudgetReportFormatter.java** — Formats a readable budget limit, reserved, spent and available summary.
- **BudgetRequestController.java** — Provides an application-facing submit, review, list and export facade.
- **BudgetDiagnostics.java** — Checks missing integrations, deny-all authorization and basic budget consistency.
- **BudgetRequestModule.java** — Wires repositories and services into a complete in-memory prototype composition root.
- **BudgetRequestDefaults.java** — Centralizes stable module metadata and conservative initial status/access defaults.

### Implemented prototype behavior

- Added immutable request drafts and records, field validation, duplicate-ID protection and typed workflow states.
- Added exact decimal monetary values with currency matching; no floating-point arithmetic is used by the expanded workflow.
- Added reviewer authorization boundary with deny-all default, explicit legal state transitions and approval policy checks.
- Added budget allocations, reservation on approval, and separate authorized expenditure recording.
- Added append-only audit records, request and audit queries, per-currency statistics, CSV export, reporting and diagnostics.
- Added in-memory repositories and a composition root for a standalone prototype.

### Explicit limits

No durable database adapter, Supabase, network API, UI, notifications, payment integration, currency conversion, multi-stage approval quorum, AlphaClient Core, `development`, AlphaLauncher or rank/staff-permission integration was added. No compilation or automated tests were run; Java 8 / Forge compatibility and runtime behavior are unverified.


## Burnout Risk Indicator — Workload and Wellbeing Prototype

Folder: `Prototypes/BurnoutRiskIndicator/`

Expanded the original enabled-flag/string-record foundation into an opt-in, privacy-conscious workload indicator with **48 Java files** and a dedicated README. The original idea source is preserved byte-for-byte in the prototype folder and removed from `staffops/ideas/` only after the prototype tree is created.

### Java file-by-file implementation

- **AggregateReportCsvExporter.java** — Exports aggregate cohort totals only; individual data is deliberately excluded.
- **AggregateReportService.java** — Requires explicit aggregate-read authorization, builds latest-per-subject cohort totals and suppresses reports below a minimum group size of five.
- **AggregateWellbeingReport.java** — Contains cohort-level counts and average score only, with no subject identifiers or individual scores.
- **AssessmentPeriod.java** — Defines the inclusive period used for one risk calculation.
- **BurnoutAccessAuthorizer.java** — Defines host authorization checks for personal reads/writes and aggregate reports.
- **BurnoutClock.java** — Defines an injectable time source for deterministic behavior.
- **BurnoutDashboardService.java** — Requires an affirmative host authorization decision before returning a subject's personal dashboard.
- **BurnoutDashboardSnapshot.java** — Provides a personal dashboard view with latest assessment, trend and recommendations, without staff-ranking fields.
- **BurnoutDiagnostics.java** — Reports invalid settings, in-memory storage, deny-all access and missing host integrations without mutating state.
- **BurnoutObservation.java** — Stores one immutable numeric observation with subject, signal type, source and timestamp; validates basic bounds.
- **BurnoutRecommendation.java** — Represents a non-clinical, actionable workload suggestion.
- **BurnoutRiskIndicator.java** — Exact byte-for-byte copy of the original idea class, retaining its original package, enabled flag and record-management API.
- **BurnoutRiskIndicatorController.java** — Exposes a small application-facing facade for consent, workload observations, check-ins, assessments and personal dashboard reads.
- **BurnoutRiskIndicatorModule.java** — Composes the repositories, services, dashboard, aggregate reports, retention and diagnostics using safe defaults; it does not expose raw repositories through its public facade.
- **BurnoutRiskIndicatorService.java** — Coordinates opt-in/out, consent checks, write authorization, observation validation, optional check-ins and assessment access.
- **BurnoutScoreCalculator.java** — Calculates a transparent weighted-average score from the worst observed value per signal type; returns insufficient data below the configured evidence minimum.
- **BurnoutSettings.java** — Groups module enablement, signal thresholds, retention days and minimum aggregate cohort size.
- **BurnoutSettingsValidator.java** — Validates module settings and the complete threshold configuration.
- **BurnoutSignalSource.java** — Identifies whether an observation came from self-report, manual entry or a future schedule/workload adapter.
- **BurnoutSignalType.java** — Enumerates supported structured workload indicators and the optional self-reported stress rating.
- **BurnoutSubject.java** — Represents a subject by an opaque internal ID rather than a display name.
- **CheckInRepository.java** — Defines storage and retention operations for optional check-ins.
- **ConsentService.java** — Grants, revokes and checks local opt-in consent for each subject.
- **ConsentStatus.java** — Defines not-given, active and revoked consent states.
- **DataRetentionPolicy.java** — Defines a validated retention duration and computes the cleanup cutoff.
- **DataRetentionService.java** — Explicitly purges expired observations, assessments and check-ins without starting a background thread.
- **DenyAllBurnoutAccessAuthorizer.java** — Fails closed by denying every personal and aggregate access request until a trusted provider is supplied.
- **InMemoryCheckInRepository.java** — Provides duplicate-safe, synchronized process-local check-in storage.
- **InMemoryObservationRepository.java** — Provides synchronized process-local observation storage, duplicate-ID rejection and defensive snapshots.
- **InMemoryRiskAssessmentRepository.java** — Stores assessment snapshots in synchronized process-local history.
- **ObservationQuery.java** — Carries an inclusive time interval and optional signal-type filter.
- **ObservationQueryService.java** — Filters one subject's observations and returns chronologically ordered immutable results.
- **ObservationRepository.java** — Defines the subject-scoped observation storage contract and explicit retention deletion.
- **ObservationValidation.java** — Returns an immutable list of observation validation errors.
- **ObservationValidator.java** — Checks timestamps and signal-specific value bounds before storage.
- **RecommendationEngine.java** — Maps high-scoring workload factors to practical schedule, break and support suggestions.
- **RiskAssessment.java** — Stores an immutable assessment, its period, factors, evidence count and timestamp.
- **RiskAssessmentRepository.java** — Defines assessment-history storage and retention operations.
- **RiskAssessmentService.java** — Coordinates consent, observation retrieval, score calculation and assessment persistence.
- **RiskBand.java** — Defines insufficient-data, low, moderate and high workload-strain bands without medical labels.
- **RiskFactor.java** — Stores one explainable signal contribution, observed value, score and rationale.
- **RiskThresholdValidator.java** — Rejects invalid signal limits, score boundaries and evidence-count settings.
- **RiskThresholds.java** — Holds configurable signal reference values, score boundaries and minimum evidence requirements.
- **RiskTrend.java** — Represents the score delta between two comparable assessments.
- **RiskTrendAnalyzer.java** — Compares the two newest assessments and withholds a trend when evidence is insufficient.
- **SystemBurnoutClock.java** — Provides current epoch-millisecond timestamps.
- **WellbeingCheckIn.java** — Stores an optional 1-to-5 self-reported stress rating without free-text or diagnostic questions.
- **WellbeingConsent.java** — Stores immutable consent state and its change timestamp.

### Behavior delivered by the prototype

- Explicit opt-in and revocation; recording and assessment require active consent.
- Structured workload inputs for weekly hours, consecutive work days, night shifts, missed breaks and an optional self-reported stress rating.
- Configurable reference thresholds, evidence minimums and transparent per-signal explanations.
- LOW, MODERATE, HIGH and INSUFFICIENT_DATA results; the score is arithmetic and is not a diagnosis or predictive model.
- Personal dashboard and aggregate report access delegated to a host authorizer that defaults to deny-all.
- Non-clinical recommendations focused on workload distribution, recovery time, breaks and voluntary support.
- Aggregate reporting only for groups of at least five; exports contain aggregate counts only.
- Explicit retention cleanup for observations, check-ins and assessment history.

### Explicit limits and verification

Repositories and consent are in-memory only. No real schedule/workload adapters, staff identity provider, durable persistence, access logging, automatic notifications, manager dashboard, Forge/Minecraft hooks, GUI/HUD/keybind, Supabase, AlphaClient Core, `development`, AlphaLauncher, rank or staff-permission integration was added. The existing WorkloadBalanceBoard, WorkloadBalanceView and WatchtowerShiftTimer ideas remain unchanged and are not connected. No compilation or automated tests were run; Java 8 / Forge compatibility and in-game behavior remain unverified.


## Burn Rate Tracker

Folder: Prototypes/BurnRateTracker/

- BurnRateTracker.java — Preserves the original manual-counter API and delegates to the expanded service.
- BurnRateTrackerService.java — Coordinates validated events, event de-duplication, life transitions, session totals, bounded history, filtered history queries, and retained-history statistics.
- BurnRateLifeTracker.java — Tracks per-life gap, potion, pearl, and kill counters with closed-life and overflow protection.
- BurnRateLifeSnapshot.java — Immutable per-life statistics and consumables-per-kill calculation.
- BurnRateItem.java — Defines the supported resource categories.
- BurnRateEvent.java — Validated immutable event model for confirmed consumption, kills, and life boundaries.
- BurnRateEventSource.java — Future game-event adapter interface; no concrete Forge listener is registered.
- BurnRateSettings.java — Local enable, kill-counting, and history-capacity settings.
- BurnRateSessionSummary.java — Session-wide aggregate snapshot, separate from bounded history.
- BurnRateHistory.java — Thread-safe bounded completed-life history with newest-first defensive reads.
- BurnRateQuery.java — Filters history by minimum kills, maximum consumables, and result limit.
- BurnRateStatistics.java — Aggregate metrics over retained completed lives.
- BurnRateHudModel.java — Renderer-independent current-life presentation data.
- BurnRateReportFormatter.java — Plain-text life/session summary formatting.

The prototype accepts explicit observations; it does not detect item use or kills automatically. A future adapter must provide reliable consumption and kill signals and correct death/respawn/server-transition boundaries. No Forge event registration, HUD renderer, persistence, Supabase, or AlphaClient Core integration is included. Compilation and in-game behavior remain unverified.


## Button Hover Sounds

Folder: `Prototypes/ButtonHoverSounds/`

- **ButtonHoverSounds.java** — Preserves the original public class name and public `enabled` and `volume` fields. Delegates to the expanded service; its no-argument constructor uses a rejecting placeholder backend until a real playback adapter is supplied.
- **ButtonHoverSoundService.java** — Coordinates pointer transitions, detects entry into a different control, resolves category mappings, checks enable state and cooldown, requests sound playback, handles previews, and exposes immutable state snapshots.
- **ButtonHoverCategory.java** — Defines primary, secondary, navigation, toggle, module, tab, destructive, and custom hover categories.
- **ButtonHoverTarget.java** — Identifies an interactive control by stable screen/control IDs and associates its semantic category.
- **ButtonHoverEvent.java** — Represents enter, exit, and screen-change transitions for a future GUI adapter.
- **ButtonHoverMapping.java** — Defines a category sound ID with validated volume multiplier and pitch.
- **ButtonHoverSettings.java** — Stores immutable global enable, master volume, and cooldown settings.
- **ButtonHoverMappingValidator.java** — Validates category mappings before they are stored.
- **ButtonHoverCooldownTracker.java** — Prevents repeated playback for the same control within the configured cooldown and bounds its timestamp map.
- **ButtonHoverAudioBackend.java** — Defines the adapter boundary for actual audio playback; no Minecraft sound engine implementation is included.
- **ButtonHoverSettingsRepository.java** — Defines settings and mapping persistence operations without selecting a storage path or format.
- **InMemoryButtonHoverSettingsRepository.java** — Provides synchronized in-memory settings and mapping storage for prototype use.
- **ButtonHoverSoundResult.java** and **ButtonHoverSoundResultCode.java** — Return typed outcomes for successful playback, preview, disabled state, missing mapping, cooldown, invalid events, and backend rejection.
- **ButtonHoverSoundSnapshot.java** — Exposes an immutable snapshot of settings, configured mappings, and the active hover target.

The prototype is not automatically connected to any Minecraft GUI. A future adapter must provide accurate pointer transitions, stable control identifiers, screen lifecycle callbacks, and a real audio backend. It does not modify or replace AudioPresets or Sounds/Alert Sound. No concrete GUI hook, Mixin, playback implementation, disk persistence, Supabase integration, or AlphaClient Core integration is included. Compilation and in-game behavior remain unverified.


## Calculator Overlay

Folder: `Prototypes/CalculatorOverlay/`

The prototype expands the original guarded arithmetic foundation into a standalone expression calculator core. It supports decimal arithmetic, unary signs, parentheses, operator precedence, division and modulo-by-zero protection, finite-result checks, bounded history, memory, stable formatting, and UI-neutral snapshots.

### Java file inventory

- **CalculatorOverlay.java** — Compatibility facade preserving the original class name, constants, enabled state, options, record storage/search/clear methods, and basic arithmetic methods. Adds an evaluate method without removing the original API.
- **CalculatorEngine.java** — Coordinates expression validation and parsing, converts parser outcomes into immutable results, and rejects non-finite numeric results.
- **ExpressionParser.java** — Implements recursive-descent parsing with parentheses, unary plus/minus, multiplication/division/modulo precedence, and additive operations.
- **CalcResult.java** — Immutable success/failure result containing the original expression, numeric value, and diagnostic message.
- **CalcInputValidator.java** — Limits input to 256 characters and allows only numeric literals, whitespace, parentheses, decimal points, and supported arithmetic operators.
- **CalcHistoryEntry.java** — Immutable expression, numeric result, and timestamp record with constructor validation.
- **CalcHistory.java** — Synchronized bounded newest-first history with defensive unmodifiable snapshots.
- **CalcSettings.java** — Immutable enabled/history settings with a validated history capacity.
- **CalcMemory.java** — Single-value memory with finite-value validation and explicit empty/clear behavior.
- **CalcFormatter.java** — Formats finite results using locale-independent decimal symbols and no grouping separators.
- **CalcController.java** — Application-facing calculation, history, memory, formatting, and settings workflow.
- **CalcSnapshot.java** — Immutable UI-neutral snapshot for future overlay rendering.
- **CalcOperation.java** — Enumerates supported arithmetic operators and their symbols.
- **CalcHistoryQuery.java** — Filters history snapshots by case-insensitive expression text.
- **CalculatorOverlayModule.java** — Composition root wiring default settings and the controller.

### Boundaries

The prototype does not register a Minecraft keybind, install a Mixin, open a GUI, or render an overlay. A Minecraft 1.8.9 GUI/input adapter and approved lifecycle registration are still required. The core uses no Supabase, network service, remote persistence, AlphaClient Core, or AlphaLauncher integration. History and memory are process-local. No compilation or automated tests have been run.


## Calibration Session Mode

Folder: `Prototypes/CalibrationSessionMode/`

- **CalibrationSessionMode.java** — Preserves the original constants and put/get/remove/snapshot API; exposes the expanded service as an additional entry point.
- **CalibrationSessionService.java** — Coordinates draft creation, sample setup, publishing, participant joining, validated submissions, closing, and report generation.
- **CalibrationSession.java** — Owns the session lifecycle, rubric, samples, participants, and submissions.
- **CalibrationSample.java** — Stores an anonymized prompt, evidence list, and hidden reference answer.
- **CalibrationParticipant.java** — Stores participant identity, display label, and join timestamp.
- **CalibrationSubmission.java** — Stores immutable per-criterion scores, rationale, and submission timestamp.
- **CalibrationReferenceAnswer.java** — Stores hidden reference scores and explanatory rationale.
- **CalibrationCriterion.java** — Defines a weighted criterion and accepted integer score range.
- **CalibrationRubric.java** — Provides an immutable collection of uniquely identified scoring criteria.
- **CalibrationScoreCalculator.java** — Compares submitted scores with reference scores and calculates weighted agreement.
- **CalibrationAssessment.java** — Represents a valid or invalid assessment with percentage agreement and criterion deviations.
- **CalibrationAgreementAnalyzer.java** — Calculates mean, median, minimum, and valid/invalid counts without ranking participants.
- **CalibrationAgreementSummary.java** — Stores immutable aggregate agreement statistics.
- **CalibrationSessionStatus.java** — Defines DRAFT, OPEN, and CLOSED lifecycle states.
- **CalibrationSessionSettings.java** — Validates maximum participant and sample limits.
- **CalibrationSessionValidation.java** — Carries immutable validation diagnostics.
- **CalibrationSessionValidator.java** — Checks session setup, participant membership, sample IDs, and criterion score ranges.
- **CalibrationSessionResult.java** — Carries operation status, message, session, and optional validation details.
- **CalibrationSessionRepository.java** — Defines the session persistence boundary.
- **InMemoryCalibrationSessionRepository.java** — Provides synchronized process-local storage.
- **CalibrationSessionReport.java** — Combines session metadata, individual assessments, and aggregate agreement.
- **CalibrationSessionReportFormatter.java** — Formats a readable report and clarifies that agreement is not a staff ranking.

The prototype supports draft/open/closed sessions, shared sample cases, rubric-based participant submissions, weighted agreement scoring, criterion-level deviations, and aggregate reporting. It uses process-local storage only. Supabase, authentication, authorization, audit logging, durable storage, GUI, Forge hooks, and live moderation integration remain external requirements. Agreement statistics must not be used as staff rankings, promotion decisions, or disciplinary outcomes. See the prototype README for the full workflow and verification boundaries.


## CallWheel

Folder: `Prototypes/CallWheel/`

- **CallWheel.java** — Retains the original constructor, default messages, addCallout, setCallout, getCallout, and getCallouts API while delegating to the new service.
- **Callout.java** — Defines an immutable callout with stable ID, message, category, enabled state, and display order.
- **CalloutCategory.java** — Groups callouts into combat, movement, supplies, teamwork, status, and custom categories.
- **CalloutRegistry.java** — Provides synchronized ID-based storage, replacement, removal, lookup, and deterministic ordered listing.
- **CalloutValidator.java** — Rejects blank, oversized, multiline, and control-character callout content.
- **CallWheelSettings.java** — Defines bounded callout count, message/ID lengths, radial radius, and close-after-send behavior.
- **CallWheelPoint.java** — Stores one radial position and its angle relative to the wheel center.
- **CallWheelLayout.java** — Calculates evenly spaced coordinates for enabled callouts without binding to a GUI library.
- **CallWheelState.java** — Exposes immutable wheel visibility and selection state.
- **CallWheelSelectionController.java** — Controls opening, closing, and index-based selection of enabled callouts.
- **CallWheelAction.java** — Captures the immutable callout content and timestamp for an activation attempt.
- **CallWheelDeliveryResult.java** — Reports whether a selected callout was accepted and includes the attempted action.
- **CallWheelMessageSender.java** — Defines the pluggable boundary for sending a callout to a team communication system.
- **CallWheelCommunicationAdapter.java** — Connects callout delivery to the existing AlphaCommunicationCore GENERAL message pipeline.
- **CallWheelSnapshot.java** — Provides GUI-ready callout, selection, and radial-position data.
- **CallWheelService.java** — Coordinates registry, validation, selection, layout, and optional message delivery.
- **CallWheelInputHandler.java** — Defines open, close, slot-select, and confirm input callbacks for future keybind integration.
- **CallWheelResultCode.java** — Defines stable result identifiers for future UI feedback and telemetry.
- **CallWheelHistoryEntry.java** — Captures a timestamped record of a callout activation attempt.

CallWheel provides configurable quick-callouts, deterministic radial positions, input and selection boundaries, immutable activation actions, and an adapter to the existing AlphaCommunicationCore GENERAL message service. The communication core is an in-process logical channel; real Minecraft team chat transport, keybind registration, GUI rendering, authentication, and multiplayer delivery are not implemented. See the prototype README for workflow and verification limits.


## CameraPaths

Folder: `Prototypes/CameraPaths/`

- **CameraPathPoint.java** — Stores validated finite coordinates, yaw, pitch, and non-negative hold duration; calculates 3D distance.
- **CameraPath.java** — Owns an identified path and ordered keyframes with rename, insert, replace, remove, clear, revision, and defensive-copy operations.
- **CameraPathRegistry.java** — Provides synchronized path registration, lookup, update, removal, and defensive listing.
- **CameraPathSettings.java** — Defines path and keyframe limits, minimum segment time, movement speed, and smoothing.
- **CameraPathValidation.java** — Returns an immutable list of validation issues.
- **CameraPathValidator.java** — Checks minimum keyframe count and configured keyframe limits.
- **CameraPathInterpolation.java** — Selects linear or smooth-step interpolation.
- **CameraPathSample.java** — Carries an evaluated camera pose and playback position.
- **CameraPathInterpolator.java** — Interpolates XYZ and shortest-arc yaw/pitch between keyframes.
- **CameraPathTimelineEntry.java** — Describes one segment's start, movement duration, and hold duration.
- **CameraPathTimeline.java** — Builds deterministic movement/hold timing from distance and configured speed.
- **CameraPathPlaybackState.java** — Defines stopped, playing, paused, and completed states.
- **CameraPathPlaybackSnapshot.java** — Exposes immutable playback state, duration, position, and evaluated pose.
- **CameraPathPlaybackController.java** — Handles load, play, pause, stop, seek, time advancement, completion, and pose evaluation without moving Minecraft's camera.
- **CameraPathRecorderState.java** — Defines the manual recording lifecycle.
- **CameraPathRecorder.java** — Records caller-provided poses with bounded capacity and pause/resume/complete/discard operations.
- **CameraPathStore.java** — Defines a replaceable path persistence interface.
- **InMemoryCameraPathStore.java** — Provides synchronized process-local storage with defensive copies.
- **CameraPathResultCode.java** — Defines stable path operation result identifiers.
- **CameraPathResult.java** — Carries operation status, result code, message, and optional defensive path copy.
- **CameraPathSnapshot.java** — Provides immutable registry and playback data for a future UI.
- **CameraPathService.java** — Coordinates path creation, editing, validation, storage, and playback.
- **CameraPathReplayAdapter.java** — Exports keyframes into AlphaReplayCore custom replay events and timeline markers.
- **CameraPaths.java** — Preserves the original nested Point public fields and named-path add/get/list/remove/clear API; adapts legacy points to the expanded model.

CameraPaths preserves the original named-path and nested Point API while adding validated keyframes, configurable limits, timeline construction, linear/smooth-step interpolation, shortest-arc yaw handling, bounded manual recording, playback lifecycle and pose snapshots, an in-memory storage boundary, and an adapter exporting keyframes into AlphaReplayCore custom events and markers. Playback evaluates poses but does not control the Minecraft camera. Automatic sampling, GUI/keybind registration, and durable persistence are not implemented. See the prototype README for details.


## Chat and Sign Formatting Cheat Sheet

Folder: `Prototypes/ChatAndSignFormattingCheatSheet/`

- **FormattingCategory.java** — Defines color, text-style, and reset catalog groups.
- **FormattingCode.java** — Defines all 22 legacy codes, display labels, categories, canonical section-sign sequences, and case-insensitive lookup.
- **FormattingEntry.java** — Stores one immutable code entry with its description and human-readable example.
- **FormattingCatalog.java** — Builds the fixed ordered reference catalog and provides code lookup and immutable listing.
- **FormattingSearchQuery.java** — Carries optional text and category criteria for catalog searches.
- **FormattingSearchService.java** — Searches code, name, description, example, and category without mutating catalog data.
- **FormattingToken.java** — Represents parsed plain-text and formatting-code tokens.
- **FormattingParser.java** — Recognizes section-sign sequences and optionally ampersand sequences while preserving unknown or incomplete input.
- **FormattingStyle.java** — Tracks immutable active color and decoration state and applies color/reset semantics.
- **FormattingPreviewSegment.java** — Associates a text segment with the style active at that point.
- **FormattingPreview.java** — Builds UI-neutral styled text segments from parser tokens.
- **FormattingValidation.java** — Returns immutable validation diagnostics.
- **FormattingValidator.java** — Checks null input, configurable maximum length, and unsupported control characters without silently rewriting input.
- **ChatFormattingContext.java** — Documents chat-specific applicability and the dependency on the actual client/server chat path.
- **SignFormattingContext.java** — Documents sign-specific applicability and the dependency on sign editor, serialization, and server validation.
- **CheatSheetSettings.java** — Stores immutable enable, ampersand parsing, example visibility, and input-length preferences.
- **CheatSheetSnapshot.java** — Provides immutable search and preview data for a future screen.
- **FormattingCheatSheetService.java** — Coordinates catalog search, input validation, preview generation, settings, and snapshots.
- **ChatAndSignFormattingCheatSheet.java** — Preserves the original public enabled and searchQuery fields and exposes the expanded service and chat/sign context descriptions.

The prototype provides a searchable reference for the 16 legacy colors, five style codes, and reset code, plus a parser and UI-neutral preview model. The canonical prefix is `§`; optional `&` parsing is disabled by default. It does not send chat, edit signs, install a GUI or Forge hook, or verify server acceptance. Existing ColorCodePreview and PerPlayerChatColors were not modified. See the prototype README for the full workflow and verification boundaries.


## CPSTestWithHistory — Timed CPS Test and Result History

Folder: `Prototypes/anticheat-clientside/CPSTestWithHistory/`

Expanded the original CPS result/history foundation into a standalone, caller-driven timed test workflow. The prototype does not replace or modify the existing CPSMod HUD, AverageCombatCps, ClickAnalyzer or other click-analysis modules.

**Java files**

- **`CPSTestWithHistory.java`** — Compatibility facade retaining the original Result fields, CPS calculation, addResult and defensive getHistory methods, while exposing the expanded service.
- **`CpsTestClock.java`** — Injectable time-source contract used to make test timing deterministic in future tests.
- **`SystemCpsTestClock.java`** — Default system clock implementation for elapsed-time measurement.
- **`CpsTestState.java`** — Defines IDLE, RUNNING, COMPLETED and CANCELLED test lifecycle states.
- **`CpsTestResultCode.java`** — Defines stable operation and validation codes for CPS test feedback.
- **`CpsTestSettings.java`** — Validates and stores maximum test duration, click count and bounded history capacity.
- **`CpsTestValidation.java`** — Immutable validation outcome containing validity, result code and diagnostic message.
- **`CpsTestValidator.java`** — Validates settings, positive durations, maximum duration and click-count limits.
- **`CpsTestSession.java`** — Tracks one active test, its start/end timestamps, click count and lifecycle transitions.
- **`CpsTestResult.java`** — Immutable completed result containing session identity, timestamps, duration, clicks and calculated CPS.
- **`CpsTestHistory.java`** — Defines replaceable add, snapshot and clear operations for completed test history.
- **`InMemoryCpsTestHistory.java`** — Provides synchronized, bounded, newest-first process-local result history.
- **`CpsTestStatistics.java`** — Stores test count, total clicks, arithmetic average CPS, best CPS and lowest CPS.
- **`CpsTestStatisticsCalculator.java`** — Calculates descriptive history statistics from completed results.
- **`CpsTestSnapshot.java`** — Provides immutable current-test and history data for a future UI.
- **`CpsTestOperationResult.java`** — Carries operation success, stable result code, diagnostic text and optional completed result.
- **`CpsTestService.java`** — Coordinates test start, click recording, finish/cancel, validation, snapshots and bounded history.
- **`CpsTestHistoryQuery.java`** — Defines minimum/maximum CPS filters and a result-count limit.
- **`CpsTestHistoryFilter.java`** — Filters newest-first history snapshots without mutating stored history.
- **`CpsTestReportFormatter.java`** — Formats individual results and aggregate history into locale-stable plain-text reports.
- **`CpsTestInputAdapter.java`** — Defines the caller-driven boundary for forwarding accepted mouse clicks into the service.

**Workflow and boundaries**

- A test is explicitly started, receives click events through `CpsTestInputAdapter`, and is explicitly finished or cancelled.
- Completed results are validated and stored newest-first in a bounded in-memory history. Cancelled tests are not added as completed results.
- CPS is calculated as clicks × 1000 / elapsed milliseconds. History statistics include arithmetic average, best and lowest CPS, plus total clicks.
- History can be filtered by CPS range and result limit. Immutable snapshots and plain-text reports are provided for a future UI.
- The original `CPSTestWithHistory.Result` fields, `getCps()`, `addResult` and `getHistory()` API are retained.
- No Forge listener, GUI, HUD, keybind, persistent storage, Supabase, AlphaClient Core integration, rank/permission changes or AlphaLauncher changes are included.
- Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.


## ChatAutocomplete — Local Chat Suggestion Engine

Folder: `Prototypes/ChatAutocomplete/`

A standalone candidate-matching and suggestion-navigation prototype. It is separate from AutoText and does not insert or send chat messages.

**Java files**

- **`ChatAutocomplete.java`** — Compatibility facade preserving enabled=true and the original record-management API.
- **`ChatAutocompleteRecord.java`** — Immutable candidate value, identity, creation timestamp and insertion order.
- **`ChatAutocompleteRepository.java`** — Storage contract for adding, snapshotting and clearing candidates.
- **`InMemoryChatAutocompleteRepository.java`** — Synchronized insertion-ordered storage preserving duplicate values.
- **`ChatAutocompleteMatchMode.java`** — Prefix, word-prefix and contains matching strategies.
- **`ChatAutocompleteSettings.java`** — Validated matching options and suggestion limits.
- **`ChatAutocompleteQuery.java`** — Full input and cursor-aware prefix model.
- **`ChatAutocompleteMatch.java`** — Matched candidate, match offset and relevance score.
- **`ChatAutocompleteMatcher.java`** — Case-aware matching implementation for the three matching modes.
- **`ChatAutocompleteRanker.java`** — Deterministic score and insertion-order ranking with a result cap.
- **`ChatAutocompleteSuggestion.java`** — Immutable UI-facing suggestion data.
- **`ChatAutocompleteResultCode.java`** — Stable autocomplete outcome codes.
- **`ChatAutocompleteResult.java`** — Immutable search status, message and suggestions.
- **`ChatAutocompleteSnapshot.java`** — UI-neutral enabled state, count, suggestions and selected index.
- **`ChatAutocompleteSelection.java`** — Explicit candidate selection without insertion or sending.
- **`ChatAutocompleteSession.java`** — Suggestion list and wraparound highlighted-index navigation.
- **`ChatAutocompleteController.java`** — Open, navigate, select and close suggestion sessions.
- **`ChatAutocompleteValidator.java`** — Validation boundary for records, queries and settings.
- **`ChatAutocompleteService.java`** — Record management, matching, ranking, search outcomes and snapshots.

**Behavior and boundaries**

- Preserves the original `enabled = true` default and the original record-management API.
- Supports prefix, word-prefix and contains matching, optional case sensitivity, exact-match suppression, minimum query length and a maximum suggestion count.
- Matches only the text before the supplied cursor position. Candidate values and the actual chat input are not modified.
- Ranks matches deterministically and exposes explicit selection/navigation models.
- Uses in-memory storage only. No Forge listener, GUI, keybind, insertion, message sending, server lookup, Supabase or AlphaLauncher integration is included.
- Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.


## ChatBeacon — Chat Coordinate Waypoints

Folder: `Prototypes/ChatBeacon/`

A standalone chat-coordinate parser and local waypoint model. The compatibility facade preserves the original `ChatBeacon` package and `parseFirst` API. It supports multiple coordinate matches, named waypoint capture, distance calculation, filtering and sorting.

**Java files**

- **`BeaconCoordinate.java`** — Immutable integer coordinate, including whether the source supplied a vertical Y axis.
- **`BeaconWaypoint.java`** — Immutable named destination with ID, coordinate, source message and timestamp.
- **`BeaconCoordinateMatch.java`** — Stores one coordinate occurrence and its source-message character offsets.
- **`BeaconParseStatus.java`** — Stable coordinate parser outcome identifiers.
- **`BeaconParseResult.java`** — Immutable parser status, diagnostic message and extracted coordinate matches.
- **`BeaconCoordinateParser.java`** — Extracts bounded two-axis and three-axis signed integer coordinates, supports multiple matches and safely handles numeric overflow.
- **`BeaconPlayerPosition.java`** — Validates finite player coordinates for distance calculations.
- **`BeaconDistance.java`** — Carries horizontal and spatial distances and whether vertical distance was included.
- **`BeaconDistanceCalculator.java`** — Calculates X/Z horizontal distance and optional X/Y/Z spatial distance.
- **`BeaconSettings.java`** — Stores enable state, parser match limit, waypoint capacity, multi-capture and source-message retention options.
- **`BeaconSettingsValidation.java`** — Immutable settings validation report.
- **`BeaconSettingsValidator.java`** — Checks settings presence and supported numeric bounds.
- **`BeaconWaypointRepository.java`** — Defines waypoint add, lookup, snapshot, remove and clear operations.
- **`InMemoryBeaconWaypointRepository.java`** — Synchronized process-local waypoint storage with duplicate-ID protection, capacity enforcement and defensive snapshots.
- **`BeaconCaptureStatus.java`** — Stable outcomes for capture, disabled state, invalid input and storage limits.
- **`BeaconCaptureResult.java`** — Immutable capture status, diagnostic message and successfully stored waypoints.
- **`BeaconWaypointQuery.java`** — Defines name filtering, optional player-position origin and maximum result count.
- **`BeaconWaypointView.java`** — Combines a waypoint with optional calculated distance information.
- **`BeaconWaypointSorter.java`** — Provides deterministic alphabetical and nearest-first ordering.
- **`BeaconWaypointSnapshot.java`** — Immutable enabled state, stored count and filtered waypoint views.
- **`BeaconChatMessage.java`** — Plain chat message model with sender label and receive timestamp, independent of Minecraft classes.
- **`BeaconMessageScanner.java`** — Connects plain chat-message data to the coordinate parser without registering a Forge event.
- **`BeaconWaypointService.java`** — Coordinates capture, parser outcomes, repository storage, filtering, distance calculations and snapshots.
- **`ChatBeacon.java`** — Compatibility facade retaining the original package name, nested Waypoint public fields and parseFirst signature.

**Behavior and boundaries**

- Preserves the original signed one-to-seven-digit coordinate grammar and the original first-match API.
- Interprets two values as X/Z and three values as X/Y/Z; calculates horizontal or spatial distance accordingly.
- Adds multiple-match parsing, source offsets, bounded capture, immutable results, a repository boundary and in-memory storage.
- Supports waypoint name filtering and alphabetical or nearest-first ordering.
- No Forge chat listener, clickable chat component, map/beam renderer, automatic player-position lookup, persistent storage, Supabase, multiplayer synchronization or AlphaLauncher integration is included.
- Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.

## ChatClipboardHistory — Explicit Local Clipboard History

Folder: `Prototypes/ChatClipboardHistory/`

A standalone model and service for retaining text that another caller explicitly submits as copied content. The prototype does not monitor the operating-system clipboard, read clipboard contents, or automatically capture chat messages. A future integration must deliberately pass text to `ChatClipboardHistoryService.capture(..)`.

**Java files**

- **`ClipboardHistoryEntry.java`** — Immutable copied-text record with ID, source label and capture timestamp.
- **`ClipboardCaptureRequest.java`** — Explicit caller-supplied capture request; does not access the operating-system clipboard.
- **`ClipboardCaptureStatus.java`** — Stable result codes for disabled, invalid, duplicate, oversized and successful captures.
- **`ClipboardCaptureResult.java`** — Immutable capture status, diagnostic message and optional stored entry.
- **`ClipboardHistorySettings.java`** — Immutable enable, retention, entry-size, search-limit and privacy settings.
- **`ClipboardHistorySettingsValidation.java`** — Immutable settings validation report.
- **`ClipboardHistorySettingsValidator.java`** — Validates retention, entry-length and search-result bounds.
- **`ClipboardHistoryRepository.java`** — Storage contract for adding, looking up, listing, removing and clearing entries.
- **`InMemoryClipboardHistoryRepository.java`** — Synchronized insertion-ordered repository with defensive snapshots.
- **`ClipboardContentSanitizer.java`** — Pluggable text-sanitization contract.
- **`DefaultClipboardContentSanitizer.java`** — Best-effort redaction of labelled secrets, email addresses and IPv4-looking values.
- **`ClipboardHistoryQuery.java`** — Search criteria including case sensitivity, source-label search and result limit.
- **`ClipboardHistoryMatch.java`** — Matched entry plus an indicator of whether the source label matched.
- **`ClipboardHistorySearchService.java`** — Newest-first bounded text search that leaves stored values unchanged.
- **`ClipboardHistorySortOrder.java`** — Newest-first, oldest-first and alphabetical display-order options.
- **`ClipboardHistorySorter.java`** — Deterministic sorting of defensive list copies.
- **`ClipboardHistorySnapshot.java`** — Immutable UI-neutral snapshot with enabled state, count and entries.
- **`ClipboardHistorySelection.java`** — Explicit entry-selection result; does not write to the system clipboard.
- **`ClipboardHistoryController.java`** — UI-neutral index selection and wraparound navigation for a future history view.
- **`ClipboardHistoryExportFormatter.java`** — Formats selected entries as timestamped plain text for caller-controlled export.
- **`ChatClipboardHistoryService.java`** — Coordinates explicit capture, redaction, deduplication, bounded retention, search and entry management.
- **`ChatClipboardHistory.java`** — Compatibility facade in the original package, preserving the public `enabled` and `searchQuery` fields and defaults.

**Behavior and boundaries**

- Keeps the original idea's enabled default and search-query concept in the source idea file until the final source-removal step; the new prototype uses explicit service settings and query objects.
- Captures only caller-supplied text. No polling, clipboard listener, chat listener or automatic capture is implemented.
- Applies configurable whitespace trimming, consecutive duplicate suppression, maximum entry length and bounded entry count.
- Enables best-effort redaction of labelled secrets, email addresses and IPv4-looking values by default. Pattern matching is not a guarantee that every sensitive value is removed.
- Supports bounded text search, optional source-label search, case sensitivity, deterministic sorting, explicit selection, deletion, clearing and plain-text export formatting.
- Uses synchronized in-memory storage only. Entries are not persisted and are lost when the process exits.
- No Forge event, GUI, keybind, operating-system clipboard API, chat integration, persistent storage, Supabase, telemetry, rank/permission changes, AlphaClient Core integration or AlphaLauncher changes are included.
- Compilation, automated tests, Java 8/Forge compatibility, sanitizer edge cases and in-game behavior have not been verified.



## ChatDetectedEventTimers

Folder: Prototypes/ChatDetectedEventTimers/

- **ChatDetectedEventTimers.java** — Compatibility facade preserving the original case-sensitive manual timer map, its live unmodifiable end-time view, and the original start, remaining-time and remove behavior while exposing caller-driven message processing.
- **ChatDetectedEventTimersService.java** — Coordinates ordered rule evaluation, timer upsert, message validation, timer capacity, expiry cleanup and immutable snapshots; it uses an injectable clock, removes expired timers before capacity checks and guards deadline addition against overflow.
- **ChatEventRule.java** — Immutable rule containing ID, timer name, regular expression, positive duration, enabled state and case-sensitivity option; rejects malformed expressions.
- **ChatEventRuleMatch.java** — Immutable match metadata containing the matched rule ID, timer name and duration without retaining raw chat text.
- **ChatEventRuleMatcher.java** — Evaluates a rule expression against supplied text using the configured case-sensitivity behavior.
- **ChatEventRuleRepository.java** — Storage contract for ordered rule insertion, lookup, removal and snapshots.
- **InMemoryChatEventRuleRepository.java** — Synchronized insertion-ordered process-local rule repository with immutable defensive snapshots.
- **ChatEventTimer.java** — Immutable countdown record containing name, start time, duration, deadline and optional source-message text.
- **ChatEventTimerRepository.java** — Storage contract for timer upsert, case-insensitive lookup, existence, removal and snapshots.
- **InMemoryChatEventTimerRepository.java** — Synchronized insertion-ordered timer repository keyed by normalized case-insensitive names.
- **ChatEventDetectionRequest.java** — Immutable chat-message text and receive timestamp supplied by an external adapter.
- **ChatEventDetectionStatus.java** — Stable processing outcomes for match, no match, disabled state, invalid input and timer-capacity exhaustion.
- **ChatEventDetectionResult.java** — Immutable processing outcome, diagnostic message and defensive list of created or refreshed timers.
- **ChatEventTimerSettings.java** — Immutable validated settings for enable state, source-message retention, maximum timer count and message length.
- **ChatEventTimerSnapshot.java** — Immutable snapshot of rules, timers, enable state and capture timestamp, with a derived active-timer view.
- **ChatEventTimerController.java** — UI-neutral entry point for rule management, supplied message handling, timer removal and snapshot retrieval.
- **ChatEventTimerFormatter.java** — Formats countdowns as MM:SS or H:MM:SS without Minecraft renderer dependencies.
- **ChatEventTimerValidator.java** — Reusable validation for rule fields, regular-expression syntax and bounded chat input.
- **ChatEventTimerClock.java** — Injectable clock interface for deterministic tests and future integrations.
- **SystemChatEventTimerClock.java** — Default clock implementation backed by System.currentTimeMillis().

The prototype uses caller-supplied messages and configurable regular expressions; no server-specific message formats are assumed. Existing ChatEventTimers.java and ChatTimerHud.java idea files were inspected and left unchanged. No Forge listener, GUI, HUD, persistence, Supabase, AlphaClient Core or AlphaLauncher integration is included. Compilation and in-game behavior have not been verified.


## ChatEmojiShortcodes

Folder: `Prototypes/ChatEmojiShortcodes/`

- **ChatEmojiShortcodes.java** — Compatibility facade preserving the original disabled-by-default state, exact nonblank record storage, live unmodifiable record view, and clear operation; exposes the new service and controller separately.
- **EmojiShortcode.java** — Immutable shortcode definition with normalized key, token formatting, replacement value, description and category metadata.
- **EmojiShortcodeCategory.java** — Stable category enum for faces, people, nature, food, activities, travel, objects, symbols and custom definitions.
- **EmojiShortcodeRepository.java** — Storage contract for adding, retrieving, removing, clearing and snapshotting shortcode definitions.
- **InMemoryEmojiShortcodeRepository.java** — Synchronized insertion-ordered repository that normalizes keys, replaces duplicate definitions by key and returns immutable snapshots.
- **EmojiShortcodeSettings.java** — Immutable parsing settings for enable state, case sensitivity, unknown-code preservation, token boundaries and maximum input length.
- **EmojiShortcodeResultCode.java** — Stable parser/import outcome codes covering disabled, invalid, oversized, unchanged and successful operations.
- **EmojiShortcodeMatch.java** — Immutable match metadata recording the matched definition and original input start/end offsets.
- **EmojiShortcodeParseResult.java** — Immutable parse result containing original text, converted text, replacement metadata, status and a diagnostic message.
- **EmojiShortcodeValidator.java** — Validates shortcode keys, replacement values and bounded parser input before service operations.
- **EmojiShortcodeParser.java** — Single-pass token parser supporting configurable case sensitivity, boundary checks and unknown-token preservation without recursively parsing replacement values.
- **EmojiShortcodeService.java** — Coordinates definition management, settings, repository snapshots and parsing; provides dependency injection for future storage or parser implementations.
- **EmojiShortcodeController.java** — UI-neutral facade for catalogue changes, preview parsing, clearing and snapshot retrieval.
- **EmojiShortcodeSnapshot.java** — Immutable catalogue/settings snapshot intended for a future configuration screen.
- **EmojiShortcodeImportResult.java** — Immutable import summary containing imported-entry count and per-line validation errors.
- **EmojiShortcodeImportService.java** — Imports simple key=value lines, skips blank/comment lines and reports malformed or invalid definitions without aborting the entire import.
- **EmojiShortcodeExportFormatter.java** — Exports definitions into a stable key=value text format without file-system access.
- **EmojiShortcodeCatalogSearch.java** — Performs deterministic case-insensitive substring search across shortcode keys, replacement values and descriptions.
- **EmojiShortcodeTextPreview.java** — Provides a read-only before/after preview and replacement count without mutating or sending chat text.

The original facade remains disabled by default and preserves its record-list semantics. The new shortcode catalogue is separate, in-memory and explicitly parsed. Unknown tokens are preserved by default. No Minecraft chat listener, live input replacement, GUI, chat sending, persistence, Supabase, AlphaClient Core or AlphaLauncher integration is included. Compilation and in-game behavior have not been verified.


## ChatHistory prototype

Folder: `Prototypes/ChatHistory/`

- **ChatHistory.java** — Compatibility facade in the original `staffops.ideas` package; preserves the enabled-by-default state and the original `isEnabled`, `setEnabled`, `addRecord`, `getRecords` and `clearRecords` methods.
- **ChatHistoryEntry.java** — Immutable transcript record with stable ID, text, optional source label, timestamp and pin state.
- **ChatHistoryRepository.java** — Storage contract for insertion, lookup, replacement, removal, snapshots and clearing.
- **InMemoryChatHistoryRepository.java** — Synchronized insertion-ordered process-local storage with defensive list snapshots.
- **ChatHistorySettings.java** — Immutable enable, capacity, text-length, source-retention and duplicate-suppression settings.
- **ChatHistorySettingsValidation.java** — Immutable settings validation report.
- **ChatHistorySettingsValidator.java** — Validates supported entry-count and text-length bounds.
- **ChatHistoryClock.java** — Injectable time-source contract for deterministic capture behavior.
- **SystemChatHistoryClock.java** — Default implementation using the system clock.
- **ChatHistoryResultCode.java** — Stable operation outcomes for capture, validation, duplicate handling, lookup and management.
- **ChatHistoryResult.java** — Immutable operation result with diagnostic text and optional affected entry.
- **ChatHistoryQuery.java** — Immutable search criteria for text, source, inclusive time bounds, case sensitivity, pinned-only filtering and result limits.
- **ChatHistoryMatch.java** — Associates a matching entry with the fields that satisfied the search.
- **ChatHistorySearchService.java** — Performs bounded newest-first search over a defensive transcript snapshot.
- **ChatHistorySortOrder.java** — Defines newest-first, oldest-first, source-then-newest and pinned-first ordering.
- **ChatHistorySorter.java** — Applies deterministic sorting to a defensive list copy.
- **ChatHistorySnapshot.java** — Immutable current-state view containing enabled state, configured capacity and retained entries.
- **ChatHistorySelection.java** — Represents successful or unsuccessful stable-ID selection without exposing repository mutation.
- **ChatHistoryTimeRange.java** — Validated inclusive timestamp interval for callers that need an explicit range value.
- **ChatHistoryStatistics.java** — Calculates total, pinned and per-source entry counts from a supplied snapshot.
- **ChatHistoryExportFormatter.java** — Formats entries as timestamped/source-labelled plain text without writing files or accessing the clipboard.
- **ChatHistoryService.java** — Coordinates caller-driven capture, duplicate suppression, bounded retention, pinning, removal, clearing, searching, sorting, statistics and snapshots.
- **ChatHistoryController.java** — UI-neutral entry point for capture, search, list, selection, pinning, management, statistics and export formatting.

**Behavior and boundaries**

- Preserves the original facade API and its enabled-by-default state. The original `getRecords()` behavior remains an unmodifiable defensive snapshot.
- Captures only text explicitly supplied by a caller. The prototype does not register a Forge listener or automatically observe Minecraft chat.
- Uses a bounded in-memory transcript (5,000 entries by default) and rejects lines longer than 12,000 characters by default.
- Supports optional source retention, consecutive duplicate suppression, pinning, removal, clearing, text/source search, inclusive time filtering, case-sensitive search, result limits and deterministic sorting.
- Provides immutable entry, result, match, snapshot, selection and statistics models.
- Uses synchronized in-memory repository operations. Data is lost when the process exits.
- Existing `ChatHistorySearch.java`, `ChatEvidenceSnippetCutter` and `ChatClipboardHistory` were inspected and remain unchanged. This prototype does not replace their distinct search, evidence-snippet or clipboard-history responsibilities.
- No Forge listener, GUI, keybind, automatic chat capture, disk persistence, Supabase, telemetry, rank/permission integration, AlphaClient Core integration or AlphaLauncher changes are included.
- Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.



## ChatHistorySearch prototype

Folder: `Prototypes/ChatHistorySearch/`

- **ChatHistorySearch.java** — Compatibility facade preserving the original 5,000-line bounded add/search/getAll API, case-insensitive substring matching and immutable snapshots; synchronized accessors are added.
- **ChatHistorySearchController.java** — Coordinates advanced query parsing, execution, recent-query history, saved searches and immutable snapshots without owning transcript storage.
- **ChatHistorySearchService.java** — Executes bounded Boolean searches over caller-supplied transcript projections and applies time, pin, term and result limits.
- **ChatSavedSearch.java** — Immutable named query definition with stable ID and update timestamp.
- **ChatSavedSearchRepository.java** — Defines saved-query persistence operations.
- **ChatSearchContext.java** — Combines one search hit with immutable neighboring transcript entries.
- **ChatSearchContextBuilder.java** — Builds bounded context windows around a matched stable entry ID.
- **ChatSearchEntry.java** — Immutable searchable projection containing ID, message, source, sender, timestamp and pin state.
- **ChatSearchField.java** — Defines ANY, TEXT, SOURCE and SENDER search scopes.
- **ChatSearchHighlight.java** — Represents a half-open character range in the matched entry.
- **ChatSearchHistory.java** — Maintains bounded recent query history in newest-first order.
- **ChatSearchJoin.java** — Defines AND and OR Boolean joins.
- **ChatSearchMatch.java** — Stores an immutable hit, relevance score and highlight positions.
- **ChatSearchMatcher.java** — Evaluates scoped terms, negation, Boolean joins and matching modes while returning highlight offsets.
- **ChatSearchMode.java** — Defines substring, exact, prefix and regular-expression term modes.
- **ChatSearchPage.java** — Carries one immutable page and navigation metadata.
- **ChatSearchPaginator.java** — Slices result lists into bounded zero-based pages.
- **ChatSearchQuery.java** — Stores immutable terms, inclusive time bounds, pinned-only filtering and result limit.
- **ChatSearchQueryParser.java** — Parses quoted phrases, field prefixes, exact/prefix/regex modifiers, negation and OR joins.
- **ChatSearchResult.java** — Carries stable status, diagnostic text, bounded hits and total count.
- **ChatSearchResultFormatter.java** — Formats result hits as plain text with optional timestamps and sender labels.
- **ChatSearchSettings.java** — Defines enable state and limits for query length, terms, results and saved queries.
- **ChatSearchSettingsValidator.java** — Validates supported settings ranges and returns immutable error messages.
- **ChatSearchSnapshot.java** — Provides immutable settings and saved-query state.
- **ChatSearchSorter.java** — Sorts defensive copies by time, relevance or sender with timestamp tie-breaking.
- **ChatSearchStatus.java** — Defines stable search and validation outcomes.
- **ChatSearchTerm.java** — Represents one immutable field-scoped term with mode, Boolean join, negation and case policy.
- **InMemoryChatSavedSearchRepository.java** — Provides synchronized insertion-ordered process-local saved-query storage.

The prototype preserves the original `com.alpharip.staffmod.staffops.ideas.ChatHistorySearch` facade and its bounded, case-insensitive substring API. Its advanced controller accepts caller-supplied transcript projections and supports quoted phrases, `text:`, `source:` and `sender:` scopes, exact (`=`), prefix (`^`) and regex (`~`) modes, leading-minus negation, OR joins (AND by default), inclusive time filters, pinned-only filtering, bounded results, relevance/time/sender sorting, pagination, context windows, highlight offsets, recent query history and named saved searches. Saved searches and recent queries are process-local.

No automatic Minecraft chat capture, Forge listener, GUI/HUD, disk persistence, Supabase, telemetry, rank changes, AlphaClient Core integration or AlphaLauncher changes are included. Compilation, tests, Java 8/Forge compatibility and in-game behavior have not been verified.


## ChatKeywordAlerts prototype

Folder: `Prototypes/ChatKeywordAlerts/`

- **ChatKeywordAlerts.java** — Preserves the original facade API and exposes the expanded controller.
- **ChatKeywordMatchMode.java** — Defines contains, exact, prefix, suffix and regex matching modes.
- **ChatKeywordAlertAction.java** — Defines notification, sound and combined alert intent.
- **ChatKeywordRule.java** — Immutable keyword rule with matching, priority and cooldown configuration.
- **ChatKeywordRuleRepository.java** — Defines keyword rule storage operations.
- **InMemoryChatKeywordRuleRepository.java** — Synchronized process-local keyword rule repository.
- **ChatKeywordAlertRequest.java** — Caller-supplied chat message and metadata.
- **ChatKeywordMatch.java** — Matched rule and original message offsets.
- **ChatKeywordMatcher.java** — Five-mode matching engine with safe invalid-regex handling.
- **ChatKeywordAlert.java** — Immutable generated alert event.
- **ChatKeywordAlertStatus.java** — Stable processing and management status values.
- **ChatKeywordAlertResult.java** — Immutable processing result and alert list.
- **ChatKeywordAlertSettings.java** — Global enable state and bounded processing settings.
- **ChatKeywordAlertSettingsValidation.java** — Immutable settings validation report.
- **ChatKeywordAlertSettingsValidator.java** — Validates all supported settings bounds.
- **ChatKeywordAlertHistoryRepository.java** — Alert-history storage contract.
- **InMemoryChatKeywordAlertHistoryRepository.java** — Bounded synchronized process-local alert history.
- **ChatKeywordAlertClock.java** — Injectable time-source contract.
- **SystemChatKeywordAlertClock.java** — System time-source implementation.
- **ChatKeywordCooldownTracker.java** — Per-rule cooldown tracking and reset operations.
- **ChatKeywordAlertService.java** — Rule evaluation, ordering, cooldown, alert creation and management service.
- **ChatKeywordAlertQuery.java** — Alert-history search filters and bounds.
- **ChatKeywordAlertSearchService.java** — Newest-first alert-history search.
- **ChatKeywordAlertSnapshot.java** — Immutable settings, rule and alert snapshot.
- **ChatKeywordAlertFormatter.java** — Plain-text alert-history formatter.
- **ChatKeywordAlertController.java** — UI-neutral controller for processing, rule management, search and export.
- **ChatKeywordAlertImportResult.java** — Import count and per-line errors.
- **ChatKeywordAlertImportService.java** — Line-oriented keyword rule importer.
- **ChatKeywordAlertExportFormatter.java** — Pipe-delimited rule export formatter.
- **ChatKeywordAlertRuleSearch.java** — Keyword rule catalogue search.

The prototype evaluates caller-supplied chat messages, supports five match modes, rule priorities, independent cooldowns, bounded alert history, rule search and text import/export. Alert actions are metadata only; no notification or sound adapter is included. The original facade API is preserved. The existing ChatFilter and ChatMentionAlerts files were inspected and left unchanged. No Forge integration, persistence, Supabase, rank changes, Core or AlphaLauncher changes were made. Compilation and runtime behavior remain unverified.


## ChatManager prototype

Added `Prototypes/ChatManager/` as a generic chat-module coordination layer. It provides deterministic module registration and processing, enabled/disabled state, transformation and consume outcomes, exception isolation, bounded in-memory diagnostics, event search and export. It does not yet include Forge runtime hooks or adapters for existing chat prototypes.

### Java file inventory

- `ChatManager.java` — Compatibility facade in the original package; preserves enabled state and legacy record methods while exposing the new service/controller.
- `ChatModule.java` — Defines the minimal contract for independently implemented chat modules.
- `ChatModuleState.java` — Defines enabled and disabled registry states.
- `ChatMessage.java` — Immutable normalized message value carrying identity, text, sender, source and timestamp.
- `ChatMessageContext.java` — Shares a message and immutable string attributes with each module invocation.
- `ChatModuleAction.java` — Defines PASS, CONSUME, TRANSFORM, ALERT and ERROR outcomes.
- `ChatModuleResult.java` — Represents a module outcome and optional replacement text, with factory methods.
- `ChatManagerSettings.java` — Stores immutable global enablement, stop-after-consume, event retention and capacity settings.
- `ChatManagerSettingsValidation.java` — Returns immutable settings validation errors.
- `ChatManagerSettingsValidator.java` — Validates module, event and message-length bounds.
- `ChatManagerResultCode.java` — Defines stable operation result codes.
- `ChatManagerResult.java` — Carries registration and module-state operation status.
- `ChatManagedModule.java` — Pairs a module with its manager-controlled state and registration timestamp.
- `ChatModuleRegistry.java` — Provides synchronized registration, removal, enablement and defensive snapshots with a fixed capacity.
- `ChatManagerClock.java` — Injectable clock interface for event timestamps and deterministic tests.
- `SystemChatManagerClock.java` — Supplies wall-clock time through the clock interface.
- `ChatManagerEvent.java` — Immutable record of one module execution, action, timestamp and detail.
- `ChatManagerEventRepository.java` — Defines bounded event-history storage operations.
- `InMemoryChatManagerEventRepository.java` — Implements synchronized bounded in-memory event retention.
- `ChatModuleExecution.java` — Captures an individual module's outcome and elapsed time.
- `ChatPipelineResult.java` — Aggregates ordered module executions, effective message text and consumption state.
- `ChatManagerPipeline.java` — Orders enabled modules, executes them, applies transformations/consumption and isolates module exceptions.
- `ChatManagerEventIdSequence.java` — Provides synchronized monotonically increasing event identifiers.
- `ChatManagerDiagnostics.java` — Summarizes module counts, module IDs and retained event count.
- `ChatManagerService.java` — Coordinates registry, pipeline, settings, clock and event repository.
- `ChatManagerController.java` — Exposes UI-neutral module management, processing, search, export and diagnostics operations.
- `ChatManagerSnapshot.java` — Provides immutable point-in-time settings, module and event views.
- `ChatManagerEventQuery.java` — Defines optional module/action/inclusive timestamp filters.
- `ChatManagerEventSearchService.java` — Searches retained events and returns newest-first immutable results.
- `ChatManagerEventFormatter.java` — Formats event history as readable plain text without performing file I/O.


## ChatMentionAlerts prototype

Added `Prototypes/ChatMentionAlerts/` for explicit rule-based player-name and alias detection. The prototype includes token matching, per-rule cooldowns, alert records, bounded history, search, import/export helpers and statistics. It does not include automatic Forge chat interception or notification rendering.

### Java file inventory

- `ChatMentionAlerts.java` — Compatibility facade preserving the original enabled flag and record methods while exposing the new service and controller.
- `MentionMatchMode.java` — Defines exact-token, prefix-token and contains matching semantics.
- `MentionAlertType.java` — Classifies direct, alias and broadcast mention alerts.
- `MentionRule.java` — Immutable configurable mention rule with token, owner, priority, match mode, case sensitivity and cooldown.
- `MentionRuleRepository.java` — Defines rule persistence operations.
- `InMemoryMentionRuleRepository.java` — Provides synchronized insertion-ordered in-memory rule storage.
- `MentionRuleValidator.java` — Validates rule IDs, token lengths and cooldown bounds.
- `MentionDetectionRequest.java` — Carries explicit caller-supplied chat text and metadata.
- `MentionMatch.java` — Stores the matched token and its original message offsets.
- `MentionDetectionResult.java` — Returns matched mentions and rules suppressed by cooldown.
- `MentionTokenMatcher.java` — Finds token matches while applying configured boundaries and case handling.
- `MentionCooldownTracker.java` — Tracks per-rule alert cooldown timestamps.
- `MentionAlert.java` — Immutable alert record containing sender, source, rule and match location.
- `MentionAlertRepository.java` — Defines alert-history storage operations.
- `InMemoryMentionAlertRepository.java` — Implements synchronized bounded in-memory alert history.
- `ChatMentionAlertSettings.java` — Stores global enablement, multiple-alert behavior and capacity limits.
- `ChatMentionAlertSettingsValidator.java` — Validates global rule, alert and message-size limits.
- `MentionDetectionStatus.java` — Defines processed, disabled and invalid-input outcomes.
- `MentionDetectionResponse.java` — Combines detection status, matches and generated-alert count.
- `MentionAlertIdSequence.java` — Generates synchronized monotonic alert IDs.
- `MentionDetectionService.java` — Evaluates enabled rules in priority order and applies per-rule cooldowns.
- `MentionAlertSearchQuery.java` — Defines optional alert search filters.
- `MentionAlertSearchService.java` — Searches alerts by token, sender, rule, category and time range.
- `MentionAlertFormatter.java` — Formats alert records as plain text.
- `ChatMentionAlertService.java` — Coordinates rules, detection, cooldowns, settings and alert history.
- `ChatMentionAlertSnapshot.java` — Provides immutable snapshots of settings, rules and alert history.
- `ChatMentionAlertController.java` — Exposes UI-neutral rule management, detection, history search, export and snapshots.
- `MentionRuleImportResult.java` — Reports imported rule count and line-specific errors.
- `MentionRuleImportService.java` — Imports six-field pipe-delimited rule definitions with per-line validation.
- `MentionRuleExportFormatter.java` — Exports rule definitions to the documented text format.
- `MentionRuleSearchService.java` — Searches rule IDs, tokens and owner labels.
- `MentionRuleDefaults.java` — Creates explicit player-name and alias rule presets.
- `MentionAlertStatistics.java` — Stores immutable totals grouped by alert category.
- `MentionAlertStatisticsService.java` — Calculates alert counts by category.
- `MentionAlertDeduplicator.java` — Extracts unique rule IDs from one detection result.


---

## ChatSearch prototype

Folder: `Prototypes/ChatSearch/`

- **ChatSearch.java** — Compatibility facade preserving the original enabled and record-management methods while exposing the expanded controller.
- **ChatSearchController.java** — Exposes UI-neutral search and entry-management operations.
- **ChatSearchEntry.java** — Immutable searchable chat entry with stable ID, text, sender, channel and timestamp.
- **ChatSearchExportFormatter.java** — Formats matches as plain text without file I/O.
- **ChatSearchField.java** — Defines ANY, TEXT, SENDER and CHANNEL search scopes.
- **ChatSearchHighlight.java** — Represents a field-aware half-open highlight range, so text, sender and channel offsets remain distinguishable.
- **ChatSearchHistory.java** — Maintains bounded recent-query history.
- **ChatSearchMatch.java** — Combines an entry, relevance score and highlight ranges.
- **ChatSearchMatchMode.java** — Defines contains, exact and prefix matching modes.
- **ChatSearchMatcher.java** — Evaluates AND terms and field scopes while preserving text offsets.
- **ChatSearchPaginator.java** — Creates immutable pages from ordered matches.
- **ChatSearchParseResult.java** — Carries parsed query output or a parser failure.
- **ChatSearchQuery.java** — Stores immutable terms, time bounds, result limit and sort order.
- **ChatSearchQueryParser.java** — Parses quoted phrases, field filters, exact/prefix modifiers and negation.
- **ChatSearchRepository.java** — Defines searchable entry storage operations.
- **ChatSearchResult.java** — Carries immutable result matches, count and status.
- **ChatSearchService.java** — Coordinates parsing, matching, sorting, limits, history and statistics.
- **ChatSearchSettings.java** — Defines enablement and configurable search bounds.
- **ChatSearchSettingsValidation.java** — Carries immutable settings validation errors.
- **ChatSearchSettingsValidator.java** — Validates all configured bounds.
- **ChatSearchSnapshot.java** — Exposes immutable settings, index size and query history.
- **ChatSearchSortOrder.java** — Defines newest, oldest and relevance ordering.
- **ChatSearchSorter.java** — Sorts by relevance or timestamp with stable tie-breaking.
- **ChatSearchStatistics.java** — Reports index and search counts plus elapsed time.
- **ChatSearchStatus.java** — Defines stable search outcomes.
- **ChatSearchSuggestionService.java** — Suggests sender/channel filters from a prefix.
- **ChatSearchTerm.java** — Stores one field-scoped term, matching mode, negation and case policy.
- **InMemoryChatSearchRepository.java** — Implements synchronized bounded process-local storage.

ChatSearch is a standalone, caller-driven search module with quoted phrases, field filters, negation, exact/prefix matching, result sorting and bounded in-memory storage. It is intentionally separate from ChatHistorySearch, which searches caller-supplied transcript projections. No automatic chat capture or Minecraft UI integration is included. Compilation and in-game behavior remain unverified.


---

# ChatSpamFilter Prototype

## Purpose

ChatSpamFilter is a caller-driven, in-memory spam analysis engine for chat messages. It evaluates each supplied message against multiple independent signals, applies configurable category rules, combines weighted scores, and records detections with per-player cooldowns.

It is a detection and decision prototype. A returned spam decision does not itself hide, delete, mute, kick, punish or report a player.

## Detection categories

- **Duplicate:** normalized message equals the player's previous message within the duplicate window.
- **Flood:** the player's message count in the rolling time window exceeds the configured limit.
- **Similarity:** token-set Jaccard similarity with the previous message reaches the configured ratio.
- **Repeated characters:** a consecutive repeated-character run reaches the configured length.
- **Excessive caps:** a message contains enough letters and its uppercase-letter ratio reaches the configured threshold.
- **Link flood:** the number of detected HTTP(S) or www links exceeds the configured limit.

Every category has an independently configurable rule with enabled state, minimum raw signal threshold and score weight. Accepted and detected decisions are returned with findings; only detections that pass the aggregate score threshold are retained in alert history.

## Default settings

- Enabled: `true`
- Aggregate detection score: `60`
- Maximum message length: `12,000` characters
- Maximum tracked players: `2,048`
- Alert history capacity: `2,000`
- Flood window: `5,000 ms`
- Flood message limit: `6` messages (detection begins when the next message exceeds this count)
- Duplicate window: `10,000 ms`
- Similarity threshold: `0.88`
- Repeated-character limit: `8`
- Caps minimum letters: `12`
- Caps ratio threshold: `0.80`
- Link limit: `2`
- Per-player alert cooldown: `3,000 ms`

All settings are validated before the service is created. Category rules default to enabled with threshold 55 and weight 100.

## Architecture and Java inventory

- **ChatSpamFilter.java** — Compatibility facade in the original idea package; preserves enabled and record methods and exposes the expanded spam controller.
- **InMemorySpamHistoryRepository.java** — Implements synchronized bounded history with oldest-entry eviction and defensive snapshots.
- **InMemorySpamRuleRepository.java** — Provides synchronized process-local rule storage and initializes a default rule for every category.
- **SpamCategory.java** — Defines duplicate, flood, similarity, repeated-character, excessive-caps and link-flood detection categories.
- **SpamController.java** — Exposes UI-neutral message processing, rule management, history search/clear, player reset and snapshots.
- **SpamCooldownTracker.java** — Tracks per-player alert cooldown timestamps and supports targeted or global clearing.
- **SpamDecision.java** — Returns an immutable per-message decision, score, findings and diagnostic message.
- **SpamDetector.java** — Evaluates duplicate, near-duplicate, flood, repeated-character, caps and link-flood signals from caller-supplied messages and player state.
- **SpamFinding.java** — Stores a final category, severity, weighted score and human-readable detection detail.
- **SpamHistoryEntry.java** — Stores immutable alert history with player, original message, timestamp, score and findings.
- **SpamHistoryFormatter.java** — Formats alert entries and individual findings as readable timestamped plain text.
- **SpamHistoryQuery.java** — Defines optional player and inclusive timestamp filters plus a result limit.
- **SpamHistoryRepository.java** — Defines append, snapshot, clear and count operations for alert history.
- **SpamHistorySearchService.java** — Searches retained alert history newest-first by player and time range.
- **SpamPlayerState.java** — Tracks a player's rolling message timestamps, previous message and aggregate counters, pruning expired timestamps before each detection evaluation.
- **SpamPlayerTracker.java** — Maintains bounded per-player states, supports targeted player removal and evicts the oldest tracked player when capacity is reached.
- **SpamRequest.java** — Validates and carries a caller-supplied player ID, chat message and timestamp.
- **SpamResultCode.java** — Defines stable processing outcomes for accepted, detected, disabled, invalid, cooldown and limit cases.
- **SpamRule.java** — Defines per-category enablement, minimum raw signal threshold and score weight.
- **SpamRuleRepository.java** — Defines storage operations for category-specific spam rules.
- **SpamService.java** — Coordinates validation, runtime enablement, per-player state, detection, rule thresholds/weights, cooldowns, history and aggregate statistics.
- **SpamSettings.java** — Defines global enablement and bounds for score, message length, players, history, flood window, duplicate window, similarity, caps, links and cooldown.
- **SpamSettingsValidation.java** — Carries an immutable list of settings validation errors.
- **SpamSettingsValidator.java** — Validates numeric ranges and rejects NaN or infinite similarity/caps ratios.
- **SpamSeverity.java** — Defines LOW, MEDIUM, HIGH and CRITICAL severity levels.
- **SpamSignal.java** — Represents a raw detector signal before configurable rule threshold and weight are applied.
- **SpamSimilarity.java** — Calculates token-set Jaccard similarity to detect near-duplicate messages without external libraries; punctuation-only, non-identical messages do not receive a false perfect similarity score.
- **SpamSnapshot.java** — Combines settings, rule definitions, alert history and statistics in an immutable snapshot.
- **SpamStatistics.java** — Reports tracked players, retained alerts, processed messages and detected messages.
- **SpamTextAnalyzer.java** — Counts links, finds repeated character runs, calculates uppercase ratio and normalizes message text.

## Example

```java
SpamSettings settings = SpamSettings.defaults();
SpamService service = new SpamService(
    settings,
    new InMemorySpamRuleRepository(),
    new InMemorySpamHistoryRepository(settings.getHistoryCapacity())
);
SpamController controller = new SpamController(service);

SpamDecision decision = controller.process(
    new SpamRequest("Player123", "SAME MESSAGE SAME MESSAGE", System.currentTimeMillis())
);
if (decision.isSpam()) {
    // A separately approved chat adapter may interpret this decision.
}
```

## Important behavior and limitations

- Callers must supply the player ID, message and timestamp. There is no automatic Minecraft chat capture.
- Flood tracking uses a rolling timestamp deque per player. Out-of-order timestamps are not treated as a supported event-stream ordering guarantee.
- Similarity compares the current message only with the immediately previous message for that player; it is not a full transcript similarity index.
- Link detection is a simple URL-pattern count, not URL reputation or safety analysis.
- Repeated-character and caps checks are heuristic signals and can produce false positives. Thresholds require server-specific tuning.
- Per-player state is bounded; when capacity is reached, the oldest tracked player state is evicted.
- A per-player cooldown suppresses additional history entries during the cooldown; it does not change the message's content or apply a punishment.
- Rules, player state, cooldowns and alert history are process-local and are lost on restart.

## Integration boundaries

- No Forge listener, event-bus registration, Mixin, GUI, HUD or keybind is included.
- No automatic hiding, message cancellation, muting, kicking, banning or staff notification is performed.
- No disk persistence, Supabase, network calls, telemetry or server-side enforcement is included.
- No rank or permission changes, AlphaClient Core integration or AlphaLauncher changes are included.
- Existing ChatFilter, ChatKeywordAlerts, ChatManager, ChatHistory and ChatSearch prototypes are left unchanged.

## Verification

The source and documentation were reviewed for structural consistency. Compilation, automated tests, Java 8 / Forge 1.8.9 compatibility, server-specific threshold suitability and in-game behavior have not been verified.


## ChatTabs prototype

Folder: `Prototypes/ChatTabs/`

- **ChatTab.java** — Immutable tab metadata, ordering, enablement, unread policy and bounded capacity.
- **ChatTabController.java** — UI-neutral facade for tab, rule, receive, history and search operations.
- **ChatTabMatchMode.java** — Supported ANY, CONTAINS, EXACT, PREFIX and REGEX matching strategies.
- **ChatTabMessage.java** — Immutable caller-supplied chat message with ID, sender, channel and timestamp.
- **ChatTabMessageRepository.java** — Per-tab message storage contract.
- **ChatTabRepository.java** — Tab storage contract for insertion, lookup, removal and snapshots.
- **ChatTabResult.java** — Immutable status and diagnostic message.
- **ChatTabRouteResult.java** — Immutable routing result containing destination IDs and matched rule ID.
- **ChatTabRouter.java** — Evaluates rules deterministically and supports first-match or multiple destinations.
- **ChatTabRoutingRule.java** — Immutable prioritized rule mapping a message pattern to a destination tab.
- **ChatTabRuleRepository.java** — Routing-rule storage contract.
- **ChatTabSearchMatch.java** — Search hit associated with its owning tab.
- **ChatTabSearchQuery.java** — Text, optional tab scope, case handling and result limit.
- **ChatTabSearchService.java** — Newest-first search within one or all tab histories.
- **ChatTabService.java** — Coordinates lifecycle, routing, history, unread state, search and snapshots.
- **ChatTabSettings.java** — Immutable global limits, default capacity and routing options.
- **ChatTabSnapshot.java** — Immutable tabs, unread counts and active-tab snapshot.
- **ChatTabStatus.java** — Stable operation outcome identifiers.
- **ChatTabUnreadTracker.java** — Per-tab unread counters and immutable snapshots.
- **ChatTabs.java** — Preserves the original facade API and forwards legacy records into the local all tab.
- **InMemoryChatTabMessageRepository.java** — Bounded synchronized per-tab queues with oldest-message eviction.
- **InMemoryChatTabRepository.java** — Synchronized insertion-ordered tab repository.
- **InMemoryChatTabRuleRepository.java** — Synchronized insertion-ordered rule repository.

The prototype provides caller-driven message routing into configurable tabs, bounded local history, unread tracking and tab-scoped/global search. It has no Minecraft/Forge runtime integration. Compilation and in-game behavior have not been verified.


## ChatTabs prototype — follow-up refinements

- Added controller operations to enable/disable tabs and update their display order.
- Global search now sorts matching messages across all selected tabs by descending timestamp and message ID before applying the result limit.



## ChatTimerHud prototype

Folder: `Prototypes/ChatTimerHud/`

- **ChatTimerHud.java** — Preserves the original start, remaining-time, remove and deadline-snapshot API with synchronized access and overflow-safe deadline addition.
- **ChatTimerHudBarCalculator.java** — Converts timer duration and remaining time into a clamped 0–100 percent elapsed-progress value.
- **ChatTimerHudClock.java** — Defines an injectable time source so countdown presentation can be evaluated deterministically.
- **ChatTimerHudConfig.java** — Defines immutable enablement, visible-row limit, warning threshold, expired-row policy, sorting and style settings.
- **ChatTimerHudController.java** — Exposes UI-neutral configuration, filter, validation, snapshot and render-plan operations.
- **ChatTimerHudDataSource.java** — Defines the read-only integration boundary through which an existing timer engine supplies timer data.
- **ChatTimerHudDisplayEntry.java** — Carries calculated remaining time, effective state, warning flag, formatted text and progress for one HUD row.
- **ChatTimerHudFilter.java** — Defines optional name/source substring filters and inclusion of paused/running timers.
- **ChatTimerHudFormatter.java** — Formats remaining durations as MM:SS or HH:MM:SS without Minecraft dependencies.
- **ChatTimerHudRenderPlan.java** — Provides a renderer-neutral snapshot, style and prepared text lines without drawing anything.
- **ChatTimerHudResult.java** — Carries a stable result code, diagnostic message and optional snapshot.
- **ChatTimerHudResultCode.java** — Defines success, disabled, invalid-configuration and source-unavailable result states.
- **ChatTimerHudService.java** — Builds sorted, filtered, capped HUD snapshots and renderer-neutral lines from source data without mutating timer state.
- **ChatTimerHudSettingsValidation.java** — Carries immutable settings validation errors.
- **ChatTimerHudSettingsValidator.java** — Checks HUD configuration presence and supported row-limit, warning, sort and style constraints.
- **ChatTimerHudSnapshot.java** — Stores an immutable view of visible timer rows, enabled state, capture time and total source timer count.
- **ChatTimerHudSortOrder.java** — Defines remaining-time, name, source and start-time ordering.
- **ChatTimerHudSourceAdapter.java** — Defensively copies and filters null entries from the injected timer data source.
- **ChatTimerHudStyle.java** — Defines colors, source/progress/hour visibility and progress-bar width as presentation settings.
- **ChatTimerHudTimerData.java** — Carries immutable source timer identity, timing, pause state and safe remaining-time calculation.
- **ChatTimerHudTimerState.java** — Defines running, paused and expired display states.
- **SystemChatTimerHudClock.java** — Provides the system wall-clock implementation of the injectable clock contract.

The prototype is a presentation-only layer over caller-supplied timer snapshots. It does not own timer lifecycle operations and currently has no concrete adapter to the existing timer prototypes or live Minecraft HUD integration. Compilation and in-game behavior have not been verified.


## ChatTimestampMod prototype

Folder: `Prototypes/ChatTimestampMod/`

- **ChatTimestampClock.java** — Defines an injectable millisecond clock for deterministic timestamp formatting and snapshots.
- **ChatTimestampConfig.java** — Provides immutable enablement, format, time-zone, visual-style, duplicate-protection and message-type settings.
- **ChatTimestampController.java** — Exposes configuration reads, updates, validation and immutable state snapshots.
- **ChatTimestampDuplicateDetector.java** — Recognizes supported timestamp prefixes at the beginning of formatted chat text to avoid repeated decoration.
- **ChatTimestampEventAdapter.java** — Bridges Forge ClientChatReceivedEvent to the pure service while preserving the original AlphaModule enabled/unlocked gate.
- **ChatTimestampFormat.java** — Defines 24-hour, 12-hour and relative timestamp format choices.
- **ChatTimestampFormatter.java** — Formats a timestamp using the selected pattern and validated time zone, without sharing mutable SimpleDateFormat instances.
- **ChatTimestampMessageType.java** — Classifies player, system and action-bar messages for independent inclusion settings.
- **ChatTimestampMod.java** — Provides a compatibility entry point in the original package and exposes the expanded service and event adapter.
- **ChatTimestampModuleGate.java** — Defines a small module-availability contract for alternate integrations and isolated tests.
- **ChatTimestampRequest.java** — Carries original formatted text, message classification and receipt time into the transformation service.
- **ChatTimestampResult.java** — Returns a typed transformation outcome and either the original or timestamp-prefixed message.
- **ChatTimestampResultCode.java** — Defines prefixed, duplicate, disabled, excluded-message and invalid-request outcomes.
- **ChatTimestampService.java** — Applies configuration, duplicate detection, type filtering and timestamp decoration without depending on Forge.
- **ChatTimestampSettingsValidation.java** — Stores immutable validation errors for timestamp settings.
- **ChatTimestampSettingsValidator.java** — Validates that timestamp configuration and its required format, zone and style are present.
- **ChatTimestampSnapshot.java** — Captures immutable configuration and capture time for settings screens or diagnostics.
- **ChatTimestampStyle.java** — Defines Minecraft color code and prefix/suffix delimiters with length and format validation.
- **ChatTimestampZone.java** — Validates a Java time-zone identifier and provides a fresh TimeZone instance.
- **SystemChatTimestampClock.java** — Supplies the system wall clock through the injectable clock interface.

The prototype decorates incoming chat through a pure timestamp service and a Forge event adapter. It preserves the original AlphaModule enabled/unlocked gate. The adapter defaults to the system local time zone and classifies Forge system/action-bar message types separately. It still requires event-bus registration; compilation and in-game behavior have not been verified.


## ChatTriage prototype

Folder: `Prototypes/ChatTriage/`

- **ChatTriage.java** — Preserves the original Lane, Message, add, getMessages and clear facade while exposing the expanded controller.
- **InMemoryTriageLaneRepository.java** — Stores the five built-in lane definitions in a synchronized enum-keyed repository.
- **InMemoryTriageMessageRepository.java** — Stores bounded per-lane message lists and returns defensive, read-only snapshots.
- **InMemoryTriageRuleRepository.java** — Stores ordered classification rules with synchronized add, lookup, removal and snapshots.
- **SystemTriageClock.java** — Provides system wall-clock timestamps through the injectable clock contract.
- **TriageClock.java** — Defines the time source used by triage operations and deterministic integrations.
- **TriageController.java** — Provides UI-neutral routing, lane/rule management, search, validation, statistics, snapshots and clearing operations.
- **TriageFormatter.java** — Formats a triage message with local time, lane, optional sender and original text.
- **TriageKillAggregator.java** — Groups recent kill events by player within a configured time window and bounds retained events.
- **TriageKillEvent.java** — Represents a structured kill event with player, victim, optional weapon and timestamp.
- **TriageKillGroup.java** — Provides an immutable view of grouped kill events and their count/last timestamp.
- **TriageLane.java** — Defines FACTION, SYSTEM, KILLS, STAFF and OTHER destinations.
- **TriageLaneDefinition.java** — Defines a lane's display name, enabled state and message-retention capacity.
- **TriageLaneRepository.java** — Defines lane-definition lookup, update and snapshot operations.
- **TriageMatchMode.java** — Defines CONTAINS, EXACT, PREFIX and REGEX classification strategies.
- **TriageMessage.java** — Stores immutable message identity, text, sender, source, destination lane and timestamp.
- **TriageMessageRepository.java** — Defines per-lane message insertion, retrieval, global snapshots and clearing.
- **TriageResultCode.java** — Defines stable routing outcomes including disabled, invalid, routed and disabled-lane states.
- **TriageRouteResult.java** — Returns routing status, primary message, all selected destinations and explanatory detail.
- **TriageRule.java** — Defines an immutable classification rule with pattern, lane, matching mode, priority and flags.
- **TriageRuleMatch.java** — Stores the matched rule and the first matched character range.
- **TriageRuleMatcher.java** — Evaluates exact, prefix, substring and regular-expression rules with optional case sensitivity.
- **TriageRuleRepository.java** — Defines rule insertion, removal, lookup and ordered snapshot operations.
- **TriageSearchMatch.java** — Carries a matching message and the matching text range.
- **TriageSearchQuery.java** — Defines optional text, sender, lane, inclusive time range and result limit filters.
- **TriageSearchService.java** — Searches supplied triage messages by text, sender, lane and time, returning newest-first matches.
- **TriageService.java** — Coordinates classification, priority ordering, multi-lane routing, retention, unread counts, configurable kill aggregation, search and snapshots.
- **TriageSettings.java** — Defines global enablement, message bounds, lane capacity, multi-match routing and kill aggregation limits.
- **TriageSettingsValidation.java** — Carries an immutable list of triage settings validation errors.
- **TriageSettingsValidator.java** — Validates triage configuration and positive capacity/time-window limits.
- **TriageSnapshot.java** — Captures immutable settings, lane definitions, rules, messages and unread counters.
- **TriageStatistics.java** — Reports retained message counts per lane.
- **TriageUnreadTracker.java** — Tracks unread counts per lane and resets counts when a lane is marked read.
- **TriageRuleValidation.java** — Carries immutable validation errors for one classification rule.
- **TriageRuleValidator.java** — Checks rule ID and pattern bounds and validates regular-expression syntax before a rule is stored.


Provides caller-driven classification and routing into FACTION, SYSTEM, KILLS, STAFF and OTHER lanes, bounded per-lane history, unread counts, search, structured kill-event aggregation and immutable snapshots. Duplicate retained message IDs are rejected; search sorts matching messages newest-first before applying its limit and preserves original-text offsets. Regex rules are validated before storage, kill aggregation honors its setting and caps retained player groups, and the controller exposes search and unread operations. No Forge listener or live chat UI is included; see the prototype README for exact semantics and limitations.


## ChatWordFilter prototype

Folder: `Prototypes/ChatWordFilter/`

- **ChatWordFilter.java** — Compatibility facade preserving FEATURE_NAME, DESCRIPTION, enablement, options, records, search, word registration, containsBlockedWord and filter; delegates expanded rule management through a controller while preserving legacy substring behavior.
- **ChatWordFilterSettings.java** — undefined
- **InMemoryWordFilterRecordRepository.java** — Implements synchronized bounded process-local record history with oldest-entry eviction.
- **InMemoryWordFilterRepository.java** — Implements synchronized insertion-ordered process-local rule storage with defensive snapshots.
- **WordFilterAction.java** — Defines BLOCK, REPLACE, FLAG and ALLOW outcomes interpreted by the caller; no automatic chat cancellation or UI rendering.
- **WordFilterCategory.java** — Groups rules into GENERAL, PROFANITY, SPAM, ADVERTISING, PERSONAL_INFORMATION and CUSTOM categories.
- **WordFilterController.java** — Provides a UI-neutral API for rule management, message processing, record search, clearing and snapshots.
- **WordFilterDecision.java** — Immutable result containing status, original/output text, displayability, diagnostic message and matched-rule offsets.
- **WordFilterExportFormatter.java** — Formats rule definitions as escaped tab-separated text without writing files or accessing the clipboard.
- **WordFilterMatch.java** — Stores the matched rule and half-open character offsets in the original message.
- **WordFilterMatchMode.java** — Defines SUBSTRING, WHOLE_WORD, PREFIX, EXACT and REGEX matching semantics.
- **WordFilterMatcher.java** — Implements all five matching modes and returns the first matching range, preserving original-text offsets.
- **WordFilterRecord.java** — Stores an immutable record of timestamp, sender, source, original text, matched rule ID and action.
- **WordFilterRecordQuery.java** — Defines optional text, sender, source, timestamp-range and result-limit filters for record search.
- **WordFilterRecordRepository.java** — Defines append, snapshot and clear operations for filter history.
- **WordFilterRecordSearchService.java** — Searches retained records newest-first by text, sender, source and inclusive timestamp range.
- **WordFilterRepository.java** — Defines insertion, lookup, removal, ordered snapshots, clear and count operations for word rules.
- **WordFilterRequest.java** — Carries caller-supplied message text, source, sender and receive timestamp into the service.
- **WordFilterResultCode.java** — Defines stable processing and rule-management outcomes including blocked, replaced, flagged, allowed and validation states.
- **WordFilterRule.java** — Defines immutable rule identity, term, category, matching mode, action, replacement, priority and case/enable flags.
- **WordFilterRuleValidator.java** — Validates rule identity, term bounds, required fields and regular-expression syntax before insertion.
- **WordFilterService.java** — Coordinates validation, deterministic priority ordering, first-match evaluation, action decisions, bounded history, search and snapshots.
- **WordFilterSettingsValidation.java** — Carries an immutable list of settings validation errors.
- **WordFilterSettingsValidator.java** — Checks configured rule, message and history limits against supported ranges.
- **WordFilterSnapshot.java** — Captures immutable settings, ordered rules and retained history for diagnostics or a future settings screen.

The prototype provides caller-driven categorized word filtering, bounded local history, search and export formatting. It preserves the original facade and legacy substring behavior. No live Forge chat interception is included; see the prototype README for exact semantics and limitations.


## AbsorptionTimer prototype

Folder: `Prototypes/AbsorptionTimer/`

- **AbsorptionEffect.java** — Immutable caller-supplied effect identity, player, display label, type, amplifier and start/expiry timestamps.
- **AbsorptionEffectState.java** — Defines ACTIVE, WARNING, EXPIRED and PAUSED presentation states derived from timer data.
- **AbsorptionEffectType.java** — Distinguishes potion absorption, golden apple, enchanted golden apple and custom effect sources.
- **AbsorptionTimer.java** — Keeps the original idea class name and descriptive constants as a compatibility marker; directs callers to the independent service package and does not pretend the old marker performed runtime work.
- **AbsorptionTimerCalculator.java** — Performs pure remaining-time and normalized progress calculations, including paused-time accounting.
- **AbsorptionTimerClock.java** — Injectable millisecond clock boundary for deterministic timing.
- **AbsorptionTimerController.java** — Exposes timer tracking, pause/resume, removal, views, settings, pruning and snapshots to future UI callers.
- **AbsorptionTimerEntry.java** — Stores one effect and pause bookkeeping without mutating the caller's effect model.
- **AbsorptionTimerFormatter.java** — Formats remaining durations as M:SS or H:MM:SS without Minecraft rendering dependencies.
- **AbsorptionTimerHistoryRepository.java** — Defines append, read and clear operations for timer lifecycle history.
- **AbsorptionTimerRecord.java** — Immutable lifecycle audit entry containing timestamp, effect ID, player ID and event type.
- **AbsorptionTimerRepository.java** — Defines storage operations for active and retained absorption timer entries.
- **AbsorptionTimerResult.java** — Carries operation status, effect identity and a diagnostic message.
- **AbsorptionTimerResultCode.java** — Enumerates track, update, removal, pause, resume, capacity and validation outcomes.
- **AbsorptionTimerService.java** — Coordinates validation, bounded tracking, update, pause/resume accounting, expiry state, history, ordering, settings and snapshots.
- **AbsorptionTimerSettings.java** — Immutable configuration for feature enablement, warning threshold, tracked-effect capacity, expired retention and history capacity.
- **AbsorptionTimerSettingsValidation.java** — Returns an immutable collection of configuration validation errors.
- **AbsorptionTimerSettingsValidator.java** — Validates warning threshold and configured tracking/history capacities.
- **AbsorptionTimerSnapshot.java** — Captures settings, presentation views and lifecycle history as defensive immutable lists.
- **AbsorptionTimerView.java** — Combines an entry with derived state, remaining milliseconds and normalized progress for renderers.
- **InMemoryAbsorptionTimerHistoryRepository.java** — Provides synchronized bounded in-memory lifecycle history with oldest-entry eviction.
- **InMemoryAbsorptionTimerRepository.java** — Provides synchronized insertion-ordered in-memory timer storage and defensive snapshots.
- **SystemAbsorptionTimerClock.java** — Supplies wall-clock milliseconds through the injectable clock interface.

Caller-driven absorption-effect timer model with independent effect tracking, pause/resume, warning state, expiry handling, bounded history and immutable snapshots. No Minecraft event detection or HUD integration is included; see the prototype README.


## AccentColorPicker prototype

Folder: `Prototypes/AccentColorPicker/`

- **AccentColor.java** — Immutable RGBA color model with stable ID and display name.
- **AccentColorController.java** — Exposes UI-neutral color, palette, favorite, selection, import/export, search, preset and snapshot operations.
- **AccentColorFormat.java** — Provides #RRGGBB and #AARRGGBB parsing and formatting.
- **AccentColorMath.java** — Pure RGB-to-HSV and HSV-to-RGB conversion with bounded channel conversion.
- **AccentColorPicker.java** — Retains the original idea class name and descriptive constants as a compatibility entry point; the expanded implementation is isolated in the accentcolorpicker package.
- **AccentColorRepository.java** — Defines color lookup, insertion, removal, listing, counting and clearing.
- **AccentColorResult.java** — Carries a stable result code, diagnostic message and affected-item count.
- **AccentColorResultCode.java** — Defines stable outcomes for color/palette management, selection, favorites, imports, validation and capacity.
- **AccentColorSearch.java** — Provides case-insensitive lookup by color ID and display name.
- **AccentColorSelectionRepository.java** — Defines selected-color, recent-color and favorite-color state operations.
- **AccentColorService.java** — Coordinates validation, color and palette storage, duplicate checks, selection, recents, favorites, presets, variants, import/export and snapshots.
- **AccentColorSettings.java** — Immutable picker configuration for enablement, color/palette/recent capacities, name length and duplicate RGB policy.
- **AccentColorSettingsValidation.java** — Carries immutable settings validation errors.
- **AccentColorSettingsValidator.java** — Validates all configured capacities and name-length bounds.
- **AccentColorSnapshot.java** — Provides an immutable aggregate view for a future picker screen.
- **AccentColorValidator.java** — Validates color identity, display name and RGBA channel ranges.
- **AccentContrastChecker.java** — Calculates WCAG relative luminance and contrast ratio for two opaque sRGB colors.
- **AccentContrastResult.java** — Reports contrast ratio and 4.5:1 small-text / 3:1 large-text threshold outcomes.
- **AccentPalette.java** — Immutable named palette containing a defensive color list.
- **AccentPaletteCodec.java** — Imports/exports a bounded, escaped, line-oriented palette text format.
- **AccentPaletteRepository.java** — Defines named palette storage operations.
- **AccentPreset.java** — Defines built-in Ocean, Sunset, Forest, Violet and Monochrome palette presets.
- **AccentThemeVariant.java** — Defines ORIGINAL, LIGHTER, DARKER and MUTED variant operations.
- **AccentThemeVariantGenerator.java** — Creates derived lighter, darker or muted colors without mutating the source.
- **HsvColor.java** — Immutable HSV value with documented hue, saturation and value ranges.
- **InMemoryAccentColorRepository.java** — Provides synchronized insertion-ordered process-local color storage with defensive snapshots.
- **InMemoryAccentColorSelectionRepository.java** — Stores current selection, bounded recent IDs and favorites in process memory.
- **InMemoryAccentPaletteRepository.java** — Provides synchronized insertion-ordered process-local palette storage.

The prototype provides a UI-neutral RGBA/HSV/HEX color engine, named palettes, built-in presets, derived variants, contrast analysis, favorites, recent selections, search, palette import/export, validation and immutable snapshots. Minecraft GUI registration and persistent storage are not included; see the dedicated README.


## AccountSwitcher expansion prototype

Folder: `Prototypes/AccountSwitcher expansion/`

- **AccountActivityEvent.java** — Immutable credential-free switch and metadata activity event.
- **AccountActivityRepository.java** — Defines bounded activity-history storage.
- **AccountActivityType.java** — Enumerates successful/failed switch and metadata preference event types.
- **AccountIdentityHasher.java** — Derives an opaque SHA-256 key from an email when the current bridge exposes no stable account ID; the email itself is not retained.
- **AccountMetadata.java** — Immutable alias, group, favorite, hidden, pinned, usage-counter, note and tag metadata without credentials.
- **AccountMetadataRepository.java** — Defines lookup and mutation of account organization metadata independently of authentication.
- **AccountReference.java** — Runtime-only launcher account identity and display fields; email hint is never written by the metadata store.
- **AccountSwitcherCatalog.java** — Filters hidden accounts and searches/sorts live accounts without changing the existing account source.
- **AccountSwitcherCatalogEntry.java** — Joins a live launcher account reference with optional local organization metadata.
- **AccountSwitcherExpansion.java** — Documents the expansion boundary and preserves the idea class name as a marker.
- **AccountSwitcherExpansionController.java** — Exposes UI-neutral metadata, catalog and history operations for a future panel.
- **AccountSwitcherExpansionResult.java** — Immutable result with status, diagnostic message and opaque account key.
- **AccountSwitcherExpansionResultCode.java** — Stable outcomes for metadata updates, removals, history capture and validation.
- **AccountSwitcherExpansionService.java** — Coordinates metadata, flags, switch outcome recording, catalog generation, history, validation and capacity limits; it does not switch accounts.
- **AccountSwitcherExpansionSettings.java** — Defines enablement and bounded metadata/history/name/tag limits.
- **AccountSwitcherExpansionSettingsValidation.java** — Returns immutable settings validation errors.
- **AccountSwitcherExpansionSettingsValidator.java** — Validates account, history, alias, note and tag capacities.
- **AccountSwitcherExpansionSnapshot.java** — Provides immutable settings, metadata and activity snapshots.
- **AccountSwitcherExportFormatter.java** — Exports credential-free metadata as readable escaped TSV.
- **AccountSwitcherHistoryQuery.java** — Defines optional account/type filters and a bounded activity result limit.
- **AccountSwitcherHistoryService.java** — Searches retained activity newest-first by account and event type.
- **AccountSwitcherMetadataCodec.java** — Parses bounded TSV metadata imports and validates numeric fields.
- **AccountSwitcherSortMode.java** — Defines pinned/favorite, recent, name, usage and failure sorting.
- **InMemoryAccountActivityRepository.java** — Stores bounded newest-first process-local activity history.
- **InMemoryAccountMetadataRepository.java** — Synchronized process-local metadata implementation with defensive list snapshots.

The expansion adds aliases, groups, notes, tags, favorites, pinning, hidden-account state, search/sorting, switch outcome counters and bounded activity history around the existing AlphaClient account switcher. `AccountInfoGui` and `AccountSwitchClient` remain the owners of account display, launcher communication, Microsoft authentication and Minecraft session replacement. The prototype only receives live account references and caller-reported switch outcomes. It stores no credentials or raw email in metadata; repositories are process-local. No GUI hook, persistent storage, Supabase, launcher change or development-branch change is included. Compilation and runtime integration remain unverified.

- Completed the AccountSwitcher expansion metadata import/export path with controller/service entry points, strict TSV header and boolean validation, duplicate-key checks and preflight capacity validation before applying imports.
