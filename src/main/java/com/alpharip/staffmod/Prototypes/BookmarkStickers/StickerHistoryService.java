package com.alpharip.staffmod.prototypes.bookmarkstickers;
import java.util.List;
public final class StickerHistoryService {
 private final StickerHistoryStore store;
 public StickerHistoryService(StickerHistoryStore store){if(store==null)throw new IllegalArgumentException("store required");this.store=store;}
 public void record(String action,StickerAssignment a,long time){store.append(new StickerHistoryEntry(action,a.getBookmarkId(),a.getOwnerId(),a.getStickerId(),time));}
 public List<StickerHistoryEntry> all(){return store.newestFirst();}
}