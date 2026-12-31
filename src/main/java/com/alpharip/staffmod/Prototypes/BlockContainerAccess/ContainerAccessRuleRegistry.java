package com.alpharip.staffmod.prototypes.blockcontaineraccess;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Thread-safe rule registry with atomic bulk replacement and deterministic ordering. */
public final class ContainerAccessRuleRegistry {
    private final Map<String, ContainerAccessRule> rules =
            new LinkedHashMap<String, ContainerAccessRule>();
    private final ContainerAccessRuleValidator validator = new ContainerAccessRuleValidator();

    public synchronized ContainerAccessRuleValidation register(ContainerAccessRule rule) {
        ContainerAccessRuleValidation validation = validator.validate(rule);
        if (!validation.isValid()) {
            return validation;
        }
        if (rules.containsKey(rule.getId())) {
            return error("Duplicate rule ID: " + rule.getId());
        }
        rules.put(rule.getId(), rule);
        return validation;
    }

    public synchronized boolean replace(ContainerAccessRule rule) {
        ContainerAccessRuleValidation validation = validator.validate(rule);
        if (!validation.isValid() || !rules.containsKey(rule.getId())) {
            return false;
        }
        rules.put(rule.getId(), rule);
        return true;
    }

    public synchronized boolean remove(String id) {
        return id != null && rules.remove(id) != null;
    }

    public synchronized List<ContainerAccessRule> ordered() {
        List<ContainerAccessRule> ordered =
                new ArrayList<ContainerAccessRule>(rules.values());
        Collections.sort(ordered, new Comparator<ContainerAccessRule>() {
            @Override
            public int compare(ContainerAccessRule left, ContainerAccessRule right) {
                int priority = Integer.compare(right.getPriority(), left.getPriority());
                return priority != 0 ? priority : left.getId().compareTo(right.getId());
            }
        });
        return Collections.unmodifiableList(ordered);
    }

    public synchronized ContainerAccessRuleValidation replaceAll(List<ContainerAccessRule> replacement) {
        if (replacement == null) {
            return error("Replacement rule list is required.");
        }
        Map<String, ContainerAccessRule> candidate =
                new LinkedHashMap<String, ContainerAccessRule>();
        for (ContainerAccessRule rule : replacement) {
            ContainerAccessRuleValidation validation = validator.validate(rule);
            if (!validation.isValid()) {
                return validation;
            }
            if (candidate.containsKey(rule.getId())) {
                return error("Duplicate rule ID: " + rule.getId());
            }
            candidate.put(rule.getId(), rule);
        }
        rules.clear();
        rules.putAll(candidate);
        return new ContainerAccessRuleValidation(Collections.<String>emptyList());
    }

    public synchronized int size() {
        return rules.size();
    }

    private ContainerAccessRuleValidation error(String message) {
        return new ContainerAccessRuleValidation(Collections.singletonList(message));
    }
}
