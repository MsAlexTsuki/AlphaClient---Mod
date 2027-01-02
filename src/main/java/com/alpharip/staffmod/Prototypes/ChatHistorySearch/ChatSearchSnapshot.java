package com.alpharip.staffmod.chathistorysearch;
import java.util.*;
/** Immutable settings and saved-query snapshot. */
public final class ChatSearchSnapshot  {
    private final ChatSearchSettings settings;
    private final List<ChatSavedSearch> saved;
    public ChatSearchSnapshot(ChatSearchSettings s,List<ChatSavedSearch> v) {
        settings=s;
        saved=Collections.unmodifiableList(new ArrayList<ChatSavedSearch>(v));
    }
    public ChatSearchSettings getSettings() {
        return settings;
    }
    public List<ChatSavedSearch> getSaved() {
        return saved;
    }
}
