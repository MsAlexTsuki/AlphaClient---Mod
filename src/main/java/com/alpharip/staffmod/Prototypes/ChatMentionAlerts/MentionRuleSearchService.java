package com.alpharip.staffmod.chatmentionalerts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Searches configured mention rules by ID, token and owner label. */
public final class MentionRuleSearchService {
    public List<MentionRule> search(List<MentionRule> rules, String query) {
        if (rules == null) throw new IllegalArgumentException("Rules are required.");
        String needle = query == null ? "" : query.toLowerCase(java.util.Locale.ROOT);
        List<MentionRule> matches = new ArrayList<MentionRule>();
        for (MentionRule rule : rules) {
            if (needle.isEmpty() || rule.getId().toLowerCase(java.util.Locale.ROOT).contains(needle)
                    || rule.getToken().toLowerCase(java.util.Locale.ROOT).contains(needle)
                    || rule.getOwner().toLowerCase(java.util.Locale.ROOT).contains(needle)) matches.add(rule);
        }
        return Collections.unmodifiableList(matches);
    }
}