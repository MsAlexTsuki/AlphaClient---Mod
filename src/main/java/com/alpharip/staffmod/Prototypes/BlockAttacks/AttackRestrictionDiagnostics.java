package com.alpharip.staffmod.Prototypes.BlockAttacks;
public final class AttackRestrictionDiagnostics {
    public String inspect(AttackRestrictionService s) {
        return "enabled="+s.settings().isEnabled()+", rules="+s.registry().ordered().size()+", history="+s.history().size();
    }
}
