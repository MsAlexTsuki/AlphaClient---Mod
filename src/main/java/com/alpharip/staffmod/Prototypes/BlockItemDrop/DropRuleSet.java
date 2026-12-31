package com.alpharip.staffmod.prototypes.blockitemdrop;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable named collection of item-drop rules for import and export. */
public final class DropRuleSet {
    private final String id;
    private final List<DropRule> rules;

    public DropRuleSet(String id, List<DropRule> rules) {
        if (id == null || id.trim().isEmpty() || rules == null) {
            throw new IllegalArgumentException("Rule-set ID and rule collection are required.");
        }
        this.id = id.trim();
        this.rules = Collections.unmodifiableList(new ArrayList<DropRule>(rules));
    }

    public String getId() {
        return id;
    }

    public List<DropRule> getRules() {
        return rules;
    }
}
