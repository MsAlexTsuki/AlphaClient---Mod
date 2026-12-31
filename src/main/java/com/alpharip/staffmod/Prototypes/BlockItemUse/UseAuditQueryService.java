package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseAuditQueryService {
    private final UseAuditLog log;
    public UseAuditQueryService(UseAuditLog l) {
        log=l;
    }
    public java.util.List<UseAuditEntry> query(UseHistoryQuery q) {
        return q==null?log.snapshot():q.apply(log.snapshot());
    }
    public UseStatistics statistics() {
        return new UseStatistics(log.snapshot());
    }
}
