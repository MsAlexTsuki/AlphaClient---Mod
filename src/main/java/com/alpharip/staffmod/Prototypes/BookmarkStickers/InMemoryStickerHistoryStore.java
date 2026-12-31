package com.alpharip.staffmod.prototypes.bookmarkstickers;
import java.util.*;
public final class InMemoryStickerHistoryStore implements StickerHistoryStore {
 private final int limit; private final Deque<StickerHistoryEntry> entries=new ArrayDeque<StickerHistoryEntry>();
 public InMemoryStickerHistoryStore(int limit){if(limit<1)throw new IllegalArgumentException("limit must be positive");this.limit=limit;}
 public synchronized void append(StickerHistoryEntry e){if(e==null)throw new IllegalArgumentException("entry required");entries.addFirst(e);while(entries.size()>limit)entries.removeLast();}
 public synchronized List<StickerHistoryEntry> newestFirst(){return Collections.unmodifiableList(new ArrayList<StickerHistoryEntry>(entries));}
}