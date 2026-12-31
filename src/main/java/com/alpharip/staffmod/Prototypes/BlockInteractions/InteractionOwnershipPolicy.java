package com.alpharip.staffmod.prototypes.blockinteractions;

/** Evaluates ownership only from explicitly supplied actor and target metadata. */
public final class InteractionOwnershipPolicy {
    public boolean isOwner(InteractionActor actor, InteractionTarget target) {
        return actor != null
                && target != null
                && target.getOwnerId() != null
                && target.getOwnerId().equals(actor.getId());
    }
}
