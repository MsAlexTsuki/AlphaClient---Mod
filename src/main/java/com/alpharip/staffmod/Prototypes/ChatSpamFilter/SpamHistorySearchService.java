package com.alpharip.staffmod.chatspamfilter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class SpamHistorySearchService {
    public List<SpamHistoryEntry> search(List<SpamHistoryEntry> entries, SpamHistoryQuery query) {
        List<SpamHistoryEntry> result = new ArrayList<SpamHistoryEntry>();
        for (int i = entries.size() - 1; i >= 0; i--) {
            SpamHistoryEntry entry = entries.get(i);
            if (!query.getPlayerId().isEmpty() && !query.getPlayerId().equalsIgnoreCase(entry.getPlayerId())) continue;
            if (query.getFromInclusive() > 0L && entry.getTimestamp() < query.getFromInclusive()) continue;
            if (query.getToInclusive() > 0L && entry.getTimestamp() > query.getToInclusive()) continue;
            result.add(entry);
            if (result.size() >= query.getLimit()) break;
        }
        return Collections.unmodifiableList(result);
    }
}