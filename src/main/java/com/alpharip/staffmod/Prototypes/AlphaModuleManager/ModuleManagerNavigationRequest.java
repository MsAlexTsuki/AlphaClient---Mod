package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

public final class ModuleManagerNavigationRequest {
    private final ModuleManagerView view; private final String moduleId;
    public ModuleManagerNavigationRequest(ModuleManagerView view,String moduleId){
        this.view=view==null?ModuleManagerView.OVERVIEW:view;this.moduleId=moduleId==null?"":moduleId;
    }
    public ModuleManagerView getView(){return view;} public String getModuleId(){return moduleId;}
}