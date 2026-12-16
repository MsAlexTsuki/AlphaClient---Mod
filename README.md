# AlphaClient RPG — Sister Mod

This branch contains a standalone Forge addon for Minecraft 1.8.9. It is built as a separate JAR and requires AlphaClient at runtime.

## Relationship to AlphaClient

- AlphaClient is the required parent client mod.
- This addon is built and distributed as its own JAR.
- AlphaClient does not need to include this addon to run.
- The addon does not copy or package AlphaClient core classes.
- The addon is developed independently from the AlphaClient core source tree.
- Pixel Garden is a reference for presenting a game inside Minecraft's GUI; its source code is not copied into this project.

## Build environment

- Minecraft: 1.8.9
- Forge: 11.15.1.2318
- ForgeGradle: 2.1
- Gradle wrapper: 2.7
- Java: 8

Use the included wrapper:

- Windows: `gradlew.bat build`
- macOS/Linux: `./gradlew build`

The reobfuscated production JAR is written to `build/libs/`.

## Source files

| File | Purpose | Current contents | Remaining work |
| --- | --- | --- | --- |
| `src/main/java/com/alpharip/alphaclientrpg/core/AlphaClientRPG.java` | Forge addon entry point | Registers the RPG key binding and opens the RPG screen on client tick. | Persist a configurable key binding if RPG-specific settings are added. |
| `src/main/java/com/alpharip/alphaclientrpg/gui/AlphaRPGScreen.java` | In-game RPG interface | Custom Minecraft GUI, navigation tabs, pixel-style world preview, story entry point, and a Character page with selectable Warrior, Mage, Archer, Saint, Detective and Demon classes. The selected class is currently held only while this GUI instance remains open. | Persist the selected class, define class-specific gameplay and connect class choices to story branches; implement the remaining world, inventory, journal, NPC, shop, map and settings systems. |
| `src/main/java/com/alpharip/alphaclientrpg/story/AlphaRPGPrologueScreen.java` | In-game story opening | Five-step prologue. The player can enter the playable escape area during the escape scene and return to the story after reaching its exit. | Implement the watch interaction and playable time-travel sequence; persist story progress. |
| `src/main/java/com/alpharip/alphaclientrpg/exploration/AlphaRPGExplorationScreen.java` | In-game exploration | Walkable government-building map rendered in Minecraft GUI. WASD movement, collision, and click targets for an NPC, item, chest and exit. Missing dialogue, item pickup and chest contents are explicitly marked as not implemented. | Add authored NPC dialogue, actual item pickup, chest contents, room detail, puzzles and further areas. |
| `src/main/java/com/alpharip/alphaclientrpg/combat/AlphaRPGTurnOrder.java` | Combat foundation | Stable turn ordering by descending Speed; equal-Speed participants retain their input order. | Connect the order to combatants, battle commands, HP/MP, skills, items and enemy encounters. |
| `src/main/java/com/alpharip/alphaclientrpg/progression/AlphaRPGProgression.java` | Level and progression foundation | Stores level, XP, unspent stat points and named stat values in a local properties save. Supports XP awards, repeated level-ups, configurable automatic stat growth, configurable stat-point rewards and manual point allocation. | Connect XP awards to battles and quests; define class-specific growth/rewards and stat lists; add an in-GUI stat allocation interface. |
| `src/main/resources/mcmod.info` | Forge metadata | Declares the standalone AlphaClient RPG addon. | Update the display name and artifact naming after the final product name is chosen. |

## Current state

The project has an in-game GUI foundation, a five-step prologue, temporary selection for the six established classes, an initial playable escape-area prototype, and a persistent class-neutral level/XP progression foundation. Open Minecraft's Controls menu and assign a key to **AlphaClient RPG: Open RPG**. Select **Start Story** on the World tab. At the escape scene, choose **Begin Escape**. Move with WASD and click nearby map objects to inspect the available interaction targets. Reaching the exit returns to the remaining prologue scenes. The map and movement are implemented as a prototype; NPC dialogue, item pickup, chest contents, puzzles and later areas are not implemented. The Speed-based turn-order helper is present, but a playable battle screen and combat actions are not implemented. The progression foundation currently starts at level 1 and displays level, XP and available stat points on the Character page. XP sources, class-specific automatic growth/rewards and the stat-allocation interface are not connected yet. Class selection remains temporary and is not connected to story branches or gameplay.

The technical mod ID is `alphaclientrpg`. The visible product name and final artifact naming can be changed when the module name is decided.
