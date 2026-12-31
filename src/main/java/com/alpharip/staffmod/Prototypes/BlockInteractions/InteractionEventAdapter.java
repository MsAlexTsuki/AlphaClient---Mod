package com.alpharip.staffmod.prototypes.blockinteractions;

/** Converts a neutral event DTO into the internal interaction context. */
public final class InteractionEventAdapter {
    public InteractionContext adapt(InteractionEventData data) {
        if (data == null
                || blank(data.id)
                || blank(data.actorId)
                || blank(data.world)
                || blank(data.blockId)
                || data.timestamp < 0L
                || data.action == null) {
            return null;
        }

        InteractionActor actor = new InteractionActor(
                data.actorId,
                data.actorName,
                data.groups);
        InteractionTarget target = new InteractionTarget(
                data.world,
                data.dimension,
                data.blockId,
                data.x,
                data.y,
                data.z,
                data.ownerId,
                data.regionId);

        return new InteractionContext(
                data.id,
                data.timestamp,
                actor,
                target,
                data.action);
    }

    private boolean blank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
