package com.alpharip.staffmod.prototypes.blockitemdrop;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable snapshot of policy settings, rules and audit history. */
public final class DropSnapshot {
    private final DropSettings settings;
    private final List<DropRule> rules;
    private final List<DropAuditEntry> audit;

    public DropSnapshot(
            DropSettings settings,
            List<DropRule> rules,
            List<DropAuditEntry> audit) {
        if (settings == null || rules == null || audit == null) {
            throw new IllegalArgumentException("Snapshot settings, rules and audit are required.");
        }
        this.settings = settings;
        this.rules = Collections.unmodifiableList(new ArrayList<DropRule>(rules));
        this.audit = Collections.unmodifiableList(new ArrayList<DropAuditEntry>(audit));
    }

    public DropSettings getSettings() {
        return settings;
    }

    public List<DropRule> getRules() {
        return rules;
    }

    public List<DropAuditEntry> getAudit() {
        return audit;
    }
}
