package com.alpharip.staffmod.prototypes.enemypearlthrownalert;

public final class PearlAlertValidator {
    private PearlAlertValidator() { }
    public static boolean isValid(PearlThrowDetection d) {
        return d != null && d.getPlayerName() != null && !d.getPlayerName().trim().isEmpty()
                && finite(d.getX()) && finite(d.getY()) && finite(d.getZ())
                && finite(d.getMotionX()) && finite(d.getMotionY()) && finite(d.getMotionZ())
                && d.getDetectedAtMillis() >= 0L;
    }
    private static boolean finite(double value) { return !Double.isNaN(value) && !Double.isInfinite(value); }
}
