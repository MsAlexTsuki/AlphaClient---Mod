package com.alpharip.staffmod.detectioncenter.debugtimeline;
/** Feature-specific domain algorithms for DetectionDebugTimeline: diagnostic gap detection. */
public final class DebugTimelineEngine {
 public java.util.List<Long> findGaps(java.util.List<DebugTimelineRecord> input,long minimumGapMillis){
 java.util.List<DebugTimelineRecord> sorted=new java.util.ArrayList<DebugTimelineRecord>();if(input!=null)for(DebugTimelineRecord r:input)if(r!=null)sorted.add(r);
 java.util.Collections.sort(sorted,new java.util.Comparator<DebugTimelineRecord>(){public int compare(DebugTimelineRecord a,DebugTimelineRecord b){return Long.compare(a.getTimestampMillis(),b.getTimestampMillis());}});
 java.util.List<Long> gaps=new java.util.ArrayList<Long>();for(int i=1;i<sorted.size();i++){long d=sorted.get(i).getTimestampMillis()-sorted.get(i-1).getTimestampMillis();if(d>=minimumGapMillis)gaps.add(d);}return java.util.Collections.unmodifiableList(gaps);
}
}