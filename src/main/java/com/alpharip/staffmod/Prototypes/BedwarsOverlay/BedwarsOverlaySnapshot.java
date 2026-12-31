package com.alpharip.staffmod.Prototypes.BedwarsOverlay;
/** Immutable point-in-time match data; -1 means an unknown bed count. */
public final class BedwarsOverlaySnapshot {
    private final boolean enabled;
    private final BedwarsOverlayMatchStatus status;
    private final int ownBeds, enemyBeds, kills, finalKills;
    private final String teamStatus;
    private final long startedAt, capturedAt, revision;
    public BedwarsOverlaySnapshot(boolean e, BedwarsOverlayMatchStatus s, int ob, int eb, int k, int fk, String ts, long start, long capture, long rev) {
        enabled=e;
        status=s==null?BedwarsOverlayMatchStatus.UNKNOWN:s;
        ownBeds=ob;
        enemyBeds=eb;
        kills=k;
        finalKills=fk;
        teamStatus=ts==null||ts.trim().isEmpty()?"Unknown":ts.trim();
        startedAt=start;
        capturedAt=capture;
        revision=rev;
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
        return startedAt<=0?0:Math.max(0, (now-startedAt)/1000);
    }
}
