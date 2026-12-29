# AlphaClient — Branch Changelog

**Branch:** mod-ideas  
**Repository:** MsAlexTsuki/AlphaClient---Mod  
**Coverage:** Work recorded in the complete mod-ideas branch history and represented in the current branch snapshot.

This changelog records concrete code, modules, prototypes, UI, commands, supporting systems, and repository changes. It is not a feature proposal catalogue. Items are grouped by the work that was created or expanded. Standalone prototypes and idea foundations are labelled as such; their presence does not mean they are integrated into the playable client.

## AlphaClient client, modules and interface

### Main menu and module navigation
- Created the compact AlphaClient main-menu interface and a separate AlphaClient home overlay while preserving the vanilla Minecraft title-screen path where required.
- Added the AlphaClient logo to the client home presentation and corrected its resource path and rendering.
- Added a dedicated home-menu keybind and direct navigation into the existing Mods interface.
- Added HUD preview and drag controls to the compact home overlay.
- Added module-list navigation, category routing, search/filter behavior, scrolling, and module detail/settings entry points.
- Restored the HUD Editor and Profiles entry points after menu layout changes.
- Added a grid layout for StaffMods module buttons and refined the General and Quality category layouts.
- Added shared GUI text/button presentation and normalized labels and capitalization across the client screens.

### HUD modules and editor work
- Added and registered General HUD foundations for Keystrokes, Coordinates, Compass, player/status information, held-item information, combat status, and warning displays.
- Added Armor HUD Info and Potion HUD Info with dedicated renderers, settings screens, editor previews, positioning, and display options.
- Added the Ping HUD with configurable appearance, saved position, editor dragging, and lifecycle registration.
- Added Session Timer and Playtime Tracker HUD modules, including settings, display formatting, editor support, and persistent state.
- Added AFK Timer display controls and background settings.
- Added per-module HUD scale configuration and applied saved scale values to the supported HUD renderers.
- Added editor resize handles and restricted resize controls to visible HUD modules.
- Added HUD color presets and rainbow modes for Armor and Potion HUDs, plus shared palette support for Session Timer.
- Added HUD editor preview handling for disabled modules and corrected positioning at screen edges.
- Added HUD preview and rendering adjustments for armor icons, potion icons, labels, colors, and text alignment.
- Kept public information HUD modules visible in General and separated their settings from restricted StaffMods functionality.

### Commands and in-game controls
- Added a shared AlphaClient command core and command shortcuts for module and HUD control.
- Added /alphahelp with command documentation, GUI access, argument guidance, aliases, and rank-aware command visibility.
- Added /alphaperms and its Founder-only permission-management GUI, including permission lookup, ID/note management, overrides, clearing overrides, rank aliases, and multi-word rank names.
- Added command routes for regular module categories, Beta/Donator categories, StaffMods folders, and individual module actions.
- Added tab completion and argument validation for profile, module, settings, and StaffMods commands.
- Added profile commands for listing, switching, creating, editing, renaming, and deleting named profiles.
- Added HUD Editor and Profiles command entry points.
- Added command permission checks and explicit module-grant handling for command execution.
- Added exception and stack-trace diagnostic command support.

### Profiles, accounts and rank access
- Added and refined profile persistence, profile recovery, Default-profile creation, and duplicate-profile handling.
- Restored profile records across profile stores without overwriting existing profile data.
- Connected Bhop settings to the active profile store and preserved saved preferences during permission refreshes.
- Added Alpha Account session persistence and community-rank/permission synchronization.
- Added display handling for the registered Alpha username and restored session state in the login interface.
- Added community-rank mappings and rank badge assets for Developer, Partner, Media, Famous, and other supported ranks.
- Corrected rank priority, rank labels, rank badge texture paths, texture sizing, alpha blending, and local third-person badge rendering.
- Added multi-rank permission merging while displaying the effective highest assigned rank.
- Added inherited rank access for staff and Donator module categories, plus explicit per-module and per-folder grants.
- Added separate StaffMods access checks and rank-based folder visibility.
- Kept Bhop permission-gated and located under StaffMods → General; removed its separate MOD-menu entry and restricted its HUD preview and dragging to users with Bhop access.
- Added Developer Mode and Developer Studio access controls, diagnostic tools, a live debug overlay, runtime metrics, and an in-client command console.
- Added Founder-only access paths for the private W-Tap assistance feature and protected Founder-only module access from ordinary folder grants.
- Added Platform Admin and Manager rank levels and their StaffMods hierarchy routing.
- Added staff-rank folder ordering and corrected the visibility of management-level folders.

### PvP and legacy visual mechanics
- Added and refined the Legacy PvP module foundation, settings screen, feature status display, and independent feature toggles.
- Added the 1.8.9 blockhit render hook and its persistent setting, with guarded injection and compatibility handling.
- Added legacy bow swing/draw animation controls and render transforms.
- Added legacy food, drink, and potion swing behavior with independent settings and input handling.
- Added legacy fishing-rod animation controls and render-hook work.
- Added missed-swing delay controls and status reporting.
- Added Founder-only W-Tap Assistance settings and input handling, including recording/playback work for the Custom mode.
- Added S-Tap assistance and its Founder-only settings entry.
- Refined swing timing, blockhit targeting, camera-bobbing restoration, and compatibility with obfuscated Minecraft 1.8.9 methods.
- Added the initial combat target-selection foundation and first-pass Aim Assist, Targeting, Attack Timing, and hitbox visualization source.

### Quality modules
- Added Fullbright as a Quality module with a keybind, saved enabled state, and profile-linked settings.
- Added Auto GG with settings, persistence, command controls, event handling, and match-end/kill detection refinements.
- Added Auto Reconnect with settings, commands, registration, and disconnect-screen reconnect controls.
- Added the Quality category module navigation and corrected its module ordering and presentation.

## Staff Operations and StaffMods

### Staff Operations workspace
- Created the Staff Operations entry and dashboard UI.
- Added a dedicated Staff Dashboard screen and separated dashboard navigation from the individual Staff Operations module folders.
- Added interactive Staff Operations module screens and folder routing.
- Added the dashboard command workspace and integrated the CMD view into dashboard navigation.
- Added command parsing, keyboard input, command history, command aliases, and staff-data commands.
- Added private staff notes with create, edit, delete, and permission-checked command operations.
- Added staff presence tracking, heartbeat updates, automatic AFK status, and shared presence display.
- Added staff login/logout activity records, module-open/action records, activity history, and audit-event display.
- Added staff record editing, deletion restrictions, status transitions, record ownership, and management-rank checks.
- Added read-only Investigating views for senior staff and suspect-record command support.
- Added staff display names to operational records and improved dashboard activity filtering.
- Added the Staff Operations data-access and record structure used by the workspace. The branch also contains related migration and policy work; this changelog does not claim that a remote service is available or verified.

### StaffOps source moved into the done collection
The following 35 folders are present under staffops/done in the current branch:

- AimAssist Expansion and AimAssist
- AnvilCost and AnvilCostWarning
- AutoTool
- BlockPlacementPreview
- BuildTimelapse
- CPSMod and ComboCounter
- CommandPalette
- InventorySearch
- PixelGarden
- RecordingStudio
- Store
- WayPoints
- Fight History
- FPS and Ping
- GUI and HUD
- Config and Modules
- Movement, Network, and Optimization
- Permissions
- Profile
- PvP and Quality
- Ranks and RankViewer
- Developer and EasterEggs
- EnchantingName
- WinLossTracker

These folders are recorded as completed/moved StaffOps source collections. Their presence does not by itself certify production integration or successful in-game testing.

## Standalone Java prototype changelog

These entries describe source work added to the standalone prototype collection. They are prototypes, not claims that the features are integrated into the playable AlphaClient.

### 2026-11-28

#### Builder Grid & Ruler Overlay
- Added a world-space building grid with configurable spacing and guide radius.
- Added X/Z measurement guides, block-distance tick marks, and an X/Y/Z ruler HUD.
- Added origin capture, coordinate snapping, a dedicated settings interface, and local settings persistence.
- Bounded ruler rendering to the configured guide area and updated the prototype inventory.
- Source: [prototype implementation](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/dda1668ea59fd85cef41e68f675d5b3b462353c8) · [rendering and inventory refinement](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/614e6354c77e0fc45438cdb7f95d0ab468e075c2)

