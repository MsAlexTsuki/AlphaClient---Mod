package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionOwnershipPolicy {
    public boolean isOwner(InteractionActor a, InteractionTarget t) {
        return a!=null&&t!=null&&t.getOwnerId()!=null&&t.getOwnerId().equals(a.getId());
    }
}
