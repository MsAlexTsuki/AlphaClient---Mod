package com.alpharip.staffmod.Prototypes.AlphaStaffCenter.service;

import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model.StaffCenterSnapshot;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.registry.StaffPanelRegistry;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.registry.StaffWorkspaceRegistry;

public final class StaffCenterDashboardService {
    private final StaffWorkspaceRegistry workspaces; private final StaffPanelRegistry panels;
    public StaffCenterDashboardService(StaffWorkspaceRegistry workspaces, StaffPanelRegistry panels) {
        if(workspaces==null||panels==null) throw new IllegalArgumentException("Registries are required.");
        this.workspaces=workspaces; this.panels=panels;
    }
    public synchronized StaffCenterSnapshot snapshot() {
        return new StaffCenterSnapshot(workspaces.all(), panels.all());
    }
}