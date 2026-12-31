package com.alpharip.staffmod.prototypes.blockcontaineraccess;
public final class ContainerAccessResult {
    private final ContainerAccessEvaluation evaluation;
    private final ContainerAccessAuditEntry audit;
    public ContainerAccessResult(ContainerAccessEvaluation e, ContainerAccessAuditEntry a) {
        evaluation=e;
        audit=a;
    }
    public ContainerAccessEvaluation getEvaluation() {
        return evaluation;
    }
    public ContainerAccessAuditEntry getAudit() {
        return audit;
    }
    public boolean isAllowed() {
        return evaluation!=null&&evaluation.isAllowed();
    }
}
