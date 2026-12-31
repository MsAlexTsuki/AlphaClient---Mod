package com.alpharip.staffmod.attacktimingmod;

/** Values an eventual Minecraft adapter must supply for one HUD update. */
public final class AttackTimingInput {
    private final boolean moduleFound;
    private final boolean moduleImplemented;
    private final boolean moduleUnlocked;
    private final boolean moduleEnabled;
    private final boolean playerAvailable;
    private final boolean worldAvailable;
    private final boolean screenOpen;
    private final boolean handSwingInProgress;

    public AttackTimingInput(boolean moduleFound, boolean moduleImplemented, boolean moduleUnlocked,
            boolean moduleEnabled, boolean playerAvailable, boolean worldAvailable,
            boolean screenOpen, boolean handSwingInProgress) {
        this.moduleFound = moduleFound;
        this.moduleImplemented = moduleImplemented;
        this.moduleUnlocked = moduleUnlocked;
        this.moduleEnabled = moduleEnabled;
        this.playerAvailable = playerAvailable;
        this.worldAvailable = worldAvailable;
        this.screenOpen = screenOpen;
        this.handSwingInProgress = handSwingInProgress;
    }

    public boolean isModuleFound() { return moduleFound; }
    public boolean isModuleImplemented() { return moduleImplemented; }
    public boolean isModuleUnlocked() { return moduleUnlocked; }
    public boolean isModuleEnabled() { return moduleEnabled; }
    public boolean isPlayerAvailable() { return playerAvailable; }
    public boolean isWorldAvailable() { return worldAvailable; }
    public boolean isScreenOpen() { return screenOpen; }
    public boolean isHandSwingInProgress() { return handSwingInProgress; }
}
