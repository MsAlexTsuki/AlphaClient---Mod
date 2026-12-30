package com.alpharip.staffmod.Prototypes.AimAccelerationAnalyzer;

public final class AimAccelerationValidator {
    private AimAccelerationValidator() { }
    public static String validate(String sourceId, long timestamp, double value) {
        if (sourceId == null || sourceId.trim().isEmpty()) { return "Source ID is required"; }
        if (sourceId.length() > 128) { return "Source ID exceeds 128 characters"; }
        if (timestamp < 0L) { return "Timestamp cannot be negative"; }
        if (Double.isNaN(value) || Double.isInfinite(value)) { return "Value must be finite"; }
        return null;
    }
}
