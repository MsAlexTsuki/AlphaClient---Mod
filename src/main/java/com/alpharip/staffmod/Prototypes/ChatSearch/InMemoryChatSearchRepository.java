package com.alpharip.staffmod.chatsearch;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class InMemoryChatSearchRepository implements ChatSearchRepository {
    private final Map<Long, ChatSearchEntry> entries = new LinkedHashMap<Long, ChatSearchEntry>();
    private final int capacity;

    public InMemoryChatSearchRepository(int capacity) {
        if (capacity < 1) throw new IllegalArgumentException("capacity must be positive");
        this.capacity = capacity;
    }

    public synchronized boolean add(ChatSearchEntry entry) {
        if (entry == null) return false;
        boolean added = !entries.containsKey(entry.getId());
        entries.put(entry.getId(), entry);
        while (entries.size() > capacity) {
            Long oldest = entries.keySet().iterator().next();
            entries.remove(oldest);
        }
        return added;
    }

    public synchronized boolean remove(long id) { return entries.remove(id) != null; }
    public synchronized void clear() { entries.clear(); }
    public synchronized int size() { return entries.size(); }
    public synchronized List<ChatSearchEntry> snapshot() {
        return Collections.unmodifiableList(new ArrayList<ChatSearchEntry>(entries.values()));
    }
}