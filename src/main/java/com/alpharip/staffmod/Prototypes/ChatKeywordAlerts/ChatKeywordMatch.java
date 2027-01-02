package com.alpharip.staffmod.chatkeywordalerts;

/** Immutable match range referring to the original message text. */
public final class ChatKeywordMatch {
    private final ChatKeywordRule rule;
    private final int start;
    private final int end;

    public ChatKeywordMatch(ChatKeywordRule rule, int start, int end) {
        if (rule == null || start < 0 || end < start) {
            throw new IllegalArgumentException("A rule and valid match range are required.");
        }
        this.rule = rule;
        this.start = start;
        this.end = end;
    }

    public ChatKeywordRule getRule() { return rule; }
    public int getStart() { return start; }
    public int getEnd() { return end; }
}