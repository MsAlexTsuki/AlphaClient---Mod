package com.alpharip.staffmod.prototypes.blockitemdrop;

/** Produces a concise policy status summary without changing module state. */
public final class DropStatusService {
    public String status(
            DropSettings settings,
            DropRuleRegistry rules,
            DropAuditLog audit,
            DropPermission permission) {
        if (settings == null || rules == null || audit == null || permission == null) {
            return "Item-drop policy status: dependencies missing; diagnostics="
                    + new DropDiagnostics().inspect(settings, rules, permission);
        }

        return "enabled=" + settings.isEnabled()
                + ", rules=" + rules.ordered().size()
                + ", auditEntries=" + audit.snapshot().size()
                + ", diagnostics=" + new DropDiagnostics().inspect(
                        settings, rules, permission);
    }
}
