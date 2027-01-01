package com.alpharip.staffmod.prototypes.breakreminder;

/** Notification adapter implemented by a launcher, HUD or desktop notification layer. */
public interface BreakReminderNotificationSink {
    void show(BreakReminderNotification notification);
}
