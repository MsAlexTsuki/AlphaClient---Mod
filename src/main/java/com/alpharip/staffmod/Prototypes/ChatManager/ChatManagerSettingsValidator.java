package com.alpharip.staffmod.chatmanager;

import java.util.ArrayList;
import java.util.List;

/** Validates bounds before settings reach the service or repositories. */
public final class ChatManagerSettingsValidator {
    public ChatManagerSettingsValidation validate(ChatManagerSettings settings) {
        List<String> errors = new ArrayList<String>();
        if (settings == null) {
            errors.add("Settings are required.");
            return new ChatManagerSettingsValidation(errors);
        }
        if (settings.getMaxModules() < 1 || settings.getMaxModules() > 512)
            errors.add("Maximum modules must be between 1 and 512.");
        if (settings.getMaxEvents() < 1 || settings.getMaxEvents() > 100000)
            errors.add("Maximum events must be between 1 and 100000.");
        if (settings.getMaxMessageLength() < 1 || settings.getMaxMessageLength() > 100000)
            errors.add("Maximum message length must be between 1 and 100000.");
        return new ChatManagerSettingsValidation(errors);
    }
}