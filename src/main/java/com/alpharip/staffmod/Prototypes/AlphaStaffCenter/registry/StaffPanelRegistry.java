package com.alpharip.staffmod.Prototypes.AlphaStaffCenter.registry;

import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model.StaffPanelDescriptor;
import java.util.ArrayList;import java.util.LinkedHashMap;import java.util.List;import java.util.Map;

public final class StaffPanelRegistry {
    private final Map<String,StaffPanelDescriptor> items=new LinkedHashMap<String,StaffPanelDescriptor>();
    public synchronized void register(StaffPanelDescriptor panel){if(panel==null)throw new IllegalArgumentException("Panel is required.");items.put(panel.getId(),panel);}
    public synchronized StaffPanelDescriptor get(String id){return items.get(id);}
    public synchronized boolean remove(String id){return items.remove(id)!=null;}
    public synchronized List<StaffPanelDescriptor> all(){return new ArrayList<StaffPanelDescriptor>(items.values());}
    public synchronized int size(){return items.size();}
}