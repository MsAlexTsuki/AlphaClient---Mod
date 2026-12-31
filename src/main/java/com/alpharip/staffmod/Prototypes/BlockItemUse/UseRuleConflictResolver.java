package com.alpharip.staffmod.prototypes.blockitemuse;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** Resolves the first matching rule using the registry's priority and ID ordering. */
public final class UseRuleConflictResolver {
    public UseRule resolve(List<UseRule> source, UseContext context) {
        if (source == null || context == null || !context.isValid()) {
            return null;
        }

        List<UseRule> ordered = new ArrayList<UseRule>();
        for (UseRule rule : source) {
            if (rule != null) {
                ordered.add(rule);
            }
        }
        Collections.sort(ordered, new Comparator<UseRule>() {
            @Override
            public int compare(UseRule first, UseRule second) {
                int priorityOrder = Integer.compare(
                        second.getPriority(), first.getPriority());
                return priorityOrder != 0
                        ? priorityOrder
                        : first.getId().compareTo(second.getId());
            }
        });

        UseRuleMatcher matcher = new UseRuleMatcher();
        for (UseRule rule : ordered) {
            if (matcher.matches(rule, context)) {
                return rule;
            }
        }
        return null;
    }
}
