package com.alpharip.staffmod.Prototypes.BlockBreaking;
public interface BlockBreakEventAdapter {
    BlockBreakContext toContext(Object event);
    void cancel(Object event);
}
