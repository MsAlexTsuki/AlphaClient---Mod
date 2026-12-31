package com.alpharip.staffmod.prototypes.blockitemuse;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable named collection of item-use rules for import and export. */
public final class UseRuleSet {
    private final String id;
    private final List<UseRule> rules;

    public UseRuleSet(String id, List<UseRule> rules) {
        if (id == null || id.trim().isEmpty() || rules == null) {
            throw new IllegalArgumentException("Rule-set ID and rule collection are required.");
        }
        this.id = id.trim();
        this.rules = Collections.unmodifiableList(new ArrayList<UseRule>(rules));
    }

    public String getId() {
        return id;
    }

    public List<UseRule> getRules() {
        return rules;
    }
}
