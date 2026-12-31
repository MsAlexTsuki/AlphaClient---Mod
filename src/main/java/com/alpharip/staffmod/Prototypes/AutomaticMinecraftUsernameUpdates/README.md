# Automatic Minecraft Username Updates

## Purpose
This prototype expands the original local settings and string-entry scaffold into a caller-driven username observation and change-history service.

## Preserved source API
- `isEnabled()` and `setEnabled(boolean)`
- `setSetting(String, String)`, `getSetting(String, String)`, and `getSettings()`
- `addEntry(String)`, `getEntries()`, `searchEntries(String)`, and `clearEntries()`
- Original feature name and descriptive constants

## Java file inventory
- `AutomaticMinecraftUsernameUpdates.java`
- `UsernameUpdateSettings.java`
- `UsernameUpdateContext.java`
- `UsernameIdentity.java`
- `UsernameUpdateRecord.java`
- `UsernameUpdateStatus.java`
- `UsernameUpdateResultCode.java`
- `UsernameUpdateResult.java`
- `UsernameUpdateValidator.java`
- `UsernameUpdateRepository.java`
- `InMemoryUsernameUpdateRepository.java`
- `UsernameUpdateIdGenerator.java`
- `UsernameUpdateQuery.java`
- `UsernameUpdateFilter.java`
- `UsernameUpdateEvent.java`
- `UsernameUpdateEventLog.java`
- `UsernameUpdateSnapshot.java`
- `UsernameUpdateService.java`
- `UsernameUpdateFormatter.java`
- `README.md` — Documents the preserved API, caller-driven flow, storage boundary and limitations.

## Observation flow
1. An external caller supplies an account key, username and observation timestamp.
2. The validator rejects blank keys/usernames and negative timestamps.
3. The first valid observation initializes the current username without claiming a change.
4. A matching subsequent username refreshes the observed timestamp and reports unchanged.
5. A different username creates a change record and updates the current local identity.
6. Callers can filter recorded changes by account key, text and inclusive timestamp range.
7. A bounded local event log records observation outcomes and validation rejections.

## Responsibilities and limitations
- The account key is an opaque caller-defined identifier; this prototype does not resolve or validate Microsoft/Minecraft account identity.
- Username observations must be supplied by an external integration. No Mojang/Microsoft API, launcher account, network request, polling loop, login hook or Minecraft event hook is implemented.
- The original title does not specify a polling interval, data source, notification behavior or remote synchronization policy. None is invented here.
- The initial observation is a baseline, not a username change.
- Current identities, change records, options and diagnostic events are process-local and are lost when the process exits.
- Original free-form string entries remain separate from structured username-change records.
- No GUI, HUD, notifications, Supabase, telemetry, production registration, AlphaClient Core, `development`, Alpha Launcher, rank or permission changes are included.

## Verification status
Source and documentation structure were reviewed. Compilation, automated tests, Forge compatibility, live account lookup and in-game behavior have not been verified.
