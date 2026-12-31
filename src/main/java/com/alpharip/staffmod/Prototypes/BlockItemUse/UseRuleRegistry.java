package com.alpharip.staffmod.prototypes.blockitemuse;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Thread-safe rule registry with atomic bulk replacement and deterministic ordering. */
public final class UseRuleRegistry {
    private final Map<String, UseRule> rules = new LinkedHashMap<String, UseRule>();
    private final UseRuleValidator validator = new UseRuleValidator();

    public synchronized UseRuleValidation register(UseRule rule) {
        UseRuleValidation validation = validator.validate(rule);
        if (!validation.isValid()) return validation;
        if (rules.containsKey(rule.getId())) return error("Duplicate rule ID: " + rule.getId());
        rules.put(rule.getId(), rule);
        return validation;
    }

    public synchronized boolean replace(UseRule rule) {
        UseRuleValidation validation = validator.validate(rule);
        if (!validation.isValid() || !rules.containsKey(rule.getId())) return false;
        rules.put(rule.getId(), rule);
        return true;
    }

    public synchronized boolean remove(String id) {
        return id != null && rules.remove(id) != null;
    }

    public synchronized List<UseRule> ordered() {
        List<UseRule> result = new ArrayList<UseRule>(rules.values());
        Collections.sort(result, new Comparator<UseRule>() {
            @Override
            public int compare(UseRule left, UseRule right) {
                int priority = Integer.compare(right.getPriority(), left.getPriority());
                return priority != 0 ? priority : left.getId().compareTo(right.getId());
            }
        });
        return Collections.unmodifiableList(result);
    }

    public synchronized UseRuleValidation replaceAll(List<UseRule> replacements) {
        if (replacements == null) return error("Replacement rule list is required.");
        Map<String, UseRule> candidate = new LinkedHashMap<String, UseRule>();
        for (UseRule rule : replacements) {
            UseRuleValidation validation = validator.validate(rule);
            if (!validation.isValid()) return validation;
            if (candidate.containsKey(rule.getId())) return error("Duplicate rule ID: " + rule.getId());
            candidate.put(rule.getId(), rule);
        }
        rules.clear();
        rules.putAll(candidate);
        return new UseRuleValidation(Collections.<String>emptyList());
    }

    public synchronized int size() { return rules.size(); }

    private UseRuleValidation error(String message) {
        return new UseRuleValidation(Collections.singletonList(message));
    }
}
