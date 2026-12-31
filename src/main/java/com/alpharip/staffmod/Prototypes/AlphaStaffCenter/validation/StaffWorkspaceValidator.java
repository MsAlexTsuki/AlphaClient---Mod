package com.alpharip.staffmod.Prototypes.AlphaStaffCenter.validation;

import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model.StaffWorkspace;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model.StaffWorkspacePage;
import java.util.HashSet;import java.util.Set;

public final class StaffWorkspaceValidator {
    public boolean isValid(StaffWorkspace workspace){
        if(workspace==null||workspace.getPages().isEmpty())return false;
        Set<String> pageIds=new HashSet<String>();
        for(StaffWorkspacePage page:workspace.getPages()){
            if(page==null||!pageIds.add(page.getId()))return false;
        }
        return true;
    }
}