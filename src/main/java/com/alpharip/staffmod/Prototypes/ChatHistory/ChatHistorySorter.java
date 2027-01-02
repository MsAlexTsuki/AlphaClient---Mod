package com.alpharip.staffmod.chathistory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** Deterministically sorts defensive copies of transcript entries. */
public final class ChatHistorySorter {
    public List<ChatHistoryEntry> sort(List<ChatHistoryEntry> entries, ChatHistorySortOrder order) {
        List<ChatHistoryEntry> result = new ArrayList<ChatHistoryEntry>();
        if (entries != null) result.addAll(entries);
        final ChatHistorySortOrder selected = order == null ? ChatHistorySortOrder.NEWEST_FIRST : order;
        Collections.sort(result, new Comparator<ChatHistoryEntry>() {
            @Override
            public int compare(ChatHistoryEntry left, ChatHistoryEntry right) {
                if (selected == ChatHistorySortOrder.PINNED_FIRST && left.isPinned() != right.isPinned()) {
                    return left.isPinned() ? -1 : 1;
                }
                if (selected == ChatHistorySortOrder.SOURCE_THEN_NEWEST) {
                    int source = left.getSource().compareToIgnoreCase(right.getSource());
                    if (source != 0) return source;
                }
                int time = Long.compare(left.getTimestamp(), right.getTimestamp());
                if (time == 0) return Long.compare(left.getId(), right.getId());
                return selected == ChatHistorySortOrder.OLDEST_FIRST ? time : -time;
            }
        });
        return Collections.unmodifiableList(result);
    }
}