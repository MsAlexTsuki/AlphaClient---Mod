package com.alpharip.staffmod.detectioncenter.eventprofiler;
/** Feature-specific domain algorithms for DetectionEventProfiler: events-per-second calculation. */
public final class EventProfilerEngine {
 public double eventsPerSecond(java.util.List<EventProfilerRecord> records){
 if(records==null||records.size()<2)return records==null||records.isEmpty()?0D:1D;
 long first=Long.MAX_VALUE,last=Long.MIN_VALUE;for(EventProfilerRecord r:records)if(r!=null){first=Math.min(first,r.getTimestampMillis());last=Math.max(last,r.getTimestampMillis());}
 long span=last-first;return span<=0L?0D:(double)records.size()*1000D/(double)span;
}
}