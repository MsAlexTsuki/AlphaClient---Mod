package com.alpharip.staffmod.chatmanager;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/** Converts manager event records into readable plain text without file I/O. */
public final class ChatManagerEventFormatter {
    public String format(List<ChatManagerEvent> events) {
        if (events == null) throw new IllegalArgumentException("Events are required.");
        StringBuilder output = new StringBuilder();
        SimpleDateFormat date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ROOT);
        for (ChatManagerEvent event : events) {
            if (output.length() > 0) output.append('\n');
            output.append('#').append(event.getId()).append(" | ")
                    .append(date.format(new Date(event.getTimestamp()))).append(" | ")
                    .append(event.getModuleId()).append(" | ").append(event.getAction())
                    .append(" | ").append(event.getMessageId()).append(" | ").append(event.getDetail());
        }
        return output.toString();
    }
}