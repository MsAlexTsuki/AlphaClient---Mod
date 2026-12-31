package com.alpharip.staffmod.staffops.ideas;

/** Analysis-only limits; these settings do not restrict the original collector. */
public final class JumpAnalysisSettings {
 private final int maximumJumps;public JumpAnalysisSettings(){this(10000);}public JumpAnalysisSettings(int maximumJumps){this.maximumJumps=maximumJumps;}public int getMaximumJumps(){return maximumJumps;}
}
