package com.alpharip.staffmod.attacktimingmod;

/** Mirrors the original module/player/world/screen visibility gates. */
public final class AttackTimingVisibilityPolicy {
    private AttackTimingVisibilityPolicy() { }

    public static AttackTimingStatus resolve(AttackTimingInput input, AttackTimingSettings settings) {
        if (input == null || settings == null || !settings.isEnabled()
                || !input.isModuleFound() || !input.isModuleImplemented()
                || !input.isModuleUnlocked() || !input.isModuleEnabled()
                || !input.isPlayerAvailable() || !input.isWorldAvailable()
                || input.isScreenOpen()) {
            return AttackTimingStatus.HIDDEN;
        }
        return AttackTimingStatus.READY;
    }
}
