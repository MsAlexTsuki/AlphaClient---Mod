package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Validates settings as a whole before module construction. */
public final class BurnoutSettingsValidator {
    public List<String> validate(BurnoutSettings settings) {
        List<String> errors = new ArrayList<String>();
        if (settings == null) {
            errors.add("Settings are required.");
            return Collections.unmodifiableList(errors);
        }
        errors.addAll(new RiskThresholdValidator().validate(settings.getThresholds()));
        if (settings.getRetentionDays() < 1 || settings.getRetentionDays() > 3650) {
            errors.add("Retention must be between 1 and 3650 days.");
        }
        if (settings.getMinimumAggregateGroupSize() < 5) {
            errors.add("Aggregate cohort size must be at least five.");
        }
        return Collections.unmodifiableList(errors);
    }
}