#### Chunk Borders
- Added vertical chunk-corner pillars and horizontal chunk-boundary lines.
- Added current-chunk highlighting, three visual styles, configurable render distance, visibility controls, and opacity settings.
- Added a dedicated settings interface and local settings storage.
- Preserved the prototype's disabled default and default visual style.
- Source: [Chunk Borders prototype](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/4eb0c96c01bfab68bb14db6e77a542a0b065fda0)

#### Fishing Bite Alarm
- Added fishing-hook movement detection as the trigger for a local sound alert.
- Added adjustable alert interval and volume, a test-sound option, a settings interface, and local settings storage.
- Source: [Fishing Bite Alarm prototype](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/8cb0f99e39dcb440210450831e8c89e163a18aad)

#### Build Symmetry Guides
- Added X-plane, Z-plane, and combined X/Z mirror previews.
- Added configurable guide visibility, guide lines, colors, opacity, and origin controls.
- The prototype renders visual guides only; it does not place or modify blocks.
- Moved the source into the canonical Java prototype directory and updated its documentation.
- Source: [initial prototype](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/40b064f7c684f4f3ad06c2c4104d63ea0ff526e0) · [source move and expansion](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/983fcf0cb0ad295bdad86a473ab39bb56f189abd) · [location documentation](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/85e016e42f16b23ee8093028ee973dafbc1e4f6)

### 2026-11-27

#### Auto Loading Server Profiles
- Added a modular prototype for loading server-specific profiles.
- Expanded its README with a detailed source audit, implementation boundaries, and a sibling-directory inventory.
- Source: [prototype](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/d7e91fd14185beea2673b1320e0c20e4d621eebd) · [documentation](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/ba25bc56f7196c3cb9f3b9d7cc74932469d4ac56)

#### StaffOps prototype handoff
- Moved RecordingStudio and Store source collections into `staffops/done`.
- Moved BuildTimelapse into `staffops/done`.
- Removed a duplicate Resource Pack Search Bar idea entry.
- Source: [RecordingStudio and Store move](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/278d9c8bd83e7d7e2a8d77fc419d84bc20c1d392) · [BuildTimelapse move](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/e52d2be7648df2624a497dd39f65af0cae139f1e) · [duplicate idea removal](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/1bbf61c296382585c0643a74ef3748395f73a383)

### 2026-11-24

#### Bestiary
- Added a kill-based Bestiary foundation with mob kill records.
- Added client-side tracking for kills made by the local player.
- Source: [Bestiary tracking](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/49f5e2fc112dce9dad0f82f575f449ab259ae21) · [local-player kill tracking](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/e89a467182e951abfcfca9131d8fbb4096cdabbe)

#### Lifetime Stats Book
- Added lifetime-stat records, snapshots, tracking, and summary source.
- Source: [Lifetime Stats Book](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/5ba0e565f283e248f435275b9d26de8116bfa42e)

#### Weather-Reactive HUD
- Added a HUD prototype that represents current weather conditions.
- Source: [Weather-Reactive HUD](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/3e266a1b37b33e611b8bf5cc400a2447dfe6c8f0)

#### Pet Memorial and Adventure Diary
- Added pet-death records and memorial-book presentation source.
- Added adventure-entry and event records with diary presentation source.
- Source: [Pet Memorial](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/3d057f5059472a61dcd88286b0e4b0c935a55444) · [Adventure Diary](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/13c1981f7ec52d4e32aa53b95e39acf52dcee35a)

#### ToggleSneak and ToggleSprint
- Added standalone ToggleSneak and ToggleSprint prototype source.
- Separated movement-toggle state from runtime/controller responsibilities and added a dedicated controller.
- Expanded the prototype architecture and documented the enabled-by-default ToggleSprint setting.
- Source: [initial prototype](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/7057dfe1733f1ad917cc7d26273dfe604624ca7f) · [controller](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/bd936601198b7ea725b9f62fe81365d63cecea06) · [architecture documentation](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/0598868f6a7a190644c30db069903619fa27afdf)

### 2026-11-21

#### Hitbox
- Added an isolated Hitbox prototype with its own geometry, module, settings, and renderer source.
- Added visibility restrictions to the prototype.
- Source: [Hitbox prototype](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/a0111369b161a6d7e6258d8ea45430fcf0431439) · [visibility restrictions](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/52a612de5ebd131a0ceb3e0a6d4b393742c4c5bf)

#### Resource Pack Organizer
- Added resource-pack entries, file-management source, category validation, and GUI source.
- Removed the original idea file after the prototype handoff.
- Source: [prototype](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/68d24fb0bec954478d0244948c0644aa9733f015) · [idea-file removal](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/92d2ee7134776ee0bf0ad8d74283bb50cec52749)

