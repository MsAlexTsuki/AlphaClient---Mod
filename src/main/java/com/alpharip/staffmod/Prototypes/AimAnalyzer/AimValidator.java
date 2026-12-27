package com.alpharip.staffmod.Prototypes.AimAnalyzer;

/** Validation rules for caller-supplied aim samples. */
public final class AimValidator {
    private AimValidator() { }
    public static String validate(AimSample sample) {
        if (sample == null) return "Sample is required";
        if (sample.getSourceId() == null || sample.getSourceId().trim().isEmpty()) return "Source ID is required";
        if (sample.getSourceId().length() > 128) return "Source ID exceeds 128 characters";
        if (sample.getTimestampMillis() < 0L) return "Timestamp cannot be negative";
        if (!finite(sample.getYaw()) || !finite(sample.getPitch())) return "Yaw and pitch must be finite";
        return null;
    }
    private static boolean finite(float value) { return !Float.isNaN(value) && !Float.isInfinite(value); }
}