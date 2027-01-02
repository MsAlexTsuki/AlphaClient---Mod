package com.alpharip.staffmod.chattimestampmod;
import java.util.ArrayList;
import java.util.List;
public final class ChatTimestampSettingsValidator {
    public ChatTimestampSettingsValidation validate(ChatTimestampConfig config) {
        List<String> errors = new ArrayList<String>();
        if (config == null) errors.add("Configuration is required");
        else {
            if (config.getFormat() == null) errors.add("Timestamp format is required");
            if (config.getZone() == null) errors.add("Time zone is required");
            if (config.getStyle() == null) errors.add("Timestamp style is required");
        }
        return new ChatTimestampSettingsValidation(errors);
    }
}
