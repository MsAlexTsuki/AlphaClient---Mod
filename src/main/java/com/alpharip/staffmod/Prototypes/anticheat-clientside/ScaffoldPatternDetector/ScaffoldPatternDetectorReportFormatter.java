package com.alpharip.staffmod.staffops.ideas;
/** Plain-text review output; never a cheat verdict. */
public final class ScaffoldPatternDetectorReportFormatter {
    public String format(ScaffoldPatternDetectorSnapshot s) {
        if(s==null)return "ScaffoldPatternDetector: no snapshot.";
        return "ScaffoldPatternDetector review summary\nSamples: "+s.getSampleCount()+"\nCaptured: "+s.getCapturedAtMillis()+"\nManual review required; no verdict generated.";
    }
}
