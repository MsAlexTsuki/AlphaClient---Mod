package com.alpharip.staffmod.Prototypes.CalibrationSessionMode;

/** Immutable limits for one local calibration service. */
public final class CalibrationSessionSettings {
    private final int maximumParticipants, maximumSamples;
    public CalibrationSessionSettings(int maximumParticipants, int maximumSamples) {
        if (maximumParticipants < 1 || maximumParticipants > 500 || maximumSamples < 1 || maximumSamples > 500)
            throw new IllegalArgumentException("Limits must be between 1 and 500");
        this.maximumParticipants = maximumParticipants; this.maximumSamples = maximumSamples;
    }
    public static CalibrationSessionSettings defaults() { return new CalibrationSessionSettings(50, 100); }
    public int getMaximumParticipants() { return maximumParticipants; }
    public int getMaximumSamples() { return maximumSamples; }
}