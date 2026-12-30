package com.alpharip.staffmod.Prototypes.BackgroundFPSLimit;
public final class FpsTimingSample {
 private final long elapsedNanos,remainingDelayNanos; private final int targetFps;
 public FpsTimingSample(long elapsed,long remaining,int fps){elapsedNanos=Math.max(0L,elapsed);remainingDelayNanos=Math.max(0L,remaining);targetFps=fps;}
 public long getElapsedNanos(){return elapsedNanos;} public long getRemainingDelayNanos(){return remainingDelayNanos;} public int getTargetFps(){return targetFps;}
}