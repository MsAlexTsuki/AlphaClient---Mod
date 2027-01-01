package com.alpharip.staffmod.chatdetectedeventtimers;

import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/** Reusable rule and message validation helpers. */
public final class ChatEventTimerValidator {
    public boolean isValidRule(String id, String name, String expression, long duration) {
        if (blank(id) || blank(name) || blank(expression) || duration <= 0L) return false;
        try {
            Pattern.compile(expression);
            return true;
        } catch (PatternSyntaxException exception) {
            return false;
        }
    }

    public boolean isValidRequest(ChatEventDetectionRequest request,
            ChatEventTimerSettings settings) {
        return request != null && settings != null && request.getMessage() != null
                && !request.getMessage().trim().isEmpty()
                && request.getMessage().length() <= settings.getMaximumMessageLength();
    }

    private static boolean blank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
