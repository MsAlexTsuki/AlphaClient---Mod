package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionSnapshot {
    private final InteractionSettings settings;
    private final java.util.List<InteractionRule> rules;
    private final java.util.List<InteractionAuditEntry> audit;
    public InteractionSnapshot(InteractionSettings s, java.util.List<InteractionRule> r, java.util.List<InteractionAuditEntry> a) {
        settings=s;
        rules=java.util.Collections.unmodifiableList(new java.util.ArrayList<InteractionRule>(r));
        audit=java.util.Collections.unmodifiableList(new java.util.ArrayList<InteractionAuditEntry>(a));
    }
    public InteractionSettings getSettings() {
        return settings;
    }
    public java.util.List<InteractionRule> getRules() {
        return rules;
    }
    public java.util.List<InteractionAuditEntry> getAudit() {
        return audit;
    }
}
