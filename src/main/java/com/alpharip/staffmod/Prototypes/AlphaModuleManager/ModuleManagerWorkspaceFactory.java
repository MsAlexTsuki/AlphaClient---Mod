package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

public final class ModuleManagerWorkspaceFactory {
    public ModuleManagerWorkspace create(String id,String name,ModuleManagerSession session){
        if(session==null)throw new IllegalArgumentException("Session is required.");
        return new ModuleManagerWorkspace(id,name,session.getView(),session.getQuery(),session.getSort());
    }
    public void restore(ModuleManagerWorkspace workspace,ModuleManagerSession session){
        if(workspace==null||session==null)throw new IllegalArgumentException("Workspace and session are required.");
        session.setView(workspace.getView());session.setQuery(workspace.getQuery());session.setSort(workspace.getSortOrder());
    }
}