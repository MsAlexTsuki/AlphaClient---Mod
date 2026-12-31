package com.alpharip.staffmod.staffops.ideas;
public final class MovementSettings {
 private final int maximumSamples;private final boolean requireMonotonicTimestamps;
 public MovementSettings(){this(10000,false);}public MovementSettings(int maximumSamples,boolean requireMonotonicTimestamps){this.maximumSamples=maximumSamples;this.requireMonotonicTimestamps=requireMonotonicTimestamps;}
 public int getMaximumSamples(){return maximumSamples;}public boolean isMonotonicTimestampRequired(){return requireMonotonicTimestamps;}
}