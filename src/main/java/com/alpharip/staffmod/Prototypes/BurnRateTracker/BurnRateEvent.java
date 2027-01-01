package com.alpharip.staffmod.Prototypes.BurnRateTracker;
/** Immutable caller-confirmed observation. */
public final class BurnRateEvent {
    public enum Type { ITEM_CONSUMED, KILL, LIFE_STARTED, LIFE_ENDED }
    private final String eventId;
    private final Type type;
    private final BurnRateItem item;
    private final int amount;
    private final long timestamp;
    private BurnRateEvent(String id, Type type, BurnRateItem item, int amount, long timestamp) {
        if (id == null || id.trim().isEmpty() || type == null || amount < 1 || timestamp < 0L)
            throw new IllegalArgumentException("Invalid burn-rate event");
        if ((type == Type.ITEM_CONSUMED) != (item != null))
            throw new IllegalArgumentException("Only consumption events require an item");
        this.eventId = id.trim(); this.type = type; this.item = item;
        this.amount = amount; this.timestamp = timestamp;
    }
    public static BurnRateEvent consumed(String id, BurnRateItem item, int amount, long time) {
        return new BurnRateEvent(id, Type.ITEM_CONSUMED, item, amount, time);
    }
    public static BurnRateEvent kill(String id, long time) {
        return new BurnRateEvent(id, Type.KILL, null, 1, time);
    }
    public static BurnRateEvent lifeStarted(String id, long time) {
        return new BurnRateEvent(id, Type.LIFE_STARTED, null, 1, time);
    }
    public static BurnRateEvent lifeEnded(String id, long time) {
        return new BurnRateEvent(id, Type.LIFE_ENDED, null, 1, time);
    }
    public String getEventId() { return eventId; }
    public Type getType() { return type; }
    public BurnRateItem getItem() { return item; }
    public int getAmount() { return amount; }
    public long getTimestamp() { return timestamp; }
}
