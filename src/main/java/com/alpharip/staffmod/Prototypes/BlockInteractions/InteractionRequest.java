package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionRequest {
    private final String id, actorId, blockId, reason;
    private final InteractionAction action;
    private final long created;
    public InteractionRequest(String id, String actor, String block, InteractionAction action, String reason, long time) {
        this.id=id;
        actorId=actor;
        blockId=block;
        this.action=action;
        this.reason=reason;
        created=time;
    }
    public String getId() {
        return id;
    }
    public String getActorId() {
        return actorId;
    }
    public String getBlockId() {
        return blockId;
    }
    public InteractionAction getAction() {
        return action;
    }
    public String getReason() {
        return reason;
    }
    public long getCreated() {
        return created;
    }
}
