package com.alpharip.staffmod.Prototypes.AlphaControlCenter;

import java.util.List;
public class ControlCenterBulkActionService {
    private final ControlCenterService service;
    public ControlCenterBulkActionService(ControlCenterService service){if(service==null)throw new IllegalArgumentException("Service required.");this.service=service;}
    public int execute(String actor,ControlCenterSearchQuery query,ControlCenterBulkAction action,ControlCenterAccessPolicy policy){
        if(action==null)throw new IllegalArgumentException("Action required.");
        List<ControlCenterModuleSnapshot> targets=service.search(query);int changed=0;
        for(ControlCenterModuleSnapshot m:targets){
            if(m.getStatus()==ControlCenterModuleStatus.UNAVAILABLE||m.getStatus()==ControlCenterModuleStatus.ERROR)continue;
            if(service.setEnabled(actor,m.getId(),action==ControlCenterBulkAction.ENABLE_ALL_MATCHING,policy).isSuccess())changed++;
        }
        return changed;
    }
}
