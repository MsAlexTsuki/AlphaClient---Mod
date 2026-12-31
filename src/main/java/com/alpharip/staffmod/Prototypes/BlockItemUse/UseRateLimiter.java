package com.alpharip.staffmod.prototypes.blockitemuse;

import java.util.HashMap;
import java.util.Map;

/** Per-actor/item/target/action cooldown guard using event timestamps. */
public final class UseRateLimiter {
    private final long interval;
    private final Map<String, Long> lastAcceptedAt = new HashMap<String, Long>();

    public UseRateLimiter(long interval) {
        if (interval < 0L) {
            throw new IllegalArgumentException("Cooldown cannot be negative.");
        }
        this.interval = interval;
    }

    public synchronized boolean allow(UseContext context) {
        if (context == null || !context.isValid()) {
            return false;
        }
        if (interval == 0L) {
            return true;
        }

        UseTarget target = context.getTarget();
        String key = context.getActor().getId()
                + "\u0000" + context.getItem().getId()
                + "\u0000" + target.getWorld()
                + "\u0000" + target.getDimension()
                + "\u0000" + target.getId()
                + "\u0000" + context.getAction().name()
                + "\u0000" + context.getHand().name();
        Long previous = lastAcceptedAt.get(key);
        if (previous != null) {
            long elapsed = context.getTimestamp() - previous.longValue();
            if (elapsed < 0L || elapsed < interval) {
                return false;
            }
        }

        lastAcceptedAt.put(key, Long.valueOf(context.getTimestamp()));
        return true;
    }

    public synchronized void clear() {
        lastAcceptedAt.clear();
    }
}
