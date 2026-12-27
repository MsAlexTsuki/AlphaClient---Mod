package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Media-library composition root. Keeps the original enabled flag and string-record API. */
public class AlphaMediaCore {
 private boolean enabled=true;
 private final List<String> records=new ArrayList<String>();
 private final MediaLibraryService library;
 private final MediaCollectionService collections;
 private final MediaFavoriteService favorites;
 private final MediaHistoryService history;
 public AlphaMediaCore(){this(new InMemoryMediaStorage());}
 public AlphaMediaCore(MediaStorage storage){library=new MediaLibraryService(storage);collections=new MediaCollectionService();favorites=new MediaFavoriteService();history=new MediaHistoryService();library.setEnabledProvider(new MediaEnabledProvider(){public boolean isEnabled(){return AlphaMediaCore.this.isEnabled();}});}
 public synchronized boolean isEnabled(){return enabled;}
 public synchronized void setEnabled(boolean enabled){this.enabled=enabled;}
 public synchronized void addRecord(String record){if(record!=null)records.add(record);}
 public synchronized List<String> getRecords(){return Collections.unmodifiableList(new ArrayList<String>(records));}
 public synchronized void clearRecords(){records.clear();}
 public MediaLibraryService getLibrary(){return library;} public MediaCollectionService getCollections(){return collections;} public MediaFavoriteService getFavorites(){return favorites;} public MediaHistoryService getHistory(){return history;}
}
