# BanManager Prototype

## Purpose

This prototype expands the original `BanManager` idea from a string-only record holder into a standalone, caller-driven ban-record management foundation. It models requests, durations, record lifecycle state, validation, local storage boundaries, audit entries, querying, summaries and readable reports.

It does **not** issue a ban to a Minecraft server, prevent logins, send commands, or connect to a live moderation backend.

## Preserved original API

The compatibility facade remains named `com.alpharip.staffmod.staffops.ideas.BanManager` and preserves the original public methods and behavior:

- `isEnabled()` and `setEnabled(boolean)`: enabled state defaults to `true`.
- `addRecord(String)`: ignores null and blank values; stores every accepted string unchanged and in insertion order.
- `getRecords()`: returns an unmodifiable defensive copy.
- `clearRecords()`: clears the legacy string-record collection.

The original public class/package and methods remain available through the facade at this prototype location. The new structured service is additive and separate from the legacy string list.

## Java file inventory

- **BanManager.java** — Compatibility facade in the original `staffops.ideas` package. Retains the enabled flag, legacy string collection, null/blank filtering, insertion order, defensive-copy retrieval and original method signatures. Adds `getService()` for access to the standalone structured service.
- **BanDuration.java** — Represents permanent or positive temporary durations. Temporary values are expressed in seconds; expiry calculation guards invalid timestamps and arithmetic overflow.
- **BanRecordStatus.java** — Defines the local lifecycle states `ACTIVE`, `REVOKED` and `EXPIRED`.
- **BanRequest.java** — Captures a caller-supplied record ID, target ID/name, reason, actor ID, duration and creation timestamp.
- **BanRecord.java** — Combines a request with lifecycle status, update timestamp, last actor and note. Provides immutable status transitions and duration/expiry accessors.
- **BanManagerSettings.java** — Configures the maximum number of structured records held by one service instance; includes a bounded default.
- **BanManagerIssue.java** — Represents one validation diagnostic with a stable code and readable message.
- **BanManagerValidation.java** — Exposes an immutable issue list and aggregate validity result.
- **BanManagerValidator.java** — Checks required request identity, target, reason, actor and duration fields, plus non-negative creation timestamps. It does not impose punishment policy.
- **BanRepository.java** — Defines the replaceable record-storage boundary.
- **InMemoryBanRepository.java** — Provides synchronized, insertion-ordered process-local storage and immutable snapshots.
- **BanAuditEntry.java** — Captures record ID, action, actor, detail and timestamp for local administrative history.
- **BanAuditLog.java** — Defines the audit append/snapshot boundary.
- **InMemoryBanAuditLog.java** — Stores a bounded, synchronized, process-local audit history.
- **BanQuery.java** — Defines optional exact-match filters for status, target ID and creating actor ID.
- **BanSnapshot.java** — Captures an immutable point-in-time record list and capture timestamp.
- **BanSummary.java** — Calculates total, active, revoked, expired and permanent-record counts from a snapshot.
- **BanManagerResult.java** — Returns operation success, stable result code, readable message, optional record and optional validation details.
- **BanManagerService.java** — Coordinates request validation, duplicate-ID protection, record-capacity checks, local creation, manual revocation, caller-triggered expiry processing, filtered queries, summaries and audit capture. Expiry processing is explicit; no scheduler is registered.
- **BanReportFormatter.java** — Formats snapshot totals and individual record details as plain text for diagnostics.

## Basic usage

Create a service with explicit in-memory dependencies:

```java
BanRepository repository = new InMemoryBanRepository();
BanAuditLog audit = new InMemoryBanAuditLog(1000);
BanManagerService service = new BanManagerService(
    repository, audit, BanManagerSettings.defaults()
);

BanRequest request = new BanRequest(
    "record-001", "player-id", "PlayerName", "Caller supplied reason",
    "staff-id", BanDuration.temporary(3600L), System.currentTimeMillis()
);
BanManagerResult result = service.create(request);
```

The example creates a local record only. It does not execute a punishment.

## Operational boundaries

- The included repository and audit log are in-memory and are lost when the process ends.
- The service requires the caller to provide IDs, actor identity, reason, duration and timestamps.
- `expireDue(now)` must be invoked by an external caller; no background task or clock is installed.
- Revocation changes only the local record status. It does not unban a player on a server.
- No default punishment durations, offence policy, appeal policy or staff permission rules are defined.
- No Minecraft/Forge hooks, commands, GUI, HUD, packet interception, server API, AlphaClient Core, Supabase, remote persistence or Alpha Launcher integration are included.
- A production adapter must enforce authorization through the existing authoritative permission system and persist records transactionally before this prototype can be considered production-ready.

## Verification status

The source idea and repository structure were inspected before implementation. The Java sources and documentation were added to the `mod-ideas` branch. Compilation, automated tests, Java 8/Forge compatibility, concurrency under real workloads, persistence, server integration and in-game behavior have **not** been verified.
