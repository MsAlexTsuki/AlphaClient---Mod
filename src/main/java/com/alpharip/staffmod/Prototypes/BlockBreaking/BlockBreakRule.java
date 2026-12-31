package com.alpharip.staffmod.Prototypes.BlockBreaking;
public interface BlockBreakRule {
    String getId();
    int getPriority();
    boolean isEnabled();
    boolean matches(BlockBreakContext context);
    BlockBreakDecision getDecision();
    String getReason();
}
