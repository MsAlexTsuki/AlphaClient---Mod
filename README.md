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
| `src/main/java/com/alpharip/alphaclientrpg/AlphaClientRPG.java` | Forge addon entry point | Registers the RPG key binding and opens the RPG screen on client tick. | Persist a configurable key binding if RPG-specific settings are added. |
| `src/main/java/com/alpharip/alphaclientrpg/AlphaRPGScreen.java` | In-game RPG interface | Custom Minecraft GUI, navigation tabs, pixel-style world preview, story entry point, and a Character page with selectable Warrior, Mage, Archer, Saint, Detective and Demon classes. The selected class is currently held only while this GUI instance remains open. | Persist the selected class, define class-specific gameplay and connect class choices to story branches; implement the remaining world, inventory, journal, NPC, shop, map and settings systems. |
| `src/main/java/com/alpharip/alphaclientrpg/AlphaRPGPrologueScreen.java` | In-game story opening | Five-step prologue covering Mycroft Holmes and the British time-travel project, the player's arrest for knowingly possessing dangerous material, the escape, the stolen watch and the first time jump. Includes Back/Continue navigation and a progress indicator. | Connect the prologue to persistent story progress and the later playable world. |
| `src/main/resources/mcmod.info` | Forge metadata | Declares the standalone AlphaClient RPG addon. | Update the display name and artifact naming after the final product name is chosen. |

## Current state

The project has an in-game GUI foundation, an initial five-step story prologue and a Character page where the player can select one of the six established classes. Open Minecraft's Controls menu and assign a key to **AlphaClient RPG: Open RPG**. Select **Start Story** on the World tab to read the opening sequence inside Minecraft, or open Character to select a class. Class selection is currently temporary and is not saved or connected to class-specific gameplay or story branches. The prologue is a GUI narrative sequence; playable escape gameplay, time-travel mechanics, RPG progression, player data, NPC behavior, shops, combat, inventory contents and quests are not implemented yet.

The technical mod ID is `alphaclientrpg`. The visible product name and final artifact naming can be changed when the module name is decided.
