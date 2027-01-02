package com.alpharip.staffmod.chathistorysearch;
import java.util.*;
/** Immutable search response. */
public final class ChatSearchResult  {
    private final ChatSearchStatus status;
    private final String message;
    private final List<ChatSearchMatch> matches;
    private final int total;
    public ChatSearchResult(ChatSearchStatus s,String m,List<ChatSearchMatch> v,int t) {
        status=s;
        message=m;
        matches=Collections.unmodifiableList(new ArrayList<ChatSearchMatch>(v));
        total=t;
    }
    public ChatSearchStatus getStatus() {
        return status;
    }
    public String getMessage() {
        return message;
    }
    public List<ChatSearchMatch> getMatches() {
        return matches;
    }
    public int getTotal() {
        return total;
    }
    public boolean isSuccessful() {
        return status==ChatSearchStatus.SUCCESS;
    }
}
