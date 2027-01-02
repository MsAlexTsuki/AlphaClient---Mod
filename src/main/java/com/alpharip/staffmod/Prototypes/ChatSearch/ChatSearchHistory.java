package com.alpharip.staffmod.chatsearch;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

public final class ChatSearchHistory {
    private final Deque<String> queries = new ArrayDeque<String>();
    private final int capacity;

    public ChatSearchHistory(int capacity) {
        if (capacity < 1) throw new IllegalArgumentException("capacity must be positive");
        this.capacity = capacity;
    }

    public synchronized void record(String query) {
        if (query == null || query.trim().isEmpty()) return;
        queries.remove(query);
        queries.addFirst(query);
        while (queries.size() > capacity) queries.removeLast();
    }

    public synchronized List<String> snapshot() {
        return Collections.unmodifiableList(new ArrayList<String>(queries));
    }

    public synchronized void clear() { queries.clear(); }
}