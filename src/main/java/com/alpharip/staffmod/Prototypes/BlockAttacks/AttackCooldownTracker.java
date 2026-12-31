package com.alpharip.staffmod.Prototypes.BlockAttacks;

import java.util.HashMap;
import java.util.Map;

/** Optional per-attacker cooldown guard, independent of attack policy rules. */
public final class AttackCooldownTracker {
    private final Map<String, Long> lastAcceptedAt = new HashMap<String, Long>();

    public synchronized boolean isCoolingDown(
            String attackerId,
            long now,
            long intervalMillis) {
        if (attackerId == null || attackerId.trim().isEmpty()
                || now < 0L || intervalMillis < 0L) {
            return true;
        }
        if (intervalMillis == 0L) {
            lastAcceptedAt.put(attackerId, Long.valueOf(now));
            return false;
        }

        Long previous = lastAcceptedAt.get(attackerId);
        if (previous != null) {
            long elapsed = now - previous.longValue();
            if (elapsed < 0L || elapsed < intervalMillis) {
                return true;
            }
        }
        lastAcceptedAt.put(attackerId, Long.valueOf(now));
        return false;
    }

    public synchronized void clear() {
        lastAcceptedAt.clear();
    }
}
