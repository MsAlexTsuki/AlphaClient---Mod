package com.alpharip.staffmod.chathistorysearch;
import java.util.*;
/** Immutable page slice and result-count metadata. */
public final class ChatSearchPage  {
    private final List<ChatSearchMatch> matches;
    private final int page,size,total,pages;
    public ChatSearchPage(List<ChatSearchMatch> m,int p,int s,int t) {
        matches=Collections.unmodifiableList(new ArrayList<ChatSearchMatch>(m));
        page=p;
        size=s;
        total=t;
        pages=t==0?0:(t+s-1)/s;
    }
    public List<ChatSearchMatch> getMatches() {
        return matches;
    }
    public int getPage() {
        return page;
    }
    public int getSize() {
        return size;
    }
    public int getTotal() {
        return total;
    }
    public int getPages() {
        return pages;
    }
}
