package com.alpharip.staffmod.detectioncenter.alertescalation;
/** Feature-specific domain algorithms for DetectionAlertEscalation: ordered escalation threshold resolution. */
public final class AlertEscalationEngine {
 public String resolveLevel(int occurrences,int lowAt,int mediumAt,int highAt,int criticalAt){
 if(occurrences<0||lowAt<1||mediumAt<lowAt||highAt<mediumAt||criticalAt<highAt)throw new IllegalArgumentException("Escalation thresholds must be positive and ordered");
 if(occurrences>=criticalAt)return "CRITICAL";if(occurrences>=highAt)return "HIGH";if(occurrences>=mediumAt)return "MEDIUM";if(occurrences>=lowAt)return "LOW";return "INFO";
}
public int nextLevel(int current,int maximum){return Math.max(0,Math.min(maximum,current+1));}
}