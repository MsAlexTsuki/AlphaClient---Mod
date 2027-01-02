package com.alpharip.staffmod.chatfilter;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/** Applies one rule's matching mode and returns the first matching character range. */
public final class ChatFilterRuleMatcher {
    public ChatFilterMatch find(ChatFilterRule rule, String text) {
        if (rule == null || text == null) return null;
        String patternText = rule.getPattern();
        String candidate = text;
        if (!rule.isCaseSensitive() && rule.getMatchMode() != ChatFilterMatchMode.REGEX) {
            patternText = patternText.toLowerCase(Locale.ROOT);
            candidate = candidate.toLowerCase(Locale.ROOT);
        }

        switch (rule.getMatchMode()) {
            case EXACT:
                return candidate.equals(patternText)
                        ? new ChatFilterMatch(rule, 0, text.length()) : null;
            case PREFIX:
                return candidate.startsWith(patternText)
                        ? new ChatFilterMatch(rule, 0, patternText.length()) : null;
            case SUFFIX:
                return candidate.endsWith(patternText)
                        ? new ChatFilterMatch(rule, text.length() - patternText.length(), text.length()) : null;
            case CONTAINS:
                int index = candidate.indexOf(patternText);
                return index < 0 ? null : new ChatFilterMatch(rule, index, index + patternText.length());
            case REGEX:
                try {
                    int flags = rule.isCaseSensitive() ? 0 : Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE;
                    Matcher matcher = Pattern.compile(rule.getPattern(), flags).matcher(text);
                    return matcher.find() ? new ChatFilterMatch(rule, matcher.start(), matcher.end()) : null;
                } catch (PatternSyntaxException exception) {
                    return null;
                }
            default:
                return null;
        }
    }
}
