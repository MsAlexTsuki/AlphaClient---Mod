package com.alpharip.staffmod.chattabs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/** Searches one or all tab histories in global newest-first order. */
public final class ChatTabSearchService {
    private final ChatTabMessageRepository repository;

    public ChatTabSearchService(ChatTabMessageRepository repository) {
        if (repository == null) {
            throw new IllegalArgumentException("repository");
        }
        this.repository = repository;
    }

    public List<ChatTabSearchMatch> search(ChatTabSearchQuery query, List<ChatTab> tabs) {
        if (query == null || tabs == null) {
            throw new IllegalArgumentException("query and tabs are required");
        }

        List<ChatTabSearchMatch> matches = new ArrayList<ChatTabSearchMatch>();
        String needle = query.isCaseSensitive()
                ? query.getText()
                : query.getText().toLowerCase(Locale.ROOT);

        for (ChatTab tab : tabs) {
            if (query.getTabId() != null && !query.getTabId().equals(tab.getId())) {
                continue;
            }
            for (ChatTabMessage message : repository.get(tab.getId())) {
                String candidate = query.isCaseSensitive()
                        ? message.getText()
                        : message.getText().toLowerCase(Locale.ROOT);
                if (candidate.contains(needle)) {
                    matches.add(new ChatTabSearchMatch(tab.getId(), message));
                }
            }
        }

        Collections.sort(matches, new Comparator<ChatTabSearchMatch>() {
            @Override
            public int compare(ChatTabSearchMatch first, ChatTabSearchMatch second) {
                int time = Long.compare(second.getMessage().getTimestamp(),
                        first.getMessage().getTimestamp());
                if (time != 0) {
                    return time;
                }
                return Long.compare(second.getMessage().getId(), first.getMessage().getId());
            }
        });

        if (matches.size() > query.getLimit()) {
            matches = new ArrayList<ChatTabSearchMatch>(
                    matches.subList(0, query.getLimit()));
        }
        return Collections.unmodifiableList(matches);
    }
}
