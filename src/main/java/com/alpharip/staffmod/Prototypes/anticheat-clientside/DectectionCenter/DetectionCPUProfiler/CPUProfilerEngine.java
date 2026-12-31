package com.alpharip.staffmod.detectioncenter.cpuprofiler;
/** Feature-specific domain algorithms for DetectionCPUProfiler: average and peak CPU summaries. */
public final class CPUProfilerEngine {
 public static final class CpuSummary {public final int samples;public final double average,peak;private CpuSummary(int n,double a,double p){samples=n;average=a;peak=p;}}
public CpuSummary summarize(java.util.List<Double> samples){
 int n=0;double sum=0,peak=Double.NEGATIVE_INFINITY;if(samples!=null)for(Double d:samples)if(d!=null&&!Double.isNaN(d)&&!Double.isInfinite(d)){n++;sum+=d;peak=Math.max(peak,d);}
 return new CpuSummary(n,n==0?0D:sum/n,n==0?0D:peak);
}
}