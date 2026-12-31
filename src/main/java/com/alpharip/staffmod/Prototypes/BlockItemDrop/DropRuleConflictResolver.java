package com.alpharip.staffmod.prototypes.blockitemdrop;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** Resolves the first matching rule using the registry's priority and ID ordering. */
public final class DropRuleConflictResolver {
    public DropRule resolve(List<DropRule> rules, DropContext context) {
        if (rules == null || context == null || !context.isValid()) {
            return null;
        }

        List<DropRule> ordered = new ArrayList<DropRule>(rules);
        Collections.sort(ordered, new Comparator<DropRule>() {
            @Override
            public int compare(DropRule first, DropRule second) {
                if (first == null) {
                    return second == null ? 0 : 1;
                }
                if (second == null) {
                    return -1;
                }
                int priorityOrder = Integer.compare(
                        second.getPriority(), first.getPriority());
                return priorityOrder != 0
                        ? priorityOrder
                        : first.getId().compareTo(second.getId());
            }
        });

        DropRuleMatcher matcher = new DropRuleMatcher();
        for (DropRule rule : ordered) {
            if (matcher.matches(rule, context)) {
                return rule;
            }
        }
        return null;
    }
}
