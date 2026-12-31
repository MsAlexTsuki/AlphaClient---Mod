package com.alpharip.staffmod.Prototypes.StaffQuietHours;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.DayOfWeek;

/** Evaluates recurring daily windows, including windows crossing midnight. */
public final class QuietHoursSchedule {
    public boolean isQuiet(QuietHoursConfig config, Instant instant) {
        if (config == null || instant == null) throw new IllegalArgumentException("config and instant required");
        if (!config.isEnabled() || config.getActiveDays().isEmpty()) return false;
        LocalDateTime local = LocalDateTime.ofInstant(instant, config.getZone());
        LocalTime now = local.toLocalTime();
        LocalTime start = config.getStart();
        LocalTime end = config.getEnd();

        if (start.equals(end)) return config.getActiveDays().contains(local.getDayOfWeek());
        if (start.isBefore(end)) {
            return config.getActiveDays().contains(local.getDayOfWeek())
                    && !now.isBefore(start) && now.isBefore(end);
        }
        if (!now.isBefore(start)) {
            return config.getActiveDays().contains(local.getDayOfWeek());
        }
        if (now.isBefore(end)) {
            DayOfWeek previous = local.minusDays(1).getDayOfWeek();
            return config.getActiveDays().contains(previous);
        }
        return false;
    }
}
