package com.alpharip.staffmod.staffops.ideas;
/** Analysis-only settings; does not limit the original recorder. */
public final class LadderMovementSettings {private final int maximumSamples;public LadderMovementSettings(){this(10000);}public LadderMovementSettings(int n){maximumSamples=n;}public int getMaximumSamples(){return maximumSamples;}}