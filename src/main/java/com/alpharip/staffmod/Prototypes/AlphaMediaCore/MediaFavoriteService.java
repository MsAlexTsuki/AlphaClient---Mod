package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
public final class MediaFavoriteService {
 private final Set<String> favorites=new LinkedHashSet<String>();
 public synchronized boolean add(String id){return favorites.add(MediaValidator.required(id,"mediaId"));}
 public synchronized boolean remove(String id){return favorites.remove(id);}
 public synchronized boolean isFavorite(String id){return favorites.contains(id);}
 public synchronized Set<String> list(){return Collections.unmodifiableSet(new LinkedHashSet<String>(favorites));}
 public synchronized void clear(){favorites.clear();}
}
