package com.alpharip.staffmod.Prototypes.BackgroundFPSLimit;
public final class FpsPolicyStatistics {
 private final long evaluations,backgroundSelections,foregroundSelections,unknownStates;
 public FpsPolicyStatistics(long a,long b,long c,long d){evaluations=a;backgroundSelections=b;foregroundSelections=c;unknownStates=d;}
 public long getEvaluations(){return evaluations;}public long getBackgroundSelections(){return backgroundSelections;}public long getForegroundSelections(){return foregroundSelections;}public long getUnknownStates(){return unknownStates;}
}