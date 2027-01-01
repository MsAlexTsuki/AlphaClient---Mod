package com.alpharip.staffmod.Prototypes.AlphaStaffCenter.search;

import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model.StaffPanelCategory;

public final class StaffCenterSearchQuery {
    private final String text; private final StaffPanelCategory category;
    public StaffCenterSearchQuery(String text, StaffPanelCategory category) {
        this.text=text==null?"":text.trim().toLowerCase(); this.category=category;
    }
    public String getText(){return text;} public StaffPanelCategory getCategory(){return category;}
}