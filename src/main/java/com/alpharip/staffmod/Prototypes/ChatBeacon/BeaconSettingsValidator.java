package com.alpharip.staffmod.chatbeacon;

import java.util.ArrayList;
import java.util.List;

/** Validates settings independently from their construction source. */
public final class BeaconSettingsValidator {
    public BeaconSettingsValidation validate(BeaconSettings settings) {
        List<String> issues = new ArrayList<String>();
        if (settings == null) {
            issues.add("Settings must not be null.");
        } else {
            if (settings.getMaximumMatchesPerMessage() < 1
                    || settings.getMaximumMatchesPerMessage() > 100) {
                issues.add("Maximum matches per message must be between 1 and 100.");
            }
            if (settings.getMaximumWaypoints() < 1
                    || settings.getMaximumWaypoints() > 10000) {
                issues.add("Maximum waypoints must be between 1 and 10000.");
            }
        }
        return new BeaconSettingsValidation(issues);
    }
}
