# AlphaClient RPG — Sister Mod

AlphaClient RPG is a standalone Forge addon for Minecraft 1.8.9. It runs its RPG interface and gameplay inside Minecraft's GUI and is distributed as a separate JAR. AlphaClient is required at runtime.

> **Development branch:** AlphaClient-RPG  
> **Current documented scope:** Prologue and the first playable Chapter One foundation.  
> **Verification status:** The source has been inspected, but a fresh Gradle build and in-game playthrough have not been confirmed.

## Relationship to AlphaClient

- AlphaClient is the required parent client mod.
- AlphaClient RPG is built and distributed as its own JAR.
- AlphaClient does not need to include this addon to run.
- This addon does not copy or package AlphaClient core classes.
- The addon is developed independently from the AlphaClient core source tree.
- Pixel Garden is a reference for presenting a game inside Minecraft's GUI; its source code is not copied into this project.
- RPG gameplay is intended to remain inside Minecraft. It does not open a separate game window or browser.

## Build environment

| Component | Version / value |
| --- | --- |
| Minecraft | 1.8.9 |
| Forge | 11.15.1.2318 |
| ForgeGradle | 2.1 |
| Gradle wrapper | 2.7 |
| Java | 8 |
| Mod ID | alphaclientrpg |
| Mod name | AlphaClient RPG |
| Artifact base name | AlphaClient-RPG |
| Initial addon version | 0.1.0 |

Use the included wrapper:

- Windows: gradlew.bat build
- macOS/Linux: ./gradlew build

The reobfuscated production JAR is written to build/libs/. The addon has its own version/build counter; its version is independent from AlphaClient's version.

## Starting the RPG

1. Install AlphaClient and the AlphaClient RPG addon in the same Minecraft 1.8.9 Forge installation.
2. Open Minecraft's **Controls** menu.
3. Assign a key to **AlphaClient RPG: Open RPG**. The key is unbound by default.
4. Open the RPG interface with that key.
5. Select **Start Story** on the World page to begin the Prologue.

The addon registers as client-side only and declares AlphaClient as a required runtime dependency.

## Current implementation

The status labels below describe the code currently present on this branch. **Implemented** means code exists; it does not mean the feature has passed a build or in-game test.

### Main interface and character setup

**Implemented**
- Custom dark in-game RPG interface with gold accents.
- Navigation pages for World, Character, Inventory, Journal, NPCs, Shop, Map and Settings.
- World page with a pixel-style landscape preview and a Start Story entry point.
- Character page with selectable Warrior, Mage, Archer, Saint, Detective and Demon classes; the selected class is stored locally.
- Character page displays the saved level, current XP and available stat points.
- The Guild sequence after the demon battle lets the player choose one of the six classes and saves that choice in config/AlphaClientRPG/character.properties.

**Partially implemented / missing**
- Class-specific stats, abilities, combat rules and story consequences are not yet implemented.
- The Inventory page now displays a persistent nine-slot starting inventory. Item use, equipment, and integrations with level-up, shop and boss rewards are still incomplete.
- The Journal, NPCs, Shop, Map and Settings pages remain interface placeholders or partial foundations, not completed gameplay systems.
- There is no completed character creation or class-change flow.

### Prologue

The Prologue is presented through story screens. Its current sequence is:

1. **The Secret Project** — Mycroft Holmes and the British Government's secret time-travel project.
2. **In Custody** — the player has been arrested for knowingly possessing dangerous material.
3. **The Escape** — the player escapes custody and explores the government building.
4. **The Watch** — after the Research department confrontation, the player takes the watch.
5. **Through Time** — the player activates the watch and travels through time.

**Implemented**
- Prologue story screens and navigation.
- A playable government-building escape/search map.
- WASD/arrow-key movement, map collision and clickable search locations.
- Five named NPCs in the government building, with individual dialogue and proximity checks.
- NPC collision so the player cannot walk through them.
- Searchable furniture and a watch location in the Research department.
- Mycroft Holmes intercepts the player when they search the Research Cabinet before defeating him.
- Mycroft combat victory unlocks the watch interaction.
- Taking the watch returns the player to the Prologue story sequence.
- Finishing Through Time opens the Chapter One title screen.

