package com.alpharip.staffmod.Prototypes.BlockBreaking;
public final class BlockBreakContext {
    public final String playerId, worldId, blockId, toolId, dimensionId;
    public final int x, y, z;
    public final long timestamp;
    public final boolean playerActor, instaBreak, protectedRegion;
    public BlockBreakContext(String p, String w, String b, String t, String d, int x, int y, int z, long ts, boolean actor, boolean instant, boolean protectedRegion) {
        playerId=s(p);
        worldId=s(w);
        blockId=s(b);
        toolId=s(t);
        dimensionId=s(d);
        this.x=x;
        this.y=y;
        this.z=z;
        timestamp=ts;
        playerActor=actor;
        instaBreak=instant;
        this.protectedRegion=protectedRegion;
    }
    private static String s(String v) {
        return v==null?"":v.trim();
    }
}
