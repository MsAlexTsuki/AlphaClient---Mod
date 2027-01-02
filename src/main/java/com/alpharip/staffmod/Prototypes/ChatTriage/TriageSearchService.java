package com.alpharip.staffmod.chattriage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/** Searches a supplied message collection without changing stored messages. */
public final class TriageSearchService {
    public List<TriageSearchMatch> search(
            List<TriageMessage> messages,
            TriageSearchQuery query) {
        if (messages == null || query == null) {
            return Collections.emptyList();
        }

        List<TriageSearchMatch> matches = new ArrayList<TriageSearchMatch>();
        String needle = query.getText().toLowerCase(Locale.ROOT);
        String senderFilter = query.getSender().toLowerCase(Locale.ROOT);

        for (TriageMessage message : messages) {
            if (query.getLane() != null && message.getLane() != query.getLane()) {
                continue;
            }
            if (message.getTimestamp() < query.getFrom()
                    || message.getTimestamp() > query.getTo()) {
                continue;
            }
            if (!senderFilter.isEmpty()
                    && !message.getSender().toLowerCase(Locale.ROOT).contains(senderFilter)) {
                continue;
            }

            String normalizedText = message.getText().toLowerCase(Locale.ROOT);
            int start = needle.isEmpty() ? 0 : normalizedText.indexOf(needle);
            if (start >= 0) {
                matches.add(new TriageSearchMatch(
                        message, start, start + needle.length()));
            }
        }

        Collections.sort(matches, new Comparator<TriageSearchMatch>() {
            @Override
            public int compare(TriageSearchMatch first, TriageSearchMatch second) {
                return Long.compare(
                        second.getMessage().getTimestamp(),
                        first.getMessage().getTimestamp());
            }
        });

        if (matches.size() > query.getLimit()) {
            matches = new ArrayList<TriageSearchMatch>(
                    matches.subList(0, query.getLimit()));
        }

        return Collections.unmodifiableList(matches);
    }
}