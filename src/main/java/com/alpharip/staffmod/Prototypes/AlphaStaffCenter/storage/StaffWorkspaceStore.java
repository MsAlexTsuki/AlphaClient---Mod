package com.alpharip.staffmod.Prototypes.AlphaStaffCenter.storage;

import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model.StaffWorkspace;
import java.util.List;

public interface StaffWorkspaceStore {
    void save(StaffWorkspace workspace);
    StaffWorkspace find(String workspaceId);
    boolean delete(String workspaceId);
    List<StaffWorkspace> loadAll();
}