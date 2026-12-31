package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropContext {
    private final String eventId;
    private final long timestamp;
    private final DropActor actor;
    private final DropItem item;
    private final DropLocation location;
    private final DropAction action;
    private final DropCause cause;
    public DropContext(String id, long time, DropActor a, DropItem i, DropLocation l, DropAction x, DropCause c) {
        eventId=id;
        timestamp=time;
        actor=a;
        item=i;
        location=l;
        action=x;
        cause=c==null?DropCause.UNKNOWN:c;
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
        return eventId!=null&&!eventId.trim().isEmpty()&&actor!=null&&item!=null&&location!=null&&action!=null&&item.getAmount()>0;
    }
}
