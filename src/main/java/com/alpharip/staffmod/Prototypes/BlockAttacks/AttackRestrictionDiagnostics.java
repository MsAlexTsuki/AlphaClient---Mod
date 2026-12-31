package com.alpharip.staffmod.Prototypes.BlockAttacks;

/** Produces a concise diagnostic summary of the attack restriction service. */
public final class AttackRestrictionDiagnostics {
    public String inspect(AttackRestrictionService service) {
        if (service == null) {
            return "Attack restrictions unavailable: service missing.";
        }
        return "enabled=" + service.settings().isEnabled()
                + ", rules=" + service.registry().ordered().size()
                + ", history=" + service.history().size();
    }
}
