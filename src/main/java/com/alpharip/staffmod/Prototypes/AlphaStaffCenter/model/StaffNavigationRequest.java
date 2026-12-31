package com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model;

public final class StaffNavigationRequest {
    private final String workspaceId, pageId, panelId;
    public StaffNavigationRequest(String workspaceId,String pageId,String panelId){
        if(blank(workspaceId)||blank(pageId)||blank(panelId))throw new IllegalArgumentException("Workspace, page, and panel ids are required.");
        this.workspaceId=workspaceId;this.pageId=pageId;this.panelId=panelId;
    }
    private static boolean blank(String s){return s==null||s.trim().isEmpty();}
    public String getWorkspaceId(){return workspaceId;} public String getPageId(){return pageId;} public String getPanelId(){return panelId;}
}