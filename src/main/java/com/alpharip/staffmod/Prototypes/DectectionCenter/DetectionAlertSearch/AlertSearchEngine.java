package com.alpharip.staffmod.detectioncenter.alertsearch;
/** Feature-specific domain algorithms for DetectionAlertSearch: kind and text filtering. */
public final class AlertSearchEngine {
 public java.util.List<AlertSearchRecord> search(java.util.List<AlertSearchRecord> input,String query,String exactKind){
 java.util.List<AlertSearchRecord> out=new java.util.ArrayList<AlertSearchRecord>();String q=query==null?"":query.toLowerCase(java.util.Locale.ROOT);
 if(input!=null)for(AlertSearchRecord r:input)if(r!=null&&(exactKind==null||exactKind.equalsIgnoreCase(r.getKind()))&&(q.isEmpty()||r.getPayload().toLowerCase(java.util.Locale.ROOT).contains(q)))out.add(r);
 return java.util.Collections.unmodifiableList(out);
}
}