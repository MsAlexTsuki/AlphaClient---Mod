package com.alpharip.staffmod.detectioncenter.eventaggregator;
/** Feature-specific domain algorithms for DetectionEventAggregator: per-kind event counts. */
public final class EventAggregatorEngine {
 public java.util.Map<String,Long> countByKind(java.util.List<EventAggregatorRecord> records){
 java.util.Map<String,Long> counts=new java.util.LinkedHashMap<String,Long>();if(records!=null)for(EventAggregatorRecord r:records)if(r!=null){Long n=counts.get(r.getKind());counts.put(r.getKind(),n==null?1L:n+1L);}return java.util.Collections.unmodifiableMap(counts);
}
}