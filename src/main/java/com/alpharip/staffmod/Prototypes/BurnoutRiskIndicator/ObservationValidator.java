package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

import java.util.ArrayList;
import java.util.List;

/** Validates bounds before an observation is stored. */
public final class ObservationValidator {
    public ObservationValidation validate(BurnoutObservation observation) {
        List<String> errors = new ArrayList<String>();
        if (observation == null) {
            errors.add("Observation is required.");
        } else {
            if (observation.getObservedAt() <= 0L) errors.add("Observation timestamp must be positive.");
            if (observation.getValue() < 0.0D) errors.add("Observation value cannot be negative.");
            if (observation.getType() == BurnoutSignalType.SELF_REPORTED_STRESS
                    && (observation.getValue() < 1.0D || observation.getValue() > 5.0D)) {
                errors.add("Self-reported stress must be between 1 and 5.");
            }
        }
        return new ObservationValidation(errors);
    }
}
