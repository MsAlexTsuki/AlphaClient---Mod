package com.alpharip.staffmod.staffops.ideas;
/** Readable summary; does not create an automatic cheat verdict. */
public final class TargetAcquisitionAnalyzerReportFormatter {
    public String format(TargetAcquisitionAnalyzerSnapshot s) {
        if(s==null)return "TargetAcquisitionAnalyzer: no snapshot.";
        return "TargetAcquisitionAnalyzer summary\nEntries: "+s.getCount()+"\nCaptured: "+s.getCapturedAtMillis()+"\nCaller-supplied data only.";
    }
}
