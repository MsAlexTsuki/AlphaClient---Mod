package com.alpharip.staffmod.Prototypes.AlphaStaffCenter.service;

import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.event.StaffCenterEventBus;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model.StaffCenterEvent;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model.StaffWorkspace;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.registry.StaffWorkspaceRegistry;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.storage.StaffWorkspaceStore;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.validation.StaffWorkspaceValidator;

public final class StaffWorkspaceService {
    private final StaffWorkspaceRegistry registry;private final StaffWorkspaceStore store;private final StaffCenterEventBus events;
    private final StaffWorkspaceValidator validator=new StaffWorkspaceValidator();
    public StaffWorkspaceService(StaffWorkspaceRegistry registry,StaffWorkspaceStore store,StaffCenterEventBus events){
        if(registry==null||store==null||events==null)throw new IllegalArgumentException("Dependencies are required.");
        this.registry=registry;this.store=store;this.events=events;
        for(StaffWorkspace workspace:store.loadAll())registry.register(workspace);
    }
    public synchronized boolean register(StaffWorkspace workspace){
        if(!validator.isValid(workspace))return false;
        registry.register(workspace);store.save(workspace);
        events.publish(new StaffCenterEvent(StaffCenterEvent.Type.WORKSPACE_REGISTERED,workspace.getId(),"Workspace registered.",System.currentTimeMillis()));
        return true;
    }
    public synchronized boolean remove(String id){
        boolean removed=registry.remove(id);store.delete(id);
        if(removed)events.publish(new StaffCenterEvent(StaffCenterEvent.Type.WORKSPACE_REMOVED,id,"Workspace removed.",System.currentTimeMillis()));
        return removed;
    }
    public synchronized StaffWorkspace get(String id){return registry.get(id);}
}