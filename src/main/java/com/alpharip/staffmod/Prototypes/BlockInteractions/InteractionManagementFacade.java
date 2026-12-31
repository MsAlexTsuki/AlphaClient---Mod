package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionManagementFacade {
    private final InteractionAdminService admin;
    private final InteractionAuditQueryService query;
    public InteractionManagementFacade(InteractionAdminService a, InteractionAuditQueryService q) {
        admin=a;
        query=q;
    }
    public InteractionRuleValidation addRule(String actor, InteractionRule r) {
        return admin.register(actor, r);
    }
    public boolean removeRule(String actor, String id) {
        return admin.remove(actor, id);
    }
    public java.util.List<InteractionAuditEntry> history(InteractionHistoryQuery q) {
        return query.query(q);
    }
    public InteractionStatistics statistics() {
        return query.statistics();
    }
}
