package com.alpharip.staffmod.chathistorysearch;
import java.util.*;
/** Match with immutable transcript context on either side. */
public final class ChatSearchContext  {
    private final ChatSearchMatch match;
    private final List<ChatSearchEntry> before,after;
    public ChatSearchContext(ChatSearchMatch m,List<ChatSearchEntry> b,List<ChatSearchEntry> a) {
        match=m;
        before=Collections.unmodifiableList(new ArrayList<ChatSearchEntry>(b));
        after=Collections.unmodifiableList(new ArrayList<ChatSearchEntry>(a));
    }
    public ChatSearchMatch getMatch() {
        return match;
    }
    public List<ChatSearchEntry> getBefore() {
        return before;
    }
    public List<ChatSearchEntry> getAfter() {
        return after;
    }
}
