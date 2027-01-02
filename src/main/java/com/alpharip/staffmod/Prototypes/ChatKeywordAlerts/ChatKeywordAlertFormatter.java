package com.alpharip.staffmod.chatkeywordalerts;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/** Formats alert history as plain text; it does not access files or the clipboard. */
public final class ChatKeywordAlertFormatter {
    public String format(List<ChatKeywordAlert> alerts, boolean includeTimestamp) {
        if (alerts == null || alerts.isEmpty()) return "";
        StringBuilder output = new StringBuilder();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ROOT);
        for (ChatKeywordAlert alert : alerts) {
            if (alert == null) continue;
            if (output.length() > 0) output.append('\n');
            if (includeTimestamp) {
                output.append('[').append(dateFormat.format(new Date(alert.getTimestamp()))).append("] ");
            }
            output.append('[').append(alert.getAction()).append("] ")
                    .append(alert.getKeyword()).append(" — ");
            if (!alert.getSender().isEmpty()) output.append(alert.getSender()).append(": ");
            output.append(alert.getMessage());
        }
        return output.toString();
    }
}