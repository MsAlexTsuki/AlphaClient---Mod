package com.alpharip.staffmod.prototypes.blockcounterhud;

import java.util.ArrayList;
import java.util.List;

/** Validates HUD settings and reports non-fatal layout warnings separately. */
public final class BlockCounterSettingsValidator {
    public BlockCounterValidation validate(BlockCounterSettings settings) {
        List<String> errors = new ArrayList<String>();
        List<String> warnings = new ArrayList<String>();

        if (settings == null) {
            errors.add("Settings are required.");
            return new BlockCounterValidation(errors, warnings);
        }

        if (settings.getMaxLines() < 1 || settings.getMaxLines() > 100) {
            errors.add("Maximum lines must be between 1 and 100.");
        }
        if (settings.getRefreshTicks() < 1 || settings.getRefreshTicks() > 1200) {
            errors.add("Refresh interval must be between 1 and 1200 ticks.");
        }
        if (settings.getWarningThreshold() < 0) {
            errors.add("Warning threshold cannot be negative.");
        }
        if (settings.getPosition() == null || settings.getMode() == null
                || settings.getSort() == null || settings.getColor() == null
                || settings.getFilter() == null) {
            errors.add("Position, mode, sort, color, and filter are required.");
        }
        if (settings.getX() < 0 || settings.getY() < 0) {
            warnings.add("Negative coordinates are not supported by the standard HUD layout.");
        }

        return new BlockCounterValidation(errors, warnings);
    }
}
