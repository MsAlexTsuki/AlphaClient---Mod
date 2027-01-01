package com.alpharip.staffmod.prototypes.breakreminder;

/** Immutable timer snapshot for UI and diagnostics. */
public final class BreakReminderTimerState {
    private final BreakReminderSessionStatus status;
    private final long elapsedMillis;
    private final long remainingMillis;
    private final int snoozesUsed;
    private final boolean scheduleActive;

    public BreakReminderTimerState(BreakReminderSessionStatus status, long elapsedMillis,
                                   long remainingMillis, int snoozesUsed, boolean scheduleActive) {
        this.status = status;
        this.elapsedMillis = elapsedMillis;
        this.remainingMillis = remainingMillis;
        this.snoozesUsed = snoozesUsed;
        this.scheduleActive = scheduleActive;
    }

    public BreakReminderSessionStatus getStatus() { return status; }
    public long getElapsedMillis() { return elapsedMillis; }
    public long getRemainingMillis() { return remainingMillis; }
    public int getSnoozesUsed() { return snoozesUsed; }
    public boolean isScheduleActive() { return scheduleActive; }
}
