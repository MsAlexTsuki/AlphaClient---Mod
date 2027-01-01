package com.alpharip.staffmod.chatclipboardhistory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/** Performs bounded text search without changing stored entries. */
public final class ClipboardHistorySearchService {
    public List<ClipboardHistoryMatch> search(List<ClipboardHistoryEntry> entries,
                                               ClipboardHistoryQuery query) {
        if (entries == null || query == null || query.getText().trim().isEmpty()
                || query.getMaximumResults() < 1) {
            return Collections.emptyList();
        }
        String needle = normalize(query.getText(), query.isCaseSensitive());
        List<ClipboardHistoryMatch> matches = new ArrayList<ClipboardHistoryMatch>();
        for (int i = entries.size() - 1; i >= 0; i--) {
            ClipboardHistoryEntry entry = entries.get(i);
            boolean textMatch = normalize(entry.getText(), query.isCaseSensitive())
                .contains(needle);
            boolean sourceMatch = query.isSearchSourceLabels()
                && normalize(entry.getSourceLabel(), query.isCaseSensitive()).contains(needle);
            if (textMatch || sourceMatch) {
                matches.add(new ClipboardHistoryMatch(entry, !textMatch && sourceMatch));
                if (matches.size() >= query.getMaximumResults()) break;
            }
        }
        return Collections.unmodifiableList(matches);
    }

    private String normalize(String value, boolean caseSensitive) {
        return caseSensitive ? value : value.toLowerCase(Locale.ROOT);
    }
}
