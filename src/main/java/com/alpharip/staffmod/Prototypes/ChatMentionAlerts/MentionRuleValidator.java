package com.alpharip.staffmod.chatmentionalerts;

import java.util.ArrayList;
import java.util.List;

/** Validates mention rule identity, token length and cooldown bounds. */
public final class MentionRuleValidator {
    public List<String> validate(MentionRule rule) {
        List<String> errors = new ArrayList<String>();
        if (rule == null) {
            errors.add("Mention rule is required.");
            return errors;
        }
        if (rule.getId().length() > 80) errors.add("Rule id cannot exceed 80 characters.");
        if (rule.getToken().length() > 64) errors.add("Mention token cannot exceed 64 characters.");
        if (rule.getCooldownMillis() > 86400000L) errors.add("Cooldown cannot exceed 24 hours.");
        if (rule.getToken().trim().isEmpty()) errors.add("Mention token cannot be blank.");
        if (rule.getToken().indexOf(124) >= 0 || rule.getToken().indexOf(10) >= 0 || rule.getToken().indexOf(13) >= 0)
            errors.add("Mention token cannot contain pipe or line-break characters.");
        return errors;
    }
}