package com.alpharip.staffmod.chatkeywordalerts;

import java.util.HashMap;
import java.util.Map;

/** Tracks the last emitted time for each rule without persisting user data. */
public final class ChatKeywordCooldownTracker {
    private final Map<String, Long> lastAlertByRule = new HashMap<String, Long>();

    public synchronized boolean isCoolingDown(String ruleId, long now, long duration) {
        Long previous = lastAlertByRule.get(ruleId);
        if (previous == null || duration <= 0L) return false;
        if (now < previous.longValue()) return true;
        return now - previous.longValue() < duration;
    }

    public synchronized void mark(String ruleId, long now) {
        lastAlertByRule.put(ruleId, Long.valueOf(now));
    }

    public synchronized void clear(String ruleId) {
        if (ruleId == null) lastAlertByRule.clear();
        else lastAlertByRule.remove(ruleId);
    }
}