package com.alpharip.staffmod.prototypes.blockplacing;
/** Exposes the policy result and future event-cancellation recommendation. */
public final class PlacementEventOutcome  {
    private final PlacementContext context;
    private final PlacementResult result;
    public PlacementEventOutcome(PlacementContext c,PlacementResult r) {
        context=c;
        result=r;

    }
    public PlacementContext getContext() {
        return context;

    }
    public PlacementResult getResult() {
        return result;

    }
    public boolean shouldCancel() {
        return result.getDecision()==PlacementDecision.DENY;

    }

}
