package com.alpharip.staffmod.chatmanager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** Searches retained manager events with optional module, action and time filters. */
public final class ChatManagerEventSearchService {
    public List<ChatManagerEvent> search(List<ChatManagerEvent> source, ChatManagerEventQuery query) {
        if (source == null || query == null) throw new IllegalArgumentException("Source and query are required.");
        List<ChatManagerEvent> matches = new ArrayList<ChatManagerEvent>();
        for (ChatManagerEvent event : source) {
            if (!query.getModuleId().isEmpty() && !query.getModuleId().equalsIgnoreCase(event.getModuleId())) continue;
            if (query.getAction() != null && query.getAction() != event.getAction()) continue;
            if (event.getTimestamp() < query.getFromInclusive() || event.getTimestamp() > query.getToInclusive()) continue;
            matches.add(event);
        }
        Collections.sort(matches, new Comparator<ChatManagerEvent>() {
            @Override public int compare(ChatManagerEvent a, ChatManagerEvent b) {
                return Long.compare(b.getTimestamp(), a.getTimestamp());
            }
        });
        return Collections.unmodifiableList(matches);
    }
}