package com.alpharip.staffmod.Prototypes.AlphaStaffCenter.service;

import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.event.StaffCenterEventBus;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model.StaffCenterEvent;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model.StaffNavigationRequest;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model.StaffPanelDescriptor;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model.StaffWorkspace;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model.StaffWorkspacePage;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.registry.StaffPanelRegistry;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.registry.StaffWorkspaceRegistry;

public final class StaffNavigationService {
    private final StaffWorkspaceRegistry workspaces;private final StaffPanelRegistry panels;private final StaffCenterEventBus events;
    public StaffNavigationService(StaffWorkspaceRegistry workspaces,StaffPanelRegistry panels,StaffCenterEventBus events){
        if(workspaces==null||panels==null||events==null)throw new IllegalArgumentException("Dependencies are required.");
        this.workspaces=workspaces;this.panels=panels;this.events=events;
    }
    public synchronized boolean request(StaffNavigationRequest request){
        if(request==null)return false;
        StaffWorkspace workspace=workspaces.get(request.getWorkspaceId());
        StaffPanelDescriptor panel=panels.get(request.getPanelId());
        if(workspace==null||panel==null)return false;
        StaffWorkspacePage page=workspace.findPage(request.getPageId());
        if(page==null||!page.getPanelIds().contains(panel.getId()))return false;
        if(panel.getStatus()!=com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model.StaffPanelStatus.AVAILABLE)return false;
        events.publish(new StaffCenterEvent(StaffCenterEvent.Type.NAVIGATION_REQUESTED,panel.getId(),request.getWorkspaceId()+":"+request.getPageId(),System.currentTimeMillis()));
        return true;
    }
}