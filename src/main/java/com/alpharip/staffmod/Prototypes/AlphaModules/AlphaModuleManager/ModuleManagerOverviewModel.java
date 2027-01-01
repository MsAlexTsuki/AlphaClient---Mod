package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

import java.util.List;
public final class ModuleManagerOverviewModel {
    private final ModuleManagerStatusSummary summary;private final int favorites,groups,workspaces;
    public ModuleManagerOverviewModel(List<ModuleManagerMenuModule> modules,
            ModuleManagerFavoriteStore favorites,ModuleManagerGroupStore groups,
            ModuleManagerWorkspaceStore workspaces){
        summary=new ModuleManagerStatusSummary(modules);
        this.favorites=favorites==null?0:favorites.size();
        this.groups=groups==null?0:groups.size();
        this.workspaces=workspaces==null?0:workspaces.all().size();
    }
    public ModuleManagerStatusSummary getSummary(){return summary;}
    public int getFavorites(){return favorites;} public int getGroups(){return groups;}
    public int getWorkspaces(){return workspaces;}
}