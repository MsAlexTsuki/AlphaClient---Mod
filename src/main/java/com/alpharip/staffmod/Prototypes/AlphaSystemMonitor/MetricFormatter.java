package com.alpharip.staffmod.Prototypes.AlphaSystemMonitor;

import java.text.DecimalFormat;
public final class MetricFormatter {
    public String format(MetricValue value) {
        if (value == null) return "Unavailable";
        String number = new DecimalFormat("0.##").format(value.getValue());
        if ("bytes".equals(value.getUnit())) return formatBytes(value.getValue());
        if ("ratio".equals(value.getUnit())) return number + " (" + new DecimalFormat("0.0%").format(value.getValue()) + ")";
        return number + " " + value.getUnit();
    }
    private String formatBytes(double bytes) {
        if (bytes < 1024.0d) return new DecimalFormat("0").format(bytes) + " B";
        String[] units = {"KB", "MB", "GB", "TB"};
        double value = bytes;
        int index = -1;
        do { value /= 1024.0d; index++; } while (value >= 1024.0d && index < units.length - 1);
        return new DecimalFormat("0.##").format(value) + " " + units[index];
    }
}
