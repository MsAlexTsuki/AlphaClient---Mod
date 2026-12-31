package com.alpharip.staffmod.detectioncenter.eventcapture;
/** Feature-specific domain algorithms for DetectionEventCapture: include/exclude capture filtering. */
public final class EventCaptureEngine {
 public boolean accepts(String eventType,java.util.Set<String> included,java.util.Set<String> excluded){
 if(eventType==null)return false;String key=eventType.trim().toLowerCase(java.util.Locale.ROOT);
 if(excluded!=null)for(String x:excluded)if(x!=null&&key.equals(x.trim().toLowerCase(java.util.Locale.ROOT)))return false;
 if(included==null||included.isEmpty())return true;for(String x:included)if(x!=null&&key.equals(x.trim().toLowerCase(java.util.Locale.ROOT)))return true;return false;
}
}