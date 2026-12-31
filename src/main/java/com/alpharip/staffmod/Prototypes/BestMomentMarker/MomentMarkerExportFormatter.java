package com.alpharip.staffmod.Prototypes.BestMomentMarker;

/** Exports marker data as escaped tab-separated text without file or network I/O. */
public final class MomentMarkerExportFormatter {
    public String format(MomentMarkerSnapshot snapshot) {
        StringBuilder output = new StringBuilder("id\ttimestamp\tlabel\n");
        if (snapshot == null) {
            return output.toString();
        }

        for (MomentMarkerEntry entry : snapshot.getEntries()) {
            output.append(entry.getId())
                    .append('\t')
                    .append(entry.getTimestamp())
                    .append('\t')
                    .append(escape(entry.getLabel()))
                    .append('\n');
        }
        return output.toString();
    }

    private String escape(String value) {
        return value.replace("\\", "\\\\")
                .replace("\t", "\\t")
                .replace("\r", "\\r")
                .replace("\n", "\\n");
    }
}
