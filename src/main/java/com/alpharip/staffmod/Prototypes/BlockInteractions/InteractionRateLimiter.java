package com.alpharip.staffmod.prototypes.blockinteractions;

import java.util.HashMap;
import java.util.Map;

/** Per-actor/block/action cooldown guard using caller-supplied timestamps. */
public final class InteractionRateLimiter {
    private final long intervalMillis;
    private final Map<String, Long> lastAcceptedAt = new HashMap<String, Long>();

    public InteractionRateLimiter(long intervalMillis) {
        if (intervalMillis < 0L) {
            throw new IllegalArgumentException("Cooldown cannot be negative.");
        }
        this.intervalMillis = intervalMillis;
    }

    public synchronized boolean allow(InteractionContext context) {
        if (context == null || !context.isValid() || context.getTimestamp() < 0L) {
            return false;
        }
        if (intervalMillis == 0L) {
            return true;
        }

        String key = context.getActor().getId()
                + "\u0000" + context.getTarget().getWorld()
                + "\u0000" + context.getTarget().getX()
                + "\u0000" + context.getTarget().getY()
                + "\u0000" + context.getTarget().getZ()
                + "\u0000" + context.getAction().name();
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
}
