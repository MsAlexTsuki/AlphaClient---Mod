package com.alpharip.staffmod.prototypes.breakreminder;

import java.time.LocalTime;

/** Supplies local wall-clock time for schedule evaluation. */
public interface BreakReminderScheduleClock {
    LocalTime currentLocalTime();
}
