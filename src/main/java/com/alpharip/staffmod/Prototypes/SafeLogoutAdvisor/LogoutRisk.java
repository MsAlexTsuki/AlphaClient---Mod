package com.alpharip.staffmod.SafeLogoutAdvisor;
public final class LogoutRisk {
    private final LogoutRiskType type;
    private final String description;
    private final long remainingMillis;

    public LogoutRisk(LogoutRiskType type, String description, long remainingMillis) {
        if (type == null) throw new IllegalArgumentException("type");
        this.type = type;
        this.description = description == null ? "" : description;
        this.remainingMillis = Math.max(0L, remainingMillis);
    }
    public LogoutRiskType getType() { return type; }
    public String getDescription() { return description; }
    public long getRemainingMillis() { return remainingMillis; }
}
