package com.alpharip.staffmod.Prototypes.BedwarsOverlay;
/** Plain-text diagnostics for manual inspection. */
public final class BedwarsOverlayReportFormatter {
    public String format(BedwarsOverlaySnapshot snapshot, long nowMillis) {
        if (snapshot == null) return "BedWars Overlay: no snapshot available.";
        StringBuilder out = new StringBuilder("BedWars Overlay Snapshot\n");
        out.append("Enabled: ").append(snapshot.isEnabled()).append('\n');
        out.append("Status: ").append(snapshot.getStatus()).append('\n');
        out.append("Own beds: ").append(count(snapshot.getOwnBeds())).append('\n');
        out.append("Enemy beds: ").append(count(snapshot.getEnemyBeds())).append('\n');
        out.append("Kills: ").append(snapshot.getKills()).append('\n');
        out.append("Final kills: ").append(snapshot.getFinalKills()).append('\n');
        out.append("Team status: ").append(snapshot.getTeamStatus()).append('\n');
        out.append("Elapsed seconds: ").append(snapshot.getElapsedSeconds(nowMillis)).append('\n');
        out.append("Revision: ").append(snapshot.getRevision()).append('\n');
        out.append("Source: caller-supplied; automatic match detection is not connected.");
        return out.toString();
    }
    private String count(int value) {
        return value < 0 ? "Unknown" : String.valueOf(value);
    }
}
