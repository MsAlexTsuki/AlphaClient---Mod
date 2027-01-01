package com.alpharip.staffmod.Prototypes.CalculatorOverlay;

import java.util.ArrayList;
import java.util.List;

/** Case-insensitive expression search over a history snapshot. */
public final class CalcHistoryQuery {
    public List<CalcHistoryEntry> search(List<CalcHistoryEntry> source, String query) {
        if (source == null) throw new IllegalArgumentException("History is required.");
        List<CalcHistoryEntry> result = new ArrayList<CalcHistoryEntry>();
        String needle = query == null ? "" : query.trim().toLowerCase(java.util.Locale.ROOT);
        for (CalcHistoryEntry entry : source) {
            if (needle.isEmpty() || entry.getExpression().toLowerCase(java.util.Locale.ROOT).contains(needle))
                result.add(entry);
        }
        return result;
    }
}