package com.alpharip.staffmod.Prototypes.BanManager;

/** Caller-supplied request to create a ban record; this does not execute a server ban. */
public final class BanRequest {
    private final String id, targetId, targetName, reason, actorId;
    private final BanDuration duration;
    private final long createdAtMillis;
    public BanRequest(String id, String targetId, String targetName, String reason, String actorId, BanDuration duration, long createdAtMillis) {
        this.id=id; this.targetId=targetId; this.targetName=targetName; this.reason=reason; this.actorId=actorId; this.duration=duration; this.createdAtMillis=createdAtMillis;
    }
    public String getId(){return id;} public String getTargetId(){return targetId;} public String getTargetName(){return targetName;}
    public String getReason(){return reason;} public String getActorId(){return actorId;} public BanDuration getDuration(){return duration;}
    public long getCreatedAtMillis(){return createdAtMillis;}
}
