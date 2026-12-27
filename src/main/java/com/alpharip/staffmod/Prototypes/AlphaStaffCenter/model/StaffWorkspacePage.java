package com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class StaffWorkspacePage {
    private final String id, title;
    private final List<String> panelIds;
    public StaffWorkspacePage(String id, String title, List<String> panelIds) {
        if (id==null||id.trim().isEmpty()||title==null||title.trim().isEmpty()) throw new IllegalArgumentException("Page id and title are required.");
        this.id=id.trim(); this.title=title.trim();
        List<String> copy=new ArrayList<String>();
        if(panelIds!=null) for(String panelId:panelIds) if(panelId!=null&&!panelId.trim().isEmpty()&&!copy.contains(panelId.trim())) copy.add(panelId.trim());
        this.panelIds=Collections.unmodifiableList(copy);
    }
    public String getId(){return id;} public String getTitle(){return title;}
    public List<String> getPanelIds(){return panelIds;}
}