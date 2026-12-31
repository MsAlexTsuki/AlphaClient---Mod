package com.alpharip.staffmod.Prototypes.BlockBreaking;
public final class BlockBreakDiagnostics {
    public String inspect(BlockBreakService s) {
        return "enabled="+s.settings().isEnabled()+", rules="+s.registry().size()+", history="+s.history().size();
    }
}
