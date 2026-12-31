package com.alpharip.staffmod.Prototypes.BlockBreaking;
public final class BlockBreakRecord {
    public final long sequence, timestamp;
    public final String playerId, worldId, blockId, toolId, ruleId, message;
    public final int x, y, z;
    public final BlockBreakDecision decision;
    public BlockBreakRecord(long s, BlockBreakContext c, BlockBreakDecision d, String id, String m) {
        sequence=s;
        timestamp=c.timestamp;
        playerId=c.playerId;
        worldId=c.worldId;
        blockId=c.blockId;
        toolId=c.toolId;
        x=c.x;
        y=c.y;
        z=c.z;
        decision=d;
        ruleId=id;
        message=m;
    }
}
