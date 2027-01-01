package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ModuleManagerGroupStore {
    private final Map<String,ModuleManagerGroup> groups=new LinkedHashMap<String,ModuleManagerGroup>();
    public synchronized void add(ModuleManagerGroup group){
        if(group==null)throw new IllegalArgumentException("Group is required.");
        if(groups.containsKey(group.getId()))throw new IllegalArgumentException("Duplicate group ID.");
        groups.put(group.getId(),group);
    }
    public synchronized ModuleManagerGroup get(String id){return groups.get(id);}
    public synchronized boolean remove(String id){return groups.remove(id)!=null;}
    public synchronized Collection<ModuleManagerGroup> all(){
        return Collections.unmodifiableList(new ArrayList<ModuleManagerGroup>(groups.values()));
    }
    public synchronized int size(){return groups.size();}
}