package com.alpharip.staffmod.prototypes.blockitemuse;

/** Neutral event result indicating whether a future adapter should cancel vanilla handling. */
public final class UseEventOutcome {
    private final UseResult result;

    public UseEventOutcome(UseResult result) {
        this.result = result;
    }

    public boolean shouldCancelVanilla() {
        return result != null && !result.isAllowed();
    }

    public UseResult getResult() {
        return result;
    }
}
