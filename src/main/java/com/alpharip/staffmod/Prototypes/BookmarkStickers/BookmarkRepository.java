package com.alpharip.staffmod.prototypes.bookmarkstickers;

import java.util.List;

public interface BookmarkRepository {
 void save(BookmarkRecord bookmark);
 BookmarkRecord get(String bookmarkId);
 List<BookmarkRecord> allForOwner(String ownerId);
 boolean remove(String bookmarkId);
}