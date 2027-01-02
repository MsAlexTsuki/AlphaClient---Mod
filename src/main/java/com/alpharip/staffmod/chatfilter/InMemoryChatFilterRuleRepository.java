package com.alpharip.staffmod.chatfilter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Synchronized insertion-ordered process-local rule repository. */
public final class InMemoryChatFilterRuleRepository implements ChatFilterRuleRepository {
    private final Map<String, ChatFilterRule> rules = new LinkedHashMap<String, ChatFilterRule>();

    public synchronized boolean addOrReplace(ChatFilterRule rule) {
        if (rule == null) return false;
        rules.put(rule.getId(), rule);
        return true;
    }

    public synchronized ChatFilterRule find(String id) {
        return id == null ? null : rules.get(id);
    }

    public synchronized boolean remove(String id) {
        return id != null && rules.remove(id) != null;
    }

    public synchronized List<ChatFilterRule> snapshot() {
        return Collections.unmodifiableList(new ArrayList<ChatFilterRule>(rules.values()));
    }

    public synchronized int size() { return rules.size(); }
    public synchronized void clear() { rules.clear(); }
}
