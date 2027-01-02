package com.alpharip.staffmod.chattriage;
public final class TriageSettings {
    private final boolean enabled, collapseKills, multiMatch;
    private final int maxMessageLength, defaultLaneCapacity, killWindowMillis, maxKillEntries;
    public TriageSettings(boolean enabled,boolean collapseKills,boolean multiMatch,int maxMessageLength,
    int defaultLaneCapacity,int killWindowMillis,int maxKillEntries) {
        if(maxMessageLength<1||defaultLaneCapacity<1||killWindowMillis<0||maxKillEntries<1)
        throw new IllegalArgumentException("Triage limits must be positive (kill window may be zero)");
        this.enabled=enabled;
        this.collapseKills=collapseKills;
        this.multiMatch=multiMatch;
        this.maxMessageLength=maxMessageLength;
        this.defaultLaneCapacity=defaultLaneCapacity;
        this.killWindowMillis=killWindowMillis;
        this.maxKillEntries=maxKillEntries;
    }
    public static TriageSettings defaults() {
        return new TriageSettings(true,true,false,12000,500,2500,100);
    }
    public boolean isEnabled() {
        return enabled;
    }
    public boolean isCollapseKills() {
        return collapseKills;
    }
    public boolean isMultiMatch() {
        return multiMatch;
    }
    public int getMaxMessageLength() {
        return maxMessageLength;
    }
    public int getDefaultLaneCapacity() {
        return defaultLaneCapacity;
    }
    public int getKillWindowMillis() {
        return killWindowMillis;
    }
    public int getMaxKillEntries() {
        return maxKillEntries;
    }
}
