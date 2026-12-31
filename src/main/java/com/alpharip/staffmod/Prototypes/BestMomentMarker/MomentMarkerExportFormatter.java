package com.alpharip.staffmod.Prototypes.BestMomentMarker;
/** Exports marker data as escaped tab-separated text without file or network I/O. */
public final class MomentMarkerExportFormatter {
    public String format(MomentMarkerSnapshot snapshot) {
        StringBuilder out=new StringBuilder("id\ttimestamp\tlabel\n");
        if(snapshot==null)return out.toString();
        for(MomentMarkerEntry e:snapshot.getEntries())out.append(e.getId()).append('\t').append(e.getTimestamp()).append('\t').append(escape(e.getLabel())).append('\n');
        return out.toString();
    }
    private String escape(String s) {
        return s.replace("\\", "\\\\").replace("\t", "\\t").replace("\r", "\\r").replace("\n", "\\n");
    }
}
