package com.alpharip.staffmod.Prototypes.AnimatedProfileFrame;

/** Immutable playback state for a future profile UI. */
public final class ProfileFramePlaybackSnapshot {
    private final ProfileFramePlaybackState state;
    private final String animationId;
    private final ProfileFrameRenderFrame currentFrame;
    private final int frameCount;
    private final float speed;

    public ProfileFramePlaybackSnapshot(ProfileFramePlaybackState state, String animationId,
                                        ProfileFrameRenderFrame currentFrame,
                                        int frameCount, float speed) {
        this.state = state;
        this.animationId = animationId;
        this.currentFrame = currentFrame;
        this.frameCount = frameCount;
        this.speed = speed;
    }

    public ProfileFramePlaybackState getState() { return state; }
    public String getAnimationId() { return animationId; }
    public ProfileFrameRenderFrame getCurrentFrame() { return currentFrame; }
    public int getFrameCount() { return frameCount; }
    public float getSpeed() { return speed; }
}
