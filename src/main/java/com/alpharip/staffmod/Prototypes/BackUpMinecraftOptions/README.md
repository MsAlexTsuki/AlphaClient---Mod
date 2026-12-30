# Back Up Minecraft Options — Prototype

## Source interpretation
The original idea contains only `enabled = true` and `mode = "default"`. Its comment explicitly says runtime integration is not implemented. It does not specify actual Minecraft option keys, file paths, scheduling, UI or restore rules. This prototype implements a generic caller-supplied option snapshot/backup/restore workflow. It does not read or write the live Minecraft options file.

## Java file responsibilities
- **BackUpMinecraftOptions.java** — Compatibility copy in the original idea package; preserves both public fields and defaults.
- **BackupPrototype.java** — Composition root and dependency-injection entry point for settings, repository, history, diagnostics and service.
- **BackupSettings.java** — Immutable bounds for backup count, option count, key/value lengths and backup-name length.
- **BackupOption.java** — Immutable validated key/value pair for callers.
- **OptionSnapshot.java** — Immutable sorted option map and capture timestamp.
- **BackupRecord.java** — Immutable backup ID, name, snapshot, checksum and creation timestamp.
- **BackupResultCode.java / BackupResult.java** — Typed outcomes and operation result payload.
- **BackupValidator.java** — Validates names, snapshot presence, option count, key length and value length.
- **BackupChecksum.java** — Deterministic SHA-256 over length-prefixed UTF-8 keys and values.
- **BackupRepository.java / InMemoryBackupRepository.java** — Storage contract and bounded synchronized process-local implementation.
- **BackupHistoryEntry.java / BackupHistory.java** — Bounded newest-first operation history.
- **BackupEventType.java / BackupEvent.java / BackupEventLog.java** — Typed diagnostic categories, immutable events and bounded synchronized log.
- **BackupDiff.java** — Reports added keys, changed values and removed keys between snapshots.
- **RestoreMode.java / RestorePlan.java** — Explicit MERGE/REPLACE modes and immutable restore preview.
- **RestoreTarget.java / InMemoryRestoreTarget.java** — Adapter boundary and isolated in-memory implementation; no Minecraft adapter is supplied.
- **BackupCodec.java** — Versioned Base64 UTF-8 text codec; rejects unsupported headers, malformed rows, invalid timestamps, invalid Base64 and duplicate keys. It does not access files.
- **BackupFormatter.java** — Formats backup metadata and diff counts.
- **BackupService.java** — Coordinates validation, creation, checksum, listing, removal, import/export, comparison, restore planning and explicit application.

## Workflow
A caller supplies a map of option keys and string values to `create(name, options)`. The service validates and snapshots it, calculates a checksum and stores a bounded record. `exportText(id)` returns a versioned text representation; `importText(name, text)` validates and creates a new record. `compare(id, currentOptions)` reports added, changed and removed keys. `planRestore(id, currentOptions, MERGE|REPLACE)` prepares a preview. The caller must separately call `applyRestore(plan, target)`; selecting a backup does not restore anything automatically.

**MERGE** retains unrelated current keys and overlays saved values. **REPLACE** applies only the saved key set and removes current keys absent from the backup. A real Minecraft adapter must validate supported keys and values and safely persist changes. The in-memory target is an isolated demonstration boundary.

## Example
```java
Map<String, String> options = new HashMap<String, String>();
options.put("music", "0.5");
options.put("renderDistance", "8");
BackupPrototype prototype = new BackupPrototype();
BackupResult result = prototype.getService().create("Before graphics change", options);
if (result.isSuccess()) {
    RestorePlan preview = prototype.getService().planRestore(result.getBackup().getId(), options, RestoreMode.REPLACE);
    InMemoryRestoreTarget target = new InMemoryRestoreTarget(options);
    // A real integration must show the preview and obtain confirmation first.
    prototype.getService().applyRestore(preview, target);
}
```

## Boundaries and verification
Present: generic snapshots, in-memory records, validation, checksum, text import/export, diff, restore preview, explicit target application, bounded history and diagnostics.

Not implemented: live Minecraft options file access, Forge adapter/hooks, GUI, keybind, command, automatic schedule, durable disk storage, atomic file replacement, rollback after partial external writes, Supabase, network, AlphaClient Core/`development`, Alpha Launcher or rank/permission changes.

The original `enabled` and `mode` fields are preserved but not connected to the service. Backups disappear when the process ends because the default repository is in-memory. Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.
