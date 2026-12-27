package com.alpharip.staffmod.Prototypes.AppealHeadsUpAlert;
public final class AppealAlertSettings {
 private final boolean enabled; private final int maxAlerts,maxSummaryLength;
 public AppealAlertSettings(boolean enabled,int maxAlerts,int maxSummaryLength){if(maxAlerts<1||maxSummaryLength<1)throw new IllegalArgumentException("limits must be positive");this.enabled=enabled;this.maxAlerts=maxAlerts;this.maxSummaryLength=maxSummaryLength;}
 public static AppealAlertSettings defaults(){return new AppealAlertSettings(true,500,500);}
 public boolean isEnabled(){return enabled;} public int getMaxAlerts(){return maxAlerts;} public int getMaxSummaryLength(){return maxSummaryLength;}
}
