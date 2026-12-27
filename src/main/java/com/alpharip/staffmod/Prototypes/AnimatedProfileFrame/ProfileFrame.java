package com.alpharip.staffmod.Prototypes.AnimatedProfileFrame;

/** One render-neutral frame reference and its display duration. */
public final class ProfileFrame {
    private final String assetId;
    private final long durationMillis;

    public ProfileFrame(String assetId, long durationMillis) {
        ProfileFrameValidator.requireText(assetId, "assetId");
        ProfileFrameValidator.requireDuration(durationMillis);
        this.assetId = assetId.trim();
        this.durationMillis = durationMillis;
    }

    public String getAssetId() { return assetId; }
    public long getDurationMillis() { return durationMillis; }
}
