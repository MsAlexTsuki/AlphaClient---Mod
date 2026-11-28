package com.alpharip.staffmod.Prototypes.StaffQuietHours;

/** Adapter boundary; the existing notification system decides how to mute/deliver. */
public interface QuietHoursNotificationSink {
    void applyDecision(QuietHoursNotification notification, QuietHoursDecision decision);
}
