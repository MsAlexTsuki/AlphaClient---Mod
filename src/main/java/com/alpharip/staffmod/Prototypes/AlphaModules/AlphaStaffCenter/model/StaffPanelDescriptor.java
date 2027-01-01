package com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model;

/** Describes a panel supplied by another StaffOps feature; it does not implement that feature. */
public final class StaffPanelDescriptor {
    private final String id, title, description, target;
    private final StaffPanelCategory category;
    private final StaffPanelStatus status;
    private final int order;
    public StaffPanelDescriptor(String id, String title, String description, StaffPanelCategory category,
                                StaffPanelStatus status, String target, int order) {
        if (blank(id) || blank(title)) throw new IllegalArgumentException("Panel id and title are required.");
        this.id=id.trim(); this.title=title.trim(); this.description=description==null?"":description.trim();
        this.category=category==null?StaffPanelCategory.OTHER:category;
        this.status=status==null?StaffPanelStatus.UNKNOWN:status;
        this.target=target==null?"":target.trim(); this.order=order;
    }
    private static boolean blank(String s){return s==null||s.trim().isEmpty();}
    public String getId(){return id;} public String getTitle(){return title;}
    public String getDescription(){return description;} public StaffPanelCategory getCategory(){return category;}
    public StaffPanelStatus getStatus(){return status;} public String getTarget(){return target;}
    public int getOrder(){return order;}
}