package com.alpharip.staffmod.prototypes.blockitemdrop;

/** Immutable normalized facts describing one item-drop attempt. */
public final class DropContext {
    private final String eventId;
    private final long timestamp;
    private final DropActor actor;
    private final DropItem item;
    private final DropLocation location;
    private final DropAction action;
    private final DropCause cause;

    public DropContext(
            String eventId,
            long timestamp,
            DropActor actor,
            DropItem item,
            DropLocation location,
            DropAction action,
            DropCause cause) {
        this.eventId = eventId == null ? "" : eventId.trim();
        this.timestamp = timestamp;
        this.actor = actor;
        this.item = item;
        this.location = location;
        this.action = action;
        this.cause = cause == null ? DropCause.UNKNOWN : cause;
    }

    public String getEventId() {
        return eventId;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public DropActor getActor() {
        return actor;
    }

    public DropItem getItem() {
        return item;
    }

    public DropLocation getLocation() {
        return location;
    }

    public DropAction getAction() {
        return action;
    }

    public DropCause getCause() {
        return cause;
    }

    public boolean isValid() {
        return !eventId.isEmpty()
                && timestamp >= 0L
                && actor != null
                && item != null
                && item.getAmount() > 0
                && location != null
                && !location.getWorld().isEmpty()
                && action != null;
    }
}
