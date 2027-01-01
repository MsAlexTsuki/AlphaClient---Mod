package com.alpharip.staffmod.buttonhoversounds;

/** Immutable sound mapping for a semantic button category. */
public final class ButtonHoverMapping {
    private final ButtonHoverCategory category;
    private final String soundId;
    private final float volumeMultiplier;
    private final float pitch;

    public ButtonHoverMapping(ButtonHoverCategory category, String soundId,
                              float volumeMultiplier, float pitch) {
        if (category == null || soundId == null || soundId.trim().isEmpty()) {
            throw new IllegalArgumentException("Category and sound identifier are required.");
        }
        if (!isFinite(volumeMultiplier) || volumeMultiplier < 0F || volumeMultiplier > 1F) {
            throw new IllegalArgumentException("Volume multiplier must be between 0 and 1.");
        }
        if (!isFinite(pitch) || pitch < 0.5F || pitch > 2F) {
            throw new IllegalArgumentException("Pitch must be between 0.5 and 2.0.");
        }
        this.category = category;
        this.soundId = soundId.trim();
        this.volumeMultiplier = volumeMultiplier;
        this.pitch = pitch;
    }

    public ButtonHoverCategory getCategory() { return category; }
    public String getSoundId() { return soundId; }
    public float getVolumeMultiplier() { return volumeMultiplier; }
    public float getPitch() { return pitch; }

    private static boolean isFinite(float value) {
        return !Float.isNaN(value) && !Float.isInfinite(value);
    }
}
