package com.alpharip.staffmod.SafeLogoutAdvisor;
public final class SafeLogoutConfig {
    private boolean enabled = true;
    private long combatTagDurationMillis = 15000L;
    private double enemyWarningRadius = 12.0D;

    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
    public long getCombatTagDurationMillis() { return combatTagDurationMillis; }
    public void setCombatTagDurationMillis(long value) {
        if (value < 0L || value > 300000L) throw new IllegalArgumentException("Combat tag duration must be 0..300000 ms");
        combatTagDurationMillis = value;
    }
    public double getEnemyWarningRadius() { return enemyWarningRadius; }
    public void setEnemyWarningRadius(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value) || value < 0.0D || value > 128.0D)
            throw new IllegalArgumentException("Enemy radius must be 0..128 blocks");
        enemyWarningRadius = value;
    }
}
