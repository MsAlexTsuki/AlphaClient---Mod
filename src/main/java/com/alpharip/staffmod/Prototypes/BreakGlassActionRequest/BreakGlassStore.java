package com.alpharip.staffmod.prototypes.breakglass;

import java.util.List;

/** Request persistence contract; save operations must be atomic for one request ID. */
public interface BreakGlassStore {
    BreakGlassRequestRecord findById(String requestId);
    void insert(BreakGlassRequestRecord request);
    void update(BreakGlassRequestRecord request);
    List<BreakGlassRequestRecord> snapshot();
}
