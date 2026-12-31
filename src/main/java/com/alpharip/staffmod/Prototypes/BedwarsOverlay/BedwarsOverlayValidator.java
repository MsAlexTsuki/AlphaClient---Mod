package com.alpharip.staffmod.Prototypes.BedwarsOverlay;

import java.util.ArrayList;
import java.util.List;

/** Validates the structural invariants of a BedWars overlay snapshot. */
public final class BedwarsOverlayValidator {
    public BedwarsOverlayValidation validate(BedwarsOverlaySnapshot snapshot) {
        List<BedwarsOverlayIssue> issues = new ArrayList<BedwarsOverlayIssue>();
        if (snapshot == null) {
            issues.add(new BedwarsOverlayIssue(
                    "SNAPSHOT_REQUIRED",
                    "Snapshot is required."));
            return new BedwarsOverlayValidation(issues);
        }

        checkBedCount("OWN_BEDS", snapshot.getOwnBeds(), issues);
        checkBedCount("ENEMY_BEDS", snapshot.getEnemyBeds(), issues);

        if (snapshot.getKills() < 0) {
            issues.add(new BedwarsOverlayIssue(
                    "NEGATIVE_KILLS",
                    "Kill count cannot be negative."));
        }
        if (snapshot.getFinalKills() < 0) {
            issues.add(new BedwarsOverlayIssue(
                    "NEGATIVE_FINAL_KILLS",
                    "Final-kill count cannot be negative."));
        }
        if (snapshot.getFinalKills() > snapshot.getKills()) {
            issues.add(new BedwarsOverlayIssue(
                    "FINAL_KILLS_EXCEED_KILLS",
                    "Final kills cannot exceed total kills."));
        }
        if (snapshot.getStartedAt() < 0L || snapshot.getCapturedAt() < 0L) {
            issues.add(new BedwarsOverlayIssue(
                    "NEGATIVE_TIMESTAMP",
                    "Timestamps cannot be negative."));
        }
        if (snapshot.getRevision() < 0L) {
            issues.add(new BedwarsOverlayIssue(
                    "NEGATIVE_REVISION",
                    "Revision cannot be negative."));
        }

        return new BedwarsOverlayValidation(issues);
    }

    private void checkBedCount(
            String code,
            int value,
            List<BedwarsOverlayIssue> issues) {
        if (value < -1 || value > 1000) {
            issues.add(new BedwarsOverlayIssue(
                    code + "_OUT_OF_RANGE",
                    code + " must be -1 or between 0 and 1000."));
        }
    }
}
