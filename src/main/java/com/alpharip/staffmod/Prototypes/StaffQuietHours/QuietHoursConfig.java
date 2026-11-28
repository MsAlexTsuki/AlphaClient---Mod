package com.alpharip.staffmod.Prototypes.StaffQuietHours;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

/** Immutable local schedule and notification-policy settings. */
public final class QuietHoursConfig {
    private final boolean enabled;
    private final LocalTime start;
    private final LocalTime end;
    private final ZoneId zone;
    private final Set<DayOfWeek> activeDays;
    private final boolean allowCriticalNotifications;

    public QuietHoursConfig(boolean enabled, LocalTime start, LocalTime end, ZoneId zone,
            Set<DayOfWeek> activeDays, boolean allowCriticalNotifications) {
        if (start == null || end == null || zone == null || activeDays == null)
            throw new IllegalArgumentException("Schedule values are required");
        this.enabled = enabled;
        this.start = start;
        this.end = end;
        this.zone = zone;
        EnumSet<DayOfWeek> days = activeDays.isEmpty()
                ? EnumSet.noneOf(DayOfWeek.class) : EnumSet.copyOf(activeDays);
        this.activeDays = Collections.unmodifiableSet(days);
        this.allowCriticalNotifications = allowCriticalNotifications;
    }

    public static QuietHoursConfig disabled() {
        return new QuietHoursConfig(false, LocalTime.of(22, 0), LocalTime.of(8, 0),
                ZoneId.systemDefault(), EnumSet.allOf(DayOfWeek.class), true);
    }

    public boolean isEnabled() { return enabled; }
    public LocalTime getStart() { return start; }
    public LocalTime getEnd() { return end; }
    public ZoneId getZone() { return zone; }
    public Set<DayOfWeek> getActiveDays() { return activeDays; }
    public boolean isAllowCriticalNotifications() { return allowCriticalNotifications; }
}
