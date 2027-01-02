package com.alpharip.staffmod.staffops.ideas;

/**
 * Compatibility entry point for the AbsorptionTimer idea.
 * The original file was a planning marker; runtime behavior is provided by
 * the independent prototype in com.alpharip.staffmod.absorptiontimer.
 */
public final class AbsorptionTimer {
    public static final String FEATURE_NAME = "Absorption Timer";
    public static final String DESCRIPTION =
        "Tracks caller-supplied absorption effect durations and remaining time.";

    private AbsorptionTimer() {
        // Use the prototype service; this facade preserves the idea's class name.
    }
}