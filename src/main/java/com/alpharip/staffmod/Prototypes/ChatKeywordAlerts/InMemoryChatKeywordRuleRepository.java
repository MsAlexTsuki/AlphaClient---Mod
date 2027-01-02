package com.alpharip.staffmod.chatkeywordalerts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Synchronized insertion-ordered process-local rule repository. */
public final class InMemoryChatKeywordRuleRepository implements ChatKeywordRuleRepository {
    private final Map<String, ChatKeywordRule> rules = new LinkedHashMap<String, ChatKeywordRule>();

    @Override
    public synchronized boolean save(ChatKeywordRule rule) {
        if (rule == null) return false;
        rules.put(rule.getId(), rule);
        return true;
    }

    @Override
    public synchronized ChatKeywordRule find(String id) {
        return id == null ? null : rules.get(id);
    }

    @Override
    public synchronized boolean remove(String id) {
        return id != null && rules.remove(id) != null;
    }

    @Override
    public synchronized List<ChatKeywordRule> snapshot() {
        return Collections.unmodifiableList(new ArrayList<ChatKeywordRule>(rules.values()));
    }

    @Override
    public synchronized void clear() {
        rules.clear();
    }
}