package com.alpharip.staffmod.detectioncenter.alertcenter;
/** Feature-specific domain algorithms for DetectionAlertCenter: severity filtering and counts by level. */
public final class AlertCenterEngine {
 public java.util.List<AlertCenterRecord> atOrAbove(java.util.List<AlertCenterRecord> input,String minimumLevel){
 java.util.List<AlertCenterRecord> out=new java.util.ArrayList<AlertCenterRecord>();int min=rank(minimumLevel);
 if(input!=null)for(AlertCenterRecord r:input)if(r!=null&&rank(r.getKind())>=min)out.add(r);
 return java.util.Collections.unmodifiableList(out);
}
public java.util.Map<String,Integer> countsByLevel(java.util.List<AlertCenterRecord> input){
 java.util.Map<String,Integer> out=new java.util.LinkedHashMap<String,Integer>();if(input!=null)for(AlertCenterRecord r:input)if(r!=null){Integer n=out.get(r.getKind());out.put(r.getKind(),n==null?1:n+1);}return java.util.Collections.unmodifiableMap(out);
}
private int rank(String level){if(level==null)return -1;String s=level.trim().toUpperCase(java.util.Locale.ROOT);if("CRITICAL".equals(s))return 4;if("HIGH".equals(s))return 3;if("MEDIUM".equals(s))return 2;if("LOW".equals(s))return 1;if("INFO".equals(s))return 0;return -1;}
}