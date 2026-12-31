package com.alpharip.staffmod.prototypes.blockitemdrop;

import java.util.List;

/** Read-only query and statistics facade over the audit log. */
public final class DropAuditQueryService {
    private final DropAuditLog audit;

    public DropAuditQueryService(DropAuditLog audit) {
        if (audit == null) {
            throw new IllegalArgumentException("Drop audit log is required.");
        }
        this.audit = audit;
    }

    public List<DropAuditEntry> query(DropHistoryQuery query) {
        return query == null ? audit.snapshot() : query.apply(audit.snapshot());
    }

    public DropStatistics statistics() {
        return new DropStatistics(audit.snapshot());
    }
}
