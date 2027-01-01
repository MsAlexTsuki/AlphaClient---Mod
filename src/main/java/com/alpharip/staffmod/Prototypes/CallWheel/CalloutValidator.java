package com.alpharip.staffmod.Prototypes.CallWheel;

/** Validates callout text and identifier constraints. */
public final class CalloutValidator {
    public String validate(String id, String message, CallWheelSettings settings) {
        if (settings == null) return "Settings are required.";
        if (id == null || id.trim().isEmpty()) return "Callout ID is required.";
        if (message == null || message.trim().isEmpty()) return "Callout message cannot be empty.";
        if (id.length() > settings.getMaximumIdLength()) return "Callout ID is too long.";
        if (message.trim().length() > settings.getMaximumMessageLength()) return "Callout message is too long.";
        if (message.indexOf('\n') >= 0 || message.indexOf('\r') >= 0) return "Callouts must be a single line.";
        for (int i = 0; i < message.length(); i++) {
            if (Character.isISOControl(message.charAt(i))) return "Control characters are not allowed.";
        }
        return null;
    }
}