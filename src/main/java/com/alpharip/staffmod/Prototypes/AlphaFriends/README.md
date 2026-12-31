# AlphaFriends Prototype

## Purpose
AlphaFriends is a standalone local friend-management prototype for AlphaClient. It models a personal friend list and the supporting data/services without depending on Minecraft runtime APIs or a remote backend.

## Features
- Add, remove, rename, and favorite friends using stable player identifiers.
- Store immutable friend profiles with tags and added timestamps.
- Track presence as Online, Offline, or Unknown, including an optional server label and observation timestamp.
- Receive and manage pending friend requests in a local request service.
- Store private per-friend notes.
- Create custom friend categories and assign friends to them.
- Search by username/player ID, category, favorite status, and presence.
- Keep a bounded recent-player history, with newest encounters first.
- Publish online notifications through a listener interface.
- Load/save friend profiles through a storage abstraction with an in-memory implementation.
- Expose sorted immutable list snapshots for a future GUI.
- Preserve the original AlphaFriends enabled-state and string-record API.

## Java files
- `AlphaFriends.java` — Facade and compatibility API.
- `Friend.java`, `FriendStatus.java`, `FriendPresence.java` — Friend profile and presence data.
- `FriendRegistry.java`, `FriendService.java`, `FriendValidator.java` — Registry, operations, and input validation.
- `FriendStorage.java`, `InMemoryFriendStorage.java` — Storage contract and process-local implementation.
- `FriendRequest.java`, `FriendRequestStatus.java`, `FriendRequestService.java` — Pending request model and local request handling.
- `FriendNote.java`, `FriendNoteStore.java` — Per-friend notes.
- `FriendCategory.java`, `FriendCategoryRegistry.java` — Custom grouping and assignments.
- `FriendPresenceProvider.java`, `FriendPresenceCache.java` — Presence lookup boundary and local cache.
- `FriendSearchQuery.java`, `FriendSearchService.java` — Search and filtering.
- `FriendOnlineListener.java`, `FriendNotificationService.java` — Online notification subscription boundary.
- `RecentPlayer.java`, `RecentPlayerHistory.java` — Bounded recent-player history.
- `FriendListSnapshot.java`, `FriendManagerModel.java` — Immutable UI-facing list state.

## Scope and limitations
- Prototype only, on the `mod-ideas` branch.
- No Supabase, network calls, Microsoft/Mojang API requests, or server-side friend synchronization.
- The in-memory storage and request service do not persist data across process restarts.
- Presence is not discovered automatically; a future approved integration must supply presence updates.
- Friend requests are locally modeled only; sending/receiving real requests requires a backend or server protocol.
- No Minecraft/Forge hooks, GUI screen, chat commands, or production client integration are wired.
- Player IDs must be supplied by a future integration; this prototype does not resolve usernames to UUIDs.

## Verification
Repository paths and source files were checked after creation. Compilation, automated tests, and in-game behavior have not been verified.
