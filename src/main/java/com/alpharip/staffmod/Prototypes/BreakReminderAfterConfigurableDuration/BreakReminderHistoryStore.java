package com.alpharip.staffmod.prototypes.breakreminder;

import java.util.List;

/** Persistence contract for reminder history. */
public interface BreakReminderHistoryStore {
    void append(BreakReminderHistoryEntry entry);
    List<BreakReminderHistoryEntry> snapshot();
}
