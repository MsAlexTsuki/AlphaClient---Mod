package com.alpharip.staffmod.Prototypes.BlockBreaking;
public final class BlockBreakResult {
    public final BlockBreakDecision decision;
    public final BlockBreakReason reason;
    public final String ruleId, message;
    public final BlockBreakRecord record;
    public BlockBreakResult(BlockBreakDecision d, BlockBreakReason r, String id, String m, BlockBreakRecord rec) {
        decision=d;
        reason=r;
        ruleId=id;
        message=m;
        record=rec;
    }
    public boolean isBlocked() {
        return decision==BlockBreakDecision.BLOCK;
    }
}
