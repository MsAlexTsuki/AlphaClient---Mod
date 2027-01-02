package com.alpharip.staffmod.chatsearch;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public final class ChatSearchExportFormatter {
    public String format(List<ChatSearchMatch> matches, boolean includeTimestamp) {
        StringBuilder out = new StringBuilder();
        SimpleDateFormat date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ROOT);
        for (ChatSearchMatch match : matches) {
            ChatSearchEntry entry = match.getEntry();
            if (includeTimestamp) out.append('[').append(date.format(new Date(entry.getTimestamp()))).append("] ");
            if (!entry.getSender().isEmpty()) out.append(entry.getSender()).append(": ");
            out.append(entry.getText()).append('
');
        }
        return out.toString();
    }
}