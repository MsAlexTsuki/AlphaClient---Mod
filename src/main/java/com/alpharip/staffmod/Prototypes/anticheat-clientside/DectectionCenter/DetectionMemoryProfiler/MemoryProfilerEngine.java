package com.alpharip.staffmod.detectioncenter.memoryprofiler;
/** Feature-specific domain algorithms for DetectionMemoryProfiler: average and peak memory summaries. */
public final class MemoryProfilerEngine {
 public static final class MemorySummary {public final int samples;public final long peakBytes;public final double averageBytes;private MemorySummary(int n,long p,double a){samples=n;peakBytes=p;averageBytes=a;}}
public MemorySummary summarize(java.util.List<Long> samples){int n=0;long peak=0;double sum=0;if(samples!=null)for(Long v:samples)if(v!=null&&v>=0L){n++;peak=Math.max(peak,v);sum+=v;}return new MemorySummary(n,peak,n==0?0D:sum/n);}
}