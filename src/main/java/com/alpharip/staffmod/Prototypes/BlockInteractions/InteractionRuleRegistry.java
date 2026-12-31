package com.alpharip.staffmod.prototypes.blockinteractions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Thread-safe rule registry with deterministic priority ordering. */
public final class InteractionRuleRegistry {
    private final Map<String, InteractionRule> rules =
            new LinkedHashMap<String, InteractionRule>();
    private final InteractionRuleValidator validator = new InteractionRuleValidator();

    public synchronized InteractionRuleValidation register(InteractionRule rule) {
        InteractionRuleValidation validation = validator.validate(rule);
        if (!validation.isValid()) {
            return validation;
        }
        if (rules.containsKey(rule.getId())) {
            return new InteractionRuleValidation(
                    Collections.singletonList("Duplicate rule ID: " + rule.getId()));
        }

        rules.put(rule.getId(), rule);
        return validation;
    }

    public synchronized boolean remove(String id) {
        return id != null && rules.remove(id) != null;
    }

    public synchronized List<InteractionRule> ordered() {
        List<InteractionRule> result = new ArrayList<InteractionRule>(rules.values());
        Collections.sort(result, new Comparator<InteractionRule>() {
            @Override
            public int compare(InteractionRule first, InteractionRule second) {
                int priorityOrder = Integer.compare(second.getPriority(), first.getPriority());
                if (priorityOrder != 0) {
                    return priorityOrder;
                }
                return first.getId().compareTo(second.getId());
            }
        });
        return Collections.unmodifiableList(result);
    }

    public synchronized InteractionRuleValidation replaceAll(List<InteractionRule> replacements) {
        if (replacements == null) {
            return new InteractionRuleValidation(
                    Collections.singletonList("Rule collection is required."));
        }

        Map<String, InteractionRule> candidate =
                new LinkedHashMap<String, InteractionRule>();
        List<String> errors = new ArrayList<String>();

        for (InteractionRule rule : replacements) {
            InteractionRuleValidation validation = validator.validate(rule);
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
            return new InteractionRuleValidation(errors);
        }

        rules.clear();
        rules.putAll(candidate);
        return new InteractionRuleValidation(Collections.<String>emptyList());
    }

    public synchronized void clear() {
        rules.clear();
    }
}
