package com.alpharip.staffmod.prototypes.breakreminder;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Parsed collection of daily active windows; an empty schedule means always active. */
public final class BreakReminderSchedule {
    private final List<BreakReminderScheduleWindow> windows;

    public BreakReminderSchedule(List<BreakReminderScheduleWindow> windows) {
        this.windows = Collections.unmodifiableList(
                new ArrayList<BreakReminderScheduleWindow>(windows));
    }

    public boolean isAlwaysActive() { return windows.isEmpty(); }

    public boolean isActive(LocalTime time) {
        if (windows.isEmpty()) return true;
        for (BreakReminderScheduleWindow window : windows) {
            if (window.contains(time)) return true;
        }
        return false;
    }

    public List<BreakReminderScheduleWindow> getWindows() { return windows; }
}
