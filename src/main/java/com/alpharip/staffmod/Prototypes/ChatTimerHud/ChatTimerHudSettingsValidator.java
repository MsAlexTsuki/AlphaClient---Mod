package com.alpharip.staffmod.chattimerhud;
import java.util.ArrayList;
import java.util.List;
public final class ChatTimerHudSettingsValidator {
    public ChatTimerHudSettingsValidation validate(ChatTimerHudConfig config) {
        List<String> errors = new ArrayList<String>();
        if (config == null) {
            errors.add("Configuration is required");
        } else {
            if (config.getMaxVisibleTimers() < 1 || config.getMaxVisibleTimers() > 100)
                errors.add("Visible timer limit must be between 1 and 100");
            if (config.getWarningThresholdMillis() < 0L)
                errors.add("Warning threshold cannot be negative");
            if (config.getSortOrder() == null) errors.add("Sort order is required");
            if (config.getStyle() == null) errors.add("Style is required");
        }
        return new ChatTimerHudSettingsValidation(errors);
    }
}