**Partially implemented / missing**
- Prologue scene progress and the watch/Mycroft flags are not saved across game sessions.
- The government-building NPCs currently use authored, fixed dialogue; there is no general dialogue/choice system.
- Other search locations currently return simple text rather than a reusable item, clue or puzzle system.
- The older AlphaRPGExplorationScreen remains as a basic movement prototype with explicitly unimplemented NPC, item and chest interactions. The active Prologue escape route uses GovermentBuildingRPG, not that older prototype.

### Chapter One — The Man Who Escapes

Chapter One begins in **London, 1980**. Unlike the Prologue, the chapter is designed to be played through maps, NPC interactions and encounters rather than a sequence of story slides.

**Implemented**
- Chapter One title screen: **The Man Who Escapes — London, 1980**.
- A playable Government Building map using the established building room/corridor layout.
- Player arrival in the Research room, where the time-travel sequence ended.
- A first Security Guard encounter at the building exit.
- A London city map with walkable streets and interactable NPC locations.
- Three shopkeeper characters: Arms Dealer, Apothecary and General Trader.
- Other city NPCs, including a Dock Worker, Local Resident and Informant.
- Subtle dialogue from the Informant about secret government experiments. The dialogue does not explicitly identify time travel.
- Speaking to the Informant triggers the security-guard chase.
- A second encounter with the same Security Guard in the marked street.
- The returning guard has exactly twice the first guard's HP and damage: 90 HP and 10 damage instead of 45 HP and 5 damage. Its Speed and XP reward remain unchanged.
- After the watch sequence, the player reflects that they came to 1980 from their own year, 2020.
- Baker Street 31B is marked as the next destination on the London map and reached through player-controlled movement.
- Arriving at Baker Street 31B starts a story scene in which Sherlock Holmes is seen walking with John Watson.
- The player recognises Sherlock Holmes as someone they believed to be fictional and connects the name Mycroft to Sherlock.
- The player observes Sherlock at 28 and Mycroft at 38, then questions why Mycroft still appears around 30 in 2020.
- The Baker Street sequence ends with the player's intention to discover how this is possible.
- A marked return route from Baker Street to the Government Building.
- A mandatory encounter against three Security Guards; the scripted story outcome is capture, regardless of the player's combat actions.
- A capture sequence in which the player is restrained and taken to a holding cell.
- A watch activation scene while one guard is still restraining the player.
- A transition to 1974 with the restraining Security Guard.
- A one-on-one battle against that guard in the 1974 Government Building.
- A 1974 escape route through the same building layout, presented as an ordinary and less-guarded building.
- A 1974 London route to a hospital, with a visible nurse character marker.
- A hospital story sequence in which a nurse treats the player's injuries and the player recovers for two days.
- A closing Chapter One sequence in which the player leaves the hospital, travels towards an unnamed city and resolves to become stronger and find more companions.
- Two marked London 1980 training areas with region-specific random encounters and XP rewards.
- Combat victory callbacks update the guard encounters and story progression.

**Partially implemented / missing**
- Shopkeepers currently show dialogue and describe stock categories. They do not open a functional shop or complete purchases.
- There is no working currency/wallet, item catalogue, pricing, payment transaction or purchase-to-inventory flow.
- Weapons, potions and general supplies are not yet usable inventory items.
- The London NPCs currently have fixed dialogue. Dialogue choices, branching conversations and broader quest progression are not implemented.
- Chapter One story flags are held in the screen instance and are not persisted across game sessions.
- The 1974 section reuses the Government Building layout and the London city-map layout; it does not introduce a separate fully detailed 1974 city.
- The hospital is represented through a marked location and story scenes, not a fully explorable hospital interior.
- The next city is intentionally unnamed and is not playable yet.
- Chapter Two is partially implemented; the haunted café investigation, 1850 time jump, Knight interaction, hostel event and demon battle are also present on this branch.

### Combat and encounters

