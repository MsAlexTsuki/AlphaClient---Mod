package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/** Session-local favorites; stores stable module IDs, not copied module objects. */
public final class ModuleManagerFavoriteStore {
    private final Set<String> ids=new LinkedHashSet<String>();
    public synchronized boolean add(String id){return valid(id)&&ids.add(id);}
    public synchronized boolean remove(String id){return ids.remove(id);}
    public synchronized boolean toggle(String id){if(!valid(id))return false;if(ids.remove(id))return false;ids.add(id);return true;}
    public synchronized boolean contains(String id){return ids.contains(id);}
    public synchronized List<String> getIds(){return Collections.unmodifiableList(new ArrayList<String>(ids));}
    public synchronized int size(){return ids.size();}
    private boolean valid(String id){return id!=null&&!id.trim().isEmpty();}
}