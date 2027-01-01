package com.alpharip.staffmod.chatdetectedeventtimers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Synchronized insertion-ordered process-local rule repository. */
public final class InMemoryChatEventRuleRepository implements ChatEventRuleRepository {
    private final Map<String, ChatEventRule> rules =
            new LinkedHashMap<String, ChatEventRule>();

    public synchronized void put(ChatEventRule rule) {
        if (rule == null) throw new IllegalArgumentException("rule cannot be null");
        rules.put(rule.getId(), rule);
    }

    public synchronized ChatEventRule get(String id) {
        return id == null ? null : rules.get(id);
    }

    public synchronized boolean remove(String id) {
        return id != null && rules.remove(id) != null;
    }

    public synchronized List<ChatEventRule> snapshot() {
        return Collections.unmodifiableList(new ArrayList<ChatEventRule>(rules.values()));
    }
}
