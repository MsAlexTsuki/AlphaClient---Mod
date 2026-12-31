package com.alpharip.staffmod.detectioncenter.timeline;
/** Feature-specific domain algorithms for DetectionTimeline: timestamp-range selection and ordering. */
public final class TimelineEngine {
 public java.util.List<TimelineRecord> between(java.util.List<TimelineRecord> input,long fromMillis,long toMillis){
 java.util.List<TimelineRecord> out=new java.util.ArrayList<TimelineRecord>();if(fromMillis>toMillis)throw new IllegalArgumentException("fromMillis must not exceed toMillis");
 if(input!=null)for(TimelineRecord r:input)if(r!=null&&r.getTimestampMillis()>=fromMillis&&r.getTimestampMillis()<=toMillis)out.add(r);
 java.util.Collections.sort(out,new java.util.Comparator<TimelineRecord>(){public int compare(TimelineRecord a,TimelineRecord b){return Long.compare(a.getTimestampMillis(),b.getTimestampMillis());}});return java.util.Collections.unmodifiableList(out);
}
}