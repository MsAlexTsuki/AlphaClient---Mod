package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropRequest {
    private final String id, actor, item, reason;
    private final int amount;
    private final long created;
    public DropRequest(String id, String actor, String item, int amount, String reason, long time) {
        this.id=id;
        this.actor=actor;
        this.item=item;
        this.amount=amount;
        this.reason=reason;
        created=time;
    }
    public String getId() {
        return id;
    }
    public String getActor() {
        return actor;
    }
    public String getItem() {
        return item;
    }
    public int getAmount() {
        return amount;
    }
    public String getReason() {
        return reason;
    }
    public long getCreated() {
        return created;
    }
}
