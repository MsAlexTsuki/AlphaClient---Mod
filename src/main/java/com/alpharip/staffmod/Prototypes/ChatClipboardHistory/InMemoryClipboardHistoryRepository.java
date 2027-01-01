package com.alpharip.staffmod.chatclipboardhistory;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Synchronized insertion-ordered storage; entries are held in memory only. */
public final class InMemoryClipboardHistoryRepository implements ClipboardHistoryRepository {
    private final Map<String, ClipboardHistoryEntry> entries =
        new LinkedHashMap<String, ClipboardHistoryEntry>();

    @Override
    public synchronized boolean add(ClipboardHistoryEntry entry) {
        if (entry == null || entries.containsKey(entry.getId())) return false;
        entries.put(entry.getId(), entry);
        return true;
    }

    @Override
    public synchronized ClipboardHistoryEntry findById(String id) {
        return id == null ? null : entries.get(id);
    }

    @Override
    public synchronized ClipboardHistoryEntry findNewest() {
        ClipboardHistoryEntry newest = null;
        for (ClipboardHistoryEntry entry : entries.values()) newest = entry;
        return newest;
    }

    @Override
    public synchronized List<ClipboardHistoryEntry> snapshot() {
        return new ArrayList<ClipboardHistoryEntry>(entries.values());
    }

    @Override
    public synchronized boolean remove(String id) {
        return id != null && entries.remove(id) != null;
    }

    @Override
    public synchronized void clear() { entries.clear(); }

    @Override
    public synchronized int size() { return entries.size(); }
}
