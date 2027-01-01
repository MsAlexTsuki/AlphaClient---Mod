package com.alpharip.staffmod.prototypes.breakreminder;

/** Simple process-local settings store. */
public final class InMemoryBreakReminderSettingsStore implements BreakReminderSettingsStore {
    private BreakReminderSettings settings;

    public InMemoryBreakReminderSettingsStore(BreakReminderSettings initial) {
        settings = initial == null ? BreakReminderSettings.defaults() : initial;
    }

    @Override
    public synchronized BreakReminderSettings load() { return settings; }

    @Override
    public synchronized void save(BreakReminderSettings next) {
        BreakReminderSettingsValidation validation = new BreakReminderSettingsValidator().validate(next);
        if (!validation.isValid()) throw new IllegalArgumentException(validation.getIssues().get(0).getMessage());
        settings = next;
    }
}
