package com.alpharip.staffmod.chatautocomplete;

/** Immutable matching and suggestion limits. */
public final class ChatAutocompleteSettings {
    private final int maximumSuggestions;
    private final int minimumQueryLength;
    private final boolean caseSensitive;
    private final boolean hideExactMatches;
    private final ChatAutocompleteMatchMode matchMode;

    public ChatAutocompleteSettings(int maximumSuggestions, int minimumQueryLength,
                                    boolean caseSensitive, boolean hideExactMatches,
                                    ChatAutocompleteMatchMode matchMode) {
        if (maximumSuggestions < 1 || maximumSuggestions > 100
                || minimumQueryLength < 0 || minimumQueryLength > 128
                || matchMode == null) {
            throw new IllegalArgumentException("Invalid autocomplete settings.");
        }
        this.maximumSuggestions = maximumSuggestions;
        this.minimumQueryLength = minimumQueryLength;
        this.caseSensitive = caseSensitive;
        this.hideExactMatches = hideExactMatches;
        this.matchMode = matchMode;
    }

    public static ChatAutocompleteSettings defaults() {
        return new ChatAutocompleteSettings(8, 1, false, false,
            ChatAutocompleteMatchMode.PREFIX);
    }

    public int getMaximumSuggestions() { return maximumSuggestions; }
    public int getMinimumQueryLength() { return minimumQueryLength; }
    public boolean isCaseSensitive() { return caseSensitive; }
    public boolean isHideExactMatches() { return hideExactMatches; }
    public ChatAutocompleteMatchMode getMatchMode() { return matchMode; }
}
