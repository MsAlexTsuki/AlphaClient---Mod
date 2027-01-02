package com.alpharip.staffmod.chathistorysearch;
/** Immutable field-scoped query term. */
public final class ChatSearchTerm  {
    private final String value;
    private final ChatSearchField field;
    private final ChatSearchMode mode;
    private final ChatSearchJoin join;
    private final boolean negated,caseSensitive;
    public ChatSearchTerm(String value,ChatSearchField field,ChatSearchMode mode,ChatSearchJoin join,boolean negated,boolean caseSensitive) {
        if(value==null||value.isEmpty()||field==null||mode==null||join==null)throw new IllegalArgumentException("Invalid term.");
        this.value=value;
        this.field=field;
        this.mode=mode;
        this.join=join;
        this.negated=negated;
        this.caseSensitive=caseSensitive;
    }
    public String getValue() {
        return value;
    }
    public ChatSearchField getField() {
        return field;
    }
    public ChatSearchMode getMode() {
        return mode;
    }
    public ChatSearchJoin getJoin() {
        return join;
    }
    public boolean isNegated() {
        return negated;
    }
    public boolean isCaseSensitive() {
        return caseSensitive;
    }
}
