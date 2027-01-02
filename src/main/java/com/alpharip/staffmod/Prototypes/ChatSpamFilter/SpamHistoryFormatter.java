package com.alpharip.staffmod.chatspamfilter;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public final class SpamHistoryFormatter {
    public String format(List<SpamHistoryEntry> entries) {
        StringBuilder out = new StringBuilder();
        SimpleDateFormat date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ROOT);
        for (SpamHistoryEntry entry : entries) {
            out.append('[').append(date.format(new Date(entry.getTimestamp()))).append("] ")
                .append(entry.getPlayerId()).append(" score=").append(entry.getScore())
                .append(" message=").append(entry.getMessage()).append('\n');
            for (SpamFinding finding : entry.getFindings()) {
                out.append("  - ").append(finding.getCategory()).append(" (")
                    .append(finding.getSeverity()).append("): ").append(finding.getDetail()).append('\n');
            }
        }
        return out.toString();
    }
}