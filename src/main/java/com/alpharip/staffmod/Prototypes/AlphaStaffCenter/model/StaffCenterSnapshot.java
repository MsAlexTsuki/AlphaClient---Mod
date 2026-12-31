package com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class StaffCenterSnapshot {
    private final List<StaffWorkspace> workspaces;
    private final List<StaffPanelDescriptor> panels;
    public StaffCenterSnapshot(List<StaffWorkspace> workspaces,List<StaffPanelDescriptor> panels){
        this.workspaces=Collections.unmodifiableList(new ArrayList<StaffWorkspace>(workspaces));
        this.panels=Collections.unmodifiableList(new ArrayList<StaffPanelDescriptor>(panels));
    }
    public List<StaffWorkspace> getWorkspaces(){return workspaces;}
    public List<StaffPanelDescriptor> getPanels(){return panels;}
    public int getWorkspaceCount(){return workspaces.size();}
    public int getPanelCount(){return panels.size();}
}