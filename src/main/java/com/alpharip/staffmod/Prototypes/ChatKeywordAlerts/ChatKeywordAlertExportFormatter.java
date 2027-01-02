package com.alpharip.staffmod.chatkeywordalerts;

import java.util.List;

/** Produces a stable pipe-delimited rule representation for manual copy or storage. */
public final class ChatKeywordAlertExportFormatter {
    public String format(List<ChatKeywordRule> rules) {
        if (rules == null || rules.isEmpty()) return "";
        StringBuilder output = new StringBuilder();
        for (ChatKeywordRule rule : rules) {
            if (rule == null) continue;
            if (output.length() > 0) output.append('\n');
            output.append(escape(rule.getId())).append('|')
                    .append(escape(rule.getKeyword())).append('|')
                    .append(rule.getMatchMode()).append('|')
                    .append(rule.isCaseSensitive());
        }
        return output.toString();
    }

    private String escape(String value) {
        return value.replace("\\", "\\\\").replace("|", "\\|")
                .replace("\r", "\\r").replace("\n", "\\n");
    }
}