package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionStatusService {
    public String status(InteractionSettings s, InteractionRuleRegistry r, InteractionAuditLog a, InteractionPermission p) {
        return "enabled="+s.isEnabled()+", rules="+r.ordered().size()+", auditEntries="+a.snapshot().size()+", diagnostics="+new InteractionDiagnostics().inspect(s, r, p);
    }
}
