package com.alpharip.staffmod.Prototypes.BlockBreaking;

/** Produces a concise diagnostic summary of block-break policy state. */
public final class BlockBreakDiagnostics {
    public String inspect(BlockBreakService service) {
        if (service == null) {
            return "Block-break restrictions unavailable: service missing.";
        }
        return "enabled=" + service.settings().isEnabled()
                + ", rules=" + service.registry().size()
                + ", history=" + service.history().size();
    }
}
