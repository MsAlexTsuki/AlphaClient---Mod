package com.alpharip.staffmod.Prototypes.AlphaStaffCenter.registry;

import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model.StaffWorkspace;
import java.util.ArrayList;import java.util.Collection;import java.util.LinkedHashMap;import java.util.List;import java.util.Map;

public final class StaffWorkspaceRegistry {
    private final Map<String,StaffWorkspace> items=new LinkedHashMap<String,StaffWorkspace>();
    public synchronized void register(StaffWorkspace workspace){if(workspace==null)throw new IllegalArgumentException("Workspace is required.");items.put(workspace.getId(),workspace);}
    public synchronized StaffWorkspace get(String id){return items.get(id);}
    public synchronized boolean remove(String id){return items.remove(id)!=null;}
    public synchronized List<StaffWorkspace> all(){return new ArrayList<StaffWorkspace>(items.values());}
    public synchronized int size(){return items.size();}
}