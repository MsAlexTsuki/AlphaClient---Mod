package com.alpharip.staffmod.prototypes.breakreminder;

/** System clock adapter. Runtime integrations may provide a game-specific monotonic clock. */
public final class SystemBreakReminderClock implements BreakReminderClock {
    @Override
    public long nowMillis() { return System.nanoTime() / 1000000L; }
}
