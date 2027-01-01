package com.alpharip.staffmod.buttonhoversounds;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/** Per-control cooldown gate with bounded stale-entry cleanup. */
public final class ButtonHoverCooldownTracker {
    private final Map<String, Long> lastPlayed = new HashMap<String, Long>();

    public synchronized boolean allow(String key, long now, long cooldownMillis) {
        if (key == null || key.trim().isEmpty() || now < 0L || cooldownMillis < 0L) {
            throw new IllegalArgumentException("Invalid cooldown input.");
        }

        Long previous = lastPlayed.get(key);
        if (previous != null) {
            if (now < previous.longValue()
                    || now - previous.longValue() < cooldownMillis) {
                return false;
            }
        }

        lastPlayed.put(key, Long.valueOf(now));
        if (lastPlayed.size() > 512) {
            Iterator<Map.Entry<String, Long>> iterator = lastPlayed.entrySet().iterator();
            if (iterator.hasNext()) {
                iterator.next();
                iterator.remove();
            }
        }
        return true;
    }

    public synchronized void clear() {
        lastPlayed.clear();
    }
}
