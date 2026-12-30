# Backup Prototypes

This folder groups backup-related prototypes so the main `Prototypes/` directory remains easier to navigate.

## Back Up Minecraft Options

Location: `BackUpMinecraftOptions/`

A caller-supplied option snapshot prototype with backup records, validation, checksums, in-memory storage, history, diagnostics, comparison, versioned text import/export, restore previews and explicit restore-target application. It does not read or write Minecraft's live options file. See [the module README](BackUpMinecraftOptions/README.md).

## AutoSave

Location: `autosave/`

The existing AutoSave prototype was moved here without changing its Java source contents. Its eight files are:
- `AutoSave.java`
- `AutoSaveEventHandler.java`
- `AutoSaveFormatter.java`
- `AutoSaveGui.java`
- `AutoSaveHud.java`
- `AutoSaveSettings.java`
- `AutoSaveState.java`
- `AutoSaveStorage.java`

This relocation is organizational only. It does not establish that the prototype is integrated or verified in-game.
