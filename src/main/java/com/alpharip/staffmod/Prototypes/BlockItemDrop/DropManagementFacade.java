package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropManagementFacade {
    private final DropAdminService admin;
    private final DropAuditQueryService query;
    public DropManagementFacade(DropAdminService a, DropAuditQueryService q) {
        admin=a;
        query=q;
    }
    public DropRuleValidation addRule(String actor, DropRule r) {
        return admin.register(actor, r);
    }
    public boolean removeRule(String actor, String id) {
        return admin.remove(actor, id);
    }
    public java.util.List<DropAuditEntry> history(DropHistoryQuery q) {
        return query.query(q);
    }
    public DropStatistics statistics() {
        return query.statistics();
    }
}
