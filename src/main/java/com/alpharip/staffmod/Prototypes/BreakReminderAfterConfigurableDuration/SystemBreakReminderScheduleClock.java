package com.alpharip.staffmod.prototypes.breakreminder;

import java.time.LocalTime;

/** Uses the host's local time zone for daily schedule evaluation. */
public final class SystemBreakReminderScheduleClock implements BreakReminderScheduleClock {
    @Override
    public LocalTime currentLocalTime() { return LocalTime.now(); }
}
