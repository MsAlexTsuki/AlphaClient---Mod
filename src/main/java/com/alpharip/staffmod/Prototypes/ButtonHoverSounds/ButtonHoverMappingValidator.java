package com.alpharip.staffmod.buttonhoversounds;

/** Central validation for mapping input. */
public final class ButtonHoverMappingValidator {
    public boolean isValid(ButtonHoverMapping mapping) {
        if (mapping == null || mapping.getCategory() == null) {
            return false;
        }
        String soundId = mapping.getSoundId();
        float multiplier = mapping.getVolumeMultiplier();
        float pitch = mapping.getPitch();
        return soundId != null
                && !soundId.trim().isEmpty()
                && !Float.isNaN(multiplier)
                && !Float.isInfinite(multiplier)
                && multiplier >= 0F
                && multiplier <= 1F
                && !Float.isNaN(pitch)
                && !Float.isInfinite(pitch)
                && pitch >= 0.5F
                && pitch <= 2F;
    }
}
