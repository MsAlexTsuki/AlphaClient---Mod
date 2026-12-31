package com.alpharip.staffmod.staffops.ideas;
/** Plain-text review output; never a cheat verdict. */
public final class BehaviorSimilarityEngineReportFormatter {
    public String format(BehaviorSimilarityEngineSnapshot s) {
        if(s==null)return "BehaviorSimilarityEngine: no snapshot.";
        return "BehaviorSimilarityEngine review summary\nSamples: "+s.getSampleCount()+"\nCaptured: "+s.getCapturedAtMillis()+"\nManual review required; no verdict generated.";
    }
}
