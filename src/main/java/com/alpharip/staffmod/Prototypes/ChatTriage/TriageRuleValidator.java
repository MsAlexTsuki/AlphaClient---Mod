package com.alpharip.staffmod.chattriage;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/** Validates rule bounds and compiles regular expressions before storage. */
public final class TriageRuleValidator {
    public static final int MAX_RULE_ID_LENGTH = 128;
    public static final int MAX_PATTERN_LENGTH = 2048;

    public TriageRuleValidation validate(TriageRule rule) {
        List<String> errors = new ArrayList<String>();

        if (rule == null) {
            errors.add("Rule is required");
            return new TriageRuleValidation(errors);
        }

        if (rule.getId().length() > MAX_RULE_ID_LENGTH) {
            errors.add("Rule ID exceeds " + MAX_RULE_ID_LENGTH + " characters");
        }

        if (rule.getPattern().length() > MAX_PATTERN_LENGTH) {
            errors.add("Rule pattern exceeds " + MAX_PATTERN_LENGTH + " characters");
        }

        if (rule.getMode() == TriageMatchMode.REGEX
                && rule.getPattern().length() <= MAX_PATTERN_LENGTH) {
            try {
                int flags = rule.isCaseSensitive()
                        ? 0
                        : Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE;
                Pattern.compile(rule.getPattern(), flags);
            } catch (PatternSyntaxException invalidPattern) {
                errors.add("Regular expression is invalid: " + invalidPattern.getDescription());
            }
        }

        return new TriageRuleValidation(errors);
    }
}