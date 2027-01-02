package com.alpharip.staffmod.chatmentionalerts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** Searches mention history by token, sender, rule, alert type and inclusive time range. */
public final class MentionAlertSearchService {
    public List<MentionAlert> search(List<MentionAlert> source, MentionAlertSearchQuery query) {
        if (source == null || query == null) throw new IllegalArgumentException("Source and query are required.");
        List<MentionAlert> matches = new ArrayList<MentionAlert>();
        for (MentionAlert alert : source) {
            if (!query.getText().isEmpty() && !alert.getToken().toLowerCase(java.util.Locale.ROOT).contains(query.getText())) continue;
            if (!query.getSender().isEmpty() && !alert.getSender().toLowerCase(java.util.Locale.ROOT).contains(query.getSender())) continue;
            if (!query.getRuleId().isEmpty() && !alert.getRuleId().toLowerCase(java.util.Locale.ROOT).contains(query.getRuleId())) continue;
            if (query.getType() != null && query.getType() != alert.getType()) continue;
            if (alert.getTimestamp() < query.getFromInclusive() || alert.getTimestamp() > query.getToInclusive()) continue;
            matches.add(alert);
        }
        Collections.sort(matches, new Comparator<MentionAlert>() {
            @Override public int compare(MentionAlert a, MentionAlert b) {
                return Long.compare(b.getTimestamp(), a.getTimestamp());
            }
        });
        return Collections.unmodifiableList(matches);
    }
}