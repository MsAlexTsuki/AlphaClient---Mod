package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropStatusService {
    public String status(DropSettings s, DropRuleRegistry r, DropAuditLog a, DropPermission p) {
        return "enabled="+s.isEnabled()+", rules="+r.ordered().size()+", auditEntries="+a.snapshot().size()+", diagnostics="+new DropDiagnostics().inspect(s, r, p);
    }
}
