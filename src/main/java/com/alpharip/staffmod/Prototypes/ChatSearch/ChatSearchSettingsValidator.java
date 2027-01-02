package com.alpharip.staffmod.chatsearch;

import java.util.ArrayList;
import java.util.List;

public final class ChatSearchSettingsValidator {
    public ChatSearchSettingsValidation validate(ChatSearchSettings settings) {
        List<String> errors = new ArrayList<String>();
        if (settings == null) {
            errors.add("Settings are required.");
            return new ChatSearchSettingsValidation(errors);
        }
        if (settings.getMaxEntries() < 1 || settings.getMaxEntries() > 100000) errors.add("maxEntries must be between 1 and 100000.");
        if (settings.getMaxQueryLength() < 1 || settings.getMaxQueryLength() > 4096) errors.add("maxQueryLength must be between 1 and 4096.");
        if (settings.getMaxTerms() < 1 || settings.getMaxTerms() > 64) errors.add("maxTerms must be between 1 and 64.");
        if (settings.getMaxResults() < 1 || settings.getMaxResults() > 10000) errors.add("maxResults must be between 1 and 10000.");
        return new ChatSearchSettingsValidation(errors);
    }
}