package com.alpharip.staffmod.chatautocomplete;

import java.util.Locale;

/** Applies the configured matching mode without changing candidate text. */
public final class ChatAutocompleteMatcher {
    public ChatAutocompleteMatch match(ChatAutocompleteRecord record,
                                       ChatAutocompleteQuery query,
                                       ChatAutocompleteSettings settings) {
        if (record == null || query == null || settings == null) {
            throw new IllegalArgumentException("Match arguments must not be null.");
        }
        String candidate = record.getValue();
        String needle = query.getPrefix();
        if (needle.length() < settings.getMinimumQueryLength()) {
            return null;
        }
        if (settings.isCaseSensitive()) {
            return find(record, candidate, needle, settings);
        }
        return find(record, candidate.toLowerCase(Locale.ROOT),
            needle.toLowerCase(Locale.ROOT), settings);
    }

    private ChatAutocompleteMatch find(ChatAutocompleteRecord record,
                                       String candidate, String needle,
                                       ChatAutocompleteSettings settings) {
        if (settings.isHideExactMatches() && candidate.equals(needle)) {
            return null;
        }
        int index;
        switch (settings.getMatchMode()) {
            case CONTAINS:
                index = candidate.indexOf(needle);
                break;
            case WORD_PREFIX:
                index = findWordPrefix(candidate, needle);
                break;
            case PREFIX:
            default:
                index = candidate.startsWith(needle) ? 0 : -1;
                break;
        }
        if (index < 0) {
            return null;
        }
        int score = index == 0 ? 10000 : Math.max(0, 5000 - index * 10);
        score += Math.max(0, 1000 - candidate.length());
        return new ChatAutocompleteMatch(record, index, score);
    }

    private int findWordPrefix(String candidate, String needle) {
        if (candidate.startsWith(needle)) {
            return 0;
        }
        for (int i = 1; i < candidate.length(); i++) {
            if (Character.isWhitespace(candidate.charAt(i - 1))
                    && candidate.regionMatches(i, needle, 0, needle.length())) {
                return i;
            }
        }
        return -1;
    }
}
