# AlphaMediaCore Prototype

## Purpose
A standalone local media-library model that expands the original AlphaMediaCore foundation while preserving its enabled flag and legacy string-record API.

## Included functionality
- Preserve `isEnabled()`, `setEnabled(boolean)`, `addRecord(String)`, `getRecords()`, and `clearRecords()`.
- Create, update, list, retrieve, and remove media catalog entries.
- Model image, video, screenshot, audio, document, and other media types.
- Store title, description, author, source reference, tags, visibility, and timestamps.
- Organize media into named collections.
- Search media by title, description, author, and tags.
- Filter by media type, visibility, and author; sort by title or creation date.
- Manage favorites and bounded recent-view history.
- Provide immutable catalog snapshots, statistics, and thumbnail descriptors.
- Create and validate import/export-shaped metadata records.
- Expose a storage interface with a process-local in-memory implementation.
- Model private/shared/public visibility as descriptive metadata only.

## Java files
- `AlphaMediaCore.java` — Compatibility facade and service composition root.
- `MediaItem.java`, `MediaType.java`, `MediaVisibility.java`, `MediaMetadata.java` — Media domain model.
- `MediaValidator.java` — Input validation.
- `MediaStorage.java`, `InMemoryMediaStorage.java`, `MediaEnabledProvider.java`, `MediaLibraryService.java` — Catalog storage and lifecycle.
- `MediaSearchService.java`, `MediaFilterService.java`, `MediaSortOrder.java`, `MediaSortService.java`, `MediaTagService.java` — Discovery and organization.
- `MediaCollection.java`, `MediaCollectionService.java` — Collections and membership.
- `MediaFavoriteService.java` — Favorites.
- `MediaHistoryEntry.java`, `MediaHistoryService.java` — Recent-view history.
- `MediaCatalogSnapshot.java`, `MediaCatalogService.java`, `MediaLibraryStatistics.java`, `MediaLibraryOverviewService.java` — Catalog overview models.
- `MediaExportRecord.java`, `MediaExportService.java`, `MediaImportService.java` — Metadata import/export conversion models.
- `MediaAccessDescriptor.java` — Descriptive visibility metadata, without authorization enforcement.
- `MediaThumbnail.java` — Future thumbnail reference and dimensions.
- `MediaRecordAdapter.java` — Adapter for legacy string records.

## Scope and limitations
- Prototype only on the `mod-ideas` branch.
- The included storage is in-memory only; catalog entries, collections, favorites, and history do not survive process restarts.
- Import/export currently converts metadata objects only; there is no JSON/file serialization, filesystem access, upload, download, or binary media processing.
- Thumbnail data is descriptive only; no image decoding, resizing, or rendering is implemented.
- Visibility values do not enforce user identity, ranks, or permissions. No existing Alpha rank rules are changed.
- No GUI, Minecraft/Forge hooks, network synchronization, Supabase, or production integration is connected.

## Verification
Repository paths and source state are checked after the prototype and documentation updates. Compilation, automated tests, and in-game behavior have not been verified.
