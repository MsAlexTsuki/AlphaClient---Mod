package com.alpharip.staffmod.prototypes.breakreminder;

/** Validates, persists and applies settings as one explicit operation. */
public final class BreakReminderSettingsController {
    private final BreakReminderSettingsStore store;
    private final BreakReminderTimerEngine engine;
    private final BreakReminderSettingsValidator validator;

    public BreakReminderSettingsController(BreakReminderSettingsStore store,
                                           BreakReminderTimerEngine engine) {
        if (store == null || engine == null) throw new IllegalArgumentException("Dependencies are required.");
        this.store = store;
        this.engine = engine;
        this.validator = new BreakReminderSettingsValidator();
    }

    public BreakReminderSettingsValidation update(BreakReminderSettings settings) {
        BreakReminderSettingsValidation validation = validator.validate(settings);
        if (!validation.isValid()) return validation;
        store.save(settings);
        engine.updateSettings(settings);
        return validation;
    }
}
