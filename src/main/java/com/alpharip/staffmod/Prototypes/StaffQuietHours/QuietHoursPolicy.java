package com.alpharip.staffmod.Prototypes.StaffQuietHours;

/** Applies quiet-hour rules without owning or sending notifications. */
public final class QuietHoursPolicy {
    private final QuietHoursSchedule schedule;
    public QuietHoursPolicy(QuietHoursSchedule schedule) {
        if (schedule == null) throw new IllegalArgumentException("schedule");
        this.schedule = schedule;
    }

    public QuietHoursDecision evaluate(QuietHoursConfig config, QuietHoursNotification notification,
            java.time.Instant instant) {
        if (notification == null) throw new IllegalArgumentException("notification");
        if (!schedule.isQuiet(config, instant))
            return new QuietHoursDecision(QuietHoursDecision.Action.DELIVER, "Outside quiet hours");
        if (notification.isCritical() && config.isAllowCriticalNotifications())
            return new QuietHoursDecision(QuietHoursDecision.Action.DELIVER, "Critical notification exception");
        return new QuietHoursDecision(QuietHoursDecision.Action.SUPPRESS, "Quiet hours are active");
    }
}
