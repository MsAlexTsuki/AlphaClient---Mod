package com.alpharip.staffmod.chattriage;

import java.util.EnumMap;
import java.util.Map;

/** Tracks unread counts independently for each triage lane. */
public final class TriageUnreadTracker {
    private final Map<TriageLane, Integer> unread =
            new EnumMap<TriageLane, Integer>(TriageLane.class);

    public TriageUnreadTracker() {
        for (TriageLane lane : TriageLane.values()) {
            unread.put(lane, 0);
        }
    }

    public synchronized void record(TriageLane lane, boolean active) {
        TriageLane target = lane == null ? TriageLane.OTHER : lane;
        if (!active && unread.get(target) < Integer.MAX_VALUE) {
            unread.put(target, unread.get(target) + 1);
        }
    }

    public synchronized void markRead(TriageLane lane) {
        unread.put(lane == null ? TriageLane.OTHER : lane, 0);
    }

    public synchronized int getUnread(TriageLane lane) {
        Integer count = unread.get(lane == null ? TriageLane.OTHER : lane);
        return count == null ? 0 : count;
    }

    public synchronized Map<TriageLane, Integer> snapshot() {
        return new EnumMap<TriageLane, Integer>(unread);
    }

    public synchronized void clear() {
        for (TriageLane lane : TriageLane.values()) {
            unread.put(lane, 0);
        }
    }
}