package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropAuditQueryService {
    private final DropAuditLog audit;
    public DropAuditQueryService(DropAuditLog a) {
        audit=a;
    }
    public java.util.List<DropAuditEntry> query(DropHistoryQuery q) {
        return q==null?audit.snapshot():q.apply(audit.snapshot());
    }
    public DropStatistics statistics() {
        return new DropStatistics(audit.snapshot());
    }
}
