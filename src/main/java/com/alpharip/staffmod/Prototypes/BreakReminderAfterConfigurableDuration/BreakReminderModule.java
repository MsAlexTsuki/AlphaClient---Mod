package com.alpharip.staffmod.prototypes.breakreminder;

import java.io.File;

/** Composition root with safe local defaults; no background thread is started. */
public final class BreakReminderModule {
    private final BreakReminderSettingsStore settingsStore;
    private final BreakReminderHistoryStore historyStore;
    private final BreakReminderTimerEngine engine;
    private final BreakReminderService service;

    public BreakReminderModule(BreakReminderSettingsStore settingsStore,
                               BreakReminderNotificationSink notificationSink) {
        if (settingsStore == null || notificationSink == null) {
            throw new IllegalArgumentException("Settings store and notification sink are required.");
        }
        this.settingsStore = settingsStore;
        this.historyStore = new InMemoryBreakReminderHistoryStore(500);
        BreakReminderSettings settings = settingsStore.load();
        engine = new BreakReminderTimerEngine(settings, new SystemBreakReminderClock(),
                new SystemBreakReminderScheduleClock());
        service = new BreakReminderService(engine, notificationSink, historyStore);
    }

    public static BreakReminderModule createLocal(File settingsFile,
                                                   BreakReminderNotificationSink notificationSink) {
        return new BreakReminderModule(
                new PropertiesBreakReminderSettingsStore(settingsFile), notificationSink);
    }

    public BreakReminderSettingsStore getSettingsStore() { return settingsStore; }
    public BreakReminderHistoryStore getHistoryStore() { return historyStore; }
    public BreakReminderTimerEngine getEngine() { return engine; }
    public BreakReminderService getService() { return service; }
}
