package com.alpharip.staffmod.clickdistributionanalyzer;

/** One observation outside the 1.5-IQR fences. */
public final class DistributionOutlier {private final int sourceIndex;private final double value;private final boolean below;public DistributionOutlier(int i,double v,boolean b){sourceIndex=i;value=v;below=b;}public int getSourceIndex(){return sourceIndex;}public double getValue(){return value;}public boolean isBelowLowerFence(){return below;}}
