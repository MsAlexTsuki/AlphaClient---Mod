package com.alpharip.staffmod.Prototypes.BlockAttacks;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Thread-safe ordered rule registry. Higher priority rules are evaluated first. */
public final class AttackRestrictionRegistry {
    private final Map<String, AttackRestrictionRule> rules =
            new LinkedHashMap<String, AttackRestrictionRule>();
    private final AttackRuleValidator validator = new AttackRuleValidator();

    public synchronized AttackRuleValidation register(AttackRestrictionRule rule) {
        AttackRuleValidation validation = validator.validate(rule);
        if (!validation.isValid()) {
            return validation;
        }
        if (rules.containsKey(rule.getId())) {
            return new AttackRuleValidation(Collections.singletonList(
                    "Duplicate rule ID: " + rule.getId()));
        }
        rules.put(rule.getId(), rule);
        return validation;
    }

    public synchronized boolean replace(AttackRestrictionRule rule) {
        if (!validator.validate(rule).isValid() || !rules.containsKey(rule.getId())) {
            return false;
        }
        rules.put(rule.getId(), rule);
        return true;
    }

    public synchronized AttackRuleValidation replaceAll(List<AttackRestrictionRule> replacements) {
        if (replacements == null) {
            return new AttackRuleValidation(Collections.singletonList("Rule collection is required."));
        }

        Map<String, AttackRestrictionRule> candidate =
                new LinkedHashMap<String, AttackRestrictionRule>();
        List<String> errors = new ArrayList<String>();

        for (AttackRestrictionRule rule : replacements) {
            AttackRuleValidation validation = validator.validate(rule);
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
            return new AttackRuleValidation(errors);
        }

        rules.clear();
        rules.putAll(candidate);
        return new AttackRuleValidation(Collections.<String>emptyList());
    }

    public synchronized boolean remove(String id) {
        return id != null && rules.remove(id) != null;
    }

    public synchronized List<AttackRestrictionRule> ordered() {
        List<AttackRestrictionRule> result =
                new ArrayList<AttackRestrictionRule>(rules.values());
        Collections.sort(result, new Comparator<AttackRestrictionRule>() {
            @Override
            public int compare(AttackRestrictionRule first, AttackRestrictionRule second) {
                int priorityOrder = Integer.compare(second.getPriority(), first.getPriority());
                if (priorityOrder != 0) {
                    return priorityOrder;
                }
                return first.getId().compareTo(second.getId());
            }
        });
        return Collections.unmodifiableList(result);
    }

    public synchronized void clear() {
        rules.clear();
    }
}
