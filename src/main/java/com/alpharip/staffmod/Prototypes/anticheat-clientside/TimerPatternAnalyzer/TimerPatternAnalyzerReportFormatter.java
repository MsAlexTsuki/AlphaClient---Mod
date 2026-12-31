package com.alpharip.staffmod.staffops.ideas;
/** Plain-text diagnostics; no automatic cheat verdict. */
public final class TimerPatternAnalyzerReportFormatter {
    public String format(TimerPatternAnalyzerSnapshot s) {
        if(s==null)return "TimerPatternAnalyzer: no snapshot.";
        return "TimerPatternAnalyzer summary\nRecords: "+s.getCount()+"\nCaptured: "+s.getCapturedAtMillis()+"\nCaller-supplied data only.";
    }
}
