package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ModuleManagerWorkspaceStore {
    private final Map<String,ModuleManagerWorkspace> workspaces=new LinkedHashMap<String,ModuleManagerWorkspace>();
    public synchronized void save(ModuleManagerWorkspace workspace){
        if(workspace==null)throw new IllegalArgumentException("Workspace is required.");
        workspaces.put(workspace.getId(),workspace);
    }
    public synchronized ModuleManagerWorkspace get(String id){return workspaces.get(id);}
    public synchronized boolean remove(String id){return workspaces.remove(id)!=null;}
    public synchronized List<ModuleManagerWorkspace> all(){
        return Collections.unmodifiableList(new ArrayList<ModuleManagerWorkspace>(workspaces.values()));
    }
}