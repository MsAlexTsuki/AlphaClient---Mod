package com.alpharip.staffmod.chatfilter;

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
            switch (rule.getMatchMode()) {
                case EXACT:
                    return text.equalsIgnoreCase(patternText)
                            ? new ChatFilterMatch(rule, 0, text.length()) : null;
                case PREFIX:
                    return text.regionMatches(true, 0, patternText, 0, patternText.length())
                            ? new ChatFilterMatch(rule, 0, patternText.length()) : null;
                case SUFFIX:
                    int suffixStart = text.length() - patternText.length();
                    return suffixStart >= 0 && text.regionMatches(true, suffixStart,
                            patternText, 0, patternText.length())
                            ? new ChatFilterMatch(rule, suffixStart, text.length()) : null;
                case CONTAINS:
                    for (int i = 0; i <= text.length() - patternText.length(); i++) {
                        if (text.regionMatches(true, i, patternText, 0, patternText.length())) {
                            return new ChatFilterMatch(rule, i, i + patternText.length());
                        }
                    }
                    return null;
                default:
                    return null;
            }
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
