package com.alpharip.staffmod.chathistorysearch;
import java.util.*;
/** Immutable query terms and transcript filters. */
public final class ChatSearchQuery  {
    private final List<ChatSearchTerm> terms;
    private final long from,to;
    private final boolean pinnedOnly;
    private final int limit;
    public ChatSearchQuery(List<ChatSearchTerm> terms,long from,long to,boolean pinnedOnly,int limit) {
        if(terms==null||from<0||to<from||limit<1)throw new IllegalArgumentException("Invalid query bounds.");
        this.terms=Collections.unmodifiableList(new ArrayList<ChatSearchTerm>(terms));
        this.from=from;
        this.to=to;
        this.pinnedOnly=pinnedOnly;
        this.limit=limit;
    }
    public List<ChatSearchTerm> getTerms() {
        return terms;
    }
    public long getFrom() {
        return from;
    }
    public long getTo() {
        return to;
    }
    public boolean isPinnedOnly() {
        return pinnedOnly;
    }
    public int getLimit() {
        return limit;
    }
    public boolean isEmpty() {
        return terms.isEmpty();
    }
}
