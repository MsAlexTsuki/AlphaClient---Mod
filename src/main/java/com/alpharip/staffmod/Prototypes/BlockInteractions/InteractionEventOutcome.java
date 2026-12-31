package com.alpharip.staffmod.prototypes.blockinteractions;

/** Neutral event outcome indicating whether a future adapter should cancel vanilla handling. */
public final class InteractionEventOutcome {
    private final boolean cancel;
    private final InteractionResult result;

    public InteractionEventOutcome(InteractionResult result) {
        this.result = result;
        cancel = result != null && !result.isAllowed();
    }

    public boolean shouldCancelVanilla() {
        return cancel;
    }

    public InteractionResult getResult() {
        return result;
    }
}
