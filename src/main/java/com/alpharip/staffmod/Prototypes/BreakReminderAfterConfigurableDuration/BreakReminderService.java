package com.alpharip.staffmod.prototypes.breakreminder;

import java.util.ArrayList;
import java.util.List;

/** Coordinates timer transitions, notifications, listeners and reminder history. */
public final class BreakReminderService {
    private final BreakReminderTimerEngine engine;
    private final BreakReminderNotificationSink notifications;
    private final BreakReminderHistoryStore history;
    private final List<BreakReminderListener> listeners = new ArrayList<BreakReminderListener>();
    private boolean dueNotificationShown;

    public BreakReminderService(BreakReminderTimerEngine engine,
                                BreakReminderNotificationSink notifications,
                                BreakReminderHistoryStore history) {
        if (engine == null || notifications == null || history == null) {
            throw new IllegalArgumentException("Service dependencies are required.");
        }
        this.engine = engine;
        this.notifications = notifications;
        this.history = history;
    }

    public synchronized void addListener(BreakReminderListener listener) {
        if (listener != null && !listeners.contains(listener)) listeners.add(listener);
    }

    public synchronized void removeListener(BreakReminderListener listener) {
        listeners.remove(listener);
    }

    public synchronized void start() {
        engine.start();
        dueNotificationShown = false;
        publish(BreakReminderEventType.SESSION_STARTED, "Session started.");
    }

    public synchronized void pause() {
        engine.pause();
        dueNotificationShown = false;
        publish(BreakReminderEventType.SESSION_PAUSED, "Session paused.");
    }

    public synchronized void resume() {
        engine.resume();
        publish(BreakReminderEventType.SESSION_RESUMED, "Session resumed.");
    }

    public synchronized void stop() {
        engine.stop();
        dueNotificationShown = false;
        publish(BreakReminderEventType.SESSION_STOPPED, "Session stopped.");
    }

    /** Must be called periodically by a host scheduler; this class creates no background thread. */
    public synchronized void tick() {
        if (engine.isReminderDue() && !dueNotificationShown) {
            BreakReminderTimerState state = engine.snapshot();
            notifications.show(new BreakReminderNotification(
                    "Time for a break", "You've been active for "
                    + (state.getElapsedMillis() / 60000L) + " minutes.", engine.nowMillis()));
            history.append(new BreakReminderHistoryEntry(
                    engine.nowMillis(), state.getElapsedMillis(), "SHOWN"));
            dueNotificationShown = true;
            publish(BreakReminderEventType.REMINDER_DUE, "Break reminder displayed.");
        }
    }

    public synchronized void snooze() {
        engine.snooze();
        dueNotificationShown = false;
        history.append(new BreakReminderHistoryEntry(
                engine.nowMillis(), engine.snapshot().getElapsedMillis(), "SNOOZED"));
        publish(BreakReminderEventType.REMINDER_SNOOZED, "Reminder snoozed.");
    }

    public synchronized void dismiss() {
        engine.dismiss();
        dueNotificationShown = false;
        history.append(new BreakReminderHistoryEntry(
                engine.nowMillis(), engine.snapshot().getElapsedMillis(), "DISMISSED"));
        publish(BreakReminderEventType.REMINDER_DISMISSED, "Reminder dismissed.");
    }

    public synchronized BreakReminderTimerState getState() { return engine.snapshot(); }

    private void publish(BreakReminderEventType type, String message) {
        BreakReminderEvent event = new BreakReminderEvent(type, engine.nowMillis(), message);
        for (BreakReminderListener listener : new ArrayList<BreakReminderListener>(listeners)) {
            listener.onBreakReminderEvent(event);
        }
    }
}
