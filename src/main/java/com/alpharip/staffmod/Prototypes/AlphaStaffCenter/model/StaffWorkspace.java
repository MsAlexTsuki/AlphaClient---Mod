package com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class StaffWorkspace {
    private final String id, name, description;
    private final List<StaffWorkspacePage> pages;
    public StaffWorkspace(String id, String name, String description, List<StaffWorkspacePage> pages) {
        if(id==null||id.trim().isEmpty()||name==null||name.trim().isEmpty()) throw new IllegalArgumentException("Workspace id and name are required.");
        this.id=id.trim(); this.name=name.trim(); this.description=description==null?"":description.trim();
        List<StaffWorkspacePage> copy=new ArrayList<StaffWorkspacePage>();
        if(pages!=null) for(StaffWorkspacePage page:pages) if(page!=null) copy.add(page);
        this.pages=Collections.unmodifiableList(copy);
    }
    public String getId(){return id;} public String getName(){return name;}
    public String getDescription(){return description;} public List<StaffWorkspacePage> getPages(){return pages;}
    public StaffWorkspacePage findPage(String pageId){for(StaffWorkspacePage page:pages)if(page.getId().equals(pageId))return page;return null;}
}