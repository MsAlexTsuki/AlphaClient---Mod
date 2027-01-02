package com.alpharip.staffmod.chatsearch;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ChatSearchResult {
    private final ChatSearchStatus status;
    private final List<ChatSearchMatch> matches;
    private final int totalMatches;
    private final String message;

    public ChatSearchResult(ChatSearchStatus status, List<ChatSearchMatch> matches,
                            int totalMatches, String message) {
        this.status = status;
        this.matches = Collections.unmodifiableList(new ArrayList<ChatSearchMatch>(matches));
        this.totalMatches = totalMatches;
        this.message = message == null ? "" : message;
    }

    public ChatSearchStatus getStatus() { return status; }
    public List<ChatSearchMatch> getMatches() { return matches; }
    public int getTotalMatches() { return totalMatches; }
    public String getMessage() { return message; }
    public boolean hasMatches() { return !matches.isEmpty(); }
}