package com.alpharip.staffmod.chatevidencesnippetcutter;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/** Formats snippets as readable plain text; it does not write files or send data. */
public final class EvidenceSnippetExportFormatter {
    public String format(EvidenceSnippet snippet, boolean includeTimestamps,
            boolean includeSourceLabels) {
        if (snippet == null) throw new IllegalArgumentException("snippet cannot be null");
        StringBuilder output = new StringBuilder();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS",
                Locale.ROOT);
        for (EvidenceLine line : snippet.getLines()) {
            if (output.length() > 0) output.append('\n');
            if (includeTimestamps) {
                output.append('[').append(dateFormat.format(
                        new Date(line.getTimestampMillis()))).append("] ");
            }
            if (includeSourceLabels && !line.getSourceLabel().isEmpty()) {
                output.append('[').append(line.getSourceLabel()).append("] ");
            }
            output.append(line.getText());
        }
        return output.toString();
    }
}
