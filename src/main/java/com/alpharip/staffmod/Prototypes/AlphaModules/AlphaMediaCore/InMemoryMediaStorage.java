package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/** Process-local implementation; does not write files or databases. */
public final class InMemoryMediaStorage implements MediaStorage {
 private final Map<String,MediaItem> items=new LinkedHashMap<String,MediaItem>();
 public synchronized void save(MediaItem item){if(item==null)throw new IllegalArgumentException("item required");items.put(item.getId(),item);}
 public synchronized MediaItem find(String id){return items.get(id);}
 public synchronized List<MediaItem> findAll(){return Collections.unmodifiableList(new ArrayList<MediaItem>(items.values()));}
 public synchronized boolean delete(String id){return items.remove(id)!=null;}
}
