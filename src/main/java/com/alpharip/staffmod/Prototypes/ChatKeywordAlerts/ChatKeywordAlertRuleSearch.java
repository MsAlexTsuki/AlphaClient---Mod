package com.alpharip.staffmod.chatkeywordalerts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/** Searches rule identifiers and keyword text using a bounded substring query. */
public final class ChatKeywordAlertRuleSearch {
    public List<ChatKeywordRule> search(List<ChatKeywordRule> rules, String query) {
        if (rules == null) return Collections.emptyList();
        String needle = query == null ? "" : query.toLowerCase(Locale.ROOT);
        List<ChatKeywordRule> matches = new ArrayList<ChatKeywordRule>();
        for (ChatKeywordRule rule : rules) {
            if (rule != null && (needle.isEmpty()
                    || rule.getId().toLowerCase(Locale.ROOT).contains(needle)
                    || rule.getKeyword().toLowerCase(Locale.ROOT).contains(needle))) {
                matches.add(rule);
            }
        }
        return Collections.unmodifiableList(matches);
    }
}