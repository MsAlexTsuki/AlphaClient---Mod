package com.alpharip.staffmod.armortinting;
public final class ArmorTintSettings {
 private boolean enabled=true;private String activeProfileId="default";
 public synchronized boolean isEnabled(){return enabled;}public synchronized void setEnabled(boolean v){enabled=v;}
 public synchronized String getActiveProfileId(){return activeProfileId;}public synchronized void setActiveProfileId(String v){if(v==null||v.trim().isEmpty())throw new IllegalArgumentException("Profile ID is required.");activeProfileId=v.trim();}
}