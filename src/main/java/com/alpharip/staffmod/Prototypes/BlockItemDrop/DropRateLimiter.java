package com.alpharip.staffmod.prototypes.blockitemdrop;

import java.util.HashMap;
import java.util.Map;

/** Per-actor/item/action cooldown using timestamps supplied by the event adapter. */
public final class DropRateLimiter {
    private long intervalMillis;
    private final Map<String, Long> lastAcceptedAt = new HashMap<String, Long>();

    public DropRateLimiter(long intervalMillis) {
        setIntervalMillis(intervalMillis);
    }

    public synchronized void setIntervalMillis(long intervalMillis) {
        if (intervalMillis < 0L) {
            throw new IllegalArgumentException("Cooldown cannot be negative.");
        }
        this.intervalMillis = intervalMillis;
        lastAcceptedAt.clear();
    }

    public synchronized boolean allow(DropContext context) {
        if (context == null || !context.isValid()) {
            return false;
        }
        if (intervalMillis == 0L) {
            return true;
        }

        String key = buildKey(context);
        long now = context.getTimestamp();
        Long previous = lastAcceptedAt.get(key);
        if (previous != null) {
            long elapsed = now - previous.longValue();
            if (elapsed < 0L || elapsed < intervalMillis) {
                return false;
            }
        }

        lastAcceptedAt.put(key, Long.valueOf(now));
        return true;
    }

    public synchronized void clear() {
        lastAcceptedAt.clear();
    }

    private String buildKey(DropContext context) {
        return context.getActor().getId()
                + "\u0000" + context.getItem().getItemId()
                + "\u0000" + context.getAction().name();
    }
}
