package com.alpharip.staffmod.Prototypes.BanManager;

/** Immutable local audit event for a record-management operation. */
public final class BanAuditEntry {
    private final String recordId, action, actorId, detail;
    private final long timestamp;
    public BanAuditEntry(String recordId,String action,String actorId,String detail,long timestamp){
        this.recordId=recordId;this.action=action;this.actorId=actorId;this.detail=detail;this.timestamp=timestamp;
    }
    public String getRecordId(){return recordId;} public String getAction(){return action;} public String getActorId(){return actorId;}
    public String getDetail(){return detail;} public long getTimestamp(){return timestamp;}
}
