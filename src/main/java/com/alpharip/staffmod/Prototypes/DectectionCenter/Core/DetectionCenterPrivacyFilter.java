package com.alpharip.staffmod.detectioncenter.core;
public final class DetectionCenterPrivacyFilter {
 public String filter(String value){if(value==null)return null;return value.replaceAll("(?i)(token|password|secret|authorization)=\\S+","$1=[REDACTED]");}
}