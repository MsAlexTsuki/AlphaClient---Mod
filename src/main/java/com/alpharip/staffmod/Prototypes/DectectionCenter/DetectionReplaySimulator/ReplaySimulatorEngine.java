package com.alpharip.staffmod.detectioncenter.replaysimulator;
/** Feature-specific domain algorithms for DetectionReplaySimulator: linear interpolation across replay samples. */
public final class ReplaySimulatorEngine {
 public double interpolate(java.util.List<Double> samples,double position){
 if(samples==null||samples.isEmpty())return 0D;if(position<=0D)return samples.get(0);if(position>=samples.size()-1)return samples.get(samples.size()-1);
 int left=(int)Math.floor(position);double fraction=position-left;return samples.get(left)+(samples.get(left+1)-samples.get(left))*fraction;
}
}