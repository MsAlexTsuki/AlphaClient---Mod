package com.alpharip.staffmod.chatsearch;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ChatSearchSnapshot {
    private final ChatSearchSettings settings;
    private final int indexedEntries;
    private final List<String> recentQueries;

    public ChatSearchSnapshot(ChatSearchSettings settings, int indexedEntries, List<String> recentQueries) {
        this.settings = settings;
        this.indexedEntries = indexedEntries;
        this.recentQueries = Collections.unmodifiableList(new ArrayList<String>(recentQueries));
    }

    public ChatSearchSettings getSettings() { return settings; }
    public int getIndexedEntries() { return indexedEntries; }
    public List<String> getRecentQueries() { return recentQueries; }
}