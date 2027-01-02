package com.alpharip.staffmod.chatsearch;

public final class ChatSearchTerm {
    private final ChatSearchField field;
    private final String value;
    private final ChatSearchMatchMode mode;
    private final boolean negated;
    private final boolean caseSensitive;

    public ChatSearchTerm(ChatSearchField field, String value, ChatSearchMatchMode mode,
                          boolean negated, boolean caseSensitive) {
        if (field == null || mode == null) throw new IllegalArgumentException("field and mode are required");
        if (value == null || value.trim().isEmpty()) throw new IllegalArgumentException("term is empty");
        this.field = field;
        this.value = value;
        this.mode = mode;
        this.negated = negated;
        this.caseSensitive = caseSensitive;
    }

    public ChatSearchField getField() { return field; }
    public String getValue() { return value; }
    public ChatSearchMatchMode getMode() { return mode; }
    public boolean isNegated() { return negated; }
    public boolean isCaseSensitive() { return caseSensitive; }
}