package com.alpharip.staffmod.prototypes.enemypearlthrownalert;

import java.text.SimpleDateFormat;
import java.util.Date;

public final class PearlAlertFormatter {
    private PearlAlertFormatter() { }
    public static String alertText(PearlThrowRecord r) {
        if (r == null) return "No pearl alert";
        return r.getDetection().getPlayerName() + " threw an ender pearl";
    }
    public static String coordinates(PearlLandingEstimate e) {
        if (e == null || !e.isAvailable()) return "Estimate unavailable";
        return String.format("Approx. %.1f, %.1f, %.1f", e.getX(), e.getY(), e.getZ());
    }
    public static String time(long millis) {
        return new SimpleDateFormat("HH:mm:ss").format(new Date(millis));
    }
}
