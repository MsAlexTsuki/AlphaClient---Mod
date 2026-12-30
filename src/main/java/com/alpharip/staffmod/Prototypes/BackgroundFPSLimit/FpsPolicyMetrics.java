package com.alpharip.staffmod.Prototypes.BackgroundFPSLimit;
/** Synchronized counters for policy selections; not measured renderer FPS. */
public final class FpsPolicyMetrics {
 private long evaluations,background,foreground,unknown;
 public synchronized void record(FpsLimitDecision d){evaluations++;if(d==FpsLimitDecision.BACKGROUND_CAP)background++;else if(d==FpsLimitDecision.FOREGROUND_CAP||d==FpsLimitDecision.DISABLED)foreground++;else unknown++;}
 public synchronized FpsPolicyStatistics snapshot(){return new FpsPolicyStatistics(evaluations,background,foreground,unknown);}
}