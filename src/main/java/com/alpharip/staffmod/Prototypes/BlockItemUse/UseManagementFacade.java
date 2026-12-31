package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseManagementFacade {
    private final UseAdminService admin;
    private final UseAuditQueryService audit;
    public UseManagementFacade(UseAdminService a, UseAuditQueryService q) {
        admin=a;
        audit=q;
    }
    public UseRuleValidation addRule(String actor, UseRule r) {
        return admin.register(actor, r);
    }
    public boolean removeRule(String actor, String id) {
        return admin.remove(actor, id);
    }
    public java.util.List<UseAuditEntry> history(UseHistoryQuery q) {
        return audit.query(q);
    }
    public UseStatistics statistics() {
        return audit.statistics();
    }
}
