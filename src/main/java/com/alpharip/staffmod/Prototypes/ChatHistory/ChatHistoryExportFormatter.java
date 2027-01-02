package com.alpharip.staffmod.chathistory;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/** Formats transcript entries as plain text; it does not write files or use the clipboard. */
public final class ChatHistoryExportFormatter {
    public String format(List<ChatHistoryEntry> entries, boolean includeSource, boolean includeTimestamp) {
        if (entries == null || entries.isEmpty()) return "";
        StringBuilder output = new StringBuilder();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.ROOT);
        for (ChatHistoryEntry entry : entries) {
            if (output.length() > 0) output.append('\n');
            if (includeTimestamp) output.append('[').append(dateFormat.format(new Date(entry.getTimestamp()))).append("] ");
            if (includeSource && !entry.getSource().isEmpty()) output.append('[').append(entry.getSource()).append("] ");
            if (entry.isPinned()) output.append("[PINNED] ");
            output.append(entry.getText());
        }
        return output.toString();
    }
}