package com.alpharip.staffmod.chattriage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** Searches supplied messages without changing storage or original text offsets. */
public final class TriageSearchService {
    public List<TriageSearchMatch> search(
            List<TriageMessage> messages,
            TriageSearchQuery query) {
        if (messages == null || query == null) {
            return Collections.emptyList();
        }

        List<TriageSearchMatch> matches = new ArrayList<TriageSearchMatch>();
        String needle = query.getText();
        String senderFilter = query.getSender();

        for (TriageMessage message : messages) {
            if (message == null) {
                continue;
            }
            if (query.getLane() != null && message.getLane() != query.getLane()) {
                continue;
            }
            if (message.getTimestamp() < query.getFrom()
                    || message.getTimestamp() > query.getTo()) {
                continue;
            }
            if (!senderFilter.isEmpty()
                    && indexOfIgnoreCase(message.getSender(), senderFilter) < 0) {
                continue;
            }

            int start = needle.isEmpty()
                    ? 0
                    : indexOfIgnoreCase(message.getText(), needle);
            if (start >= 0) {
                matches.add(new TriageSearchMatch(
                        message, start, start + needle.length()));
            }
        }

        Collections.sort(matches, new Comparator<TriageSearchMatch>() {
            @Override
            public int compare(TriageSearchMatch first, TriageSearchMatch second) {
                int timestampOrder = Long.compare(
                        second.getMessage().getTimestamp(),
                        first.getMessage().getTimestamp());
                if (timestampOrder != 0) {
                    return timestampOrder;
                }
                return first.getMessage().getId().compareTo(second.getMessage().getId());
            }
        });

        if (matches.size() > query.getLimit()) {
            matches = new ArrayList<TriageSearchMatch>(
                    matches.subList(0, query.getLimit()));
        }

        return Collections.unmodifiableList(matches);
    }

    private int indexOfIgnoreCase(String text, String needle) {
        if (needle.isEmpty()) {
            return 0;
        }

        int lastStart = text.length() - needle.length();
        for (int index = 0; index <= lastStart; index++) {
            if (text.regionMatches(true, index, needle, 0, needle.length())) {
                return index;
            }
        }

        return -1;
    }
}