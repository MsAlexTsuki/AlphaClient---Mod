package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

public final class ModuleManagerStatusSummary {
    private final int total,enabled,disabled,unavailable,configurable;
    public ModuleManagerStatusSummary(Iterable<ModuleManagerMenuModule> modules){
        int t=0,on=0,off=0,missing=0,config=0;
        if(modules!=null)for(ModuleManagerMenuModule m:modules)if(m!=null){
            t++;if(!m.isAvailable())missing++;else if(m.isEnabled())on++;else off++;
            if(m.isAvailable()&&m.isConfigurable())config++;
        }
        total=t;enabled=on;disabled=off;unavailable=missing;configurable=config;
    }
    public int getTotal(){return total;} public int getEnabled(){return enabled;}
    public int getDisabled(){return disabled;} public int getUnavailable(){return unavailable;}
    public int getConfigurable(){return configurable;}
}