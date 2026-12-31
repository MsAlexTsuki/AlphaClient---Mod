package com.alpharip.staffmod.prototypes.blockitemuse;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Retains audit entries at or after a supplied timestamp cutoff. */
public final class UseAuditRetention {
    public List<UseAuditEntry> retain(List<UseAuditEntry> entries, long cutoff) {
        List<UseAuditEntry> retained = new ArrayList<UseAuditEntry>();
        if (entries != null) {
            for (UseAuditEntry entry : entries) {
                if (entry != null && entry.getTime() >= cutoff) {
                    retained.add(entry);
                }
            }
        }
        return Collections.unmodifiableList(retained);
    }
}
