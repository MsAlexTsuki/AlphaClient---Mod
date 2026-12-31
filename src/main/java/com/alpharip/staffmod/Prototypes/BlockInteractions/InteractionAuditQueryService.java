package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionAuditQueryService {
    private final InteractionAuditLog audit;
    public InteractionAuditQueryService(InteractionAuditLog a) {
        audit=a;
    }
    public java.util.List<InteractionAuditEntry> query(InteractionHistoryQuery q) {
        return q==null?audit.snapshot():q.apply(audit.snapshot());
    }
    public InteractionStatistics statistics() {
        return new InteractionStatistics(audit.snapshot());
    }
}
