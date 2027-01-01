package com.alpharip.staffmod.buttonhoversounds;

/** Immutable global hover-audio settings. */
public final class ButtonHoverSettings {
    private final boolean enabled;
    private final float volume;
    private final long cooldownMillis;

    public ButtonHoverSettings(boolean enabled, float volume, long cooldownMillis) {
        if (Float.isNaN(volume) || Float.isInfinite(volume) || volume < 0F || volume > 1F) {
            throw new IllegalArgumentException("Volume must be between 0 and 1.");
        }
        if (cooldownMillis < 0L || cooldownMillis > 10000L) {
            throw new IllegalArgumentException("Cooldown must be between 0 and 10000 ms.");
        }
        this.enabled = enabled;
        this.volume = volume;
        this.cooldownMillis = cooldownMillis;
    }

    public static ButtonHoverSettings defaults() {
        return new ButtonHoverSettings(true, 1F, 80L);
    }

    public boolean isEnabled() { return enabled; }
    public float getVolume() { return volume; }
    public long getCooldownMillis() { return cooldownMillis; }

    public ButtonHoverSettings withEnabled(boolean value) {
        return new ButtonHoverSettings(value, volume, cooldownMillis);
    }

    public ButtonHoverSettings withVolume(float value) {
        return new ButtonHoverSettings(enabled, value, cooldownMillis);
    }

    public ButtonHoverSettings withCooldown(long value) {
        return new ButtonHoverSettings(enabled, volume, value);
    }
}
