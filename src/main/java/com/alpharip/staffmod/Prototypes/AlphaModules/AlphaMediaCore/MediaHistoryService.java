package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class MediaHistoryService {
 private final List<MediaHistoryEntry> entries=new ArrayList<MediaHistoryEntry>();private final int limit;
 public MediaHistoryService(){this(200);}public MediaHistoryService(int limit){if(limit<1)throw new IllegalArgumentException("limit must be positive");this.limit=limit;}
 public synchronized void record(String mediaId,String viewer,long at){entries.add(new MediaHistoryEntry(mediaId,viewer,at));while(entries.size()>limit)entries.remove(0);}
 public synchronized List<MediaHistoryEntry> list(){List<MediaHistoryEntry> copy=new ArrayList<MediaHistoryEntry>(entries);Collections.reverse(copy);return Collections.unmodifiableList(copy);}
 public synchronized void clear(){entries.clear();}
}
