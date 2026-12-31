package com.alpharip.staffmod.prototypes.blockinteractions;

import java.util.List;

/** Combines permission-gated rule administration with read-only audit queries. */
public final class InteractionManagementFacade {
    private final InteractionAdminService admin;
    private final InteractionAuditQueryService query;

    public InteractionManagementFacade(
            InteractionAdminService admin,
            InteractionAuditQueryService query) {
        if (admin == null || query == null) {
            throw new IllegalArgumentException("Management dependencies are required.");
        }
        this.admin = admin;
        this.query = query;
    }

    public InteractionRuleValidation addRule(String actor, InteractionRule rule) {
        return admin.register(actor, rule);
    }

    public InteractionRuleValidation replaceRules(
            String actor,
            List<InteractionRule> replacement) {
        return admin.replaceAll(actor, replacement);
    }

    public boolean removeRule(String actor, String id) {
        return admin.remove(actor, id);
    }

    public List<InteractionAuditEntry> history(InteractionHistoryQuery historyQuery) {
        return query.query(historyQuery);
    }

    public InteractionStatistics statistics() {
        return query.statistics();
    }
}
