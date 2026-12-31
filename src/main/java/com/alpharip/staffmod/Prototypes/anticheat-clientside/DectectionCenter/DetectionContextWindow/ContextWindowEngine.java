package com.alpharip.staffmod.detectioncenter.contextwindow;
/** Feature-specific domain algorithms for DetectionContextWindow: time filtering and latest-N context selection. */
public final class ContextWindowEngine {
 public java.util.List<ContextWindowRecord> latest(java.util.List<ContextWindowRecord> input,int maximum,long sinceMillis){
 java.util.List<ContextWindowRecord> sorted=new java.util.ArrayList<ContextWindowRecord>();if(input!=null)for(ContextWindowRecord r:input)if(r!=null&&r.getTimestampMillis()>=sinceMillis)sorted.add(r);
 java.util.Collections.sort(sorted,new java.util.Comparator<ContextWindowRecord>(){public int compare(ContextWindowRecord a,ContextWindowRecord b){return Long.compare(a.getTimestampMillis(),b.getTimestampMillis());}});
 int start=Math.max(0,sorted.size()-Math.max(0,maximum));return java.util.Collections.unmodifiableList(new java.util.ArrayList<ContextWindowRecord>(sorted.subList(start,sorted.size())));
}
}