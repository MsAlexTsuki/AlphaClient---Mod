# AlphaServerCore Prototype

## Purpose
A standalone client-side server directory and shared data model. The source idea describes server records, tags, selected-server state, options, and text records. This prototype gives those concepts a structured API while keeping adjacent server features separate.

## Java structure
- `AlphaServerCore.java` — public facade; preserves the original feature constants, enabled state, options, record history, search, and clear methods.
- `model/ServerRecord.java` — immutable server identity, display name, address, description, enabled state, and tags.
- `model/ServerCoreEvent.java` — typed directory change events.
- `model/ServerCoreSnapshot.java` — read-only snapshot of servers and selected server ID.
- `registry/ServerRegistry.java` — ordered in-memory registry keyed by stable server ID.
- `registry/ServerSelectionState.java` — selected-server state, separate from favorite and recent-server features.
- `registry/ServerRepository.java` and `registry/InMemoryServerRepository.java` — replaceable persistence contract and process-local implementation.
- `search/ServerQuery.java`, `search/ServerSortOrder.java`, and `search/ServerSearchService.java` — text, tag, enabled-state filtering, and sorting.
- `service/ServerDirectoryService.java` — create, update, remove, select, clear, and search operations.
- `service/ServerRecordValidator.java` — required-field and duplicate-address validation.
- `service/ServerSelectionController.java` — selection operations against the registry.
- `service/ServerCoreListener.java` — event listener contract.

## Scope boundaries
- This is the shared server directory/data layer, not a second server manager UI.
- Server favorites, recent-server history, server folders, and server-to-profile auto-loading remain separate features.
- The existing `AutoLoadingServerProfiles` prototype is not replaced or modified. Its address matching and profile activation flow remain separate.
- No Minecraft/Forge connection hooks, server-list GUI, ping requests, network transport, or live server status polling are implemented.
- The repository interface currently has only an in-memory implementation. Data is not persisted across process restarts.
- No Supabase, remote storage, production integration, rank changes, or Alpha Launcher changes are included.

## Notes
The source's `record(String)` API is retained as a legacy text-record list and is not conflated with structured server records. Selected server state is held by ID and is cleared when that server is removed. Server addresses are checked for case-insensitive duplicates; this prototype does not implement the domain/port matching rules from AutoLoadingServerProfiles.

## Verification status
Files are committed on the `mod-ideas` branch. Compilation, automated tests, and in-game integration have not been performed.
