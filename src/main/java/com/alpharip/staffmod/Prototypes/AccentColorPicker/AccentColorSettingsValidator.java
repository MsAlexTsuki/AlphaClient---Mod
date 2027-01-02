package com.alpharip.staffmod.accentcolorpicker;

import java.util.ArrayList;
import java.util.List;

public final class AccentColorSettingsValidator {
    public AccentColorSettingsValidation validate(AccentColorSettings settings) {
        List<String> errors = new ArrayList<String>();
        if (settings == null) {
            errors.add("Settings are required.");
        } else {
            if (settings.getMaximumColors() < 1 || settings.getMaximumColors() > 4096) {
                errors.add("Maximum colors must be between 1 and 4096.");
            }
            if (settings.getMaximumPalettes() < 1 || settings.getMaximumPalettes() > 512) {
                errors.add("Maximum palettes must be between 1 and 512.");
            }
            if (settings.getMaximumRecentColors() < 0
                    || settings.getMaximumRecentColors() > 256) {
                errors.add("Recent color capacity must be between 0 and 256.");
            }
            if (settings.getMaximumNameLength() < 1 || settings.getMaximumNameLength() > 128) {
                errors.add("Maximum name length must be between 1 and 128.");
            }
        }
        return new AccentColorSettingsValidation(errors);
    }
}