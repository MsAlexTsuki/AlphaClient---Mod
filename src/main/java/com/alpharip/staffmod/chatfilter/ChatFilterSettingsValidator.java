package com.alpharip.staffmod.chatfilter;

import java.util.ArrayList;
import java.util.List;

/** Validates configured rule, input and pattern limits before service creation. */
public final class ChatFilterSettingsValidator {
    public ChatFilterSettingsValidation validate(ChatFilterSettings settings) {
        List<String> errors = new ArrayList<String>();
        if (settings == null) {
            errors.add("Settings are required.");
            return new ChatFilterSettingsValidation(errors);
        }
        if (settings.getMaximumRules() < 1 || settings.getMaximumRules() > 10000) {
            errors.add("Maximum rules must be between 1 and 10000.");
        }
        if (settings.getMaximumInputLength() < 1 || settings.getMaximumInputLength() > 1000000) {
            errors.add("Maximum input length must be between 1 and 1000000.");
        }
        if (settings.getMaximumPatternLength() < 1 || settings.getMaximumPatternLength() > 100000) {
            errors.add("Maximum pattern length must be between 1 and 100000.");
        }
        return new ChatFilterSettingsValidation(errors);
    }
}
