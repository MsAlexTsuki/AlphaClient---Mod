# BackupRestoreTest — Prototype

## Purpose
The original idea only checked whether a text payload was present. It explicitly did not validate a real archive or restore files. This prototype expands that check into structured archive validation and an isolated restore-test workflow.

## Location
`Prototypes/backup/BackupRestoreTest/`

## Capabilities
- Parse a versioned `ALPHA_BACKUP_ARCHIVE` text format.
- Enforce payload, entry-count, path-length and content-size limits.
- Reject malformed records, duplicate paths, absolute paths, drive prefixes, backslashes and traversal segments.
- Verify per-entry and archive-level SHA-256 checksums.
- Return immutable reports with stable issue codes.
- Simulate restoration against an injected in-memory target, compare the result and restore the target's previous state.
- Run multiple named validation cases and keep bounded in-memory report/event histories.

## Java files
- **BackupRestoreTest.java** — Facade retaining the original `inspect(String)` API shape and adding archive inspection and restore testing.
- **BackupTestSettings.java** — Immutable resource limits.
- **BackupTestStatus.java** — Passed, failed, rejected and not-run states.
- **BackupTestIssue.java** — Stable diagnostic code and message.
- **BackupTestReport.java** — Immutable validation result and checked-entry count.
- **BackupArchiveEntry.java** — Immutable archive path, text content and checksum.
- **BackupArchive.java** — Parsed archive metadata and entries.
- **BackupArchiveChecksum.java** — SHA-256 generation and verification.
- **BackupArchiveCodec.java** — Version 1 text archive encoder/decoder; no filesystem access.
- **BackupArchivePathPolicy.java** — Relative-path and traversal checks.
- **BackupArchiveValidator.java** — Header, version, limits, duplicates, paths and checksum validation.
- **BackupRestoreTarget.java** — Adapter contract for isolated restore testing.
- **InMemoryBackupRestoreTarget.java** — Synchronized map-backed test target.
- **BackupRestoreExecutor.java** — Validates, simulates replacement, verifies equality and restores the target's prior in-memory state.
- **BackupRestoreTestCase.java** — Named validation fixture.
- **BackupRestoreTestSuite.java** — Runs a collection of validation fixtures.
- **BackupTestHistory.java** — Bounded report history.
- **BackupTestEvent.java** — Immutable diagnostic event.
- **BackupTestEventLog.java** — Bounded event history.
- **BackupTestFormatter.java** — Human-readable report formatting.
- **BackupRestoreTestService.java** — Coordinates validation, restore tests, history and events.
- **BackupRestoreTestPrototype.java** — Safe in-memory composition root.

## Example
```java
BackupRestoreTestService service = new BackupRestoreTestPrototype().getService();
BackupTestReport report = service.inspect(payload);
System.out.println(new BackupTestFormatter().format(report));
```

## Boundaries
The codec receives a Java String and does not read or write files. Paths are treated as logical relative names and are never resolved on disk. Restore simulation uses only the injected target; the default is in-memory and does not touch Minecraft options, worlds or user files. SHA-256 detects content changes but does not authenticate the archive source. Base64 is encoding, not encryption. No live Minecraft/Forge adapter, filesystem extraction, GUI, command, keybind, automatic scheduler, persistent test history, Supabase or network integration is included. Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.
