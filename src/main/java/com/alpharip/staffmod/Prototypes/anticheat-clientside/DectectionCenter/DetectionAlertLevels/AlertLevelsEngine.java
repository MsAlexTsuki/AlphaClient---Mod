package com.alpharip.staffmod.detectioncenter.alertlevels;
/** Feature-specific domain algorithms for DetectionAlertLevels: numeric score-to-severity resolution. */
public final class AlertLevelsEngine {
 public DetectionAlertLevels fromScore(double score){
 if(Double.isNaN(score)||Double.isInfinite(score))throw new IllegalArgumentException("score must be finite");
 if(score>=90D)return DetectionAlertLevels.CRITICAL;if(score>=70D)return DetectionAlertLevels.HIGH;if(score>=40D)return DetectionAlertLevels.MEDIUM;if(score>0D)return DetectionAlertLevels.LOW;return DetectionAlertLevels.INFO;
}
}