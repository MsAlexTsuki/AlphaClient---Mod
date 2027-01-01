package com.alpharip.staffmod.prototypes.breakreminder;

/** Deterministic elapsed-time engine; callers drive it through tick(). */
public final class BreakReminderTimerEngine {
    private BreakReminderSettings settings;
    private final BreakReminderClock clock;
    private final BreakReminderScheduleClock scheduleClock;
    private BreakReminderSchedule schedule;
    private BreakReminderSession session;
    private long nextDueElapsed;
    private int snoozesUsed;

    public BreakReminderTimerEngine(BreakReminderSettings settings, BreakReminderClock clock,
                                    BreakReminderScheduleClock scheduleClock) {
        if (settings == null || clock == null || scheduleClock == null) {
            throw new IllegalArgumentException("Engine dependencies are required.");
        }
        this.settings = settings;
        this.clock = clock;
        this.scheduleClock = scheduleClock;
        this.schedule = new BreakReminderScheduleParser().parse(settings.getSchedule());
        this.nextDueElapsed = secondsToMillis(settings.getIntervalSeconds());
    }

    public synchronized void start() {
        if (!settings.isEnabled()) throw new IllegalStateException("Break reminders are disabled.");
        if (session != null && session.getStatus() == BreakReminderSessionStatus.RUNNING) return;
        session = new BreakReminderSession(clock.nowMillis());
        nextDueElapsed = secondsToMillis(settings.getIntervalSeconds());
        snoozesUsed = 0;
    }

    public synchronized void pause() {
        if (session == null) return;
        session.pause(clock.nowMillis());
    }

    public synchronized void resume() {
        if (session == null) throw new IllegalStateException("No session exists.");
        session.resume(clock.nowMillis());
    }

    public synchronized void stop() {
        if (session != null && session.getStatus() != BreakReminderSessionStatus.STOPPED) {
            session.stop(clock.nowMillis());
        }
    }

    public synchronized boolean isReminderDue() {
        if (!settings.isEnabled() || session == null
                || session.getStatus() != BreakReminderSessionStatus.RUNNING) return false;
        if (!schedule.isActive(scheduleClock.currentLocalTime())) return false;
        return session.elapsedMillis(clock.nowMillis()) >= nextDueElapsed;
    }

    public synchronized void snooze() {
        if (!isReminderDue()) throw new IllegalStateException("No reminder is currently due.");
        if (snoozesUsed >= settings.getMaximumSnoozes()) {
            throw new IllegalStateException("Maximum snoozes have been used.");
        }
        snoozesUsed++;
        nextDueElapsed = session.elapsedMillis(clock.nowMillis())
                + secondsToMillis(settings.getSnoozeSeconds());
    }

    public synchronized void dismiss() {
        if (!isReminderDue()) throw new IllegalStateException("No reminder is currently due.");
        if (settings.isResetTimerAfterReminder()) {
            nextDueElapsed = session.elapsedMillis(clock.nowMillis())
                    + secondsToMillis(settings.getIntervalSeconds());
            snoozesUsed = 0;
        } else {
            nextDueElapsed = Long.MAX_VALUE;
        }
    }

    public synchronized void updateSettings(BreakReminderSettings next) {
        BreakReminderSettingsValidation validation = new BreakReminderSettingsValidator().validate(next);
        if (!validation.isValid()) throw new IllegalArgumentException(validation.getIssues().get(0).getMessage());
        settings = next;
        schedule = new BreakReminderScheduleParser().parse(next.getSchedule());
        if (session == null || session.getStatus() != BreakReminderSessionStatus.RUNNING) {
            nextDueElapsed = secondsToMillis(next.getIntervalSeconds());
        }
    }

    public synchronized BreakReminderTimerState snapshot() {
        long elapsed = session == null ? 0L : session.elapsedMillis(clock.nowMillis());
        long remaining = Math.max(0L, nextDueElapsed - elapsed);
        boolean active = schedule.isActive(scheduleClock.currentLocalTime());
        return new BreakReminderTimerState(
                session == null ? BreakReminderSessionStatus.IDLE : session.getStatus(),
                elapsed, remaining, snoozesUsed, active);
    }

    public synchronized long nowMillis() { return clock.nowMillis(); }

    private long secondsToMillis(int seconds) { return seconds * 1000L; }
}
