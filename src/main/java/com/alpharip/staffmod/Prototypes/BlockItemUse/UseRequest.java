package com.alpharip.staffmod.prototypes.blockitemuse;

/** Immutable staff-review request for an item-use policy change. */
public final class UseRequest {
    private final String id;
    private final String actor;
    private final String item;
    private final String reason;
    private final long time;

    public UseRequest(String id, String actor, String item, String reason, long time) {
        if (blank(id) || blank(actor) || blank(item) || blank(reason) || time < 0L) {
            throw new IllegalArgumentException("Request identity, item, reason and timestamp are required.");
        }
        this.id = id.trim();
        this.actor = actor.trim();
        this.item = item.trim();
        this.reason = reason.trim();
        this.time = time;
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

    public String getReason() {
        return reason;
    }

    public long getTime() {
        return time;
    }

    private boolean blank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
