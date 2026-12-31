package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropEventOutcome {
    private final DropResult result;
    public DropEventOutcome(DropResult r) {
        result=r;
    }
    public boolean shouldCancelVanilla() {
        return result!=null&&!result.isAllowed();
    }
    public DropResult getResult() {
        return result;
    }
}
