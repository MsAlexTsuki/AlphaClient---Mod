package com.alpharip.staffmod.detectioncenter.alertrouting;
/** Feature-specific domain algorithms for DetectionAlertRouting: case-insensitive destination resolution. */
public final class AlertRoutingEngine {
 public String resolve(String level,java.util.Map<String,String> routes,String fallback){
 if(level!=null&&routes!=null){for(java.util.Map.Entry<String,String> e:routes.entrySet())if(e.getKey()!=null&&e.getKey().equalsIgnoreCase(level.trim()))return e.getValue();}
 return fallback;
}
}