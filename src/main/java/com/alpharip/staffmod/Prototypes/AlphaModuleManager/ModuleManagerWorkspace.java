package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

/** A saved local view of the existing menu, not a module configuration preset. */
public final class ModuleManagerWorkspace {
    private final String id,name;
    private final ModuleManagerView view;
    private final ModuleManagerSearchQuery query;
    private final ModuleManagerSortOrder sortOrder;
    public ModuleManagerWorkspace(String id,String name,ModuleManagerView view,
            ModuleManagerSearchQuery query,ModuleManagerSortOrder sortOrder){
        if(id==null||id.trim().isEmpty())throw new IllegalArgumentException("Workspace ID is required.");
        this.id=id;this.name=name==null?id:name;this.view=view==null?ModuleManagerView.ALL_MODULES:view;
        this.query=query==null?ModuleManagerSearchQuery.all():query;
        this.sortOrder=sortOrder==null?ModuleManagerSortOrder.MENU_ORDER:sortOrder;
    }
    public String getId(){return id;} public String getName(){return name;}
    public ModuleManagerView getView(){return view;} public ModuleManagerSearchQuery getQuery(){return query;}
    public ModuleManagerSortOrder getSortOrder(){return sortOrder;}
}