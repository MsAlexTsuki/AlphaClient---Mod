package com.alpharip.staffmod.chatfilter;

import java.util.List;

/** Produces a stable tab-separated rule representation for caller-controlled export. */
public final class ChatFilterExportFormatter {
    public String format(List<ChatFilterRule> rules) {
        StringBuilder output = new StringBuilder();
        if (rules == null) return "";
        for (ChatFilterRule rule : rules) {
            if (rule == null) continue;
            if (output.length() > 0) output.append('\n');
            output.append(escape(rule.getId())).append('\t')
                    .append(escape(rule.getGroupId())).append('\t')
                    .append(rule.getMatchMode().name()).append('\t')
                    .append(rule.getAction().name()).append('\t')
                    .append(rule.getPriority()).append('\t')
                    .append(rule.isEnabled()).append('\t')
                    .append(rule.isCaseSensitive()).append('\t')
                    .append(escape(rule.getPattern())).append('\t')
                    .append(escape(rule.getReplacement()));
        }
        return output.toString();
    }

    private String escape(String value) {
        return value.replace("\\", "\\\\")
                .replace("\t", "\\t")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }
}
