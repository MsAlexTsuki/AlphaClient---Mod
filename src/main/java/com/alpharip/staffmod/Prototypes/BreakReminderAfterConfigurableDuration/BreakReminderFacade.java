package com.alpharip.staffmod.prototypes.breakreminder;

/** UI-neutral entry point for host integrations. */
public final class BreakReminderFacade {
    private final BreakReminderService service;
    private final BreakReminderSettingsController settings;

    public BreakReminderFacade(BreakReminderService service,
                               BreakReminderSettingsController settings) {
        if (service == null || settings == null) throw new IllegalArgumentException("Dependencies are required.");
        this.service = service;
        this.settings = settings;
    }

    public void startSession() { service.start(); }
    public void pauseSession() { service.pause(); }
    public void resumeSession() { service.resume(); }
    public void stopSession() { service.stop(); }
    public void tick() { service.tick(); }
    public void snooze() { service.snooze(); }
    public void dismiss() { service.dismiss(); }
    public BreakReminderTimerState getTimerState() { return service.getState(); }
    public BreakReminderSettingsValidation updateSettings(BreakReminderSettings value) {
        return settings.update(value);
    }
}
