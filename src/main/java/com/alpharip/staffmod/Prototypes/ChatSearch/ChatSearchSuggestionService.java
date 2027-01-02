package com.alpharip.staffmod.chatsearch;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public final class ChatSearchSuggestionService {
    public List<String> suggest(List<ChatSearchEntry> entries, String prefix, int limit) {
        if (entries == null || prefix == null || limit < 1) throw new IllegalArgumentException("invalid suggestion request");
        String normalized = prefix.toLowerCase(Locale.ROOT);
        Set<String> values = new LinkedHashSet<String>();
        for (ChatSearchEntry entry : entries) {
            if (entry.getSender().toLowerCase(Locale.ROOT).startsWith(normalized)) values.add("sender:" + entry.getSender());
            if (entry.getChannel().toLowerCase(Locale.ROOT).startsWith(normalized)) values.add("channel:" + entry.getChannel());
            if (values.size() >= limit) break;
        }
        List<String> result = new ArrayList<String>(values);
        return Collections.unmodifiableList(result);
    }
}