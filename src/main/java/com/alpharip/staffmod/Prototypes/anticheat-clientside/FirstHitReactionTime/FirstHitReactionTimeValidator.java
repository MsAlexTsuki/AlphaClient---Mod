package com.alpharip.staffmod.prototypes.anticheatclientside.firsthitreactiontime;

import java.util.ArrayList;
import java.util.List;

/** Validates only state consistency; it does not judge whether a reaction is human or suspicious. */
public final class FirstHitReactionTimeValidator {
    public FirstHitReactionTimeValidation validate(FirstHitReactionTimeSnapshot snapshot) {
        List<String> issues = new ArrayList<String>();
        if (snapshot == null) {
            issues.add("First-hit observation snapshot is missing.");
        } else {
            long start = snapshot.getObservationStartMillis();
            long reaction = snapshot.getFirstHitReactionMillis();
            if (start < -1L) issues.add("Observation start uses an invalid negative sentinel.");
            if (reaction < -1L) issues.add("Reaction duration uses an invalid negative sentinel.");
            if (start < 0L && reaction >= 0L) {
                issues.add("A recorded first hit exists without an active observation.");
            }
        }
        return new FirstHitReactionTimeValidation(issues);
    }
}
