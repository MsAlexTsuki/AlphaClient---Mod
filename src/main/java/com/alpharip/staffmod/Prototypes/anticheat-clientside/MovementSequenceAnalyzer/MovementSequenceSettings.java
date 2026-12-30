package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementSequenceAnalyzer;
/** Analysis-only controls; they do not cap the original collector. */
public final class MovementSequenceSettings {
 private final int maximumSamples;private final boolean includePercentiles;
 public MovementSequenceSettings(){this(10000,true);}
 public MovementSequenceSettings(int maximumSamples,boolean includePercentiles){this.maximumSamples=maximumSamples;this.includePercentiles=includePercentiles;}
 public int getMaximumSamples(){return maximumSamples;}public boolean isIncludePercentiles(){return includePercentiles;}
}