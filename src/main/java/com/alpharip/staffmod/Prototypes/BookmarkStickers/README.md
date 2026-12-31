# BookmarkStickers — Bookmark Sticker Collection Prototype

## Purpose

This standalone prototype expands the original `BookmarkStickers` idea into a local bookmark-sticker catalogue, ownership, assignment, collection, history, query, and export workflow.

The original `BookmarkStickers.java` source is retained byte-for-byte, including its original package, constants, and public methods. The supporting implementation uses the separate package `com.alpharip.staffmod.prototypes.bookmarkstickers`.

## Java file inventory

### Preserved idea source
- `BookmarkStickers.java` — Exact original source copy. Retains the original map-backed `setSticker`, `removeSticker`, `getSticker`, and `all` API and the original feature metadata.

### Catalogue and sticker definitions
- `StickerRarity.java` — Defines the six supported rarity labels.
- `StickerCategory.java` — Defines general, community, event, seasonal, supporter, staff, and custom categories.
- `StickerDefinition.java` — Immutable sticker metadata: identifier, display name, description, asset key, rarity, category, and enabled state.
- `StickerCatalog.java` — Registers unique sticker definitions and returns immutable catalogue snapshots.
- `StickerCatalogSearchService.java` — Searches enabled definitions by text, category, and rarity.

### Bookmarks and ownership
- `BookmarkRecord.java` — Immutable bookmark identity, owner, label, target, and creation timestamp.
- `BookmarkRepository.java` — Storage contract for bookmark registration, lookup, owner listing, and removal.
- `InMemoryBookmarkRepository.java` — Synchronized process-local bookmark repository.
- `StickerOwnership.java` — Records a player's ownership of a sticker, acquisition source, and acquisition time.
- `StickerOwnershipStore.java` — Contract for ownership lookup, grant, revoke, and collection listing.
- `InMemoryStickerOwnershipStore.java` — Synchronized process-local ownership store with duplicate-grant protection.
- `StickerOwnershipService.java` — Grants only known, enabled catalogue stickers and exposes ownership/revocation operations.

### Assignment and validation
- `StickerAssignment.java` — Immutable bookmark-to-sticker assignment with owner and timestamp.
- `AssignmentStatus.java` — Enumerates assignment, removal, validation, ownership, and conflict outcomes.
- `AssignmentResult.java` — Carries the stable outcome, optional assignment, message, and success indicator.
- `BookmarkStickerRepository.java` — Contract for one sticker assignment per bookmark and assignment snapshots.
- `InMemoryBookmarkStickerRepository.java` — Synchronized process-local assignment repository; rejects a second assignment for the same bookmark.
- `StickerAssignmentValidator.java` — Checks bookmark existence, caller ownership, sticker existence/enabled state, and optional sticker ownership.
- `StickerAssignmentService.java` — Coordinates validation, assignment/removal, and history recording. It does not silently replace an existing sticker.

### Collection, history, and search
- `StickerHistoryEntry.java` — Immutable assignment/removal history event.
- `StickerHistoryStore.java` — Contract for appending and reading newest-first history.
- `InMemoryStickerHistoryStore.java` — Bounded, synchronized, process-local history.
- `StickerHistoryService.java` — Records assignment/removal events and exposes history snapshots.
- `StickerCollectionSnapshot.java` — Immutable summary of owned and assigned sticker IDs and catalogue size.
- `StickerCollectionService.java` — Builds collection summaries and lists enabled stickers the owner does not own.
- `BookmarkStickerFilter.java` — Optional owner, sticker, and text criteria for assignment searches.
- `BookmarkStickerQueryService.java` — Queries current assignments against bookmark ownership, sticker ID, and bookmark label/ID.

### Presentation, export, and composition
- `StickerSettings.java` — Defines local policy options for ownership requirement, replacement preference, history recording, and history capacity.
- `StickerExportFormatter.java` — Exports assignment and history records as quoted CSV.
- `StickerDiagnostics.java` — Reports missing or empty dependencies without modifying module state.
- `StickerViewModel.java` — Small UI-neutral view model for one bookmark's assigned sticker.
- `BookmarkStickerController.java` — Exposes assignment, removal, and view-model operations to a future UI layer.
- `BookmarkStickersModule.java` — Composition root wiring the in-memory repositories, services, query, collection, controller, and export formatter.

## Processing flow

1. Register a `StickerDefinition` in `StickerCatalog`.
2. Register a `BookmarkRecord` in `BookmarkRepository`.
3. Grant ownership through `StickerOwnershipService` when the player is entitled to the sticker.
4. Call `BookmarkStickerController.assign` (or `StickerAssignmentService.assign`) with the owner, bookmark, sticker, timestamp, and ownership requirement.
5. The validator checks bookmark ownership and sticker state before the repository stores the assignment.
6. Assignment/removal events are added to bounded history.
7. Collection and query services expose immutable snapshots for a future screen; the export formatter can produce CSV.

## Example

```java
BookmarkStickersModule module = new BookmarkStickersModule();
module.getCatalog().register(new StickerDefinition(
    "sticker_star", "Star", "A simple star sticker", "stickers/star",
    StickerRarity.COMMON, StickerCategory.GENERAL, true
));
module.getBookmarks().save(new BookmarkRecord(
    "bookmark_1", "player_1", "My base", "world:120,64,-30", 1000L
));
module.getOwnershipService().grant("player_1", "sticker_star", "earned", 1100L);
AssignmentResult result = module.getController().assign(
    "player_1", "bookmark_1", "sticker_star", 1200L,
    module.getSettings().isRequireOwnership()
);
```

## Boundaries and verification

- The original source class is preserved unchanged; the supporting classes are a separate prototype API.
- The module uses in-memory repositories only. Data is lost when the process ends.
- The original idea's category metadata is retained as source information. This prototype does not implement rank checks or assume that a category label grants entitlement.
- The current implementation does not connect to a real bookmark system, player identity provider, cosmetic inventory, Store, GUI, HUD, keybind, Forge event, AlphaClient Core, Supabase, or AlphaLauncher.
- `allowReplacement` and `recordHistory` are represented in settings for future policy wiring; the current assignment service rejects replacement and always records events. Do not treat those settings as active controls yet.
- Sticker asset keys are metadata only; no texture assets or rendering are included.
- Compilation, automated tests, Java 8/Forge compatibility, persistence, and in-game behavior have not been verified.
