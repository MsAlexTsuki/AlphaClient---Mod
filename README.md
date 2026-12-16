# AlphaClient RPG — Sister Mod Foundation

This repository branch contains a standalone Forge addon project for Minecraft 1.8.9.

## Relationship to AlphaClient

- AlphaClient is the required parent client mod.
- This addon is built and distributed as its own JAR.
- AlphaClient does not need to include this addon to run.
- The addon must not copy or package AlphaClient core classes.
- The addon is developed independently from the AlphaClient core source tree.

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

## Current state

This is the clean project foundation only. It includes the ForgeGradle setup, independent version/build counter, Forge mod metadata and a minimal addon entry point. RPG gameplay systems and user-facing features have not been implemented yet.

The technical mod ID is currently `alphaclientrpg`. The visible product name and final artifact naming can be changed when the module name is decided.
