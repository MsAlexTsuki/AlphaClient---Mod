package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class ModuleManagerDashboardSnapshot {
    private final List<ModuleManagerMenuModule> modules;
    private final int enabled,disabled,unavailable,favorites;
    public ModuleManagerDashboardSnapshot(List<ModuleManagerMenuModule> modules,int favorites){
        List<ModuleManagerMenuModule> copy=new ArrayList<ModuleManagerMenuModule>();
        int on=0,off=0,missing=0;
        if(modules!=null)for(ModuleManagerMenuModule m:modules){
            if(m==null)continue;copy.add(m);
            if(!m.isAvailable())missing++;else if(m.isEnabled())on++;else off++;
        }
        this.modules=Collections.unmodifiableList(copy);this.enabled=on;this.disabled=off;
        this.unavailable=missing;this.favorites=Math.max(0,favorites);
    }
    public List<ModuleManagerMenuModule> getModules(){return modules;}
    public int getTotal(){return modules.size();} public int getEnabled(){return enabled;}
    public int getDisabled(){return disabled;} public int getUnavailable(){return unavailable;}
    public int getFavorites(){return favorites;}
}