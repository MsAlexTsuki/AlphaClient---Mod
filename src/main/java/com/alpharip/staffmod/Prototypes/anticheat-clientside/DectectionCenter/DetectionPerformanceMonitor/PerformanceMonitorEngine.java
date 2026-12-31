package com.alpharip.staffmod.detectioncenter.performancemonitor;
/** Feature-specific domain algorithms for DetectionPerformanceMonitor: duration percentile and budget checks. */
public final class PerformanceMonitorEngine {
 public long percentile(java.util.List<Long> durations,double percentile){
 if(percentile<0D||percentile>1D)throw new IllegalArgumentException("percentile must be between 0 and 1");java.util.List<Long> v=new java.util.ArrayList<Long>();if(durations!=null)for(Long d:durations)if(d!=null&&d>=0L)v.add(d);if(v.isEmpty())return 0L;java.util.Collections.sort(v);return v.get(Math.max(0,(int)Math.ceil(percentile*v.size())-1));
}
public boolean exceedsBudget(long durationNanos,long budgetNanos){return durationNanos>=0L&&budgetNanos>=0L&&durationNanos>budgetNanos;}
}