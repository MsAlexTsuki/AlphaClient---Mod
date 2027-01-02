package com.alpharip.staffmod.chatkeywordalerts;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/** Applies one keyword rule and returns its first match in the original message. */
public final class ChatKeywordMatcher {
    public ChatKeywordMatch find(ChatKeywordRule rule, String message) {
        if (rule == null || message == null || !rule.isEnabled()) return null;
        String keyword = rule.getKeyword();
        String candidate = rule.isCaseSensitive() ? message : message.toLowerCase(java.util.Locale.ROOT);
        String expected = rule.isCaseSensitive() ? keyword : keyword.toLowerCase(java.util.Locale.ROOT);

        switch (rule.getMatchMode()) {
            case EXACT:
                return candidate.equals(expected)
                        ? new ChatKeywordMatch(rule, 0, message.length()) : null;
            case PREFIX:
                return candidate.startsWith(expected)
                        ? new ChatKeywordMatch(rule, 0, keyword.length()) : null;
            case SUFFIX:
                int start = candidate.length() - expected.length();
                return start >= 0 && candidate.endsWith(expected)
                        ? new ChatKeywordMatch(rule, start, message.length()) : null;
            case CONTAINS:
                int index = candidate.indexOf(expected);
                return index < 0 ? null : new ChatKeywordMatch(rule, index, index + keyword.length());
            case REGEX:
                try {
                    int flags = rule.isCaseSensitive() ? 0
                            : Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE;
                    Matcher matcher = Pattern.compile(keyword, flags).matcher(message);
                    return matcher.find()
                            ? new ChatKeywordMatch(rule, matcher.start(), matcher.end()) : null;
                } catch (PatternSyntaxException exception) {
                    return null;
                }
            default:
                return null;
        }
    }
}