package com.alpharip.staffmod.chatsearch;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ChatSearchMatch {
    private final ChatSearchEntry entry;
    private final int score;
    private final List<ChatSearchHighlight> highlights;

    public ChatSearchMatch(ChatSearchEntry entry, int score, List<ChatSearchHighlight> highlights) {
        if (entry == null) throw new IllegalArgumentException("entry is required");
        this.entry = entry;
        this.score = score;
        this.highlights = Collections.unmodifiableList(new ArrayList<ChatSearchHighlight>(highlights));
    }

    public ChatSearchEntry getEntry() { return entry; }
    public int getScore() { return score; }
    public List<ChatSearchHighlight> getHighlights() { return highlights; }
}