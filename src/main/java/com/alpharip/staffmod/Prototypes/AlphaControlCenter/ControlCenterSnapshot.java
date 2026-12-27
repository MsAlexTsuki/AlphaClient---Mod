package com.alpharip.staffmod.Prototypes.AlphaControlCenter;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class ControlCenterSnapshot {
    private final List<ControlCenterModuleSnapshot> modules;private final int enabled,disabled,unavailable;
    public ControlCenterSnapshot(java.util.Collection<ControlCenterModule> source){
        List<ControlCenterModuleSnapshot> copy=new ArrayList<ControlCenterModuleSnapshot>();int on=0,off=0,missing=0;
        for(ControlCenterModule m:source){copy.add(new ControlCenterModuleSnapshot(m));if(m.getStatus()==ControlCenterModuleStatus.ENABLED)on++;else if(m.getStatus()==ControlCenterModuleStatus.DISABLED)off++;else missing++;}
        modules=Collections.unmodifiableList(copy);enabled=on;disabled=off;unavailable=missing;
    }
    public List<ControlCenterModuleSnapshot> getModules(){return modules;}public int getEnabledCount(){return enabled;}
    public int getDisabledCount(){return disabled;}public int getUnavailableCount(){return unavailable;}
}
