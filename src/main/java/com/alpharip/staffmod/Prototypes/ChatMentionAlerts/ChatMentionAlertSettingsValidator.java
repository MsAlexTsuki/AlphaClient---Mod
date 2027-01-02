package com.alpharip.staffmod.chatmentionalerts;

import java.util.ArrayList;
import java.util.List;

/** Validates global mention settings before service construction. */
public final class ChatMentionAlertSettingsValidator {
    public List<String> validate(ChatMentionAlertSettings settings) {
        List<String> errors = new ArrayList<String>();
        if (settings == null) {
            errors.add("Settings are required.");
            return errors;
        }
        if (settings.getMaxRules() < 1 || settings.getMaxRules() > 4096)
            errors.add("Maximum rules must be between 1 and 4096.");
        if (settings.getMaxAlerts() < 1 || settings.getMaxAlerts() > 100000)
            errors.add("Maximum alerts must be between 1 and 100000.");
        if (settings.getMaxMessageLength() < 1 || settings.getMaxMessageLength() > 100000)
            errors.add("Maximum message length must be between 1 and 100000.");
        return errors;
    }
}