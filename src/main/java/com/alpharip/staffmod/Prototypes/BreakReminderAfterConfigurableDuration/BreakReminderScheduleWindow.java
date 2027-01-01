package com.alpharip.staffmod.prototypes.breakreminder;

import java.time.LocalTime;

/** Inclusive start, exclusive end daily schedule window. */
public final class BreakReminderScheduleWindow {
    private final LocalTime start;
    private final LocalTime end;

    public BreakReminderScheduleWindow(LocalTime start, LocalTime end) {
        if (start == null || end == null || start.equals(end)) {
            throw new IllegalArgumentException("Schedule window requires distinct start and end times.");
        }
        this.start = start;
        this.end = end;
    }

    public boolean contains(LocalTime time) {
        if (time == null) return false;
        if (start.isBefore(end)) return !time.isBefore(start) && time.isBefore(end);
        return !time.isBefore(start) || time.isBefore(end);
    }

    public LocalTime getStart() { return start; }
    public LocalTime getEnd() { return end; }
}
