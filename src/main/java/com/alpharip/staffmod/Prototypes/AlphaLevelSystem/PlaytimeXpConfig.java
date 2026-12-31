package com.alpharip.staffmod.alphalevelsystem;

/** Playtime conversion settings. No XP rate is selected by this prototype. */
public final class PlaytimeXpConfig {
    private final long secondsPerAward;
    private final long xpPerAward;

    public PlaytimeXpConfig(long secondsPerAward, long xpPerAward) {
        if (secondsPerAward <= 0L || xpPerAward <= 0L) throw new IllegalArgumentException("Playtime interval and XP must be positive");
        this.secondsPerAward = secondsPerAward;
        this.xpPerAward = xpPerAward;
    }

    public long getSecondsPerAward() { return secondsPerAward; }
    public long getXpPerAward() { return xpPerAward; }
}
