package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Rejects unusable thresholds instead of silently normalizing them. */
public final class RiskThresholdValidator {
    public List<String> validate(RiskThresholds value) {
        List<String> errors = new ArrayList<String>();
        if (value == null) {
            errors.add("Thresholds are required.");
            return Collections.unmodifiableList(errors);
        }
        if (value.getWeeklyHours() <= 0 || value.getConsecutiveDays() <= 0
                || value.getNightShifts() <= 0 || value.getMissedBreaks() <= 0) {
            errors.add("All workload thresholds must be positive.");
        }
        if (value.getModerateScore() < 0 || value.getHighScore() > 100
                || value.getModerateScore() >= value.getHighScore()) {
            errors.add("Risk score thresholds must satisfy 0 <= moderate < high <= 100.");
        }
        if (value.getMinimumDistinctSignals() < 1
                || value.getMinimumDistinctSignals() > BurnoutSignalType.values().length) {
            errors.add("Minimum distinct signal count is out of range.");
        }
        return Collections.unmodifiableList(errors);
    }
}
