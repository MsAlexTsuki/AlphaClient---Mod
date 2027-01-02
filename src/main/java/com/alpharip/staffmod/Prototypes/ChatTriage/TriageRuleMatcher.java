package com.alpharip.staffmod.chattriage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Applies one classification rule and preserves offsets into the original text. */
public final class TriageRuleMatcher {
    public TriageRuleMatch match(TriageRule rule, String text) {
        if (rule == null || text == null) {
            return null;
        }

        String pattern = rule.getPattern();
        switch (rule.getMode()) {
            case EXACT:
                return equalsText(text, pattern, rule.isCaseSensitive())
                        ? new TriageRuleMatch(rule, 0, text.length())
                        : null;

            case PREFIX:
                return startsWithText(text, pattern, rule.isCaseSensitive())
                        ? new TriageRuleMatch(rule, 0, pattern.length())
                        : null;

            case CONTAINS:
                int index = indexOfText(text, pattern, rule.isCaseSensitive());
                return index < 0
                        ? null
                        : new TriageRuleMatch(rule, index, index + pattern.length());

            case REGEX:
                int flags = rule.isCaseSensitive()
                        ? 0
                        : Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE;
                try {
                    Matcher matcher = Pattern.compile(pattern, flags).matcher(text);
                    return matcher.find()
                            ? new TriageRuleMatch(rule, matcher.start(), matcher.end())
                            : null;
                } catch (RuntimeException invalidPattern) {
                    return null;
                }

            default:
                return null;
        }
    }

    private boolean equalsText(String text, String pattern, boolean caseSensitive) {
        return caseSensitive ? text.equals(pattern) : text.equalsIgnoreCase(pattern);
    }

    private boolean startsWithText(String text, String pattern, boolean caseSensitive) {
        return caseSensitive
                ? text.startsWith(pattern)
                : text.regionMatches(true, 0, pattern, 0, pattern.length());
    }

    private int indexOfText(String text, String pattern, boolean caseSensitive) {
        if (caseSensitive) {
            return text.indexOf(pattern);
        }

        int lastStart = text.length() - pattern.length();
        for (int index = 0; index <= lastStart; index++) {
            if (text.regionMatches(true, index, pattern, 0, pattern.length())) {
                return index;
            }
        }

        return -1;
    }
}