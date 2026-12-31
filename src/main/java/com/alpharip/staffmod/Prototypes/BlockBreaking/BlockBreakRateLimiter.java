package com.alpharip.staffmod.Prototypes.BlockBreaking;

import java.util.HashMap;
import java.util.Map;

/** Per-player monotonic-time guard for repeated block-break attempts. */
public final class BlockBreakRateLimiter {
    private final Map<String, Long> lastAcceptedAt = new HashMap<String, Long>();

    public synchronized boolean allow(
            String playerId,
            long now,
            long minimumInterval) {
        if (playerId == null || playerId.trim().isEmpty()
                || now < 0L || minimumInterval < 0L) {
            return false;
        }
        if (minimumInterval == 0L) {
            lastAcceptedAt.put(playerId, Long.valueOf(now));
            return true;
        }

        Long previous = lastAcceptedAt.get(playerId);
        if (previous != null) {
            long elapsed = now - previous.longValue();
            if (elapsed < 0L || elapsed < minimumInterval) {
                return false;
            }
        }

        lastAcceptedAt.put(playerId, Long.valueOf(now));
        return true;
    }

    public synchronized void clear() {
        lastAcceptedAt.clear();
    }
}
