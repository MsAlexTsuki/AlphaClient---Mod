package com.alpharip.staffmod.chatmentionalerts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Synchronized insertion-ordered rule repository. */
public final class InMemoryMentionRuleRepository implements MentionRuleRepository {
    private final Map<String, MentionRule> rules = new LinkedHashMap<String, MentionRule>();
    @Override public synchronized boolean save(MentionRule rule) {
        if (rule == null) return false;
        rules.put(rule.getId(), rule);
        return true;
    }
    @Override public synchronized boolean remove(String id) { return id != null && rules.remove(id) != null; }
    @Override public synchronized MentionRule find(String id) { return rules.get(id); }
    @Override public synchronized List<MentionRule> list() {
        return Collections.unmodifiableList(new ArrayList<MentionRule>(rules.values()));
    }
    @Override public synchronized void clear() { rules.clear(); }
}