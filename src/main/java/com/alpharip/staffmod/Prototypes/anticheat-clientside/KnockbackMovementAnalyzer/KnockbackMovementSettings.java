package com.alpharip.staffmod.staffops.ideas;

/** Analysis-only limits; does not change original recording behavior. */
public final class KnockbackMovementSettings {private final int maximumSamples;public KnockbackMovementSettings(){this(10000);}public KnockbackMovementSettings(int maximumSamples){this.maximumSamples=maximumSamples;}public int getMaximumSamples(){return maximumSamples;}}
