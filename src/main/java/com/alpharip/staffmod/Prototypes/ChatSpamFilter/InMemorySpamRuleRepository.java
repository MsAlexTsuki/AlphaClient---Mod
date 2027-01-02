package com.alpharip.staffmod.chatspamfilter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public final class InMemorySpamRuleRepository implements SpamRuleRepository {
    private final Map<SpamCategory, SpamRule> rules = new EnumMap<SpamCategory, SpamRule>(SpamCategory.class);

    public InMemorySpamRuleRepository() {
        for (SpamCategory category : SpamCategory.values()) {
            rules.put(category, new SpamRule(category, true, 55, 100));
        }
    }

    public synchronized void save(SpamRule rule) {
        if (rule == null) throw new IllegalArgumentException("rule is required");
        rules.put(rule.getCategory(), rule);
    }

    public synchronized SpamRule get(SpamCategory category) { return rules.get(category); }
    public synchronized boolean remove(SpamCategory category) { return rules.remove(category) != null; }
    public synchronized List<SpamRule> snapshot() {
        return Collections.unmodifiableList(new ArrayList<SpamRule>(rules.values()));
    }
}