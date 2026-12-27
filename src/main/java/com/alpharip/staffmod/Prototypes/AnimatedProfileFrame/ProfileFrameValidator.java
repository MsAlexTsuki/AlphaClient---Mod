package com.alpharip.staffmod.Prototypes.AnimatedProfileFrame;

/** Shared validation rules for frame metadata and playback settings. */
public final class ProfileFrameValidator {
    public static final long MIN_FRAME_DURATION_MS = 50L;
    public static final long MAX_FRAME_DURATION_MS = 10000L;
    public static final float MIN_SPEED = 0.25f;
    public static final float MAX_SPEED = 3.0f;

    private ProfileFrameValidator() { }

    public static void requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " is required");
        }
    }

    public static void requireDuration(long durationMillis) {
        if (durationMillis < MIN_FRAME_DURATION_MS
                || durationMillis > MAX_FRAME_DURATION_MS) {
            throw new IllegalArgumentException("frame duration must be 50-10000 ms");
        }
    }

    public static float requireSpeed(float speed) {
        if (Float.isNaN(speed) || Float.isInfinite(speed)
                || speed < MIN_SPEED || speed > MAX_SPEED) {
            throw new IllegalArgumentException("speed must be 0.25-3.0");
        }
        return speed;
    }
}
