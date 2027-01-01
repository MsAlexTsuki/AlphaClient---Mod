package com.alpharip.staffmod.prototypes.breakreminder;

/** Optional action filter for reminder history. */
public final class BreakReminderHistoryQuery {
    private final String action;

    public BreakReminderHistoryQuery(String action) {
        this.action = action == null || action.trim().isEmpty() ? null : action.trim();
    }

    public String getAction() { return action; }
}
