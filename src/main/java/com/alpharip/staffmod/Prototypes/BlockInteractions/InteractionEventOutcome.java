package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionEventOutcome {
    private final boolean cancel;
    private final InteractionResult result;
    public InteractionEventOutcome(InteractionResult r) {
        result=r;
        cancel=r!=null&&!r.isAllowed();
    }
    public boolean shouldCancelVanilla() {
        return cancel;
    }
    public InteractionResult getResult() {
        return result;
    }
}
