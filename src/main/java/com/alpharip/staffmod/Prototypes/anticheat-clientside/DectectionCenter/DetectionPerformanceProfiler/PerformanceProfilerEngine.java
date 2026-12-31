package com.alpharip.staffmod.detectioncenter.performanceprofiler;
/** Feature-specific domain algorithms for DetectionPerformanceProfiler: slowest-operation ranking. */
public final class PerformanceProfilerEngine {
 public java.util.List<String> slowest(java.util.Map<String,Long> durations,int limit){
 java.util.List<java.util.Map.Entry<String,Long>> entries=new java.util.ArrayList<java.util.Map.Entry<String,Long>>();if(durations!=null)entries.addAll(durations.entrySet());
 java.util.Collections.sort(entries,new java.util.Comparator<java.util.Map.Entry<String,Long>>(){public int compare(java.util.Map.Entry<String,Long>a,java.util.Map.Entry<String,Long>b){return Long.compare(b.getValue(),a.getValue());}});
 java.util.List<String> out=new java.util.ArrayList<String>();for(int i=0;i<Math.min(Math.max(0,limit),entries.size());i++)out.add(entries.get(i).getKey());return java.util.Collections.unmodifiableList(out);
}
}