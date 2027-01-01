package com.alpharip.staffmod.Prototypes.CalculatorOverlay;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/** Locale-stable result formatting without grouping separators. */
public final class CalcFormatter {
    public String format(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) throw new IllegalArgumentException("Value must be finite.");
        DecimalFormat format = new DecimalFormat("0.###############", DecimalFormatSymbols.getInstance(Locale.ROOT));
        return format.format(value);
    }
}