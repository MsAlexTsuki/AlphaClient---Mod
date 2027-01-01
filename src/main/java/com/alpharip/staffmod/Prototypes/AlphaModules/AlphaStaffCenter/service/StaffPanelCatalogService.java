package com.alpharip.staffmod.Prototypes.AlphaStaffCenter.service;

import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.event.StaffCenterEventBus;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model.StaffCenterEvent;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model.StaffPanelDescriptor;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.registry.StaffPanelRegistry;

public final class StaffPanelCatalogService {
    private final StaffPanelRegistry registry;private final StaffCenterEventBus events;
    public StaffPanelCatalogService(StaffPanelRegistry registry,StaffCenterEventBus events){
        if(registry==null||events==null)throw new IllegalArgumentException("Dependencies are required.");this.registry=registry;this.events=events;
    }
    public synchronized void register(StaffPanelDescriptor panel){
        registry.register(panel);events.publish(new StaffCenterEvent(StaffCenterEvent.Type.PANEL_REGISTERED,panel.getId(),"Panel catalog entry registered.",System.currentTimeMillis()));
    }
    public synchronized boolean remove(String id){
        boolean removed=registry.remove(id);
        if(removed)events.publish(new StaffCenterEvent(StaffCenterEvent.Type.PANEL_REMOVED,id,"Panel catalog entry removed.",System.currentTimeMillis()));
        return removed;
    }
}