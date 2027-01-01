package com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model;

public final class StaffCenterEvent {
    public enum Type { WORKSPACE_REGISTERED, WORKSPACE_REMOVED, PANEL_REGISTERED, PANEL_REMOVED, NAVIGATION_REQUESTED }
    private final Type type; private final String subjectId, detail; private final long timestamp;
    public StaffCenterEvent(Type type,String subjectId,String detail,long timestamp){
        if(type==null)throw new IllegalArgumentException("Event type is required.");
        this.type=type;this.subjectId=subjectId==null?"":subjectId;this.detail=detail==null?"":detail;this.timestamp=timestamp;
    }
    public Type getType(){return type;} public String getSubjectId(){return subjectId;}
    public String getDetail(){return detail;} public long getTimestamp(){return timestamp;}
}