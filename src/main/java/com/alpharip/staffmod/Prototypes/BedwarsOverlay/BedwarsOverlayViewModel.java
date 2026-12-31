package com.alpharip.staffmod.Prototypes.BedwarsOverlay;
/** Renderer-neutral text and visibility values. */
public final class BedwarsOverlayViewModel {
    private final boolean visible;
    private final String status, time, ownBeds, enemyBeds, kills, finalKills, team;
    private final long revision;
    public BedwarsOverlayViewModel(boolean v, String s, String t, String ob, String eb, String k, String fk, String team, long r) {
        visible=v;
        status=s;
        time=t;
        ownBeds=ob;
        enemyBeds=eb;
        kills=k;
        finalKills=fk;
        this.team=team;
        revision=r;
    }
    public boolean isVisible() {
        return visible;
    }
    public String getStatus() {
        return status;
    }
    public String getTime() {
        return time;
    }
    public String getOwnBeds() {
        return ownBeds;
    }
    public String getEnemyBeds() {
        return enemyBeds;
    }
    public String getKills() {
        return kills;
    }
    public String getFinalKills() {
        return finalKills;
    }
    public String getTeam() {
        return team;
    }
    public long getRevision() {
        return revision;
    }
}