#### Base Storage Ledger
- Added a storage index, item records, and search/GUI source.
- Avoided rebuilding the storage index during GUI reads.
- Removed the original idea file after the prototype handoff.
- Source: [prototype](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/1e6e06941630cc02de8697bb31f2323c58a7beaa) · [index-read optimization](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/7002f291a7b54d889089b2d92c72ae4dfb170a5f) · [idea-file removal](https://github.com/MsAlexTsuki/AlphaClient---Mod/commit/c0bdcc5430baba60863e73f766164be19368d480)

### Additional standalone prototype feature changelogs

The entries below describe the source currently present for each named prototype. They are standalone prototype work unless an entry explicitly says otherwise. A source component or GUI does not imply AlphaClient Core registration, production integration, successful compilation, or in-game verification.

#### PvP and combat

##### Aimassist Expansion
- Added a standalone aim-assistance foundation with target selection, target snapshots, rotation calculation, configurable smoothing, selectable modes, settings, and a dedicated GUI.
- Kept the implementation separate from AlphaClient Core; runtime integration and in-game behavior are not verified.

##### Aim Pattern Library
- Added typed aim-pattern records, pattern categories, a registry and service layer, validation, settings, usage statistics, and a dedicated library GUI.
- The prototype provides the data and presentation structure for organizing and reviewing aim patterns; live combat-event collection and client integration are not established by this source entry.

##### Combo Analysis
- Added a standalone combo-analysis source area for collecting and presenting combo-related information.
- The current branch contains the prototype collection, but this changelog does not claim a verified live event pipeline or completed in-game analysis screen.

##### Combo Breaker Cue
- Added a configurable combo-break cue model and settings foundation for identifying a break in an active combo.
- Live event wiring, cue presentation in a running client, and runtime verification remain unconfirmed.

##### Clutch Highlights
- Added clutch-highlight records and highlight-type definitions, with a configuration model for organizing clutch moments.
- Automatic match/event detection, replay capture, and in-game presentation are not claimed as integrated or verified.

##### Opponent Profiles
- Added an opponent-profile data model as the foundation for retaining player-specific combat observations.
- A complete collection pipeline, persistent profile store, and integrated profile viewer are not established by the current source inventory.

##### Duel Statistics
- Added a standalone statistics prototype area for duel-related records and summaries.
- The branch listing does not establish a verified duel-result detector, persistent statistics service, or integrated statistics screen.

##### Aim Trainer and Aim Drift Heatmap
- Added a trainer-oriented source collection for aim practice and visualizing aim movement over a training session.
- The source is kept as a prototype; a verified live capture loop, finished heatmap workflow, and AlphaClient Core integration are not claimed here.

##### Bridge Speed Trainer
- Added a standalone bridge-training source collection intended to support practice-session timing and performance feedback.
- Automatic course detection, scoring accuracy, and in-game behavior remain unverified.

##### Ender Pearl Accuracy Practice
- Added an Ender Pearl practice source collection for recording and reviewing throw accuracy.
- A verified projectile capture pipeline, target-course integration, and final in-game training flow are not claimed.

##### Bow Charge Indicator
- Added a bow-charge indicator source collection for representing bow draw/charge state.
- Live charge sampling, HUD rendering behavior, and module registration have not been verified in-game.

##### Knockback Direction Indicator
- Added a knockback-direction indicator source collection for representing the direction of received knockback.
- The branch contains the prototype area; packet/event accuracy and live HUD behavior remain unverified.

##### Armor Break Prediction
- Added an armor-break prediction source collection for estimating armor durability outcomes.
- The current source presence does not establish a verified prediction model or reliable opponent-armor data feed.

##### Ender Pearl Trajectory Prediction
- Added a trajectory-prediction source collection for estimating an Ender Pearl's path.
- Collision accuracy, server-specific behavior, and live rendering have not been verified.

##### Arrow Tracker
- Added an arrow-tracking source collection for tracking projectile locations and related state.
- Persistent tracking, multi-arrow behavior, and live-world rendering remain unverified.

##### Block Placement Timing
- Added a timing-focused source collection for measuring block-placement intervals.
- Automated event capture, timing accuracy, and a finished HUD/reporting view are not claimed as verified.

##### Block Break Timing
- Added a timing-focused source collection for measuring block-break intervals.
- Automated event capture, timing accuracy, and a finished HUD/reporting view are not claimed as verified.

##### Combat Timer
- Added a combat-timing source collection for tracking combat-related timing state.
- The exact trigger rules, event integration, and live display behavior require runtime verification.

##### LootFeed
- Added a loot-feed model with individual loot entries, a tracker, and a HUD presentation component.
- The source separates event tracking, entry data, and display responsibilities; live loot-event wiring and Core registration are not confirmed.

##### Lifetime Stats Book
- Added typed lifetime counters for player and mob kills, deaths, mining, block placement, crafting, movement, and play time.
- Added a thread-safe counter store, non-negative increments, overflow protection, immutable snapshots, and a tracker API intended for Minecraft/Forge event adapters.
- Automatic event collection, persistence, reset confirmation, a statistics GUI/book item, and AlphaClient Core integration are not included in this prototype stage.

#### HUD and visuals

##### Air HUD
- Added an independent Forge module facade with explicit registration and unregistration.
- Added an underwater air display showing remaining air ticks and a tick-derived seconds estimate, four corner positions, and settings for enablement, label visibility, position, and text color.
- Added local settings persistence at `config/alphaclient/air-hud.properties`; Core registration and in-game verification are not claimed.

##### Biome HUD
- Added a standalone biome-HUD source collection with a module facade, Forge event adapter, renderer, settings GUI, settings model, and local storage.
- The source is structured for biome information presentation; live rendering and client registration remain unverified.

##### Armor Break Warning
- Added a standalone warning module that checks the local player's equipped armor for pieces at or below a configurable remaining-durability threshold.
- Preserved the original 10% default and added selectable thresholds of 5%, 10%, 15%, 20%, and 25%, a HUD warning renderer, settings preview, explicit event registration, and local properties storage.
- This warning observes the local player's armor; it does not predict an opponent's armor break. Core registration and in-game behavior are not verified.

##### Adjustable Rain and Snow Speed
- Added a weather-speed controller, settings model, weather-type representation, immutable snapshots, and a dedicated settings GUI.
- The prototype separates weather-speed configuration from runtime control; actual weather particle behavior and in-game rendering require verification.

##### Adjustable Star Density
- Added star-density settings, style definitions, a controller, immutable snapshots, and a dedicated settings GUI.
- The prototype provides configurable star-density presentation controls; rendering integration and visual behavior remain unverified.

##### Adjust Third Person
- Added a configurable third-person camera-distance controller, options GUI, and camera hooks.
- The source provides a separate camera-options path; compatibility with other camera changes and runtime behavior have not been verified.

##### Block Break Progress Ring
- Added a block-break progress-ring source collection with animation state, configuration, snapshots, a renderer, event adapter, and settings GUI.
- The source separates progress animation and rendering; integration with the live block-breaking overlay and in-game behavior remain unverified.

##### Chunk Borders
- Added vertical chunk-corner pillars, horizontal chunk-boundary lines, and an outline for the player's current chunk.
- Added Default, Minimal, and High contrast styles, configurable render radius, line visibility, current-chunk highlighting, opacity, a settings GUI, and local properties storage.
- Preserved the original disabled default and default style. The module uses explicit start/stop registration and is not registered in AlphaClient Core.

##### Minecraft Window AlphaClient Title Formatting
- Added a window-title controller and formatter with a configurable settings model.
- Added a target abstraction for the LWJGL window title and a resolver for the AlphaClient JAR version.
- Actual window-title updates depend on runtime integration and have not been verified.

##### TimeTill
- Added a time-until display source collection with a formatter, Forge event adapter, renderer, settings GUI, and local settings storage.
- The source separates time formatting, HUD presentation, and event handling; live timing accuracy and Core registration remain unverified.

##### Alert Sounds
- Added a dedicated sound-related prototype source collection.
- The current branch inventory does not establish a complete, verified alert catalogue, trigger pipeline, or settings integration.

##### Customization
- Expanded the standalone customization source collection with theme management, color filters, color-blind accessibility mode, custom block outlines, GUI scale controls, inventory backgrounds, scoreboard styling, dynamic themes, enchantment-glint settings, hotbar presets, HUD alignment/snap guides, one-handed keyboard layout, per-player chat colors, per-screen scaling, PvP HUD editing, tooltip rarity colors, reduced screen shake, selectable heart styles, per-item sensitivity profiles, server-specific keybinds, shareable profiles, transparent hotbar, view-bobbing customization, and water-color/brightness controls.
- These are separate customization foundations; the presence of the source collection does not mean every option is registered in the live client or verified.

##### Achievements and Badges
- Added achievement-entry and checklist models, progress and unlock operations, completed-entry queries, case-insensitive search, session-local settings, and a Minecraft 1.8.9 checklist GUI.
- Added a separate achievement-wall model, entry/snapshot types, sorting, service, settings, and GUI.
- A production achievement catalogue, gameplay event hooks, persistent storage, account synchronization, and Core integration are not included. Badge assets/catalogue presence is not proof of an integrated badge-award system.

##### Alpha Wrapped
- Added annual-period, session, summary, and card models for an Alpha Wrapped recap.
- Added a calculator, service, settings, and GUI source for assembling a yearly activity summary.
- The source inventory does not establish a complete data-collection pipeline or verified recap output in-game.

##### Screenshot Comparison
- Added local PNG/JPEG loading with file, format, and image-size validation.
- Added before/after image pairing and side-by-side, alpha-overlay, and pixel-difference preview modes.
- Added changed-pixel percentage and mean RGB-difference metrics, plus a Minecraft 1.8.9 screen for file paths, loading, comparison, and preview.
- Image processing is local. Settings are in-memory, paths are entered manually, and the difference view is a visual aid rather than forensic image-authenticity analysis.

##### Item NBT Viewer
- Added an item-NBT viewer prototype source area.
- The current source inventory does not establish a verified live item inspection screen, safe NBT rendering, or integration with inventory interactions.

##### Player Direction Viewer
- Added a player-direction viewer prototype source area.
- A live player-direction data adapter, final rendering, and runtime behavior are not confirmed by the current source inventory.

##### Player Connection Viewer
- Added a player-connection viewer prototype source area.
- A verified connection-state source, completed viewer workflow, and in-game integration are not established here.

##### AFK Camera
- Added AFK activity tracking, camera settings and snapshots, a controller, a standalone GUI, and selectable camera styles.
- The source separates activity detection, camera control, and presentation; automatic camera operation and runtime safety have not been verified.

##### ToggleSneak and ToggleSprint
- Added separate ToggleSneak and ToggleSprint modules on a shared movement-toggle contract.
- Added physical input sampling, configurable activation keybindings, vanilla key-state handling, a controller, a Forge client-tick adapter, and an explicit runtime start/stop owner.
- Both modules are enabled by default but start toggled off; activation keybindings are initially unbound. Physical input continues to work, and controlled key states are released when a GUI is open or Minecraft loses focus.
- The runtime is not automatically started or registered in AlphaClient Core. Compilation and in-game input behavior have not been verified.

#### Additional HUD/visual source collections

##### Weather-Reactive HUD
- Added weather-condition definitions and a palette resolver for clear, rain, thunder, and snow conditions.
- Added separate primary, secondary, and accent ARGB palette values and a model exposing the active condition and palette.
- No world-weather adapter, HUD renderer, transition animation, or Core integration is connected yet.

#### Building, inventory, survival, and singleplayer

##### Easy Craft
- Added an Easy Craft prototype source collection for simplifying access to crafting operations.
- The current branch inventory does not establish a verified crafting-screen integration, recipe workflow, or automated crafting behavior.

##### AutoSave
- Added an autosave module facade, Forge event adapter, formatter, settings GUI, HUD, state model, and local settings storage.
- The source separates save-state tracking and presentation; the actual save trigger policy, world-safety behavior, and runtime operation require verification.

##### Animal Breeding Cooldown Timer
- Added animal-breeding records, a tracker, Forge event adapter, settings, HUD, GUI, and local storage.
- The source is structured to track breeding cooldown state and present it to the player; event accuracy and persistence behavior have not been verified in-game.

##### Base Storage Ledger
- Added a storage index that aggregates item totals from remembered chest snapshots, immutable item rows, and minimum-stock thresholds.
- Added a searchable stock overview GUI and local threshold settings.
- Reuses the existing Remember Chest Inventory snapshot/manager rather than adding another chest scanner. Totals are only as current as the latest saved chest snapshots.

##### Remember Chest Inventory
- Added chest-memory entries, item snapshots, a manager, scanner, search, local storage, and a dedicated GUI.
- The source separates chest capture, stored snapshots, searching, and presentation; live chest-event coverage and in-game behavior require verification.

##### Chest Item Total
- Added item-total entry and snapshot models, a scanner, Forge event adapter, renderer, GUI, settings, and local storage.
- The source is structured to calculate and present item totals from chest contents; scan accuracy and runtime integration remain unverified.

##### Remember Villagers
- Added villager-trade records and entries, a registry, capture adapter, Forge event handler, GUI, and local storage.
- The source provides a structure for retaining observed villager trades; complete trade capture and persistence behavior have not been verified in-game.

##### Resource Pack Organizer
- Added scanning for ZIP resource packs and unpacked directories containing `pack.mcmeta`.
- Added category-folder creation, name filtering, guarded moves between the resourcepacks root and one immediate category directory, and a standalone management GUI with search, paging, and move actions.
- Category names are validated and existing destination files are not overwritten. Vanilla Minecraft 1.8.9 does not recursively discover packs in arbitrary category folders, so nested packs will not appear in the vanilla selector without a separate repository integration.

##### Build Symmetry Guides
- Added X-plane, Z-plane, and combined X/Z mirror-coordinate calculations around a configurable origin.
- Added source-to-mirror guide lines, mirrored block outlines, axis lines, color/opacity controls, bounded guide distance, and an origin-adjustment GUI.
- The overlay is visual only and does not place or modify blocks. Settings are stored locally; Core registration and runtime verification are not included.

##### Builder Grid & Ruler Overlay
- Added a horizontal world-space grid around a saved origin and X/Z ruler axes toward the player's current block position.
- Added X/Y/Z offset readouts, configurable spacing and guide radius, origin capture, coordinate snapping, settings GUI, and local settings/origin persistence.
- Preserved the original enabled grid/ruler defaults and spacing-based snapping behavior. The overlay is visual only and does not modify blocks.

##### Fishing Bite Alarm
- Added local fishing-hook sampling and a heuristic detector for a sharp downward bobber-motion impulse while the hook is in water.
- Added a local sound notifier, configurable alert interval and volume, test-sound action, settings GUI, and local properties storage.
- Preserved the original enabled default and 60-second interval. The trigger is heuristic rather than server-confirmed; reliability has not been verified in-game.

##### Pet Memorial
- Added memorial records for pet name, species, owner, world, cause, and timestamp.
- Added an ordered memorial book, a short-inscription formatter, and a recorder API intended for a future tamed-pet death listener.
- Automatic death detection, pet identity/deduplication, GUI, book item, disk persistence, and Core integration are not included.

##### Adventure Diary
- Added typed gameplay events for world entry, kills, deaths, pickups, dimension changes, and boss defeats.
- Added a separate dramatic narrator and an in-memory diary book that stores timestamped entries in insertion order.
- Forge event listeners, date/chapter grouping, GUI, export, disk persistence, and Core integration are not included.

##### Bestiary
- Added a mob-kill logbook model keyed by entity registry ID, retaining first world, first kill time, latest kill time, and credited kill count.
- Added a Forge LivingDeathEvent listener that filters player deaths and deaths not caused by the local player, with explicit standalone registration.
- A visual catalogue, disk persistence, cross-world save policy, Core integration, and verified projectile/indirect-damage attribution are not included.

#### Staff, moderation, and investigation

##### Staff Dashboard Expansion
- The branch contains the named Staff Dashboard Expansion prototype directory, but its current folder contains only a placeholder file.
- No additional dashboard feature implementation is claimed from that directory. The separately documented Staff Operations dashboard work above is existing source and is not silently attributed to this placeholder.

##### Access Review Reminder
- Added access-review entries, reminder logic, local storage, and a dedicated GUI.
- The prototype separates review records, reminder handling, and presentation; scheduled delivery, external identity synchronization, and production staff integration are not established.

##### Acting Rank Assignment
- Added acting-rank entries, status and settings models, a registry, service, validator, and GUI.
- The source provides the structure for temporary/acting rank assignments and validation; live permission enforcement, expiry scheduling, and remote rank synchronization are not claimed.

##### Acknowledgement Tracker
- Added an acknowledgement-tracking prototype source area for recording acknowledgement state.
- A verified notification source, persistent acknowledgement workflow, and staff-dashboard integration are not established by the current source inventory.

##### Active Device List and Global Sign-Out
- Added active-device session records, status/result models, a registry, service, validator, settings, and GUI.
- The source models device/session review and sign-out outcomes; actual account-session revocation requires an external authoritative service and is not implemented or verified by this standalone source.

##### Alpha Crash Reporter
- Added explicit throwable capture and an optional JVM uncaught-exception adapter.
- Added structured reports containing timestamps, client/Minecraft/Forge versions, source, category, severity, module, and environment metadata.
- Added local versioned report storage, history, retention/deletion, fingerprint-based duplicate grouping, heuristic classification, suggested fixes, best-effort privacy redaction, and plain-text export.
- Added history and report-details screens with paged stack-trace output. The reporter is local-only; automatic startup/module instrumentation, remote upload, and Core registration are not included.

##### Case Escalation Timer
- Added a case-escalation timing prototype source area.
- The current source inventory does not establish a verified case lifecycle adapter, scheduled escalation delivery, or integrated staff workflow.

##### Blind Case Review
- Added a blind-case-review prototype source area for separating review from identifying context.
- A complete case-data adapter, reviewer workflow, and verified UI integration are not established by the current source inventory.

##### Appeal Conflict Detector
- Added an appeal-conflict detection prototype source area.
- A verified appeal-record ingestion path, conflict rules, and integrated review workflow are not established by the current source inventory.

##### Punishment Command Preflight
- Added a Forge outgoing-chat observer that intercepts only explicitly configured punishment-command rules.
- Added quoted-argument parsing, target/duration/reason extraction, a review screen, cancel/confirm actions, and an optional local evidence note.
- Confirmation sends the original command unchanged. No server-specific command formats are assumed; rules are configured in code. Rank gating, persistent configuration, evidence upload, and Core/StaffMods registration are not included.

##### Punishment Conflict Detector
- Added immutable punishment records and supported punishment types, plus a detector for overlapping active records.
- A conflict requires the same target (case-insensitive), the same punishment type, and both records to be active, not revoked, and not expired; permanent records use expiry timestamp zero.
- Added a read-only conflict overview GUI. The caller must supply records; automatic history retrieval, punishment mutation, rank enforcement, and Core registration are not included.

##### Player History
- Added local player identity/session summaries with UUID, latest name, first/last observation times, session count, and accumulated observed online duration.
- Added a bounded 500-event timeline, local Properties persistence, a searchable GUI, and a Forge client-tick tracker sampling the visible player list every 20 ticks.
- The first sample is labelled FIRST_OBSERVED; later visible-list transitions are recorded as JOINED/LEFT observations. This is client-observed history only and cannot recover earlier or server-private events.

##### Investigation Case-Management Source
- Added an investigation case-management source collection as a foundation for organizing case-related data and workflows.
- The current source inventory does not establish a complete integrated case lifecycle, remote case service, or verified production investigation workflow.

##### Ally Faction Notes
- Added an ally-faction-notes prototype source area for retaining faction-related notes.
- A verified faction data adapter, synchronized note storage, and integrated staff workflow are not established by the current source inventory.

#### Store, social, and platform

##### AlphaClans
- Added clan creation with validated names/tags and one-clan-per-player membership.
- Added owner, officer, and member roles with permission checks; seven-day invitations with accept/decline and pending-invite limits; membership, promotion/demotion, ownership-transfer, rename, tag-change, and disband operations.
- Added bounded clan-chat history, quoted command parsing/handling, a UI-ready screen snapshot, and versioned local binary persistence with validation and atomic file replacement.
- The prototype uses a local file repository only. Cross-player synchronization, server-authoritative storage, and Minecraft command/GUI/event registration are not included.

##### AlphaCoins
- Added a shared currency core with wallet, validated coin amounts, transaction records, bounded history, service API, versioned local persistence, and legacy wallet migration.
- Added daily challenge definitions/rotation, progress tracking, GUI source, and challenge categories for playtime, block breaking, crafting, and hostile mobs.
- Added command parsing for balance/challenges, account lookup and coin operations through an adapter interface, plus playtime-based recurring rewards and milestones.
- Wallets and challenge/playtime state are local prototype data. Remote account operations, payments, Store entitlements, Supabase, live command registration, and Core integration are not included. The README records that normal challenge progress currently does not automatically claim completed rewards.

##### Alpha Store
- Added the Store navigation/source collection with Addons, Cosmetics, Owned, and Partners sections.
- Added catalogue/detail/search source and migrated cosmetic component files into the catalogue, including optional texture previews, ownership/loadout state, and player-skin preview source.
- Purchase processing, remote entitlements, and live cosmetic attachment are not claimed as implemented.

##### Cosmetics Catalogue
- Added the cosmetics catalogue source as part of the Store prototype, including cosmetic component records and catalogue presentation/source organization.
- Ownership and loadout state are represented locally in the prototype; purchase validation, remote entitlement synchronization, and live attachment are not established.

##### Addons Catalogue
- Added the Addons catalogue section within the Store navigation.
- A complete addon installation/update pipeline, remote catalogue service, and verified addon activation are not claimed by the current source entry.

##### Partners Directory
- Added a Partners directory section within the Store source collection.
- The current source does not establish a verified remote partner feed, application/approval workflow, or synchronized partner data.

##### Account Linking
- Added account-link records, status values, registry, validation, service, settings, and a standalone GUI.
- The source provides a local account-linking model and presentation boundary; identity-provider verification, secure remote linking, and cross-device synchronization are not included or verified.

##### Alpha Policy Website and Policy Documents
- Added the Alpha policy documentation structure and website preview, including policy drafts and a reader layout.
- Publication hosting, a live policy API, and automatic synchronization with client/launcher policy acceptance are not claimed.

##### AlphaCrashReporter
- The AlphaCrashReporter name refers to the same standalone crash-reporting prototype documented above; it is not a second independent reporter implementation.
- Its source includes local report capture, classification, history, export, and report-viewing components; remote telemetry and Core startup integration are not included.


### Detailed StaffOps module work
- **AimAssist Expansion:** added target selection, target snapshots, rotation calculation, smoothing controls, modes, settings, and a standalone GUI.
- **AnvilCost:** added vanilla anvil-cost calculation and compact inventory tooltips; refined enchantment-book previews, XP-cost sorting, and missing-XP information.
- **AutoTool:** added automatic tool selection, settings/navigation, selection refinements, and singleplayer-save-scoped profile handling.
- **BlockPlacementPreview:** added placement preview rendering, settings and command source; refined placement metadata, collision checks, and vanilla block-model handling for non-solid shapes.
- **BuildTimelapse:** added a modular studio with build-area tracking, block/activity analytics, local project persistence, interval-based frame capture, camera paths, timeline models, effects profiles, and export-job metadata.
- **CPSMod and ComboCounter:** added click/combo tracking; ComboCounter also received HUD rendering, a public General module registration, settings, preview dragging, reset support, and saved appearance/position.
- **CommandPalette:** added searchable action navigation and corrected row interaction and mouse-wheel scrolling.
- **InventorySearch:** added search interfaces for player inventory, chests, and Ender Chests, plus settings and persistence.
- **PixelGarden:** added the Pixel Garden source collection, including its feature, commands, animation, and coin-related components.
- **RecordingStudio:** added an OBS-style recording workspace with scenes, sources, a live gameplay preview, video/audio timeline, camera editor, microphone selection and capture, local project storage, crash-recovery checkpoints, asynchronous frame encoding, and MP4/GIF export controls. Export support includes timeline clip timing, resolution/quality presets, progress reporting, cancellation, and external video sources. FFmpeg/FFprobe are external requirements; this prototype is not described as integrated or tested.
- **Store:** added the central Store navigation and Addons, Cosmetics, Owned, and Partners sections; migrated 128 cosmetic component files into the catalogue and added local search, details, optional texture previews, ownership/loadout state, and player-skin preview source. Purchase processing, remote entitlements, and live cosmetic attachment are not claimed.
- **WayPoints:** added local waypoint management with commands, profiles, favorites, history, import/export, route tools, visual customization, and safer persistence.
- **WinLossTracker:** added Practice win/loss tracking, server-address profiles, per-address statistics, profile aliases, explicit result detection, and safer local persistence.
- **EnchantingName:** added vanilla-enchantment clue handling and a text-only clue renderer.
- **FPS, Ping, GUI, HUD, Config, Modules, Movement, Network, Optimization, Permissions, Profile, PvP, Quality, Ranks, RankViewer, Developer, and EasterEggs:** organized their supporting source into the StaffOps done collection.

### Exact standalone prototype folder inventory
AccessReviewReminder; AccessibilityTheme; ActingRankAssignment; ActiveDeviceListGlobalSignOut; AdjustThirdPerson; AdjustableRainAndSnowSpeed; AdjustableStarDensity; Adventure Diary; AfkCamera; Aim Pattern Library; AirHud; AlphaClans; AlphaCoins; AlphaCrashReporter; Analystics; ArrowCounter; AutoLoadingServerProfiles; Badges; Bestiary; BiomeHud; Block Break Ring; BuildSymmetryGuides; BuilderGridAndRulerOverlay; ChestItemTotal; ChunkBorders; Clutch; Combo; Cooldowns; Customization; FishingBiteAlarm; Indicators; Kitmap & HCF; Lifetime Stats Book; LootFeed; MinecraftWindowAlphaClient; OpponentProfiles; Pet Memorial; Predictions; Remember Villagers; Singleplayer; Sounds; Staff Dashboard Expansion; Statistics; TimeTill; Timing; Trackers; Trainers; Viewer; Weather-Reactive HUD; Wrapped; account; achievements; animalbreedingcooldowntimer; armorbreakwarning; autosave; basestorageledger; cases; gui; hitbox; playerhistory; punishmentcommandpreflight; punishmentconflictdetector; rememberchestinventory; resourcepackorganizer; screenshotcomparison; togglesneak.

## StaffOps idea-source foundations

The current branch contains **1,496 Java source files** under staffops/ideas. These are idea/source foundations and are not represented as finished client features. The complete branch snapshot contains **2,688 Java source files**: 733 under `Prototypes`, 1,496 under `staffops/ideas`, 458 under `staffops/done`, and the root `StaffMod.java`.

The idea-source work covers:
- Combat and PvP: aim, rotation, movement, click-pattern, attack timing, reach, knockback, target switching, combat statistics, training, and opponent analysis.
- HUD and visuals: player/world status, coordinates, health, armor, potion effects, inventory, crosshair, hit feedback, rendering options, and customization.
- Minecraft gameplay and quality of life: inventory and crafting helpers, world/building tools, survival counters, resource tracking, server utilities, chat tools, and singleplayer helpers.
- Staff operations: dashboards, shifts, assignments, staff workload, availability, permission review, activity history, notes, reports, moderation, appeals, and governance.
- Anti-cheat and investigation: movement/aim/click/packet analysis, behavioral baselines, anomaly detection, detection rules, alert routing, evidence capture, replay markers, investigation workspaces, and false-positive review.
- Recording and replay: replay capture, timelines, camera controls, event markers, screenshots, GIF/video tools, and streaming overlays.
- Community and social: friends, presence, clans, chat, profiles, sharing, community presets, polls, reputation, and recommendations.
- Platform and account maintenance: account security, recovery, privacy, configuration migration, backups, integrity checks, update safety, diagnostics, and launcher/client synchronization.
- Cosmetics and customization: capes, trails, emotes, names, chat badges, effects, pets, themes, profile presentation, and Store-related systems.
- Founder, management, and governance concepts: privileged-action safeguards, audit history, approval workflows, succession, policy review, incident coordination, and operational dashboards.

The idea-source directory also contains concrete Java foundations for many named concepts, including AlphaClientCoreExperience, AlphaCommunicationCore, AlphaControlCenter, AlphaFriends, AlphaInvestigationStudio, AlphaMediaCore, AlphaModuleManager, AlphaReplayCore, AlphaStaffOperationsCenter, AlphaSystemMonitor, AlphaUpdateChecker, Detection and Evidence components, Replay components, Staff utilities, and the individual gameplay, HUD, social, cosmetic, and moderation features represented by the source files.

## Repository organization and documentation
- Created the mod-ideas workspace and organized the source around the StaffMod package.
- Consolidated standalone prototypes under Prototypes and kept them separate from staffops.
- Kept StaffOps idea-source files under staffops/ideas and moved selected source collections under staffops/done.
- Added and expanded prototype READMEs and implementation checklists.
- Added source inventories and corrected prototype-location documentation.
- Added detailed implementation and integration notes for Auto Loading Server Profiles, Build Symmetry Guides, Builder Grid and Ruler Overlay, Chunk Borders, Fishing Bite Alarm, Recording Studio, Build Timelapse, Store, AlphaClans, AlphaCoins, and other prototypes.
- Added the isolated ForgeGradle build setup for the mod-ideas workspace.
- Added the Alpha policy documentation structure and policy website preview, including policy drafts and the reader layout.

## Verification and integration status
- This changelog describes source and branch history; it does not claim every prototype is connected to AlphaClient Core.
- Prototype READMEs identify the remaining integration boundaries for their respective modules.
- Some prototypes have local models, controllers, GUIs, persistence, or event-adapter source; those components still require the integration and verification described in their documentation.
- The branch snapshot does not establish a successful build or in-game test. No build or runtime test is claimed here.
- Alpha Launcher was not changed as part of this changelog.

### 2026-11-28

#### Risk Mitigation Board
- Added a standalone risk register with categories, severity levels, lifecycle statuses, ownership, due dates, and timestamps.
- Added mitigation-action and staff-note models for tracking response work and investigation context.
- Added board management, validated service operations, filtering, sorting, dashboard summary counts, and CSV export.
- Added versioned local JSON persistence without remote services or Supabase.
- Added an Alpha-styled GUI foundation for creating risks, reviewing summary counts, cycling statuses, and removing records.
- Added an authorization adapter boundary; production access must still be connected to the established StaffMods permission layer. The prototype does not grant permissions.
- Moved the source from `staffops/ideas/RiskMitigationBoard.java` into the standalone `Prototypes/RiskMitigationBoard/` folder and removed the original idea file.
- Compilation, production integration, persistence recovery, and in-game behavior have not been verified.


### 2026-11-28

#### Appeal Review Workspace
- Added a standalone appeal workflow prototype with appeal records, lifecycle statuses, reviewer assignments, evidence references, internal notes, decision records, escalation records, and reopen requests.
- Added queue filtering and sorting models, status summary counts, and service operations for submission, review, decisions, escalation, and reopen-request handling.
- Added versioned local JSON storage for appeal case records only. Evidence, notes, decisions, assignments, escalations, and reopen requests currently remain in memory.
- Added an initial in-game queue interface for submitting appeals, cycling statuses, removing records, and viewing summary counts.
- Added an authorization adapter boundary; production access must be connected to the established StaffMods permission layer. The prototype does not grant permissions.
- Kept the prototype local-only, with no Supabase calls, remote persistence, server integration, or automatic appeal ingestion.
- Moved `staffops/ideas/AppealReviewWorkspace.java` into `Prototypes/AppealReviewWorkspace/` and removed the original idea file. Other Appeal-related idea files were left unchanged.
- Compilation, production integration, permission enforcement, persistence recovery, and in-game behavior have not been verified.

### 2026-11-28

#### Audit Findings Board
- Added a structured audit-finding model with categories, severity levels, workflow statuses, ownership, due dates, and timestamps.
- Added assignment history, internal notes, follow-up actions, evidence-reference metadata, resolution records, and a local change history.
- Added a registry and service layer for creating, updating, assigning, reviewing, resolving, filtering, sorting, and summarizing findings.
- Added dashboard counters for workflow states, critical findings, overdue items, and unfinished actions.
- Added versioned local JSON persistence and CSV export. No Supabase calls, remote persistence, or server integration are included.
- Added an initial in-game queue for creating findings, selecting category and severity, cycling status, removing entries, and viewing summary counts.
- Added an authorization adapter boundary; production access must be connected to the established StaffMods permission layer. The prototype does not grant permissions.
- Preserved the original enabled flag and string-record API in the new board facade.
- Moved `staffops/ideas/AuditFindingsBoard.java` into `Prototypes/AuditFindingsBoard/` and removed the original idea file.
- Compilation, production integration, permission enforcement, persistence recovery, and in-game behavior have not been verified.



### 2026-11-28

#### Incident PostMortem Board
- Added a modular incident postmortem prototype with incident records, categories, severity levels, lifecycle statuses, reporter/owner information, and timestamps.
- Added incident timelines, root-cause analysis, impact assessments, assignment history, corrective/preventive actions, and lessons-learned records.
- Added service operations, input validation, queue filtering and sorting, and dashboard summary counts.
- Added versioned local JSON persistence with temporary-file and backup replacement handling, plus CSV export.
- Added an initial in-game incident queue for creating incidents, cycling statuses, removing records, and viewing summary counts.
- Added an authorization adapter boundary; production access must be connected to the established StaffMods permission layer. The prototype does not grant permissions.
- Preserved the original enabled flag and string-record API in the new board facade.
- Moved `staffops/ideas/IncidentPostmortemBoard.java` into `Prototypes/IncidentPostMortemBoard/` and removed the original idea file.
- No Supabase, remote persistence, server integration, or automatic incident ingestion is included.
- Compilation, production integration, permission enforcement, persistence recovery, and in-game behavior have not been verified.


### 2026-11-28

#### Rule Reference Overlay
- Added a modular rule-reference prototype with rule categories, severity levels, rule metadata, contextual report data, and scored rule matches.
- Added local rule repository, keyword-based context matching, category/text search, result limits, and immutable result snapshots.
- Added a session-local cache, configuration model, service/controller layers, and a StaffMods authorization adapter boundary.
- Added an initial in-game category panel and preserved the original enabled flag and record-management API in the compatibility facade.
- Kept the prototype local-only; no Supabase calls, remote synchronization, or live report integration are included.
- Moved `staffops/ideas/RuleReferenceOverlay.java` into `Prototypes/RuleReferenceOverlay/` and removed the original idea file.
- Compilation, production permission integration, report-context integration, and in-game behavior have not been verified.

### 2026-11-28

#### Safe Logout Advisor
- Added a modular safe-logout prototype with configurable estimated combat-tag duration and nearby-enemy warning radius.
- Added combat activity tracking, combat-tag state snapshots, nearby-player data, and adapter interfaces for combat-tag and enemy classification sources.
- Added risk evaluation for active estimated combat tags and nearby enemies, with immutable risk snapshots and descriptive warning reasons.
- Added a disconnect controller and confirmation GUI with explicit Cancel and Disconnect actions.
- Added a disconnect-hook adapter boundary; the prototype does not install a Mixin or intercept the vanilla disconnect button automatically.
- Preserved the original enabled flag and record-management API in the compatibility facade.
- Kept the prototype local-only, with no Supabase calls, remote persistence, or server integration. Combat-tag timing is client-estimated; authoritative tag data and enemy classification require approved adapters.
- Moved `staffops/ideas/SafeLogoutAdvisor.java` into `Prototypes/SafeLogoutAdvisor/` and removed the original idea file.
- Compilation, hook integration, server-specific timing, and in-game behavior have not been verified.

### 2026-11-28

#### Safe Point Pointer
- Added a modular safe-point model, player-position snapshot, configuration, repository, and navigation service.
- Preserved the original +X-based bearing calculation and 3D distance behavior; added horizontal distance and player-relative HUD direction calculations.
- Added a local versioned properties storage adapter with an explicitly supplied file path.
- Added a controller and initial in-game screen for setting the current block position as the destination or clearing it.
- Added a HUD renderer and overlay hook boundary. The hook is not registered automatically and no Mixin is installed.
- Preserved the original public constants, nested point structure, and record/navigation methods in the compatibility facade.
- Kept the prototype local-only, with no Supabase, remote persistence, server integration, or AlphaClient Core/`development` integration.
- Moved `staffops/ideas/SafePointPointer.java` into `Prototypes/SafePointPointer/` and removed the original idea file.
- A concrete player-position adapter, menu registration, HUD hook registration, GUI save/load controls, compilation, and in-game behavior have not been verified.


### 2026-11-28

#### Staff Command Palette
- Added a modular command palette with registered command metadata, categories, aliases, usage hints, and explicit action callbacks.
- Added command search across titles, descriptions, ids, usage hints, and aliases, with category filtering, favorites-only filtering, result limits, and alphabetical ordering.
- Added an execution layer that checks palette access, command enabled state, and a command-specific permission key before invoking a registered callback.
- Added favorite management and bounded recent-command history.
- Added local properties storage for favorites and recent command ids/timestamps using a caller-supplied file path.
- Added an initial in-game searchable command picker with category selection, favorites filtering, favorite toggles, and registered-action execution.
- Added a keybind integration boundary; no keybind or menu entry is registered automatically.
- Preserved the original enabled flag and string-record API in the compatibility facade.
- Kept the prototype local-only, with no Supabase calls, remote persistence, server integration, or AlphaClient Core/development integration.
- Moved `staffops/ideas/StaffCommandPalette.java` into `Prototypes/StaffCommandPalette/` and removed the original idea file.
- The trusted command catalog, concrete StaffMods permission adapter, menu/keybind registration, and command callbacks remain to be connected. Compilation, permission enforcement, storage recovery, and in-game behavior have not been verified.


### 2026-11-28

#### Staff Quiet Hours
- Added a modular quiet-hours configuration with start/end times, timezone selection, and recurring weekday selection.
- Added schedule evaluation for daytime, overnight, and full-day quiet windows; overnight windows respect the selected start day.
- Added a notification policy that suppresses non-critical notifications during quiet hours and optionally allows critical notifications through.
- Added notification metadata, immutable policy decisions, runtime snapshots, and controller/service layers.
- Added versioned local properties storage with a caller-supplied path and temporary-file replacement.
- Added UI-ready settings state and adapter boundaries for the future Minecraft screen, StaffMods authorization, and existing notification pipeline.
- Preserved the original `configure(LocalTime, LocalTime, ZoneId)`, `disable()`, and `isQuiet(Instant)` API and the original module metadata.
- Moved `staffops/ideas/StaffQuietHours.java` into `Prototypes/StaffQuietHours/` and removed the original idea file.
- Kept the prototype local-only; no Supabase calls, remote persistence, server integration, automatic notification muting, or AlphaClient Core/development integration are included.
- Compilation, time-boundary/DST behavior, persistence recovery, permission enforcement, GUI registration, and in-game notification behavior have not been verified.


### 2026-11-28

#### Team Roster Overview
- Added a modular staff roster prototype with immutable entries for the original ID, name, team, and role fields.
- Added a local repository with stable-ID updates, removals, and immutable roster snapshots.
- Added text search across ID, name, team, and role, exact team filtering, and sorting by name, team, or role.
- Added total staff, team, and per-team member counts.
- Added versioned local properties storage with a caller-supplied file path and temporary-file replacement.
- Added explicit provider/import boundaries for connecting an approved existing staff data source; no automatic ingestion or rank/team mapping is included.
- Added CSV export for the original four roster fields.
- Added a permission-gated controller with separate view and management checks, plus an initial in-game roster screen with add/update, remove, search, summary counts, and scrolling.
- Added a menu-registration boundary; no StaffMods menu entry or authorization adapter is registered automatically.
- Preserved the original `TeamRosterOverview` metadata, nested member fields, and `put`, `byTeam`, and `snapshot` API.
- Preserved the original `StaffRosterManager` enabled flag and string-record API in a compatibility facade.
- Moved both original source files into `Prototypes/TeamRosterOverview/` and removed them from `staffops/ideas/`.
- Kept the prototype local-only, with no Supabase calls, remote persistence, automatic staff-data ingestion, or AlphaClient Core/development integration.
- Compilation, production data-source integration, permission enforcement, persistence recovery, GUI registration, and in-game behavior have not been verified.


### 2026-11-28

#### Block Guide
- Added a standalone WAILA-style Block Guide prototype for the block currently targeted by the crosshair.
- Added block name, optional registry ID, hardness, harvest tool, harvest level, local-player harvestability, and possible-drop information.
- Added a HUD panel with item icons for returned possible drops; drop lookup uses fortune level 0 and does not claim drop probabilities.
- Added configurable information rows, a settings GUI, and versioned local properties persistence.
- Preserved the original idea's enabled-by-default setting.
- Moved `staffops/ideas/BlockGuideWithHardnessToolsAndDrops.java` into `Prototypes/BlockGuide/` as a modular standalone implementation and removed the original idea file.
- Kept the prototype local-only, with no Supabase calls, remote persistence, Alpha Launcher changes, or AlphaClient Core/development integration.
- The Forge HUD listener still requires an owning lifecycle to call `start()`, and the settings GUI requires an approved UI route. Compilation, Forge API compatibility, in-game behavior, modded-block drop handling, and persistence recovery have not been verified.


### 2026-11-28

#### Craftability Tooltip
- Added a modular inventory tooltip that checks whether the hovered item can be crafted from available materials.
- Added recipe lookup for vanilla shaped/shapeless and Forge OreDictionary shaped/shapeless recipes.
- Added ingredient alternatives, inventory counting, missing-material status, and item icons beside ingredient rows.
- Added an optional check of non-player storage slots in the currently open container; nearby world containers are not scanned.
- Added configurable missing-ingredient visibility, recipe display limit, and local properties persistence.
- Preserved the original enabled, show-missing-ingredients, and inventory/nearby-storage settings.
- Kept the prototype separate from Easy Craft; it does not craft items, move inventory stacks, use Supabase, or integrate with AlphaClient Core/development.
- Moved `staffops/ideas/CraftabilityTooltip.java` into `Prototypes/CraftabilityTooltip/` as a modular standalone implementation and removed the original idea file.
- Dynamic special recipes and mod-specific recipe classes without stable exposed ingredient lists are skipped rather than guessed.
- Compilation, Forge event compatibility, recipe coverage, storage counting, tooltip layout, and in-game behavior have not been verified.


### 2026-11-28

#### Searchable Items (SI)
- Added an independent searchable item catalogue with creative-tab categories, item variants, item details, pagination, and locally stored favourites.
- Added search metadata for registry IDs, mod IDs/names, item tooltips, OreDictionary entries, and creative tabs.
- Added JEI-style search operators in SI's own search implementation: `@mod`, `#tooltip`, `$ore`, `%tab`, and `|` for alternative query groups.
- Improved favourites to distinguish NBT variants while retaining compatibility with existing ID-and-metadata favourites.
- Added crafting recipe and reverse-usage views for supported vanilla and Forge OreDictionary recipes, plus vanilla furnace smelting recipes.
- Added local SI display settings and favourites storage; no Supabase or remote persistence is included.
- Kept the browser read-only: it does not craft items, move stacks, or modify player inventories.
- Moved `staffops/ideas/CraftingRecipeOverlay.java` into `Prototypes/SearchableItems/` as a modular standalone implementation and removed the original idea file.
- Researched the official JEI 1.8.9 `ItemFilter`, `ItemStackElement`, `ItemListOverlay`, and `SmeltingRecipeMaker` as design references. SI keeps its own implementation; no JEI source file, asset, or dependency was copied.
- Added SI-specific implementation documentation and a third-party provenance/MIT license notice.
- Mod-specific dynamic recipes, brewing recipes, fuel information, production menu/keybind integration, compilation, Forge API compatibility, and in-game behavior have not been verified.

### 2026-12-29

#### PlayerPingViewer
- Added a standalone player ping viewer prototype under `Prototypes/PlayerPingViewer/` with 19 Java source files and a dedicated README.
- Preserved the original ping update and getter API, including the rule that a zero-millisecond ping is a valid value.
- Added a Minecraft 1.8.9 tab-list ping data source that reads server-reported ping values without sending additional packets.
- Added player-name filtering, sorting by ping or name, a scrollable player list, ping quality labels, and player-count/average/highest-ping statistics.
- Added configurable refresh timing with a 20-tick default.
- Updated the central StaffMod README and removed the original `staffops/ideas/PlayerPingViewer.java` entry after the prototype handoff.
- Kept the prototype separate from AlphaClient Core and production StaffMods registration. No permission grants, keybinding, command, Supabase integration, or Alpha Launcher changes were added.
- Forge compilation, GUI rendering, runtime data access, and in-game behavior have not been verified.


### 2026-12-29

#### Attack Timing HUD
- Added a standalone Attack Timing HUD prototype under `Prototypes/AttackTimingMod/` with 18 Java source files and a dedicated README.
- Preserved the source HUD's READY/SWINGING labels, default coordinates/colors, and module/player/world/screen visibility gates in a renderer-neutral state model.
- Added explicit adapter input, immutable state snapshots, configurable presentation settings, bounded in-memory snapshot storage, and bounded transition history.
- Added a presenter that returns HUD text, position, visibility, and ARGB color without depending on Minecraft or Forge classes.
- Kept the earlier Attack Timing Analyzer as a separate prototype; this addition does not infer numerical timing samples from the local swing flag.
- Updated the central StaffMod README and its verified prototype inventory.
- Removed the original `staffops/ideas/AttackTimingMod.java` source file after the prototype handoff.
- The labels describe only the local hand-swing state, not weapon cooldown, confirmed attacks, hit registration, server timing, click timing, or anti-cheat evidence.
- No Forge event registration, live Minecraft capture, packet inspection, persistent storage, Supabase, network activity, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes were added.
- Compilation, automated tests, Forge compatibility, HUD rendering, and in-game behavior have not been verified.

### 2026-12-29

#### Arrow to Starting Point
- Added a standalone navigation-calculation prototype under `Prototypes/ArrowToStartingPoint/` with 16 Java source files and a dedicated README.
- Preserved the original enabled, distance-display, and direction-display settings.
- Added immutable position, target, settings, result, and indicator models, plus target registration and active-target session handling.
- Added input validation, horizontal-distance calculation, bearing calculation, relative-angle calculation, navigation service/controller, status handling, and display formatting.
- Kept coordinate and yaw input caller-supplied. No live Minecraft state reading, Forge hooks, HUD rendering, GUI, automatic start-point discovery, dimension handling, waypoint persistence, Supabase, network calls, production registration, or Launcher changes were added.
- Removed the original `staffops/ideas/ArrowToStartingPoint.java` source after the prototype handoff.
- Compilation, automated tests, and in-game behavior have not been verified.

#### Ask Mentor Button
- Added a standalone local mentor-request prototype under `Prototypes/AskMentorButton/` with 16 Java source files and a dedicated README.
- Preserved the original constants and request creation/snapshot API.
- Added immutable request records, OPEN/CLAIMED/ANSWERED/CLOSED lifecycle states, input validation, duplicate-ID protection, an in-memory repository, and service operations for creating, claiming, answering, closing, and retrieving requests.
- Added filtering, summaries, settings, formatting, and request-event models.
- Kept mentor permissions explicitly unresolved. The access-policy contract defaults to deny and is not connected to authentication or authorization; no actual button, GUI, chat delivery, notifications, mentor discovery, persistent storage, Forge event integration, Supabase, network calls, production registration, or Launcher changes were added.
- Removed the original `staffops/ideas/AskMentorButton.java` source after the prototype handoff.
- Compilation, automated tests, and in-game behavior have not been verified.

#### Aim Sequence Analyzer
- Added a standalone sequence-analysis prototype under `Prototypes/AimSequenceAnalyzer/` with 21 Java source files and a dedicated README.
- Preserved the original `record(double)`, `size()`, `snapshot()`, `mean()`, and `reset()` facade.
- Added immutable indexed observations and sequence snapshots, configurable bounded sample retention, injectable clock support, validation, and a synchronized in-memory repository.
- Added inclusive timestamp filtering, configurable window selection, count/minimum/maximum/mean/median/population-standard-deviation/range statistics, adjacent deltas, coarse first-to-last trend classification, diagnostic events, formatting, and service orchestration.
- Kept values in arrival order and retained the original facade's handling of non-finite values. No live Minecraft aim collection, Forge hooks, packet listeners, StaffMods GUI/menu, persistent storage, production integration, anti-cheat verdicts, Supabase, or Launcher changes were added.
- Removed the original `staffops/ideas/AimSequenceAnalyzer.java` source after the prototype handoff.
- Compilation, automated tests, and in-game behavior have not been verified.

#### Senior Coaching Board
- Added a standalone StaffOps coaching-board prototype under `Prototypes/SeniorCoachingBoard/` with 14 Java source files and a dedicated README.
- Added structured coaching records with staff member, coach, topic, observation, optional action plan, follow-up date, outcome, and Open/Follow-up/Completed status.
- Added record creation and editing, status validation, overdue follow-up calculation, search and status filtering, summary counts, sorting, and confirmed deletion.
- Added versioned local JSON storage with validation, a 500-record limit, temporary-file replacement, and memory updates only after successful saves.
- Kept access deny-by-default with no hardcoded rank grants. The prototype does not register itself in AlphaClient Core, Staff Dashboard, or production GUI navigation; no automatic lifecycle or keybinding registration, Supabase, remote persistence, account lookup, server synchronization, or Launcher changes were added.
- Removed the original `staffops/ideas/SeniorCoachingBoard.java` source after the prototype handoff.
- The README records that the prototype has not been compiled or tested; Forge runtime behavior and permission integration remain unverified.

#### Aim Smoothness Analyzer
- Added a standalone StaffOps analysis prototype under `Prototypes/AimSmoothnessAnalyzer/` with 21 Java source files and a dedicated README.
- Preserved the original record, size, snapshot, mean, and reset facade.
- Added immutable indexed samples with timestamp metadata, configurable bounded retention, injectable clock support, input validation, typed recording results, and a synchronized in-memory repository.
- Added inclusive timestamp filtering and adjacent-delta metrics, including mean absolute delta, mean absolute second difference, population standard deviation, minimum, and maximum.
- Added coarse STEADY / VARIABLE / INSUFFICIENT_DATA classification, immutable analysis results, bounded diagnostic event history, formatting, and service orchestration.
- Kept the analysis limited to explicitly supplied scalar values. No live Minecraft rotations, mouse input, packets, player data, cheat identification, Forge hooks, GUI, StaffMods registration, persistent storage, Supabase, telemetry, production registration, rank/permission changes, or Launcher changes were added.
- Removed the original `staffops/ideas/AimSmoothnessAnalyzer.java` source after the prototype handoff.
- Compilation, automated tests, and in-game behavior have not been verified.

#### Attack Indicator
- Added a standalone Attack Indicator prototype under `Prototypes/AttackIndicator/` with 15 Java source files and a dedicated README.
- Added conversion of a supplied vanilla cooled-attack-strength value into a clamped 0–100 percentage, with validation for non-finite and out-of-range values.
- Added configurable HUD visibility, text prefix, screen coordinates, READY/charging color selection, render-neutral presentation data, and bounded in-memory percentage history.
- Added separate calculation, validation, visibility, formatting, service, clock, and render-adapter boundary components.
- Kept Minecraft player state and the actual cooled-attack-strength value caller-supplied. No RenderGameOverlayEvent listener, automatic font rendering, overlay drawing, module-registry access, settings screen, menu entry, keybind, persistent storage, server synchronization, Supabase, production registration, rank/permission changes, or Launcher changes were added.
- Removed the original `staffops/ideas/AttackIndicator.java` source after the prototype handoff.
- Compilation, Forge API compatibility, automated tests, and in-game behavior have not been verified.

#### Attack Timing Analyzer
- Added a standalone local expansion of the original Attack Timing Analyzer utility under `Prototypes/AttackTimingAnalyzer/` with 10 Java source files and a dedicated README.
- Preserved `record(long)`, `getCount()`, `getSamples()`, `getAverage()`, and `clear()`; negative values remain ignored and an empty legacy list returns an average of zero.
- Added immutable samples with sequence and timestamp metadata, configurable bounded retention and rolling analysis windows, and a process-local repository with oldest-sample eviction.
- Added count, mean, median, minimum, maximum, population standard deviation, mean absolute deviation, signed adjacent-sample differences, inclusive timestamp queries, bounded diagnostic events, and service orchestration.
- Kept sample values opaque because the original source does not define their unit or event origin. No live Minecraft/Forge capture, packet listeners, GUI/HUD, StaffMods registration, persistent storage, Supabase, telemetry, production wiring, AlphaClient Core, rank/permission, or Launcher changes were added.
- Compilation, automated tests, and in-game behavior have not been verified.

