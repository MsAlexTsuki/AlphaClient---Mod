package com.alpharip.staffmod.chatsearch;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ChatSearchQuery {
    private final List<ChatSearchTerm> terms;
    private final long afterInclusive;
    private final long beforeInclusive;
    private final int limit;
    private final ChatSearchSortOrder sortOrder;

    public ChatSearchQuery(List<ChatSearchTerm> terms, long afterInclusive, long beforeInclusive,
                           int limit, ChatSearchSortOrder sortOrder) {
        if (terms == null || terms.isEmpty()) throw new IllegalArgumentException("at least one term is required");
        if (afterInclusive < 0L || beforeInclusive < 0L) throw new IllegalArgumentException("timestamps must not be negative");
        if (beforeInclusive > 0L && afterInclusive > 0L && beforeInclusive < afterInclusive) {
            throw new IllegalArgumentException("before timestamp precedes after timestamp");
        }
        if (limit < 1) throw new IllegalArgumentException("limit must be positive");
        if (sortOrder == null) throw new IllegalArgumentException("sort order is required");
        this.terms = Collections.unmodifiableList(new ArrayList<ChatSearchTerm>(terms));
        this.afterInclusive = afterInclusive;
        this.beforeInclusive = beforeInclusive;
        this.limit = limit;
        this.sortOrder = sortOrder;
    }

    public List<ChatSearchTerm> getTerms() { return terms; }
    public long getAfterInclusive() { return afterInclusive; }
    public long getBeforeInclusive() { return beforeInclusive; }
    public int getLimit() { return limit; }
    public ChatSearchSortOrder getSortOrder() { return sortOrder; }
}