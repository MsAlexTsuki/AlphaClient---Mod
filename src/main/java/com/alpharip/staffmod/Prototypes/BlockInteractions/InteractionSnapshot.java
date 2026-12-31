package com.alpharip.staffmod.prototypes.blockinteractions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable settings, rule and audit snapshot. */
public final class InteractionSnapshot {
    private final InteractionSettings settings;
    private final List<InteractionRule> rules;
    private final List<InteractionAuditEntry> audit;

    public InteractionSnapshot(
            InteractionSettings settings,
            List<InteractionRule> rules,
            List<InteractionAuditEntry> audit) {
        if (settings == null || rules == null || audit == null) {
            throw new IllegalArgumentException("Snapshot settings, rules and audit are required.");
        }
        this.settings = settings;
        this.rules = Collections.unmodifiableList(new ArrayList<InteractionRule>(rules));
        this.audit = Collections.unmodifiableList(new ArrayList<InteractionAuditEntry>(audit));
    }

    public InteractionSettings getSettings() {
        return settings;
    }

    public List<InteractionRule> getRules() {
        return rules;
    }

    public List<InteractionAuditEntry> getAudit() {
        return audit;
    }
}
