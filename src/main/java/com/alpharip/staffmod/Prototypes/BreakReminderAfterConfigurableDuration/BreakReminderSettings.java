package com.alpharip.staffmod.prototypes.breakreminder;

/** Immutable configuration for reminder timing and behavior. */
public final class BreakReminderSettings {
    private final boolean enabled;
    private final int intervalSeconds;
    private final int snoozeSeconds;
    private final int maximumSnoozes;
    private final String schedule;
    private final String filePath;
    private final boolean resetTimerAfterReminder;

    public BreakReminderSettings(boolean enabled, int intervalSeconds, int snoozeSeconds,
                                 int maximumSnoozes, String schedule, String filePath,
                                 boolean resetTimerAfterReminder) {
        this.enabled = enabled;
        this.intervalSeconds = intervalSeconds;
        this.snoozeSeconds = snoozeSeconds;
        this.maximumSnoozes = maximumSnoozes;
        this.schedule = schedule == null ? "" : schedule.trim();
        this.filePath = filePath == null ? "" : filePath.trim();
        this.resetTimerAfterReminder = resetTimerAfterReminder;
    }

    public static BreakReminderSettings defaults() {
        return new BreakReminderSettings(true, 60, 10 * 60, 3, "", "", true);
    }

    public boolean isEnabled() { return enabled; }
    public int getIntervalSeconds() { return intervalSeconds; }
    public int getSnoozeSeconds() { return snoozeSeconds; }
    public int getMaximumSnoozes() { return maximumSnoozes; }
    public String getSchedule() { return schedule; }
    public String getFilePath() { return filePath; }
    public boolean isResetTimerAfterReminder() { return resetTimerAfterReminder; }
}
