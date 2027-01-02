package com.alpharip.staffmod.staffops.ideas;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Compatibility facade preserving the original named countdown API.
 * The expanded HUD service is available separately and does not own these timers.
 */
public final class ChatTimerHud {
    private final Map<String, Long> deadlines = new LinkedHashMap<String, Long>();
    public synchronized void start(String name, long now, long durationMillis) {
        if (name != null && durationMillis >= 0L) {
            deadlines.put(name, safeAdd(now, durationMillis));
        }
    }
    public synchronized long getRemainingMillis(String name, long now) {
        Long deadline = deadlines.get(name);
        if (deadline == null || now >= deadline.longValue()) return 0L;
        if (now < 0L && deadline.longValue() > Long.MAX_VALUE + now) return Long.MAX_VALUE;
        return deadline.longValue() - now;
    }
    public synchronized void remove(String name) { deadlines.remove(name); }
    public synchronized Map<String, Long> getDeadlines() {
        return Collections.unmodifiableMap(new LinkedHashMap<String, Long>(deadlines));
    }
    private long safeAdd(long first, long second) {
        if (second > 0L && first > Long.MAX_VALUE - second) return Long.MAX_VALUE;
        return first + second;
    }
}
