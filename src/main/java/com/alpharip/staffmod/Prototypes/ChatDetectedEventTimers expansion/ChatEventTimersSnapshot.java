package com.alpharip.staffmod.chateventtimersexpansion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable view of all timers evaluated at one timestamp. */
public final class ChatEventTimersSnapshot {
    private final long capturedAtMillis;
    private final List<ChatEventTimersTimer> timers;

    public ChatEventTimersSnapshot(long capturedAtMillis,
            List<ChatEventTimersTimer> timers) {
        if (capturedAtMillis < 0L || timers == null) {
            throw new IllegalArgumentException("Invalid snapshot input");
        }
        this.capturedAtMillis = capturedAtMillis;
        this.timers = Collections.unmodifiableList(
                new ArrayList<ChatEventTimersTimer>(timers));
    }

    public long getCapturedAtMillis() { return capturedAtMillis; }
    public List<ChatEventTimersTimer> getTimers() { return timers; }

    public List<ChatEventTimersTimer> getActiveTimers() {
        List<ChatEventTimersTimer> active = new ArrayList<ChatEventTimersTimer>();
        for (ChatEventTimersTimer timer : timers) {
            if (!timer.isExpired(capturedAtMillis)) active.add(timer);
        }
        return Collections.unmodifiableList(active);
    }

    public List<ChatEventTimersTimer> getExpiredTimers() {
        List<ChatEventTimersTimer> expired = new ArrayList<ChatEventTimersTimer>();
        for (ChatEventTimersTimer timer : timers) {
            if (timer.isExpired(capturedAtMillis)) expired.add(timer);
        }
        return Collections.unmodifiableList(expired);
    }
}
