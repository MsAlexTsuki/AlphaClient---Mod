# AccountSwitcher expansion prototype

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/AccountSwitcher expansion/`  
**Package:** `com.alpharip.staffmod.accountswitchexpansion`  
**Branch:** `mod-ideas`

## Purpose

This prototype expands the account organization around the existing AlphaClient account switcher. It is not a replacement for `AccountInfoGui` or `AccountSwitchClient`.

The inspected `development` implementation already:
- obtains the saved Microsoft accounts supplied by AlphaLauncher;
- displays the accounts and marks the active Minecraft username;
- requests a switch through the launcher's loopback bridge;
- receives the new Minecraft session data and updates the client session;
- prevents switching while a world/player session is active.

The existing code remains the only owner of authentication, launcher communication and Minecraft session replacement. This prototype receives live account references and records a switch outcome only after the existing switch request has completed.

## Expansion features

- Per-account display aliases, groups, notes and tags.
- Favorites, pinned accounts and hidden-account state.
- Search across display name, email hint (runtime-only), alias, group, note and tags.
- Sorting by pinned/favorite, most recently used, display name, successful uses or failed switches.
- Successful/failed switch counters and bounded activity history.
- Explicit metadata snapshots and credential-free TSV export/import.
- Configurable and validated capacity limits.
- A storage interface that can later be backed by an approved local persistence adapter.
- Opaque account identity keys. When a stable launcher ID is unavailable, `AccountIdentityHasher` derives a SHA-256 key from the email; the email itself is not stored in metadata.

## Integration contract

1. Read the current saved accounts through the existing `AccountSwitchClient.getSavedAccounts()` method.
2. Adapt each saved account to an `AccountReference`. The current `SavedAccount` exposes name and email; use `AccountIdentityHasher` to derive an opaque key if no stable account ID is exposed.
3. Build the expansion catalog for the additional sorting, filtering and metadata labels.
4. Keep the existing account button and `AccountSwitchClient.switchAccount(email)` flow unchanged.
5. After the existing switch call returns, invoke `recordSwitchOutcome` with the opaque account key, success flag and timestamp.
6. Do not pass access tokens, bridge secrets or Minecraft session tokens to this package.

The prototype does not call `switchAccount`, perform Microsoft OAuth, alter `Minecraft.getSession()`, or modify any existing GUI.

## Java file inventory

- **AccountActivityEvent.java** — Immutable credential-free switch and metadata activity event.
- **AccountActivityRepository.java** — Defines bounded activity-history storage.
- **AccountActivityType.java** — Enumerates successful/failed switch and metadata preference event types.
- **AccountIdentityHasher.java** — Derives an opaque SHA-256 key from an email when the current bridge exposes no stable account ID; the email itself is not retained.
- **AccountMetadata.java** — Immutable alias, group, favorite, hidden, pinned, usage-counter, note and tag metadata without credentials.
- **AccountMetadataRepository.java** — Defines lookup and mutation of account organization metadata independently of authentication.
- **AccountReference.java** — Runtime-only launcher account identity and display fields; email hint is never written by the metadata store.
- **AccountSwitcherCatalog.java** — Filters hidden accounts and searches/sorts live accounts without changing the existing account source.
- **AccountSwitcherCatalogEntry.java** — Joins a live launcher account reference with optional local organization metadata.
- **AccountSwitcherExpansion.java** — Documents the expansion boundary and preserves the idea class name as a marker.
- **AccountSwitcherExpansionController.java** — Exposes UI-neutral metadata, catalog and history operations for a future panel.
- **AccountSwitcherExpansionResult.java** — Immutable result with status, diagnostic message and opaque account key.
- **AccountSwitcherExpansionResultCode.java** — Stable outcomes for metadata updates, removals, history capture and validation.
- **AccountSwitcherExpansionService.java** — Coordinates metadata, flags, switch outcome recording, catalog generation, history, validation and capacity limits; it does not switch accounts.
- **AccountSwitcherExpansionSettings.java** — Defines enablement and bounded metadata/history/name/tag limits.
- **AccountSwitcherExpansionSettingsValidation.java** — Returns immutable settings validation errors.
- **AccountSwitcherExpansionSettingsValidator.java** — Validates account, history, alias, note and tag capacities.
- **AccountSwitcherExpansionSnapshot.java** — Provides immutable settings, metadata and activity snapshots.
- **AccountSwitcherExportFormatter.java** — Exports credential-free metadata as readable escaped TSV.
- **AccountSwitcherHistoryQuery.java** — Defines optional account/type filters and a bounded activity result limit.
- **AccountSwitcherHistoryService.java** — Searches retained activity newest-first by account and event type.
- **AccountSwitcherMetadataCodec.java** — Parses bounded TSV metadata imports and validates numeric fields.
- **AccountSwitcherSortMode.java** — Defines pinned/favorite, recent, name, usage and failure sorting.
- **InMemoryAccountActivityRepository.java** — Stores bounded newest-first process-local activity history.
- **InMemoryAccountMetadataRepository.java** — Synchronized process-local metadata implementation with defensive list snapshots.

## Storage and privacy boundaries

- All supplied repositories are process-local and lose data when the game process exits.
- No email address, password, OAuth token, access token, bridge secret or Minecraft session token is stored in metadata or history.
- The email hint on `AccountReference` exists only for live search/display adaptation and must not be passed to persistent metadata.
- Export/import contains opaque keys and user-created metadata only. Treat exports as private because opaque keys still identify account records within the user's environment.
- No disk persistence, encryption, Supabase, telemetry or cross-device synchronization is included.
- The existing launcher remains authoritative for the actual saved Microsoft account list.

## Verification status

Source files and the existing development integration points were inspected. Repository structure and documentation were checked after creation. Compilation, automated tests, Java 8 / Forge 1.8.9 compatibility, integration with the live launcher bridge and in-game behavior have **not** been verified.
