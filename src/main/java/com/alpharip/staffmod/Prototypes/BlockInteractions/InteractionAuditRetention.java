package com.alpharip.staffmod.prototypes.blockinteractions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Returns the newest-first prefix of an audit history within a positive limit. */
public final class InteractionAuditRetention {
    public List<InteractionAuditEntry> retain(
            List<InteractionAuditEntry> source,
            int maximumEntries) {
        if (maximumEntries < 1) {
            throw new IllegalArgumentException("Maximum audit entries must be positive.");
        }

        List<InteractionAuditEntry> retained =
                new ArrayList<InteractionAuditEntry>();
        if (source != null) {
            for (InteractionAuditEntry entry : source) {
                if (retained.size() >= maximumEntries) {
                    break;
                }
                if (entry != null) {
                    retained.add(entry);
                }
            }
        }
        return Collections.unmodifiableList(retained);
    }
}
