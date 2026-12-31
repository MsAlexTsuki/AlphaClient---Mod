package com.alpharip.staffmod.prototypes.blockitemdrop;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
public final class DropRuleRegistry {
    private final Map<String, DropRule> rules = new LinkedHashMap<String, DropRule>();
    private final DropRuleValidator validator = new DropRuleValidator();
    public synchronized DropRuleValidation register(DropRule rule) {
        DropRuleValidation validation = validator.validate(rule);
        if (!validation.isValid()) {
            return validation;
        }
        if (rules.containsKey(rule.getId())) {
            return new DropRuleValidation(Collections.singletonList("Duplicate rule id"));
        }
        rules.put(rule.getId(), rule);
        return validation;
    }
    public synchronized boolean remove(String id) {
        return id != null && rules.remove(id) != null;
    }
    public synchronized List<DropRule> ordered() {
        List<DropRule> result = new ArrayList<DropRule>(rules.values());
        Collections.sort(result, new Comparator<DropRule>() {
            @Override
            public int compare(DropRule first, DropRule second) {
                int priorityOrder = Integer.compare(second.getPriority(), first.getPriority());
                if (priorityOrder != 0) {
                    return priorityOrder;
                }
                return first.getId().compareTo(second.getId());
            }
        }
        );
        return Collections.unmodifiableList(result);
    }
    /**
     * Replaces the complete registry atomically. Invalid or duplicate entries
     * are rejected instead of silently producing a partially applied profile.
     */
    public synchronized void replaceAll(List<DropRule> replacements) {
        Map<String, DropRule> validated = new LinkedHashMap<String, DropRule>();
        if (replacements != null) {
            for (DropRule rule : replacements) {
                DropRuleValidation validation = validator.validate(rule);
                if (!validation.isValid()) {
                    throw new IllegalArgumentException("Invalid drop rule: " + validation.getErrors());
                }
                if (validated.containsKey(rule.getId())) {
                    throw new IllegalArgumentException("Duplicate drop rule id: " + rule.getId());
                }
                validated.put(rule.getId(), rule);
            }
        }
        rules.clear();
        rules.putAll(validated);
    }
}
