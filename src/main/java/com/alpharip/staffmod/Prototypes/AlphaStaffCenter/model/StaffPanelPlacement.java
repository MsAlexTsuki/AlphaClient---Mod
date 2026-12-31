package com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model;

/** Presentation placement only; no rendering or screen coordinates are applied here. */
public final class StaffPanelPlacement {
    private final String panelId, pageId;
    private final int column, row, width, height;
    public StaffPanelPlacement(String panelId,String pageId,int column,int row,int width,int height){
        if(panelId==null||panelId.trim().isEmpty()||pageId==null||pageId.trim().isEmpty())throw new IllegalArgumentException("Panel and page ids are required.");
        if(column<0||row<0||width<1||height<1)throw new IllegalArgumentException("Invalid panel placement.");
        this.panelId=panelId;this.pageId=pageId;this.column=column;this.row=row;this.width=width;this.height=height;
    }
    public String getPanelId(){return panelId;} public String getPageId(){return pageId;}
    public int getColumn(){return column;} public int getRow(){return row;}
    public int getWidth(){return width;} public int getHeight(){return height;}
}