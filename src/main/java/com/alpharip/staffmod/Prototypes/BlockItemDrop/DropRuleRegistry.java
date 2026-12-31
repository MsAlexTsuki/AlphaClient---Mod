package com.alpharip.staffmod.prototypes.blockitemdrop;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Thread-safe rule registry with deterministic priority ordering and atomic replacement. */
public final class DropRuleRegistry {
    private final Map<String, DropRule> rules = new LinkedHashMap<String, DropRule>();
    private final DropRuleValidator validator = new DropRuleValidator();

    public synchronized DropRuleValidation register(DropRule rule) {
        DropRuleValidation validation = validator.validate(rule);
        if (!validation.isValid()) {
            return validation;
        }
        if (rules.containsKey(rule.getId())) {
            return new DropRuleValidation(
                    Collections.singletonList("Duplicate rule ID: " + rule.getId()));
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
                return priorityOrder != 0
                        ? priorityOrder
                        : first.getId().compareTo(second.getId());
            }
        });
        return Collections.unmodifiableList(result);
    }

    /** Replaces all rules only when every candidate is valid and uniquely identified. */
    public synchronized DropRuleValidation replaceAll(List<DropRule> replacements) {
        if (replacements == null) {
            return new DropRuleValidation(
                    Collections.singletonList("Rule collection is required."));
        }

        Map<String, DropRule> candidate = new LinkedHashMap<String, DropRule>();
        List<String> errors = new ArrayList<String>();

        for (DropRule rule : replacements) {
            DropRuleValidation validation = validator.validate(rule);
            errors.addAll(validation.getErrors());
            if (rule != null && rule.getId() != null && !rule.getId().trim().isEmpty()) {
                if (candidate.containsKey(rule.getId())) {
                    errors.add("Duplicate rule ID: " + rule.getId());
                } else {
                    candidate.put(rule.getId(), rule);
                }
            }
        }

        if (!errors.isEmpty()) {
            return new DropRuleValidation(errors);
        }

        rules.clear();
        rules.putAll(candidate);
        return new DropRuleValidation(Collections.<String>emptyList());
    }

    public synchronized void clear() {
        rules.clear();
    }
}
