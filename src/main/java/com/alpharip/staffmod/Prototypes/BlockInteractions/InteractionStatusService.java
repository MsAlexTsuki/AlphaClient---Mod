package com.alpharip.staffmod.prototypes.blockinteractions;

/** Produces a concise policy status summary without changing module state. */
public final class InteractionStatusService {
    public String status(
            InteractionSettings settings,
            InteractionRuleRegistry rules,
            InteractionAuditLog audit,
            InteractionPermission permission) {
        if (settings == null || rules == null || audit == null || permission == null) {
            return "Block interaction policy status: dependencies missing; diagnostics="
                    + new InteractionDiagnostics().inspect(settings, rules, permission);
        }

        return "enabled=" + settings.isEnabled()
                + ", rules=" + rules.ordered().size()
                + ", auditEntries=" + audit.snapshot().size()
                + ", diagnostics=" + new InteractionDiagnostics().inspect(
                        settings, rules, permission);
    }
}
