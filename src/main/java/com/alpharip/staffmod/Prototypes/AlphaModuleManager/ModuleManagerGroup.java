package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/** User-defined local grouping of existing module IDs. */
public final class ModuleManagerGroup {
    private final String id,name;
    private final Set<String> moduleIds=new LinkedHashSet<String>();
    public ModuleManagerGroup(String id,String name){
        if(id==null||id.trim().isEmpty())throw new IllegalArgumentException("Group ID is required.");
        if(name==null||name.trim().isEmpty())throw new IllegalArgumentException("Group name is required.");
        this.id=id;this.name=name;
    }
    public String getId(){return id;} public String getName(){return name;}
    public synchronized boolean addModule(String moduleId){return valid(moduleId)&&moduleIds.add(moduleId);}
    public synchronized boolean removeModule(String moduleId){return moduleIds.remove(moduleId);}
    public synchronized List<String> getModuleIds(){return Collections.unmodifiableList(new ArrayList<String>(moduleIds));}
    private boolean valid(String value){return value!=null&&!value.trim().isEmpty();}
}