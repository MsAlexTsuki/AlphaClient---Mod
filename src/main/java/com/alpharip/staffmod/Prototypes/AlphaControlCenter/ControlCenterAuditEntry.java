package com.alpharip.staffmod.Prototypes.AlphaControlCenter;

public final class ControlCenterAuditEntry {
    private final long timestamp; private final String actorId,moduleId,details;
    private final ControlCenterAction action; private final boolean successful;
    public ControlCenterAuditEntry(String actorId,String moduleId,ControlCenterAction action,String details,boolean successful){
        this.timestamp=System.currentTimeMillis();this.actorId=actorId==null?"unknown":actorId;
        this.moduleId=moduleId==null?"":moduleId;this.action=action;this.details=details==null?"":details;this.successful=successful;
    }
    public long getTimestamp(){return timestamp;} public String getActorId(){return actorId;}
    public String getModuleId(){return moduleId;} public ControlCenterAction getAction(){return action;}
    public String getDetails(){return details;} public boolean isSuccessful(){return successful;}
}
