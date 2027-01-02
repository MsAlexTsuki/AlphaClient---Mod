package com.alpharip.staffmod.chatspamfilter;

import java.util.LinkedHashMap;
import java.util.Map;

public final class SpamCooldownTracker {
    private final Map<String, Long> lastAlerts = new LinkedHashMap<String, Long>();

    public synchronized boolean isCoolingDown(String playerId, long now, long duration) {
        Long previous = lastAlerts.get(playerId);
        return previous != null && now >= previous.longValue() && now - previous.longValue() < duration;
    }

    public synchronized void mark(String playerId, long now) { lastAlerts.put(playerId, now); }
    public synchronized void clear(String playerId) { lastAlerts.remove(playerId); }
    public synchronized void clear() { lastAlerts.clear(); }
}