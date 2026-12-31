package com.alpharip.staffmod.Prototypes.AlphaControlCenter;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class ControlCenterModuleRegistry {
    private final Map<String,ControlCenterModule> modules=new LinkedHashMap<String,ControlCenterModule>();
    public synchronized void register(ControlCenterModule module){
        if(module==null)throw new IllegalArgumentException("Module is required.");
        if(modules.containsKey(module.getId()))throw new IllegalArgumentException("Duplicate module ID: "+module.getId());
        modules.put(module.getId(),module);
    }
    public synchronized ControlCenterModule get(String id){return modules.get(id);}
    public synchronized boolean contains(String id){return modules.containsKey(id);}
    public synchronized Collection<ControlCenterModule> all(){return java.util.Collections.unmodifiableList(new java.util.ArrayList<ControlCenterModule>(modules.values()));}
    public synchronized boolean unregister(String id){return modules.remove(id)!=null;}
    public synchronized int size(){return modules.size();}
}
