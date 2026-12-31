package com.alpharip.staffmod.prototypes.blockplacing;
/** Immutable context/result pair for audit history. */
public final class PlacementAuditEntry  {
    private final PlacementContext context;
    private final PlacementResult result;
    public PlacementAuditEntry(PlacementContext c,PlacementResult r) {
        context=c;
        result=r;

    }
    public PlacementContext getContext() {
        return context;

    }
    public PlacementResult getResult() {
        return result;

    }

}
