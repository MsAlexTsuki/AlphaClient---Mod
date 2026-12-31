package com.alpharip.staffmod.Prototypes.BedwarsOverlay;
/** Immutable display options for the future HUD. */
public final class BedwarsOverlayConfig {
    private final boolean enabled, time, beds, kills, team;
    public BedwarsOverlayConfig(boolean enabled, boolean time, boolean beds, boolean kills, boolean team) {
        this.enabled=enabled;
        this.time=time;
        this.beds=beds;
        this.kills=kills;
        this.team=team;
    }
    public static BedwarsOverlayConfig defaults() {
        return new BedwarsOverlayConfig(true, true, true, true, true);
    }
    public boolean isEnabled() {
        return enabled;
    }
    public boolean showsTime() {
        return time;
    }
    public boolean showsBeds() {
        return beds;
    }
    public boolean showsKills() {
        return kills;
    }
    public boolean showsTeam() {
        return team;
    }
}
