package com.alpharip.staffmod.aimsequenceanalyzer;
/** Locale-neutral compact summary formatter. */
public final class AimSequenceFormatter {
 private AimSequenceFormatter(){}
 public static String format(AimSequenceAnalysisResult r){if(r==null)return "Aim sequence: no result";AimSequenceStatistics s=r.getStatistics();return "Aim sequence: count="+s.getCount()+", mean="+s.getMean()+", min="+s.getMin()+", max="+s.getMax()+", trend="+r.getTrend();}
}