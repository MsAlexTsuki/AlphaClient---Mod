package com.alpharip.staffmod.chatautocomplete;

/** Match metadata used to order a completion candidate. */
public final class ChatAutocompleteMatch {
    private final ChatAutocompleteRecord record;
    private final int matchIndex;
    private final int score;

    public ChatAutocompleteMatch(ChatAutocompleteRecord record, int matchIndex,
                                 int score) {
        if (record == null || matchIndex < 0 || score < 0) {
            throw new IllegalArgumentException("Invalid match.");
        }
        this.record = record;
        this.matchIndex = matchIndex;
        this.score = score;
    }

    public ChatAutocompleteRecord getRecord() { return record; }
    public int getMatchIndex() { return matchIndex; }
    public int getScore() { return score; }
}