**Implemented**
- Classic command-based, turn-based combat. This is not an Active Time Battle system.
- Turn order is sorted by descending Speed; participants with equal Speed retain their input order.
- Attack and Defend commands, plus Flee outside the Mycroft tutorial.
- Mycroft confrontation in the Prologue's Research department.
- Party status panels showing each active member's HP and MP.
- Individual turns for living party members; the player chooses an action for each member.
- Enemy definitions with individual HP, damage, Speed, XP reward and encounter weight.
- Region-specific encounter pools and encounter chances. Enemy values are not automatically scaled to the player's level.
- Government Building random Guard encounters and London training-area encounters.
- XP is awarded after combat victories.

**Partially implemented / missing**
- The current command set is limited to Attack and Defend (and Flee where allowed). Magic, class skills, item use, equipment actions, status effects and enemy-specific abilities are not implemented.
- MP is stored and displayed, but there is no playable Magic command or skill-cost flow yet.
- Enemy targeting against party members is basic; there is no full targeting, threat or tactical AI system.
- Battle HP/MP are reset to maximum when a battle starts. Damage and resource use are not yet carried persistently between encounters.
- There is no multi-enemy encounter formation or complete boss encounter system yet.
- Combat balance, edge cases and the complete encounter flow still require in-game testing.

### Party and companions

**Implemented**
- Party data model with a maximum of four active members, including the player.
- The player is always the first party member.
- Companion data includes class, HP, MP, Attack, Magic and Speed.
- Companion roster is stored locally in config/AlphaClientRPG/party.properties.
- A story-recruitment entry point, recruitFromStory, checks duplicate members and the four-member limit.
- Each active party member receives an individual player-controlled turn in combat.
- Overworld exploration remains controlled only by the player character.

**Partially implemented / missing**
- No current story NPC or story branch calls the recruitment method yet. Actual companion recruitment is therefore not connected to the story.
- Recruitable characters, their recruitment scenes and the choices that determine who joins are not implemented.
- Party membership is not yet connected to class-specific story branches or companion relationships.
- There is no general-purpose party editor; recruitment is intended to happen through story decisions.
- Party member HP/MP are reset at the start of each battle rather than persisted between battles.

### Leveling and character progression

**Implemented**
- Persistent local progression file: config/AlphaClientRPG/progression.properties.
- Level, XP, unspent stat points and named stat values are saved.
- XP requirement for the next level currently equals 100 multiplied by the current level.
- The progression class supports multiple level-ups from one XP award.
- The current combat level-up call grants two free stat points per level and applies automatic growth of +2 Vitality and +1 Strength.
- The Character page displays Level, XP and available stat points.

**Partially implemented / missing**
- The current automatic growth is shared and is not class-specific.
- Final stat definitions, class growth curves and class-specific stat-point rules have not been designed and connected.
- There is no in-GUI interface for spending available stat points, even though the progression data class supports allocation.
- Stats are not yet fully connected to all combat calculations, equipment, skills and story checks.
- Quest-based XP rewards are not implemented.

## Remaining development checklist

This checklist records the systems still needed to turn the current foundation into the intended full RPG. Items are not marked complete merely because a placeholder page, data class or entry point exists.

### Core RPG systems
- [x] Persist the selected character class.
- [ ] Define the final stat model and class-specific starting stats.
- [ ] Implement class-specific automatic level growth and progression rules.
- [ ] Add an in-game stat allocation interface.
- [ ] Connect stats to combat, skills, equipment and relevant story checks.
- [x] Add a persistent inventory with nine starting slots, item storage, item removal and expandable capacity.
- [ ] Decide and configure how many additional inventory slots are granted by each level-up.
- [ ] Decide and configure how many additional inventory slots can be purchased in shops, including their prices.
- [ ] Decide and configure how many additional inventory slots are awarded for defeating bosses.
- [ ] Connect the configured level-up, shop-purchase and boss-reward events to the inventory capacity API.
- [ ] Implement item use, equipment integration and item-specific behavior.
- [ ] Implement equipment slots and weapon/armour effects.
- [ ] Implement a currency system and persistent player balance.
- [ ] Implement shop catalogues, item prices, purchase validation and payment.
- [ ] Connect successful purchases to the player's inventory and equipment.
- [ ] Implement usable potions and other consumable items.
- [ ] Implement the Journal/quest log and objective tracking.
- [ ] Implement the full Map page and navigation between unlocked areas.
- [ ] Implement persistent story progress, completed objectives and important choices.
- [ ] Define and implement save/load behavior for the complete RPG state.

