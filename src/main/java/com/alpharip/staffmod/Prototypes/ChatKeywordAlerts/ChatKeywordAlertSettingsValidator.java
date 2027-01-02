package com.alpharip.staffmod.chatkeywordalerts;

import java.util.ArrayList;
import java.util.List;

/** Validates configured bounds before the alert service is created. */
public final class ChatKeywordAlertSettingsValidator {
    public ChatKeywordAlertSettingsValidation validate(ChatKeywordAlertSettings settings) {
        List<String> errors = new ArrayList<String>();
        if (settings == null) {
            errors.add("Settings are required.");
        } else {
            if (settings.getMaxRules() < 1 || settings.getMaxRules() > 10000)
                errors.add("Maximum rules must be between 1 and 10000.");
            if (settings.getMaxMessageLength() < 1 || settings.getMaxMessageLength() > 100000)
                errors.add("Maximum message length must be between 1 and 100000.");
            if (settings.getMaxAlertsPerMessage() < 1 || settings.getMaxAlertsPerMessage() > 1000)
                errors.add("Maximum alerts per message must be between 1 and 1000.");
            if (settings.getMaxHistoryEntries() < 1 || settings.getMaxHistoryEntries() > 100000)
                errors.add("Maximum history entries must be between 1 and 100000.");
        }
        return new ChatKeywordAlertSettingsValidation(errors);
    }
}