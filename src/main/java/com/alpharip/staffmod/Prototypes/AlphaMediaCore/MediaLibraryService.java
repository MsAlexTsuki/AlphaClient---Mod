package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

import java.util.List;
/** CRUD facade for the media catalog. */
public final class MediaLibraryService {
 private final MediaStorage storage;private MediaEnabledProvider enabledProvider;
 public MediaLibraryService(MediaStorage storage){if(storage==null)throw new IllegalArgumentException("storage required");this.storage=storage;}
 public void setEnabledProvider(MediaEnabledProvider provider){enabledProvider=provider;}
 private void requireEnabled(){if(enabledProvider!=null&&!enabledProvider.isEnabled())throw new IllegalStateException("AlphaMediaCore is disabled");}
 public synchronized void add(MediaItem item){requireEnabled();if(item==null)throw new IllegalArgumentException("item required");if(storage.find(item.getId())!=null)throw new IllegalArgumentException("duplicate media id");storage.save(item);}
 public synchronized void update(MediaItem item){requireEnabled();if(item==null||storage.find(item.getId())==null)throw new IllegalArgumentException("unknown media item");storage.save(item);}
 public synchronized MediaItem get(String id){requireEnabled();return storage.find(id);}
 public synchronized List<MediaItem> list(){requireEnabled();return storage.findAll();}
 public synchronized boolean remove(String id){requireEnabled();return storage.delete(id);}
}