### Combat and party
- [ ] Add class-specific skills and abilities for Warrior, Mage, Archer, Saint, Detective and Demon.
- [ ] Implement Magic actions and MP costs.
- [ ] Implement item use during battle.
- [ ] Add further enemy abilities, status effects, targeting rules and more complete enemy AI.
- [x] Add enemy Mana pools and configurable normal-attack/spell capability to encounter definitions.
- [ ] Add multi-enemy battles and the required boss encounter mechanics.
- [ ] Persist party HP/MP and define recovery between encounters.
- [ ] Connect story recruitment choices to actual companion recruitment.
- [ ] Create recruitable companions with their own classes, stats, dialogue and story roles.
- [ ] Ensure every active party member remains individually controllable during battle.
- [ ] Keep exploration movement under the player's control; companions must not take over overworld movement.

### Story, maps and world content
- [ ] Connect the six classes to meaningful story branches and progression, not only different combat numbers.
- [x] Implement the Chapter One return to the Government Building, scripted capture, 1974 escape, hospital recovery and departure to another city.
- [x] Implement Chapter Two's two meadow maps, region-specific Rabbit/Rabbit Spirit encounters, carriage journey, Spooky Town introduction, first Spirit battle and subsequent town Spirit encounters.
- [x] Add the ruined present-day café, drunk resident, 1850 history-book time jump, restored café, Knight and free hostel story sequence.
- [x] Add the sudden nightfall, ten-minute rewind and possessed-person demon battle with two temporary Knight companions.
- [x] Add the post-demon Guild visit and selection of one of the six existing classes; save the selected class locally.
- [ ] Develop the supernatural events that occur throughout the different periods.
- [ ] Add the NPC conversations, choices, clues and quests required by each area.
- [ ] Add functional searchable objects, chests, pickups, puzzles and environmental interactions.
- [ ] Define region-specific enemy pools, encounter rates and difficulty for every new area.
- [ ] Keep enemy attributes defined by their region/enemy data rather than scaling every enemy globally to player level.

### Art, interface and polish
- [ ] Add the user's custom character sprites to the reserved player, companion and enemy positions.
- [ ] Replace temporary map markers with the final map tiles, props, signs and environmental artwork.
- [ ] Complete the Inventory, Journal, NPCs, Shop, Map and Settings pages.
- [ ] Add final combat animations, effects, transitions and sound where designed.
- [ ] Test GUI layout and controls at supported Minecraft window sizes.
- [ ] Test save/load behavior, chapter transitions, combat outcomes and progression in-game.

## Source structure

src/main/java/com/alpharip/alphaclientrpg/
- core/AlphaClientRPG.java
- gui/AlphaRPGScreen.java
- story/AlphaRPGPrologueScreen.java
- story/AlphaRPGChapterTitleScreen.java
- exploration/AlphaRPGChapterOneScreen.java
- exploration/GovermentBuildingRPG.java
- exploration/AlphaRPGEncounterRegion.java
- exploration/AlphaRPGExplorationScreen.java
- combat/AlphaRPGCombatScreen.java
- combat/AlphaRPGCaptureCombatScreen.java
- combat/AlphaRPGEnemy.java
- combat/AlphaRPGParty.java
- combat/AlphaRPGPartyMember.java
- combat/AlphaRPGTurnOrder.java
- inventory/AlphaRPGInventory.java
- inventory/AlphaRPGItemStack.java
- progression/AlphaRPGProgression.java
- progression/AlphaRPGClassSelection.java

src/main/resources/
- mcmod.info

### Main source responsibilities

