package com.alpharip.staffmod.chatmentionalerts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Synchronized bounded in-memory alert history. */
public final class InMemoryMentionAlertRepository implements MentionAlertRepository {
    private final List<MentionAlert> alerts = new ArrayList<MentionAlert>();
    private int capacity;
    public InMemoryMentionAlertRepository(int capacity) { setCapacity(capacity); }
    @Override public synchronized void add(MentionAlert alert) {
        if (alert == null) return;
        while (alerts.size() >= capacity) alerts.remove(0);
        alerts.add(alert);
    }
    @Override public synchronized List<MentionAlert> list() {
        return Collections.unmodifiableList(new ArrayList<MentionAlert>(alerts));
    }
    @Override public synchronized void clear() { alerts.clear(); }
    @Override public synchronized void setCapacity(int value) {
        if (value < 1) throw new IllegalArgumentException("Capacity must be positive.");
        capacity = value;
        while (alerts.size() > capacity) alerts.remove(0);
    }
}