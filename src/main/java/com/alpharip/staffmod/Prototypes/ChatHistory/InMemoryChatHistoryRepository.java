package com.alpharip.staffmod.chathistory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Synchronized insertion-ordered process-local repository. */
public final class InMemoryChatHistoryRepository implements ChatHistoryRepository {
    private final Map<Long, ChatHistoryEntry> entries = new LinkedHashMap<Long, ChatHistoryEntry>();

    @Override
    public synchronized boolean add(ChatHistoryEntry entry) {
        if (entry == null || entries.containsKey(entry.getId())) return false;
        entries.put(entry.getId(), entry);
        return true;
    }

    @Override public synchronized ChatHistoryEntry find(long id) { return entries.get(id); }
    @Override public synchronized boolean remove(long id) { return entries.remove(id) != null; }

    @Override
    public synchronized boolean replace(ChatHistoryEntry entry) {
        if (entry == null || !entries.containsKey(entry.getId())) return false;
        entries.put(entry.getId(), entry);
        return true;
    }

    @Override
    public synchronized List<ChatHistoryEntry> snapshot() {
        return Collections.unmodifiableList(new ArrayList<ChatHistoryEntry>(entries.values()));
    }

    @Override public synchronized int size() { return entries.size(); }
    @Override public synchronized void clear() { entries.clear(); }
}