package com.alpharip.staffmod.prototypes.anticheatclientside.hitaccuracypercentage;

import java.util.ArrayList;
import java.util.List;

/** Checks counter consistency without assigning a legitimate/suspicious threshold. */
public final class HitAccuracyValidator {
    public HitAccuracyValidation validate(HitAccuracySnapshot snapshot) {
        List<String> issues = new ArrayList<String>();
        if (snapshot == null) {
            issues.add("Hit-accuracy snapshot is missing.");
            return new HitAccuracyValidation(issues);
        }
        if (snapshot.getAttempts() < 0L) {
            issues.add("Attempt counter is negative.");
        }
        if (snapshot.getHits() < 0L) {
            issues.add("Successful-hit counter is negative.");
        }
        if (snapshot.getHits() > snapshot.getAttempts()) {
            issues.add("Successful-hit counter exceeds attempt counter.");
        }
        return new HitAccuracyValidation(issues);
    }
}
