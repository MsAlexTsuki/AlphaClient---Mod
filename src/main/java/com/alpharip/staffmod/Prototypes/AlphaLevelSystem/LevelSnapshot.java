package com.alpharip.staffmod.alphalevelsystem;

/** Immutable calculated level and progress view for an Alpha account. */
public final class LevelSnapshot {
    private final String accountId;
    private final int level;
    private final long xpIntoLevel;
    private final long xpForNextLevel;
    private final long totalXp;
    private final boolean maxLevel;

    public LevelSnapshot(String accountId, int level, long xpIntoLevel, long xpForNextLevel, long totalXp, boolean maxLevel) {
        this.accountId = accountId;
        this.level = level;
        this.xpIntoLevel = xpIntoLevel;
        this.xpForNextLevel = xpForNextLevel;
        this.totalXp = totalXp;
        this.maxLevel = maxLevel;
    }

    public String getAccountId() { return accountId; }
    public int getLevel() { return level; }
    public long getXpIntoLevel() { return xpIntoLevel; }
    public long getXpForNextLevel() { return xpForNextLevel; }
    public long getTotalXp() { return totalXp; }
    public boolean isMaxLevel() { return maxLevel; }
    public int getProgressPercent() {
        if (maxLevel || xpForNextLevel <= 0L) return 100;
        return (int) Math.min(100L, xpIntoLevel * 100L / xpForNextLevel);
    }
}
