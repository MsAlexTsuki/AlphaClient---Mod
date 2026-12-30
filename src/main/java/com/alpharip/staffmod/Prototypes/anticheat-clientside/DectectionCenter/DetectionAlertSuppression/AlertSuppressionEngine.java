package com.alpharip.staffmod.detectioncenter.alertsuppression;
/** Feature-specific domain algorithms for DetectionAlertSuppression: time-bounded suppression evaluation. */
public final class AlertSuppressionEngine {
 public boolean isActive(long suppressedAtMillis,long nowMillis,long durationMillis){
 if(durationMillis<0L)throw new IllegalArgumentException("durationMillis cannot be negative");
 if(nowMillis< suppressedAtMillis)return false;
 return nowMillis-suppressedAtMillis<durationMillis;
}
}