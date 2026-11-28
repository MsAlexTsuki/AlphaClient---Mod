package com.alpharip.staffmod.Prototypes.StaffQuietHours;

import java.nio.file.Path;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.EnumSet;
import java.util.Set;

/** Coordinates settings, schedule evaluation, notification policy, and storage. */
public final class QuietHoursController {
    private final QuietHoursSchedule schedule = new QuietHoursSchedule();
    private final QuietHoursPolicy policy = new QuietHoursPolicy(schedule);
    private final QuietHoursStorage storage = new QuietHoursStorage();
    private QuietHoursConfig config = QuietHoursConfig.disabled();
    private long revision;

    public synchronized void configureDaily(LocalTime start, LocalTime end, ZoneId zone) {
        if (start == null || end == null) throw new IllegalArgumentException("times required");
        config = new QuietHoursConfig(true, start, end, zone == null ? ZoneId.systemDefault() : zone,
                EnumSet.allOf(DayOfWeek.class), true);
        revision++;
    }
    public synchronized void configure(QuietHoursConfig config) {
        if (config == null) throw new IllegalArgumentException("config");
        this.config = config; revision++;
    }
    public synchronized void disable() {
        config = new QuietHoursConfig(false, config.getStart(), config.getEnd(), config.getZone(),
                config.getActiveDays(), config.isAllowCriticalNotifications());
        revision++;
    }
    public synchronized void setActiveDays(Set<DayOfWeek> days) {
        config = new QuietHoursConfig(config.isEnabled(), config.getStart(), config.getEnd(),
                config.getZone(), days, config.isAllowCriticalNotifications()); revision++;
    }
    public synchronized void setCriticalNotificationsAllowed(boolean allowed) {
        config = new QuietHoursConfig(config.isEnabled(), config.getStart(), config.getEnd(),
                config.getZone(), config.getActiveDays(), allowed); revision++;
    }
    public synchronized boolean isQuiet(Instant instant) { return schedule.isQuiet(config, instant); }
    public synchronized QuietHoursDecision evaluate(QuietHoursNotification notification, Instant instant) {
        return policy.evaluate(config, notification, instant);
    }
    public synchronized QuietHoursSnapshot getSnapshot() {
        return new QuietHoursSnapshot(config, schedule.isQuiet(config, Instant.now()), revision);
    }
    public synchronized QuietHoursConfig getConfig() { return config; }
    public synchronized void save(Path file) throws QuietHoursStorageException { storage.save(file, config); }
    public synchronized void load(Path file) throws QuietHoursStorageException { config = storage.load(file); revision++; }
}
