package com.alpharip.staffmod.Prototypes.BlockBreaking;
import java.util.*;
public final class BlockBreakSnapshot {
    public final boolean enabled, defaultAllow;
    public final List<BlockBreakRule>rules;
    public final List<BlockBreakRecord>records;
    public BlockBreakSnapshot(boolean e, boolean d, List<BlockBreakRule>r, List<BlockBreakRecord>h) {
        enabled=e;
        defaultAllow=d;
        rules=Collections.unmodifiableList(new ArrayList<BlockBreakRule>(r));
        records=Collections.unmodifiableList(new ArrayList<BlockBreakRecord>(h));
    }
}
