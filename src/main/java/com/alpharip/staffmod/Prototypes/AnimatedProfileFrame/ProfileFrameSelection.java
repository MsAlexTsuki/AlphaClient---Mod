package com.alpharip.staffmod.Prototypes.AnimatedProfileFrame;

/** Stores the selected animation identifier without imposing rank permissions. */
public final class ProfileFrameSelection {
    private String animationId;

    public synchronized String getAnimationId() { return animationId; }

    public synchronized void select(String animationId) {
        ProfileFrameValidator.requireText(animationId, "animationId");
        this.animationId = animationId.trim();
    }

    public synchronized void clear() { animationId = null; }
    public synchronized boolean hasSelection() { return animationId != null; }
}
