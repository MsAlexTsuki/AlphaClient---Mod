package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

public final class ModuleManagerSelection {
    private final String moduleId; private final boolean selected;
    public ModuleManagerSelection(String moduleId,boolean selected){
        this.moduleId=moduleId==null?"":moduleId;this.selected=selected;
    }
    public String getModuleId(){return moduleId;} public boolean isSelected(){return selected;}
}