package com.alpharip.staffmod.Prototypes.AlphaStaffCenter.service;

import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.config.StaffCenterSettings;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model.StaffCenterSnapshot;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.registry.StaffPanelRegistry;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.registry.StaffWorkspaceRegistry;

public final class StaffCenterService {
    private final StaffWorkspaceService workspaces; private final StaffPanelCatalogService panels;
    private final StaffNavigationService navigation; private final StaffCenterDashboardService dashboard;
    private final StaffCenterSettings settings;
    public StaffCenterService(StaffWorkspaceService workspaces, StaffPanelCatalogService panels,
            StaffNavigationService navigation, StaffWorkspaceRegistry workspaceRegistry,
            StaffPanelRegistry panelRegistry, StaffCenterSettings settings) {
        if(workspaces==null||panels==null||navigation==null||workspaceRegistry==null||panelRegistry==null||settings==null)
            throw new IllegalArgumentException("Dependencies are required.");
        this.workspaces=workspaces; this.panels=panels; this.navigation=navigation; this.settings=settings;
        this.dashboard=new StaffCenterDashboardService(workspaceRegistry,panelRegistry);
    }
    public StaffCenterSnapshot snapshot(){return dashboard.snapshot();}
    public StaffWorkspaceService getWorkspaceService(){return workspaces;}
    public StaffPanelCatalogService getPanelService(){return panels;}
    public StaffNavigationService getNavigationService(){return navigation;}
    public StaffCenterSettings getSettings(){return settings;}
}