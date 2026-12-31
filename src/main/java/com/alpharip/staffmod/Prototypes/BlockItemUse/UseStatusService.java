package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseStatusService {
    public String status(UseSettings s, UseRuleRegistry r, UseAuditLog a, UsePermission p) {
        return "enabled="+s.isEnabled()+", rules="+r.ordered().size()+", audit="+a.snapshot().size()+", diagnostics="+new UseDiagnostics().inspect(s, r, p);
    }
}
