package com.alpharip.staffmod.prototypes.blockcounterhud;
public final class BlockCounterVisibilityPolicy {
    public boolean shouldRender(BlockCounterVisibilityContext c, BlockCounterSettings s) {
        return c!=null&&s!=null&&s.isEnabled()&&c.isPlayerPresent()&&c.isWorldPresent()&&c.isModuleEnabled()&&c.isModuleUnlocked()&&!(s.hideInDebug()&&c.isDebug())&&!c.isScreenOpen();
    }
}
