package com.alpharip.staffmod.chatautocomplete;

/** Immutable suggestion exposed to a future chat UI. */
public final class ChatAutocompleteSuggestion {
    private final String recordId;
    private final String value;
    private final int matchIndex;
    private final int score;

    public ChatAutocompleteSuggestion(ChatAutocompleteMatch match) {
        if (match == null) {
            throw new IllegalArgumentException("Match must not be null.");
        }
        this.recordId = match.getRecord().getId();
        this.value = match.getRecord().getValue();
        this.matchIndex = match.getMatchIndex();
        this.score = match.getScore();
    }

    public String getRecordId() { return recordId; }
    public String getValue() { return value; }
    public int getMatchIndex() { return matchIndex; }
    public int getScore() { return score; }
}
