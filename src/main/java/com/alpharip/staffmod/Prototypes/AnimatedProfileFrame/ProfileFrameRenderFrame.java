package com.alpharip.staffmod.Prototypes.AnimatedProfileFrame;

/** Immutable frame descriptor passed to a future rendering adapter. */
public final class ProfileFrameRenderFrame {
    private final String animationId;
    private final String assetId;
    private final int frameIndex;
    private final long elapsedInFrameMillis;
    private final long frameDurationMillis;

    public ProfileFrameRenderFrame(String animationId, String assetId, int frameIndex,
                                   long elapsedInFrameMillis, long frameDurationMillis) {
        this.animationId = animationId;
        this.assetId = assetId;
        this.frameIndex = frameIndex;
        this.elapsedInFrameMillis = elapsedInFrameMillis;
        this.frameDurationMillis = frameDurationMillis;
    }

    public String getAnimationId() { return animationId; }
    public String getAssetId() { return assetId; }
    public int getFrameIndex() { return frameIndex; }
    public long getElapsedInFrameMillis() { return elapsedInFrameMillis; }
    public long getFrameDurationMillis() { return frameDurationMillis; }
    public float getProgress() {
        return frameDurationMillis <= 0L ? 0.0f
                : Math.min(1.0f, (float) elapsedInFrameMillis / (float) frameDurationMillis);
    }
}
