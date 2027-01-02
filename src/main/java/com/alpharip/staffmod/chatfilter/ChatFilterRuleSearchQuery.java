package com.alpharip.staffmod.chatfilter;

/** Search criteria for finding rules by ID, pattern or group ID. */
public final class ChatFilterRuleSearchQuery {
    private final String text;
    private final boolean caseSensitive;
    private final int maximumResults;

    public ChatFilterRuleSearchQuery(String text, boolean caseSensitive, int maximumResults) {
        if (maximumResults < 1) throw new IllegalArgumentException("Maximum results must be positive.");
        this.text = text == null ? "" : text.trim();
        this.caseSensitive = caseSensitive;
        this.maximumResults = maximumResults;
    }

    public String getText() { return text; }
    public boolean isCaseSensitive() { return caseSensitive; }
    public int getMaximumResults() { return maximumResults; }
}