| File | Responsibility |
| --- | --- |
| core/AlphaClientRPG.java | Forge entry point, addon metadata, RPG key binding and opening the main interface. |
| gui/AlphaRPGScreen.java | Main RPG interface, navigation, saved class selection display and progression summary. |
| story/AlphaRPGPrologueScreen.java | Prologue story sequence and transition into Chapter One. |
| story/AlphaRPGChapterTitleScreen.java | Chapter One title card. |
| exploration/GovermentBuildingRPG.java | Prologue government-building map, NPCs, search interactions, Mycroft trigger and local Guard encounters. |
| exploration/AlphaRPGChapterOneScreen.java | Chapter One Government Building and London maps, NPC interactions, guard chase, training regions, Baker Street 31B destination and its Sherlock/John Watson story sequence.
| exploration/AlphaRPGChapterTwoScreen.java | Chapter Two meadow maps, Spooky Town, ruined/restored café, 1850 time jump, Knight and hostel scenes, possessed demon encounter, Guild visit and class selection. |
| exploration/AlphaRPGEncounterRegion.java | Region-specific random encounter configuration and selection. |
| exploration/AlphaRPGExplorationScreen.java | Older standalone movement prototype; not the active Prologue escape map. |
| combat/AlphaRPGCombatScreen.java | Turn-based battle interface, party turns, commands, enemy turns and XP rewards. |
| combat/AlphaRPGCaptureCombatScreen.java | Scripted three-guard Chapter One encounter that guarantees the required capture story outcome. |
| combat/AlphaRPGEnemy.java | Fixed enemy attributes and encounter weight. |
| combat/AlphaRPGParty.java | Party roster, story-recruitment entry point and local companion persistence. |
| combat/AlphaRPGPartyMember.java | Individual party member combat attributes and runtime HP/MP state. |
| combat/AlphaRPGTurnOrder.java | Stable Speed-based turn ordering. |
| inventory/AlphaRPGInventory.java | Nine-slot starting inventory, persistent item slots, item storage/removal and expandable capacity through addSlots(int). |
| inventory/AlphaRPGItemStack.java | Item ID, display name and quantity stored in an inventory slot. |
| progression/AlphaRPGProgression.java | Local level, XP, stat-point and stat persistence. |
| progression/AlphaRPGClassSelection.java | Validates and persists the player's selected class. |

## Local save files

The current progression, party and inventory foundations use the Minecraft installation's configuration directory:

- config/AlphaClientRPG/progression.properties — level, XP, available stat points and named stats.
- config/AlphaClientRPG/party.properties — recruited companion data.
- config/AlphaClientRPG/inventory.properties — inventory capacity and saved item stacks.
- config/AlphaClientRPG/character.properties — selected player class.

These files currently cover only their respective progression and party data. They are not yet a complete RPG save system; story flags, chapter state, currency, equipment and persistent battle condition still need to be connected. Inventory capacity starts at nine slots and can be expanded through addSlots(int); the number of slots granted by level-ups, shop purchases and boss rewards is intentionally undecided. The project owner must choose and configure those amounts later.

## Development and verification notes

- Keep this addon independent from the AlphaClient core mod.
- Do not copy AlphaClient core classes into this project.
- Keep RPG gameplay inside Minecraft's GUI.
- The player controls their own character while exploring. Party companions are individually controlled only during battle.
- The active party is limited to four members including the player. Story battles may add temporary companions without saving them to the persistent roster.
- Companions are intended to join through story choices, not through a general-purpose party editor.
- Define enemies per region; do not automatically scale all enemy stats or encounter pools to the player's level.
- Custom character artwork is supplied by the project owner. Keep sprite positions available rather than adding substitute character sprites.
- A source inspection is not a build or an in-game test. Record those verification results separately when they have actually been performed.


### Demon Class Route
- Choosing Demon at the Chapter Two Guild triggers a dedicated possession sequence.
- The demon defeated earlier reveals that it survived and takes control of the player briefly.
- The player realises the demon remains within them and that their darker side is emerging.
- The route is represented in the Chapter Two story flow; class-specific combat abilities and later branching consequences are not implemented yet.
