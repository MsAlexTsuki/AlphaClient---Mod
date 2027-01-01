package com.alpharip.staffmod.prototypes.breakglass;

import java.util.List;

/** Append-only audit storage contract. */
public interface BreakGlassAuditStore {
    void append(BreakGlassAuditEntry entry);
    List<BreakGlassAuditEntry> snapshot();
}
