package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPacketAnalyzer;
/** Analysis limits only; does not change the original unbounded collector. */
public final class MovementPacketSettings {
 private final int maximumSamples; private final boolean requireMonotonicTimestamps;
 public MovementPacketSettings(){this(10000,false);}
 public MovementPacketSettings(int maximumSamples,boolean requireMonotonicTimestamps){this.maximumSamples=maximumSamples;this.requireMonotonicTimestamps=requireMonotonicTimestamps;}
 public int getMaximumSamples(){return maximumSamples;}
 public boolean isMonotonicTimestampRequired(){return requireMonotonicTimestamps;}
}