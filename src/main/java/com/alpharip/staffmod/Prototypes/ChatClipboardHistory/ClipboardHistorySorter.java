package com.alpharip.staffmod.chatclipboardhistory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/** Creates sorted copies; repository insertion order is never mutated. */
public final class ClipboardHistorySorter {
    public List<ClipboardHistoryEntry> sort(List<ClipboardHistoryEntry> entries,
                                             ClipboardHistorySortOrder order) {
        List<ClipboardHistoryEntry> result =
            new ArrayList<ClipboardHistoryEntry>(entries == null
                ? Collections.<ClipboardHistoryEntry>emptyList() : entries);
        ClipboardHistorySortOrder safeOrder = order == null
            ? ClipboardHistorySortOrder.NEWEST_FIRST : order;
        Collections.sort(result, comparator(safeOrder));
        return Collections.unmodifiableList(result);
    }

    private Comparator<ClipboardHistoryEntry> comparator(final ClipboardHistorySortOrder order) {
        return new Comparator<ClipboardHistoryEntry>() {
            @Override
            public int compare(ClipboardHistoryEntry left, ClipboardHistoryEntry right) {
                if (order == ClipboardHistorySortOrder.TEXT_ASCENDING) {
                    int textOrder = left.getText().toLowerCase(Locale.ROOT)
                        .compareTo(right.getText().toLowerCase(Locale.ROOT));
                    return textOrder != 0 ? textOrder : left.getId().compareTo(right.getId());
                }
                int timeOrder = Long.compare(left.getCapturedAtMillis(),
                    right.getCapturedAtMillis());
                if (timeOrder == 0) timeOrder = left.getId().compareTo(right.getId());
                return order == ClipboardHistorySortOrder.NEWEST_FIRST
                    ? -timeOrder : timeOrder;
            }
        };
    }
}
