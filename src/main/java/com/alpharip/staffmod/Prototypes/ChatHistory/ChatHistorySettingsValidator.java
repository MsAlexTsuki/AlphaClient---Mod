package com.alpharip.staffmod.chathistory;

import java.util.ArrayList;
import java.util.List;

/** Validates configured transcript retention bounds. */
public final class ChatHistorySettingsValidator {
    public ChatHistorySettingsValidation validate(ChatHistorySettings settings) {
        List<String> errors = new ArrayList<String>();
        if (settings == null) {
            errors.add("Settings must not be null.");
            return new ChatHistorySettingsValidation(errors);
        }
        if (settings.getMaximumEntries() < 1 || settings.getMaximumEntries() > 100000) {
            errors.add("Maximum entries must be between 1 and 100000.");
        }
        if (settings.getMaximumTextLength() < 1 || settings.getMaximumTextLength() > 100000) {
            errors.add("Maximum text length must be between 1 and 100000.");
        }
        return new ChatHistorySettingsValidation(errors);
    }
}