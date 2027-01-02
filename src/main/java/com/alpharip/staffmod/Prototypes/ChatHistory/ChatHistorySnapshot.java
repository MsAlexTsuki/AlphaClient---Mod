package com.alpharip.staffmod.chathistory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable view of current history settings and retained entries. */
public final class ChatHistorySnapshot {
    private final boolean enabled;
    private final int capacity;
    private final List<ChatHistoryEntry> entries;

    public ChatHistorySnapshot(boolean enabled, int capacity, List<ChatHistoryEntry> entries) {
        this.enabled = enabled;
        this.capacity = capacity;
        this.entries = Collections.unmodifiableList(new ArrayList<ChatHistoryEntry>(entries));
    }

    public boolean isEnabled() { return enabled; }
    public int getCapacity() { return capacity; }
    public int getCount() { return entries.size(); }
    public List<ChatHistoryEntry> getEntries() { return entries; }
}