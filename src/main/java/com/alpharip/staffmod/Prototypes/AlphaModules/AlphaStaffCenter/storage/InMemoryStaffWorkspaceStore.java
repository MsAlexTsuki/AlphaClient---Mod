package com.alpharip.staffmod.Prototypes.AlphaStaffCenter.storage;

import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model.StaffWorkspace;
import java.util.ArrayList;import java.util.LinkedHashMap;import java.util.List;import java.util.Map;

public final class InMemoryStaffWorkspaceStore implements StaffWorkspaceStore {
    private final Map<String,StaffWorkspace> data=new LinkedHashMap<String,StaffWorkspace>();
    public synchronized void save(StaffWorkspace workspace){if(workspace==null)throw new IllegalArgumentException("Workspace is required.");data.put(workspace.getId(),workspace);}
    public synchronized StaffWorkspace find(String id){return data.get(id);}
    public synchronized boolean delete(String id){return data.remove(id)!=null;}
    public synchronized List<StaffWorkspace> loadAll(){return new ArrayList<StaffWorkspace>(data.values());}
}