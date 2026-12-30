package com.alpharip.staffmod.detectioncenter.eventdeduplicator;
/** Feature-specific domain algorithms for DetectionEventDeduplicator: stable normalized event fingerprints. */
public final class EventDeduplicatorEngine {
 public String fingerprint(String eventType,String payload){
 String type=eventType==null?"":eventType.trim().toLowerCase(java.util.Locale.ROOT);String body=payload==null?"":payload.trim().replaceAll("\\s+"," ").toLowerCase(java.util.Locale.ROOT);
 return Integer.toHexString((type+"|"+body).hashCode());
}
}