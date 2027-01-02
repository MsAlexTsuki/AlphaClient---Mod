package com.alpharip.staffmod.chathistory;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Immutable aggregate counts for a transcript snapshot. */
public final class ChatHistoryStatistics {
    private final int totalEntries;
    private final int pinnedEntries;
    private final Map<String, Integer> entriesBySource;

    public ChatHistoryStatistics(List<ChatHistoryEntry> entries) {
        int total = entries == null ? 0 : entries.size();
        int pinned = 0;
        Map<String, Integer> counts = new LinkedHashMap<String, Integer>();
        if (entries != null) {
            for (ChatHistoryEntry entry : entries) {
                if (entry.isPinned()) pinned++;
                String source = entry.getSource().isEmpty() ? "(unknown)" : entry.getSource();
                Integer count = counts.get(source);
                counts.put(source, count == null ? 1 : count + 1);
            }
        }
        this.totalEntries = total;
        this.pinnedEntries = pinned;
        this.entriesBySource = Collections.unmodifiableMap(counts);
    }

    public int getTotalEntries() { return totalEntries; }
    public int getPinnedEntries() { return pinnedEntries; }
    public Map<String, Integer> getEntriesBySource() { return entriesBySource; }
}