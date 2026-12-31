package com.alpharip.staffmod.prototypes.blockitemuse;

/** Produces a concise operational status summary for item-use policy. */
public final class UseStatusService {
    public String status(
            UseSettings settings,
            UseRuleRegistry rules,
            UseAuditLog audit,
            UsePermission permission) {
        if (settings == null || rules == null || audit == null || permission == null) {
            return "Item-use policy status: dependencies missing; diagnostics="
                    + new UseDiagnostics().inspect(settings, rules, permission);
        }

        return "enabled=" + settings.isEnabled()
                + ", rules=" + rules.ordered().size()
                + ", audit=" + audit.snapshot().size()
                + ", diagnostics=" + new UseDiagnostics().inspect(
                        settings, rules, permission);
    }
}
