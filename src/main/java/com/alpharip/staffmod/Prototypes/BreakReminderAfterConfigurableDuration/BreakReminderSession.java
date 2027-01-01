package com.alpharip.staffmod.prototypes.breakreminder;

/** Mutable session state is owned and synchronized by the timer engine. */
public final class BreakReminderSession {
    private final long startedAt;
    private long accumulatedMillis;
    private long lastResumedAt;
    private BreakReminderSessionStatus status;

    public BreakReminderSession(long now) {
        if (now < 0L) throw new IllegalArgumentException("Session timestamp cannot be negative.");
        startedAt = now;
        lastResumedAt = now;
        status = BreakReminderSessionStatus.RUNNING;
    }

    public void pause(long now) {
        requireRunning();
        if (now < lastResumedAt) throw new IllegalArgumentException("Clock moved backwards.");
        accumulatedMillis += now - lastResumedAt;
        status = BreakReminderSessionStatus.PAUSED;
    }

    public void resume(long now) {
        if (status != BreakReminderSessionStatus.PAUSED || now < lastResumedAt) {
            throw new IllegalStateException("Session cannot be resumed in its current state.");
        }
        lastResumedAt = now;
        status = BreakReminderSessionStatus.RUNNING;
    }

    public long elapsedMillis(long now) {
        if (status == BreakReminderSessionStatus.RUNNING) {
            if (now < lastResumedAt) throw new IllegalArgumentException("Clock moved backwards.");
            return accumulatedMillis + now - lastResumedAt;
        }
        return accumulatedMillis;
    }

    public void stop(long now) {
        if (status == BreakReminderSessionStatus.RUNNING) {
            pause(now);
        }
        status = BreakReminderSessionStatus.STOPPED;
    }

    private void requireRunning() {
        if (status != BreakReminderSessionStatus.RUNNING) {
            throw new IllegalStateException("Session is not running.");
        }
    }

    public long getStartedAt() { return startedAt; }
    public BreakReminderSessionStatus getStatus() { return status; }
}
