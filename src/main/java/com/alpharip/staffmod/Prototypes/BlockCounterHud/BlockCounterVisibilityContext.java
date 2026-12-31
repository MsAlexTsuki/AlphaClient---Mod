package com.alpharip.staffmod.prototypes.blockcounterhud;
public final class BlockCounterVisibilityContext {
    private final boolean playerPresent, worldPresent, debug, screenOpen, moduleEnabled, moduleUnlocked;
    public BlockCounterVisibilityContext(boolean p, boolean w, boolean d, boolean screen, boolean enabled, boolean unlocked) {
        playerPresent=p;
        worldPresent=w;
        debug=d;
        screenOpen=screen;
        moduleEnabled=enabled;
        moduleUnlocked=unlocked;
    }
    public boolean isPlayerPresent() {
        return playerPresent;
    }
    public boolean isWorldPresent() {
        return worldPresent;
    }
    public boolean isDebug() {
        return debug;
    }
    public boolean isScreenOpen() {
        return screenOpen;
    }
    public boolean isModuleEnabled() {
        return moduleEnabled;
    }
    public boolean isModuleUnlocked() {
        return moduleUnlocked;
    }
}
