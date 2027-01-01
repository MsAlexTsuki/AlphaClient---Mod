package com.alpharip.staffmod.chatclipboardhistory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable UI-neutral view of current history state. */
public final class ClipboardHistorySnapshot {
    private final boolean enabled;
    private final int totalEntries;
    private final List<ClipboardHistoryEntry> entries;

    public ClipboardHistorySnapshot(boolean enabled, List<ClipboardHistoryEntry> entries) {
        this.enabled = enabled;
        List<ClipboardHistoryEntry> copy = entries == null
            ? new ArrayList<ClipboardHistoryEntry>()
            : new ArrayList<ClipboardHistoryEntry>(entries);
        this.entries = Collections.unmodifiableList(copy);
        this.totalEntries = copy.size();
    }

    public boolean isEnabled() { return enabled; }
    public int getTotalEntries() { return totalEntries; }
    public List<ClipboardHistoryEntry> getEntries() { return entries; }
}
