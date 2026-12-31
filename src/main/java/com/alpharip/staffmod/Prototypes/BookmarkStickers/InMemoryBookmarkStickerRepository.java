package com.alpharip.staffmod.prototypes.bookmarkstickers;

import java.util.*;

public final class InMemoryBookmarkStickerRepository implements BookmarkStickerRepository {
 private final Map<String,StickerAssignment> assignments=new LinkedHashMap<String,StickerAssignment>();
 public synchronized String getStickerId(String id){StickerAssignment a=assignments.get(id);return a==null?null:a.getStickerId();}
 public synchronized boolean assign(StickerAssignment a){if(a==null)throw new IllegalArgumentException("assignment required");if(assignments.containsKey(a.getBookmarkId()))return false;assignments.put(a.getBookmarkId(),a);return true;}
 public synchronized StickerAssignment remove(String id,long time){return id==null?null:assignments.remove(id);}
 public synchronized Map<String,StickerAssignment> snapshot(){return Collections.unmodifiableMap(new LinkedHashMap<String,StickerAssignment>(assignments));}
}