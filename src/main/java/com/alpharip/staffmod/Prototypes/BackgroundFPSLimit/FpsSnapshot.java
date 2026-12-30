package com.alpharip.staffmod.Prototypes.BackgroundFPSLimit;
public final class FpsSnapshot {
 private final FpsWindowState state;private final FpsPolicyResult policy;private final FpsPolicyStatistics metrics;
 public FpsSnapshot(FpsWindowState s,FpsPolicyResult p,FpsPolicyStatistics m){state=s;policy=p;metrics=m;}
 public FpsWindowState getState(){return state;}public FpsPolicyResult getPolicy(){return policy;}public FpsPolicyStatistics getMetrics(){return metrics;}
}