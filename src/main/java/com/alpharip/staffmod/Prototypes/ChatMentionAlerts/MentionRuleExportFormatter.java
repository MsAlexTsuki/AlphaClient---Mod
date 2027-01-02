package com.alpharip.staffmod.chatmentionalerts;

import java.util.List;

/** Exports rules to the documented six-column pipe-delimited text format. */
public final class MentionRuleExportFormatter {
    public String format(List<MentionRule> rules) {
        if (rules == null) throw new IllegalArgumentException("Rules are required.");
        StringBuilder output = new StringBuilder();
        for (MentionRule rule : rules) {
            if (output.length() > 0) output.append('\n');
            output.append(escape(rule.getId())).append('|').append(escape(rule.getToken())).append('|')
                    .append(rule.getMode()).append('|').append(rule.getAlertType()).append('|')
                    .append(rule.getPriority()).append('|').append(rule.getCooldownMillis());
        }
        return output.toString();
    }
    private String escape(String value) { return value.replace("|", "\\|").replace("\n", " "); }
}