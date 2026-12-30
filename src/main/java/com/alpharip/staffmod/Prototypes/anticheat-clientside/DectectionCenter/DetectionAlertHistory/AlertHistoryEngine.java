package com.alpharip.staffmod.detectioncenter.alerthistory;
/** Feature-specific domain algorithms for DetectionAlertHistory: time-window retention filtering. */
public final class AlertHistoryEngine {
 public java.util.List<AlertHistoryRecord> retainSince(java.util.List<AlertHistoryRecord> input,long nowMillis,long retentionMillis){
 java.util.List<AlertHistoryRecord> out=new java.util.ArrayList<AlertHistoryRecord>();if(retentionMillis<0L)throw new IllegalArgumentException("retentionMillis cannot be negative");
 long cutoff=nowMillis<retentionMillis?0L:nowMillis-retentionMillis;
 if(input!=null)for(AlertHistoryRecord r:input)if(r!=null&&r.getTimestampMillis()>=cutoff&&r.getTimestampMillis()<=nowMillis)out.add(r);
 return java.util.Collections.unmodifiableList(out);
}
}