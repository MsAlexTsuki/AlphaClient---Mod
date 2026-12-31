package com.alpharip.staffmod.prototypes.bookmarkstickers;
import java.util.*;
public final class StickerDiagnostics {
 public List<String> inspect(StickerCatalog catalog,StickerSettings settings,BookmarkRepository bookmarks,StickerOwnershipStore ownership,BookmarkStickerRepository assignments){
  List<String> issues=new ArrayList<String>();if(catalog==null)issues.add("Sticker catalog is missing");else if(catalog.all().isEmpty())issues.add("Sticker catalog is empty");
  if(settings==null)issues.add("Sticker settings are missing");if(bookmarks==null)issues.add("Bookmark repository is missing");
  if(ownership==null)issues.add("Ownership store is missing");if(assignments==null)issues.add("Assignment repository is missing");
  return Collections.unmodifiableList(issues);
 }
}