package com.alpharip.staffmod.chathistorysearch;
import java.util.*;
/** Immutable hit with relevance and highlight offsets. */
public final class ChatSearchMatch  {
    private final ChatSearchEntry entry;
    private final int score;
    private final List<ChatSearchHighlight> highlights;
    public ChatSearchMatch(ChatSearchEntry e,int s,List<ChatSearchHighlight> h) {
        if(e==null||h==null)throw new IllegalArgumentException();
        entry=e;
        score=s;
        highlights=Collections.unmodifiableList(new ArrayList<ChatSearchHighlight>(h));
    }
    public ChatSearchEntry getEntry() {
        return entry;
    }
    public int getScore() {
        return score;
    }
    public List<ChatSearchHighlight> getHighlights() {
        return highlights;
    }
}
