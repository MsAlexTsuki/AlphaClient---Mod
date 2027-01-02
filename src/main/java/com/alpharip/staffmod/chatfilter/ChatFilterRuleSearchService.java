package com.alpharip.staffmod.chatfilter;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Searches a rule snapshot without changing stored rules or their order. */
public final class ChatFilterRuleSearchService {
    public List<ChatFilterRule> search(List<ChatFilterRule> rules, ChatFilterRuleSearchQuery query) {
        List<ChatFilterRule> result = new ArrayList<ChatFilterRule>();
        if (rules == null || query == null) return result;
        String needle = query.getText();
        if (!query.isCaseSensitive()) needle = needle.toLowerCase(Locale.ROOT);
        for (ChatFilterRule rule : rules) {
            if (rule == null) continue;
            String haystack = rule.getId() + " " + rule.getPattern() + " " + rule.getGroupId();
            if (!query.isCaseSensitive()) haystack = haystack.toLowerCase(Locale.ROOT);
            if (needle.isEmpty() || haystack.contains(needle)) {
                result.add(rule);
                if (result.size() >= query.getMaximumResults()) break;
            }
        }
        return result;
    }
}
