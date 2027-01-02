package com.alpharip.staffmod.chatwordfilter;

import java.util.List;

/** Produces an escaped tab-separated representation without performing I/O. */
public final class WordFilterExportFormatter {
    public String format(List<WordFilterRule> rules) {
        StringBuilder out = new StringBuilder("id\\tterm\\tcategory\\tmode\\taction\\tpriority\\tenabled\\n");
        if (rules == null) {
            return out.toString();
        }
        for (WordFilterRule rule : rules) {
            out.append(escape(rule.getId())).append('\t')
                .append(escape(rule.getTerm())).append('\t')
                .append(rule.getCategory()).append('\t')
                .append(rule.getMode()).append('\t')
                .append(rule.getAction()).append('\t')
                .append(rule.getPriority()).append('\t')
                .append(rule.isEnabled()).append('\n');
        }
        return out.toString();
    }

    private String escape(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("\\", "\\\\")
            .replace("\t", "\\t")
            .replace("\n", "\\n");
    }
}