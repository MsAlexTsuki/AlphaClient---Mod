package com.alpharip.staffmod.prototypes.breakreminder;

/** Monotonic time source used for elapsed-duration calculations. */
public interface BreakReminderClock {
    long nowMillis();
}
