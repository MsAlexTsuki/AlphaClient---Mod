package com.alpharip.staffmod.detectioncenter.thresholdsimulator;
/** Feature-specific domain algorithms for DetectionThresholdSimulator: candidate threshold sweep. */
public final class ThresholdSimulatorEngine {
 public java.util.Map<Double,Integer> sweep(java.util.List<Double> scores,java.util.List<Double> thresholds){
 java.util.Map<Double,Integer> out=new java.util.LinkedHashMap<Double,Integer>();if(thresholds==null)return java.util.Collections.unmodifiableMap(out);
 for(Double t:thresholds)if(t!=null&&!Double.isNaN(t)&&!Double.isInfinite(t)){int pass=0;if(scores!=null)for(Double s:scores)if(s!=null&&!Double.isNaN(s)&&!Double.isInfinite(s)&&s>=t)pass++;out.put(t,pass);}
 return java.util.Collections.unmodifiableMap(out);
}
}