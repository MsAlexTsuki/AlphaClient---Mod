package com.alpharip.staffmod.prototypes.blockinteractions;

import java.util.List;

/** Read-only query and statistics facade over the audit log. */
public final class InteractionAuditQueryService {
    private final InteractionAuditLog audit;

    public InteractionAuditQueryService(InteractionAuditLog audit) {
        if (audit == null) {
            throw new IllegalArgumentException("Audit log is required.");
        }
        this.audit = audit;
    }

    public List<InteractionAuditEntry> query(InteractionHistoryQuery query) {
        return query == null ? audit.snapshot() : query.apply(audit.snapshot());
    }

    public InteractionStatistics statistics() {
        return new InteractionStatistics(audit.snapshot());
    }
}
