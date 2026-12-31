package com.alpharip.staffmod.Prototypes.BlockBreaking;
import java.util.*;
public final class BlockBreakProfile {
    public final String id, name;
    public final List<BlockBreakRule>rules;
    public BlockBreakProfile(String i, String n, List<BlockBreakRule>r) {
        id=i;
        name=n;
        rules=Collections.unmodifiableList(new ArrayList<BlockBreakRule>(r));
    }
}
