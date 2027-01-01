package com.alpharip.staffmod.chatdetectedeventtimers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable rule/timer snapshot evaluated at a specific timestamp. */
public final class ChatEventTimerSnapshot {
    private final boolean enabled;
    private final long capturedAtMillis;
    private final List<ChatEventRule> rules;
    private final List<ChatEventTimer> timers;

    public ChatEventTimerSnapshot(boolean enabled, List<ChatEventRule> rules,
            List<ChatEventTimer> timers, long capturedAtMillis) {
        this.enabled = enabled;
        this.capturedAtMillis = capturedAtMillis;
        this.rules = Collections.unmodifiableList(new ArrayList<ChatEventRule>(rules));
        this.timers = Collections.unmodifiableList(new ArrayList<ChatEventTimer>(timers));
    }

    public boolean isEnabled() { return enabled; }
    public long getCapturedAtMillis() { return capturedAtMillis; }
    public List<ChatEventRule> getRules() { return rules; }
    public List<ChatEventTimer> getTimers() { return timers; }

    public List<ChatEventTimer> getActiveTimers() {
        List<ChatEventTimer> active = new ArrayList<ChatEventTimer>();
        for (ChatEventTimer timer : timers)
            if (!timer.isExpired(capturedAtMillis)) active.add(timer);
        return Collections.unmodifiableList(active);
    }
}
