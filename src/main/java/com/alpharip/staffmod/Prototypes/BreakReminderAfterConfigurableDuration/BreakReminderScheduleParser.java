package com.alpharip.staffmod.prototypes.breakreminder;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

/** Parses semicolon-separated daily windows in HH:mm-HH:mm format. */
public final class BreakReminderScheduleParser {
    public BreakReminderSchedule parse(String expression) {
        List<BreakReminderScheduleWindow> windows = new ArrayList<BreakReminderScheduleWindow>();
        if (expression == null || expression.trim().isEmpty()) {
            return new BreakReminderSchedule(windows);
        }
        String[] parts = expression.split(";", -1);
        for (String part : parts) {
            String[] times = part.trim().split("-", -1);
            if (times.length != 2) throw new IllegalArgumentException("Each schedule window must use HH:mm-HH:mm.");
            try {
                LocalTime start = LocalTime.parse(times[0].trim());
                LocalTime end = LocalTime.parse(times[1].trim());
                windows.add(new BreakReminderScheduleWindow(start, end));
            } catch (DateTimeParseException exception) {
                throw new IllegalArgumentException("Invalid schedule time in window: " + part.trim());
            }
        }
        return new BreakReminderSchedule(windows);
    }
}
