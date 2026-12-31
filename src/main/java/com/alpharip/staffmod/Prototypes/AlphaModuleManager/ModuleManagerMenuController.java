package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
public final class ModuleManagerMenuController {
    private final ModuleManagerFavoriteStore favorites;
    private final ModuleManagerGroupStore groups;
    private final ModuleManagerWorkspaceStore workspaces;
    public ModuleManagerMenuController(ModuleManagerFavoriteStore favorites,
            ModuleManagerGroupStore groups,ModuleManagerWorkspaceStore workspaces){
        if(favorites==null||groups==null||workspaces==null)throw new IllegalArgumentException("Stores are required.");
        this.favorites=favorites;this.groups=groups;this.workspaces=workspaces;
    }
    public List<ModuleManagerMenuModule> filter(List<ModuleManagerMenuModule> source,
            ModuleManagerSearchQuery query,ModuleManagerSortOrder sort){
        List<ModuleManagerMenuModule> out=new ArrayList<ModuleManagerMenuModule>();
        if(source!=null)for(ModuleManagerMenuModule m:source)if(m!=null&&(query==null||query.matches(m)))out.add(m);
        ModuleManagerSortOrder order=sort==null?ModuleManagerSortOrder.MENU_ORDER:sort;
        if(order==ModuleManagerSortOrder.NAME_ASCENDING)Collections.sort(out,byName(false));
        else if(order==ModuleManagerSortOrder.NAME_DESCENDING)Collections.sort(out,byName(true));
        else if(order==ModuleManagerSortOrder.CATEGORY)Collections.sort(out,new Comparator<ModuleManagerMenuModule>(){
            public int compare(ModuleManagerMenuModule a,ModuleManagerMenuModule b){
                int c=a.getCategory().compareToIgnoreCase(b.getCategory());
                return c!=0?c:a.getName().compareToIgnoreCase(b.getName());
            }});
        return Collections.unmodifiableList(out);
    }
    private Comparator<ModuleManagerMenuModule> byName(final boolean reverse){
        return new Comparator<ModuleManagerMenuModule>(){public int compare(ModuleManagerMenuModule a,ModuleManagerMenuModule b){
            int c=a.getName().compareToIgnoreCase(b.getName());return reverse?-c:c;}};
    }
    public boolean toggleFavorite(String id){return favorites.toggle(id);}
    public boolean isFavorite(String id){return favorites.contains(id);}
    public ModuleManagerFavoriteStore getFavorites(){return favorites;}
    public ModuleManagerGroupStore getGroups(){return groups;}
    public ModuleManagerWorkspaceStore getWorkspaces(){return workspaces;}
    public ModuleManagerActionResult toggleModule(String id,boolean enabled,ModuleManagerActionGateway gateway){
        if(gateway==null)return ModuleManagerActionResult.failure("Existing module action gateway is not connected.");
        return gateway.setEnabled(id,enabled);
    }
    public ModuleManagerActionResult openSettings(String id,ModuleManagerActionGateway gateway){
        if(gateway==null)return ModuleManagerActionResult.failure("Existing module settings gateway is not connected.");
        return gateway.openSettings(id);
    }
}