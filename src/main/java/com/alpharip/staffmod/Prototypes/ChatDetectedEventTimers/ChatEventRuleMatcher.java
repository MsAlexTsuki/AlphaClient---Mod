package com.alpharip.staffmod.chatdetectedeventtimers;

import java.util.regex.Pattern;

/** Evaluates configured expressions against caller-supplied chat text. */
public final class ChatEventRuleMatcher {
    public boolean matches(ChatEventRule rule, String message) {
        if (rule == null || message == null || !rule.isEnabled()) return false;
        int flags = rule.isCaseSensitive() ? 0 : Pattern.CASE_INSENSITIVE;
        return Pattern.compile(rule.getExpression(), flags).matcher(message).find();
    }

    public ChatEventRuleMatch match(ChatEventRule rule, String message) {
        return matches(rule, message)
                ? new ChatEventRuleMatch(rule.getId(), rule.getName(), rule.getDurationMillis())
                : null;
    }
}
