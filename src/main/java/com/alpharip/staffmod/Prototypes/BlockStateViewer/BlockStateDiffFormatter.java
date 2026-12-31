package com.alpharip.staffmod.prototypes.blockstateviewer;

/** Formats property-level comparison output. */
public final class BlockStateDiffFormatter {
    public String format(BlockStateComparison comparison){
        if(comparison==null)throw new IllegalArgumentException("comparison is required");
        if(comparison.isEqual())return "The captured block states are identical.";
        StringBuilder out=new StringBuilder("Block state differences:");
        for(String difference:comparison.getDifferences())out.append("\n - ").append(difference);
        return out.toString();
    }
}
