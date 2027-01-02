package com.alpharip.staffmod.chattimerhud;
/** Immutable display filter; null source/name fragments mean no restriction. */
public final class ChatTimerHudFilter {
    private final String nameContains;
    private final String sourceContains;
    private final boolean includePaused;
    private final boolean includeRunning;
    public ChatTimerHudFilter(String nameContains, String sourceContains,
            boolean includePaused, boolean includeRunning) {
        this.nameContains = nameContains;
        this.sourceContains = sourceContains;
        this.includePaused = includePaused;
        this.includeRunning = includeRunning;
    }
    public static ChatTimerHudFilter all() {
        return new ChatTimerHudFilter(null, null, true, true);
    }
    public String getNameContains() { return nameContains; }
    public String getSourceContains() { return sourceContains; }
    public boolean isIncludePaused() { return includePaused; }
    public boolean isIncludeRunning() { return includeRunning; }
}
