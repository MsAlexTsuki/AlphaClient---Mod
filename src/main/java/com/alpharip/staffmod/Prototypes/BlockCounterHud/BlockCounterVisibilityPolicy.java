package com.alpharip.staffmod.prototypes.blockcounterhud;

/** Applies player, world, module, unlock and screen visibility constraints. */
public final class BlockCounterVisibilityPolicy {
    public boolean shouldRender(
            BlockCounterVisibilityContext context,
            BlockCounterSettings settings) {
        if (context == null || settings == null || !settings.isEnabled()) {
            return false;
        }

        return context.isPlayerPresent()
                && context.isWorldPresent()
                && context.isModuleEnabled()
                && context.isModuleUnlocked()
                && !(settings.hideInDebug() && context.isDebug())
                && !context.isScreenOpen();
    }
}
