package com.alpharip.staffmod.staffops.ideas;

/** Analysis-only limits; does not change the original collector. */
public final class KnockbackAnalysisSettings {private final int maximumResponses;public KnockbackAnalysisSettings(){this(10000);}public KnockbackAnalysisSettings(int maximumResponses){this.maximumResponses=maximumResponses;}public int getMaximumResponses(){return maximumResponses;}}
