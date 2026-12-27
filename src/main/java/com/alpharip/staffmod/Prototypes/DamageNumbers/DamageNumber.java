package com.alpharip.staffmod.prototypes.damagenumbers;

public final class DamageNumber {
    private final DamageNumberEvent event;
    public DamageNumber(DamageNumberEvent event) {
        if (event == null) throw new IllegalArgumentException("event must not be null");
        this.event = event;
    }
    public DamageNumberEvent getEvent() { return event; }
    public long getAgeMillis(long now) { return Math.max(0L, now - event.getTimestamp()); }
    public boolean isExpired(long now, long lifetime) { return getAgeMillis(now) >= lifetime; }
}