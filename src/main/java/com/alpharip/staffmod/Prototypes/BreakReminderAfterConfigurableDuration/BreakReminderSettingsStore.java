package com.alpharip.staffmod.prototypes.breakreminder;

/** Persistence contract for user reminder settings. */
public interface BreakReminderSettingsStore {
    BreakReminderSettings load();
    void save(BreakReminderSettings settings);
}
