package com.alpharip.staffmod.chathistory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/** Searches a defensive transcript snapshot without changing stored entries. */
public final class ChatHistorySearchService {
    public List<ChatHistoryMatch> search(List<ChatHistoryEntry> entries, ChatHistoryQuery query) {
        if (entries == null || query == null || query.getMaximumResults() < 1
                || query.getFromTimestamp() < 0L || query.getToTimestamp() < query.getFromTimestamp()) {
            return Collections.emptyList();
        }
        String textNeedle = normalize(query.getText(), query.isCaseSensitive());
        String sourceNeedle = normalize(query.getSource(), query.isCaseSensitive());
        List<ChatHistoryMatch> matches = new ArrayList<ChatHistoryMatch>();
        for (int i = entries.size() - 1; i >= 0 && matches.size() < query.getMaximumResults(); i--) {
            ChatHistoryEntry entry = entries.get(i);
            if (entry.getTimestamp() < query.getFromTimestamp() || entry.getTimestamp() > query.getToTimestamp()) continue;
            if (query.isIncludePinnedOnly() && !entry.isPinned()) continue;
            String candidateText = normalize(entry.getText(), query.isCaseSensitive());
            String candidateSource = normalize(entry.getSource(), query.isCaseSensitive());
            boolean textMatched = textNeedle.isEmpty() || candidateText.contains(textNeedle);
            boolean sourceMatched = sourceNeedle.isEmpty() || candidateSource.contains(sourceNeedle);
            if (textMatched && sourceMatched) matches.add(new ChatHistoryMatch(entry, !textNeedle.isEmpty(), !sourceNeedle.isEmpty()));
        }
        return Collections.unmodifiableList(matches);
    }

    private String normalize(String value, boolean caseSensitive) {
        String safe = value == null ? "" : value;
        return caseSensitive ? safe : safe.toLowerCase(Locale.ROOT);
    }
}