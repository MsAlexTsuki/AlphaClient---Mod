package com.alpharip.staffmod.Prototypes.StaffQuietHours;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.EnumSet;
import java.util.Set;

/** UI-ready state model; rendering and screen registration remain adapter work. */
public final class QuietHoursGuiModel {
    private boolean enabled;
    private LocalTime start;
    private LocalTime end;
    private ZoneId zone;
    private Set<DayOfWeek> days;
    private boolean allowCritical;

    public QuietHoursGuiModel(QuietHoursConfig config) { update(config); }
    public void update(QuietHoursConfig config) {
        if (config == null) throw new IllegalArgumentException("config");
        enabled = config.isEnabled(); start = config.getStart(); end = config.getEnd();
        zone = config.getZone(); days = EnumSet.noneOf(DayOfWeek.class);
        days.addAll(config.getActiveDays()); allowCritical = config.isAllowCriticalNotifications();
    }
    public QuietHoursConfig toConfig() {
        return new QuietHoursConfig(enabled, start, end, zone, days, allowCritical);
    }
    public void setEnabled(boolean value) { enabled = value; }
    public void setStart(LocalTime value) { if (value == null) throw new IllegalArgumentException("start"); start = value; }
    public void setEnd(LocalTime value) { if (value == null) throw new IllegalArgumentException("end"); end = value; }
    public void setZone(ZoneId value) { if (value == null) throw new IllegalArgumentException("zone"); zone = value; }
    public void setDay(DayOfWeek day, boolean active) {
        if (day == null) throw new IllegalArgumentException("day");
        if (active) days.add(day); else days.remove(day);
    }
    public void setAllowCritical(boolean value) { allowCritical = value; }
}
