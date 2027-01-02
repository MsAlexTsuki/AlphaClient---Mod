package com.alpharip.staffmod.chatmentionalerts;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/** Formats mention alerts as plain text without writing files or sending notifications. */
public final class MentionAlertFormatter {
    public String format(List<MentionAlert> alerts, boolean includeTimestamp) {
        if (alerts == null) throw new IllegalArgumentException("Alerts are required.");
        StringBuilder output = new StringBuilder();
        SimpleDateFormat date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ROOT);
        for (MentionAlert alert : alerts) {
            if (output.length() > 0) output.append('\n');
            if (includeTimestamp) output.append(date.format(new Date(alert.getTimestamp()))).append(" | ");
            output.append(alert.getType()).append(" | ").append(alert.getToken())
                    .append(" | sender=").append(alert.getSender())
                    .append(" | rule=").append(alert.getRuleId())
                    .append(" | message=").append(alert.getMessageId());
        }
        return output.toString();
    }
}