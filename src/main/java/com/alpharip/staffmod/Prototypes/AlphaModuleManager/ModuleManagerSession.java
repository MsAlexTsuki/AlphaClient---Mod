package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

/** Transient navigation and selection state for one open menu session. */
public final class ModuleManagerSession {
    private ModuleManagerView view=ModuleManagerView.OVERVIEW;
    private String selectedModuleId="",selectedGroupId="";
    private ModuleManagerSearchQuery query=ModuleManagerSearchQuery.all();
    private ModuleManagerSortOrder sort=ModuleManagerSortOrder.MENU_ORDER;
    private int page;
    public synchronized ModuleManagerView getView(){return view;}
    public synchronized void setView(ModuleManagerView value){view=value==null?ModuleManagerView.OVERVIEW:value;page=0;}
    public synchronized String getSelectedModuleId(){return selectedModuleId;}
    public synchronized void selectModule(String id){selectedModuleId=id==null?"":id;view=ModuleManagerView.MODULE_DETAILS;}
    public synchronized String getSelectedGroupId(){return selectedGroupId;}
    public synchronized void selectGroup(String id){selectedGroupId=id==null?"":id;view=ModuleManagerView.GROUPS;}
    public synchronized ModuleManagerSearchQuery getQuery(){return query;}
    public synchronized void setQuery(ModuleManagerSearchQuery value){query=value==null?ModuleManagerSearchQuery.all():value;page=0;}
    public synchronized ModuleManagerSortOrder getSort(){return sort;}
    public synchronized void setSort(ModuleManagerSortOrder value){sort=value==null?ModuleManagerSortOrder.MENU_ORDER:value;page=0;}
    public synchronized int getPage(){return page;}
    public synchronized void setPage(int value){page=Math.max(0,value);}
}