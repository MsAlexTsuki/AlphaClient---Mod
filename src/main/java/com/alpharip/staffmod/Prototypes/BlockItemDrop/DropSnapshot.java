package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropSnapshot {
    private final DropSettings settings;
    private final java.util.List<DropRule> rules;
    private final java.util.List<DropAuditEntry> audit;
    public DropSnapshot(DropSettings s, java.util.List<DropRule> r, java.util.List<DropAuditEntry> a) {
        settings=s;
        rules=java.util.Collections.unmodifiableList(new java.util.ArrayList<DropRule>(r));
        audit=java.util.Collections.unmodifiableList(new java.util.ArrayList<DropAuditEntry>(a));
    }
    public DropSettings getSettings() {
        return settings;
    }
    public java.util.List<DropRule> getRules() {
        return rules;
    }
    public java.util.List<DropAuditEntry> getAudit() {
        return audit;
    }
}
