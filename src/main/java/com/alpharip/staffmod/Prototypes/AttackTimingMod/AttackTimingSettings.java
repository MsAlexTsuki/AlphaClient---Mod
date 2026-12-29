package com.alpharip.staffmod.attacktimingmod;

/** Local HUD presentation and bounded-history settings. */
public final class AttackTimingSettings {
    private final boolean enabled;
    private final int x;
    private final int y;
    private final int readyColor;
    private final int swingingColor;
    private final int historyLimit;

    public AttackTimingSettings(boolean enabled, int x, int y, int readyColor,
                                int swingingColor, int historyLimit) {
        if (historyLimit < 1 || historyLimit > 10000) {
            throw new IllegalArgumentException("History limit must be between 1 and 10000.");
        }
        this.enabled = enabled;
        this.x = x;
        this.y = y;
        this.readyColor = readyColor;
        this.swingingColor = swingingColor;
        this.historyLimit = historyLimit;
    }

    public static AttackTimingSettings defaults() {
        return new AttackTimingSettings(true, 6, 18, 0xFF9CE2AC, 0xFFFFD866, 256);
    }

    public boolean isEnabled() { return enabled; }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getReadyColor() { return readyColor; }
    public int getSwingingColor() { return swingingColor; }
    public int getHistoryLimit() { return historyLimit; }
}
