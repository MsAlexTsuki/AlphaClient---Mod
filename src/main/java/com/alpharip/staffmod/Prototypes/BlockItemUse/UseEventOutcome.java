package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseEventOutcome {
    private final UseResult result;
    public UseEventOutcome(UseResult r) {
        result=r;
    }
    public boolean shouldCancelVanilla() {
        return result!=null&&!result.isAllowed();
    }
    public UseResult getResult() {
        return result;
    }
}
