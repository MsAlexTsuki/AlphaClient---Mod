package com.alpharip.staffmod.chathistorysearch;
/** Immutable named search expression. */
public final class ChatSavedSearch  {
    private final String id,name,query;
    private final long updated;
    public ChatSavedSearch(String i,String n,String q,long u) {
        if(i==null||i.trim().isEmpty()||n==null||n.trim().isEmpty()||q==null||q.trim().isEmpty()||u<0)throw new IllegalArgumentException();
        id=i;
        name=n;
        query=q;
        updated=u;
    }
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getQuery() {
        return query;
    }
    public long getUpdated() {
        return updated;
    }
}
