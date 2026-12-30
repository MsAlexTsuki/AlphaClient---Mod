package com.alpharip.staffmod.Prototypes.anticheat_clientside.PingAwareDetection;
public final class PingOutlier {private final int index;private final double value,threshold;public PingOutlier(int i,double v,double t){index=i;value=v;threshold=t;}public int getIndex(){return index;}public double getValue(){return value;}public double getThreshold(){return threshold;}}
