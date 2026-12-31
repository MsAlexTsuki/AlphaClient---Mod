package com.alpharip.staffmod.Prototypes.BedwarsOverlay;

/** Immutable point-in-time match data; -1 means an unknown bed count. */
public final class BedwarsOverlaySnapshot {
    private final boolean enabled;
    private final BedwarsOverlayMatchStatus status;
    private final int ownBeds;
    private final int enemyBeds;
    private final int kills;
    private final int finalKills;
    private final String teamStatus;
    private final long startedAt;
    private final long capturedAt;
    private final long revision;

    public BedwarsOverlaySnapshot(
            boolean enabled,
            BedwarsOverlayMatchStatus status,
            int ownBeds,
            int enemyBeds,
            int kills,
            int finalKills,
            String teamStatus,
            long startedAt,
            long capturedAt,
            long revision) {
        this.enabled = enabled;
        this.status = status == null ? BedwarsOverlayMatchStatus.UNKNOWN : status;
        this.ownBeds = ownBeds;
        this.enemyBeds = enemyBeds;
        this.kills = kills;
        this.finalKills = finalKills;
        this.teamStatus = teamStatus == null || teamStatus.trim().isEmpty()
                ? "Unknown"
                : teamStatus.trim();
        this.startedAt = startedAt;
        this.capturedAt = capturedAt;
        this.revision = revision;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public BedwarsOverlayMatchStatus getStatus() {
        return status;
    }

    public int getOwnBeds() {
        return ownBeds;
    }

    public int getEnemyBeds() {
        return enemyBeds;
    }

    public int getKills() {
        return kills;
    }

    public int getFinalKills() {
        return finalKills;
    }

    public String getTeamStatus() {
        return teamStatus;
    }

    public long getStartedAt() {
        return startedAt;
    }

    public long getCapturedAt() {
        return capturedAt;
    }

    public long getRevision() {
        return revision;
    }

    public long getElapsedSeconds(long now) {
        return startedAt <= 0L ? 0L : Math.max(0L, (now - startedAt) / 1000L);
    }
}
