package com.alpharip.staffmod.chatclipboardhistory;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/** Formats entries for a caller-controlled export or copy action. */
public final class ClipboardHistoryExportFormatter {
    public String format(List<ClipboardHistoryEntry> entries) {
        if (entries == null || entries.isEmpty()) return "";
        StringBuilder output = new StringBuilder();
        SimpleDateFormat dateFormat = new SimpleDateFormat(
            "yyyy-MM-dd HH:mm:ss", Locale.ROOT);
        for (ClipboardHistoryEntry entry : entries) {
            if (output.length() > 0) output.append(System.lineSeparator())
                .append(System.lineSeparator());
            output.append('[').append(dateFormat.format(
                new Date(entry.getCapturedAtMillis()))).append(']');
            if (!entry.getSourceLabel().isEmpty()) {
                output.append(" [").append(entry.getSourceLabel()).append(']');
            }
            output.append(System.lineSeparator()).append(entry.getText());
        }
        return output.toString();
    }
}
