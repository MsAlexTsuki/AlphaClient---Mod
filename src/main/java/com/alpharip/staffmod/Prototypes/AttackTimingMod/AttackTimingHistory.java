package com.alpharip.staffmod.attacktimingmod;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Bounded, process-local transition history. */
public final class AttackTimingHistory {
    private final List<AttackTimingEvent> events = new ArrayList<AttackTimingEvent>();
    private int limit;

    public AttackTimingHistory(int limit) {
        setLimit(limit);
    }

    public synchronized void add(AttackTimingEvent event) {
        if (event == null) return;
        events.add(event);
        trim();
    }

    public synchronized void setLimit(int limit) {
        if (limit < 1) throw new IllegalArgumentException("History limit must be positive.");
        this.limit = limit;
        trim();
    }

    public synchronized List<AttackTimingEvent> snapshot() {
        return Collections.unmodifiableList(new ArrayList<AttackTimingEvent>(events));
    }

    public synchronized void clear() { events.clear(); }

    public synchronized AttackTimingHistory copy() {
        AttackTimingHistory copy = new AttackTimingHistory(limit);
        for (AttackTimingEvent event : events) copy.add(event);
        return copy;
    }

    private void trim() {
        while (events.size() > limit) events.remove(0);
    }
}
