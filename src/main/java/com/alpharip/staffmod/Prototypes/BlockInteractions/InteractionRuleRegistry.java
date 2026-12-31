package com.alpharip.staffmod.prototypes.blockinteractions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class InteractionRuleRegistry {
    private final Map<String, InteractionRule> rules = new LinkedHashMap<String, InteractionRule>();
    private final InteractionRuleValidator validator = new InteractionRuleValidator();

    public synchronized InteractionRuleValidation register(InteractionRule rule) {
        InteractionRuleValidation validation = validator.validate(rule);
        if (!validation.isValid()) return validation;
        if (rules.containsKey(rule.getId())) return error("Duplicate rule ID: " + rule.getId());
        rules.put(rule.getId(), rule);
        return validation;
    }

    public synchronized boolean replace(InteractionRule rule) {
        InteractionRuleValidation validation = validator.validate(rule);
        if (!validation.isValid() || !rules.containsKey(rule.getId())) return false;
        rules.put(rule.getId(), rule);
        return true;
    }

    public synchronized boolean remove(String id) {
        return id != null && rules.remove(id) != null;
    }

    public synchronized List<InteractionRule> ordered() {
        List<InteractionRule> result = new ArrayList<InteractionRule>(rules.values());
        Collections.sort(result, new Comparator<InteractionRule>() {
            @Override
            public int compare(InteractionRule left, InteractionRule right) {
                int priority = Integer.compare(right.getPriority(), left.getPriority());
                return priority != 0 ? priority : left.getId().compareTo(right.getId());
            }
        });
        return Collections.unmodifiableList(result);
    }

    public synchronized InteractionRuleValidation replaceAll(List<InteractionRule> replacements) {
        if (replacements == null) return error("Replacement rule list is required.");
        Map<String, InteractionRule> candidate = new LinkedHashMap<String, InteractionRule>();
        for (InteractionRule rule : replacements) {
            InteractionRuleValidation validation = validator.validate(rule);
            if (!validation.isValid()) return validation;
            if (candidate.containsKey(rule.getId())) return error("Duplicate rule ID: " + rule.getId());
            candidate.put(rule.getId(), rule);
        }
        rules.clear();
        rules.putAll(candidate);
        return new InteractionRuleValidation(Collections.<String>emptyList());
    }

    public synchronized int size() { return rules.size(); }

    private InteractionRuleValidation error(String message) {
        return new InteractionRuleValidation(Collections.singletonList(message));
    }
}
