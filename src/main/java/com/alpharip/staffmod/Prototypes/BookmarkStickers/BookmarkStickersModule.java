package com.alpharip.staffmod.prototypes.bookmarkstickers;
public final class BookmarkStickersModule {
 private final StickerSettings settings=StickerSettings.defaults();
 private final StickerCatalog catalog=new StickerCatalog();
 private final BookmarkRepository bookmarks=new InMemoryBookmarkRepository();
 private final StickerOwnershipStore ownership=new InMemoryStickerOwnershipStore();
 private final BookmarkStickerRepository assignments=new InMemoryBookmarkStickerRepository();
 private final StickerHistoryService history=new StickerHistoryService(new InMemoryStickerHistoryStore(settings.getHistoryLimit()));
 private final StickerAssignmentService assignmentService=new StickerAssignmentService(bookmarks,catalog,ownership,assignments,new StickerAssignmentValidator(),history);
 private final StickerCollectionService collections=new StickerCollectionService(catalog,ownership,assignments);
 private final StickerOwnershipService ownershipService=new StickerOwnershipService(catalog,ownership);
 private final BookmarkStickerController controller=new BookmarkStickerController(assignmentService,catalog,assignments);
 private final StickerCatalogSearchService catalogSearch=new StickerCatalogSearchService(catalog);
 private final BookmarkStickerQueryService query=new BookmarkStickerQueryService(bookmarks,assignments);
 private final StickerExportFormatter exporter=new StickerExportFormatter();
 public StickerSettings getSettings(){return settings;}public StickerCatalog getCatalog(){return catalog;}
 public BookmarkRepository getBookmarks(){return bookmarks;}public StickerOwnershipStore getOwnership(){return ownership;}
 public StickerHistoryService getHistory(){return history;}public StickerCollectionService getCollections(){return collections;}
 public StickerOwnershipService getOwnershipService(){return ownershipService;}public BookmarkStickerController getController(){return controller;}
 public BookmarkStickerRepository getAssignments(){return assignments;}public StickerCatalogSearchService getCatalogSearch(){return catalogSearch;}
 public BookmarkStickerQueryService getQuery(){return query;}public StickerExportFormatter getExporter(){return exporter;}
}