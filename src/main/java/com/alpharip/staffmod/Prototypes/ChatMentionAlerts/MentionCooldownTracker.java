package com.alpharip.staffmod.chatmentionalerts;

import java.util.HashMap;
import java.util.Map;

/** Tracks last alert time per rule and handles clock rollback conservatively. */
public final class MentionCooldownTracker {
    private final Map<String, Long> lastAlert = new HashMap<String, Long>();
    public synchronized boolean isCoolingDown(String ruleId, long now, long cooldown) {
        Long previous = lastAlert.get(ruleId);
        return previous != null && now >= previous.longValue()
                && now - previous.longValue() < cooldown;
    }
    public synchronized void markAlert(String ruleId, long now) { lastAlert.put(ruleId, Long.valueOf(now)); }
    public synchronized void clear(String ruleId) { lastAlert.remove(ruleId); }
    public synchronized void clearAll() { lastAlert.clear(); }
}