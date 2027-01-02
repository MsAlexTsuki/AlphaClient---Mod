package com.alpharip.staffmod.chatfilter;

/** Immutable description of the first matching rule and its text range. */
public final class ChatFilterMatch {
    private final ChatFilterRule rule;
    private final int start;
    private final int end;

    public ChatFilterMatch(ChatFilterRule rule, int start, int end) {
        if (rule == null || start < 0 || end < start) {
            throw new IllegalArgumentException("Invalid match details.");
        }
        this.rule = rule;
        this.start = start;
        this.end = end;
    }

    public ChatFilterRule getRule() { return rule; }
    public int getStart() { return start; }
    public int getEnd() { return end; }
}
