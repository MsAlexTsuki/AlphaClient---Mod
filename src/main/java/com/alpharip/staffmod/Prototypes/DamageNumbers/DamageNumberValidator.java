package com.alpharip.staffmod.prototypes.damagenumbers;

public final class DamageNumberValidator {
    private DamageNumberValidator() { }
    public static boolean isValid(DamageNumberEvent e) {
        return e != null && e.getTargetId() != null && !e.getTargetId().trim().isEmpty()
                && e.getTargetName() != null && !e.getTargetName().trim().isEmpty()
                && e.getType() != null && !Double.isNaN(e.getAmount())
                && !Double.isInfinite(e.getAmount()) && e.getAmount() >= 0.0D
                && finite(e.getX()) && finite(e.getY()) && finite(e.getZ())
                && e.getTimestamp() >= 0L;
    }
    private static boolean finite(double value) { return !Double.isNaN(value) && !Double.isInfinite(value); }
}