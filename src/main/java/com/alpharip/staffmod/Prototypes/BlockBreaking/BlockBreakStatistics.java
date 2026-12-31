package com.alpharip.staffmod.Prototypes.BlockBreaking;
import java.util.*;
public final class BlockBreakStatistics {
    public final long allowed, blocked;
    public final Map<String, Long>blocks;
    public BlockBreakStatistics(List<BlockBreakRecord>r) {
        long a=0, b=0;
        Map<String, Long>m=new HashMap<String, Long>();
        for(BlockBreakRecord x:r) {
            if(x.decision==BlockBreakDecision.ALLOW)a++;
            else b++;
            Long n=m.get(x.blockId);
            m.put(x.blockId, n==null?1:n+1);
        }
        allowed=a;
        blocked=b;
        blocks=Collections.unmodifiableMap(m);
    }
}
