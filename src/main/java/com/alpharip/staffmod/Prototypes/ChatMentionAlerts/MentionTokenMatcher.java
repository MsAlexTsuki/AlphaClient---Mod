package com.alpharip.staffmod.chatmentionalerts;

/** Finds rule tokens while preserving offsets into the original message. */
public final class MentionTokenMatcher {
    public MentionMatch find(MentionDetectionRequest request, MentionRule rule) {
        String text = request.getText();
        String token = rule.getToken();
        String haystack = rule.isCaseSensitive() ? text : text.toLowerCase(java.util.Locale.ROOT);
        String needle = rule.isCaseSensitive() ? token : token.toLowerCase(java.util.Locale.ROOT);
        int from = 0;
        while (from <= haystack.length() - needle.length()) {
            int index = haystack.indexOf(needle, from);
            if (index < 0) return null;
            int end = index + needle.length();
            if (matchesMode(haystack, needle, index, end, rule.getMode())) {
                return new MentionMatch(rule.getId(), text.substring(index, end), index, end,
                        rule.getAlertType(), rule.getPriority());
            }
            from = index + 1;
        }
        return null;
    }

    private boolean matchesMode(String text, String token, int start, int end, MentionMatchMode mode) {
        if (mode == MentionMatchMode.CONTAINS) return true;
        boolean leftBoundary = start == 0 || !isTokenCharacter(text.charAt(start - 1));
        boolean rightBoundary = end == text.length() || !isTokenCharacter(text.charAt(end));
        if (mode == MentionMatchMode.EXACT_TOKEN) return leftBoundary && rightBoundary;
        return leftBoundary;
    }

    private boolean isTokenCharacter(char value) {
        return Character.isLetterOrDigit(value) || value == '_' || value == '-';
    }
}