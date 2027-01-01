package com.alpharip.staffmod.prototypes.breakreminder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Read-only history filtering and summary operations. */
public final class BreakReminderHistoryService {
    private final BreakReminderHistoryStore store;

    public BreakReminderHistoryService(BreakReminderHistoryStore store) {
        if (store == null) throw new IllegalArgumentException("store is required.");
        this.store = store;
    }

    public List<BreakReminderHistoryEntry> find(BreakReminderHistoryQuery query) {
        List<BreakReminderHistoryEntry> result = new ArrayList<BreakReminderHistoryEntry>();
        for (BreakReminderHistoryEntry entry : store.snapshot()) {
            if (query == null || query.getAction() == null
                    || query.getAction().equalsIgnoreCase(entry.getAction())) {
                result.add(entry);
            }
        }
        return Collections.unmodifiableList(result);
    }

    public int count(String action) {
        return find(new BreakReminderHistoryQuery(action)).size();
    }
}
