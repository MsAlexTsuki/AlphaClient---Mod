package com.alpharip.staffmod.absorptiontimer;

import java.util.ArrayList;
import java.util.List;

public final class AbsorptionTimerSettingsValidator {
    public AbsorptionTimerSettingsValidation validate(AbsorptionTimerSettings settings) {
        List<String> errors = new ArrayList<String>();
        if (settings == null) {
            errors.add("Settings are required.");
        } else {
            if (settings.getWarningThresholdMillis() < 0L
                    || settings.getWarningThresholdMillis() > 86400000L) {
                errors.add("Warning threshold must be between 0 and 24 hours.");
            }
            if (settings.getMaximumTrackedEffects() < 1
                    || settings.getMaximumTrackedEffects() > 4096) {
                errors.add("Maximum tracked effects must be between 1 and 4096.");
            }
            if (settings.getMaximumHistoryEntries() < 0
                    || settings.getMaximumHistoryEntries() > 100000) {
                errors.add("Maximum history entries must be between 0 and 100000.");
            }
        }
        return new AbsorptionTimerSettingsValidation(errors);
    }
}