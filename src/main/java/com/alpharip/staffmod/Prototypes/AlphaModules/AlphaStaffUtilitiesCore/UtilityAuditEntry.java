package com.alpharip.staffmod.Prototypes.AlphaStaffUtilitiesCore;

public final class UtilityAuditEntry {
    private final String moduleId, actionId, actorId, result;
    private final long timestamp;
    public UtilityAuditEntry(String moduleId, String actionId, String actorId, String result, long timestamp) {
        this.moduleId = moduleId; this.actionId = actionId; this.actorId = actorId;
        this.result = result; this.timestamp = timestamp;
    }
    public String getModuleId() { return moduleId; }
    public String getActionId() { return actionId; }
    public String getActorId() { return actorId; }
    public String getResult() { return result; }
    public long getTimestamp() { return timestamp; }
}
