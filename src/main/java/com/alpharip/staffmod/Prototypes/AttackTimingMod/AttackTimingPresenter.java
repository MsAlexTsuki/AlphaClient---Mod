package com.alpharip.staffmod.attacktimingmod;

/** Converts state into the same concise labels used by the source HUD. */
public final class AttackTimingPresenter {
    private AttackTimingPresenter() { }

    public static AttackTimingRenderModel present(AttackTimingSnapshot snapshot,
                                                   AttackTimingSettings settings) {
        if (snapshot == null || settings == null || snapshot.getStatus() == AttackTimingStatus.HIDDEN) {
            return new AttackTimingRenderModel(false, "", 0, 0, 0);
        }
        boolean swinging = snapshot.getStatus() == AttackTimingStatus.SWINGING;
        return new AttackTimingRenderModel(true,
                swinging ? "Attack Timing: SWINGING" : "Attack Timing: READY",
                settings.getX(), settings.getY(),
                swinging ? settings.getSwingingColor() : settings.getReadyColor());
    }
}
