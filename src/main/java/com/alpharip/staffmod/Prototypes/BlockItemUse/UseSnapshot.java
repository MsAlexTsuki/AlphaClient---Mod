package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseSnapshot {
    private final UseSettings settings;
    private final java.util.List<UseRule> rules;
    private final java.util.List<UseAuditEntry> audit;
    public UseSnapshot(UseSettings s, java.util.List<UseRule> r, java.util.List<UseAuditEntry> a) {
        settings=s;
        rules=java.util.Collections.unmodifiableList(new java.util.ArrayList<UseRule>(r));
        audit=java.util.Collections.unmodifiableList(new java.util.ArrayList<UseAuditEntry>(a));
    }
    public UseSettings getSettings() {
        return settings;
    }
    public java.util.List<UseRule> getRules() {
        return rules;
    }
    public java.util.List<UseAuditEntry> getAudit() {
        return audit;
    }
}
