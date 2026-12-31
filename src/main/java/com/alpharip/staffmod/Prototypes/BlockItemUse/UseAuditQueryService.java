package com.alpharip.staffmod.prototypes.blockitemuse;

import java.util.List;

/** Read-only query and statistics facade over the item-use audit log. */
public final class UseAuditQueryService {
    private final UseAuditLog log;

    public UseAuditQueryService(UseAuditLog log) {
        if (log == null) {
            throw new IllegalArgumentException("Use audit log is required.");
        }
        this.log = log;
    }

    public List<UseAuditEntry> query(UseHistoryQuery query) {
        return query == null ? log.snapshot() : query.apply(log.snapshot());
    }

    public UseStatistics statistics() {
        return new UseStatistics(log.snapshot());
    }
}
