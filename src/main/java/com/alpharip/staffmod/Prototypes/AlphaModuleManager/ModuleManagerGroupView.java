package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class ModuleManagerGroupView {
    private final ModuleManagerGroup group;private final List<ModuleManagerMenuModule> modules;
    public ModuleManagerGroupView(ModuleManagerGroup group,List<ModuleManagerMenuModule> all){
        if(group==null)throw new IllegalArgumentException("Group is required.");
        this.group=group;List<ModuleManagerMenuModule> found=new ArrayList<ModuleManagerMenuModule>();
        if(all!=null)for(ModuleManagerMenuModule m:all)if(m!=null&&group.getModuleIds().contains(m.getId()))found.add(m);
        modules=Collections.unmodifiableList(found);
    }
    public ModuleManagerGroup getGroup(){return group;} public List<ModuleManagerMenuModule> getModules(){return modules;}
}