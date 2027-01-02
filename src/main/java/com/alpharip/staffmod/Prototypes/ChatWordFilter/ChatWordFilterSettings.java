package com.alpharip.staffmod.chatwordfilter;

public final class ChatWordFilterSettings {
    private final boolean enabled;
    private final int maxRules, maxInputLength, maxRecords;
    public ChatWordFilterSettings(boolean enabled, int maxRules, int maxInputLength, int maxRecords) {
        this.enabled=enabled; this.maxRules=maxRules; this.maxInputLength=maxInputLength; this.maxRecords=maxRecords;
    }
    public static ChatWordFilterSettings defaults() { return new ChatWordFilterSettings(true, 500, 12000, 1000); }
    public boolean isEnabled(){return enabled;} public int getMaxRules(){return maxRules;}
    public int getMaxInputLength(){return maxInputLength;} public int getMaxRecords(){return maxRecords;}
}