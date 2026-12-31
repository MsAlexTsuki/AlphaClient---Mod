package com.alpharip.staffmod.prototypes.bowaccuracytracker;

import java.util.Locale;

public final class BowAccuracyFormatter {
    private BowAccuracyFormatter() { }

    public static String accuracy(double value) {
        return String.format(Locale.ROOT, "%.1f%%", value);
    }

    public static String duration(long millis) {
        long seconds = Math.max(0L, millis) / 1000L;
        return String.format(Locale.ROOT, "%02d:%02d", seconds / 60L, seconds % 60L);
    }
}