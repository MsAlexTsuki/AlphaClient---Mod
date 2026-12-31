package com.alpharip.staffmod.prototypes.blockcontaineraccess;

import java.util.HashMap;
import java.util.Map;

/** Per-subject/target/action cooldown guard using caller-supplied timestamps. */
public final class ContainerAccessRateLimiter {
    private final Map<String, Long> lastAcceptedAt = new HashMap<String, Long>();

    public synchronized boolean allow(ContainerAccessContext context, long intervalMillis) {
        if (context == null || !context.isValid() || intervalMillis < 0L) {
            return false;
        }
        if (intervalMillis == 0L) {
            return true;
        }

        String key = context.getSubject().getId()
                + "\u0000" + context.getTarget().getId()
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
