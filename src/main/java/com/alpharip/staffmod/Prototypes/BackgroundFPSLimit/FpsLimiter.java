package com.alpharip.staffmod.Prototypes.BackgroundFPSLimit;
/** Calculates a frame interval; an external render-loop adapter must enforce it. */
public final class FpsLimiter {
 public long getTargetFrameIntervalNanos(int fps){if(fps<1||fps>240)throw new IllegalArgumentException("FPS must be between 1 and 240");return 1000000000L/fps;}
 public long getRemainingDelayNanos(int fps,long elapsedNanos){long remaining=getTargetFrameIntervalNanos(fps)-Math.max(0L,elapsedNanos);return Math.max(0L,remaining);}
}