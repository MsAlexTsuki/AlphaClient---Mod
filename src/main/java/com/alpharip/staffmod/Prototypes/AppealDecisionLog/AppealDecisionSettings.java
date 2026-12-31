package com.alpharip.staffmod.Prototypes.AppealDecisionLog;
public final class AppealDecisionSettings {
    private boolean enabled=true;
    private int maxRationaleLength=4000;
    private int maxSearchResults=500;
    public synchronized boolean isEnabled(){return enabled;}
    public synchronized void setEnabled(boolean enabled){this.enabled=enabled;}
    public synchronized int getMaxRationaleLength(){return maxRationaleLength;}
    public synchronized void setMaxRationaleLength(int value){if(value<1||value>16000)throw new IllegalArgumentException("Rationale limit must be between 1 and 16000");maxRationaleLength=value;}
    public synchronized int getMaxSearchResults(){return maxSearchResults;}
    public synchronized void setMaxSearchResults(int value){if(value<1||value>5000)throw new IllegalArgumentException("Search limit must be between 1 and 5000");maxSearchResults=value;}
}
