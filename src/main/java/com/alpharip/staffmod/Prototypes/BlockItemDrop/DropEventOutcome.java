package com.alpharip.staffmod.prototypes.blockitemdrop;

/** Neutral event result indicating whether a future adapter should cancel vanilla handling. */
public final class DropEventOutcome {
    private final DropResult result;

    public DropEventOutcome(DropResult result) {
        this.result = result;
    }

    public boolean shouldCancelVanilla() {
        return result != null && !result.isAllowed();
    }

    public DropResult getResult() {
        return result;
    }
}
