package com.alpharip.staffmod.Prototypes.BlockBreaking;
import java.util.*;
public final class BlockBreakHistoryQuery {
    public List<BlockBreakRecord>filter(List<BlockBreakRecord>src, String player, String block, BlockBreakDecision decision) {
        List<BlockBreakRecord>out=new ArrayList<BlockBreakRecord>();
        for(BlockBreakRecord r:src)if((player==null||player.equals(r.playerId))&&(block==null||block.equals(r.blockId))&&(decision==null||decision==r.decision))out.add(r);
        return Collections.unmodifiableList(out);
    }
}
