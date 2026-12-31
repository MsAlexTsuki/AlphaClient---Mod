package com.alpharip.staffmod.prototypes.enemypearlthrownalert;

import java.util.HashMap;
import java.util.Map;

public final class PearlAlertCooldown {
    private final long cooldownMillis;
    private final Map<String, Long> lastAlert = new HashMap<String, Long>();
    public PearlAlertCooldown(long cooldownMillis) { this.cooldownMillis = Math.max(0L, cooldownMillis); }
    public synchronized boolean allow(String playerId, long now) {
        String key = playerId == null || playerId.trim().isEmpty() ? "unknown" : playerId;
        Long previous = lastAlert.get(key);
        if (previous != null && now - previous.longValue() < cooldownMillis) return false;
        lastAlert.put(key, Long.valueOf(now));
        return true;
    }
    public synchronized void clear() { lastAlert.clear(); }
}
