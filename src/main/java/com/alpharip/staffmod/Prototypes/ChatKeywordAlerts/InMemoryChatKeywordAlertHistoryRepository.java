package com.alpharip.staffmod.chatkeywordalerts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Synchronized bounded alert history stored only for the current process. */
public final class InMemoryChatKeywordAlertHistoryRepository
        implements ChatKeywordAlertHistoryRepository {
    private final List<ChatKeywordAlert> alerts = new ArrayList<ChatKeywordAlert>();
    private final int capacity;

    public InMemoryChatKeywordAlertHistoryRepository() {
        this(1000);
    }

    public InMemoryChatKeywordAlertHistoryRepository(int capacity) {
        if (capacity < 1) throw new IllegalArgumentException("Capacity must be positive.");
        this.capacity = capacity;
    }

    @Override
    public synchronized void add(ChatKeywordAlert alert) {
        if (alert == null) return;
        while (alerts.size() >= capacity) alerts.remove(0);
        alerts.add(alert);
    }

    @Override
    public synchronized List<ChatKeywordAlert> snapshot() {
        return Collections.unmodifiableList(new ArrayList<ChatKeywordAlert>(alerts));
    }

    @Override
    public synchronized void clear() {
        alerts.clear();
    }
}