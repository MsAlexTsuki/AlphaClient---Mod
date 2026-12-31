package com.alpharip.staffmod.prototypes.bookmarkstickers;

import java.util.*;

public final class InMemoryBookmarkRepository implements BookmarkRepository {
 private final Map<String,BookmarkRecord> records=new LinkedHashMap<String,BookmarkRecord>();
 public synchronized void save(BookmarkRecord b){if(b==null)throw new IllegalArgumentException("bookmark required");records.put(b.getId(),b);}
 public synchronized BookmarkRecord get(String id){return id==null?null:records.get(id);}
 public synchronized List<BookmarkRecord> allForOwner(String owner){List<BookmarkRecord> out=new ArrayList<BookmarkRecord>();for(BookmarkRecord b:records.values())if(b.getOwnerId().equals(owner))out.add(b);return Collections.unmodifiableList(out);}
 public synchronized boolean remove(String id){return id!=null&&records.remove(id)!=null;}
}