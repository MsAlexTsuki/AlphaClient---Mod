package com.alpharip.staffmod.prototypes.breakreminder;

import java.util.List;

/** Exports reminder history with CSV-safe text fields. */
public final class BreakReminderHistoryCsvExporter {
    public String export(List<BreakReminderHistoryEntry> entries) {
        StringBuilder csv = new StringBuilder("timestamp,elapsed_millis,action\n");
        if (entries == null) return csv.toString();
        for (BreakReminderHistoryEntry entry : entries) {
            csv.append(entry.getTimestamp()).append(',')
                    .append(entry.getElapsedMillis()).append(',')
                    .append(cell(entry.getAction())).append('\n');
        }
        return csv.toString();
    }

    private String cell(String value) {
        return "\"" + (value == null ? "" : value.replace("\"", "\"\"")) + "\"";
    }
}
