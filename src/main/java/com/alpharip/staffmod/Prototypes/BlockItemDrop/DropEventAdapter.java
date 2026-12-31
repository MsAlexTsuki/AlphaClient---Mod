package com.alpharip.staffmod.prototypes.blockitemdrop;

public final class DropEventAdapter {
    public DropContext adapt(DropEventData event) {
        if (!hasText(event == null ? null : event.id)
                || !hasText(event == null ? null : event.actorId)
                || !hasText(event == null ? null : event.itemId)
                || event.amount <= 0
                || event.action == null) {
            return null;
        }

        DropActor actor = new DropActor(
                event.actorId,
                event.actorName,
                event.groups,
                event.mode);
        DropItem item = new DropItem(
                event.itemId,
                event.itemName,
                event.category,
                event.amount,
                event.metadata);
        DropLocation location = new DropLocation(
                event.world,
                event.dimension,
                event.x,
                event.y,
                event.z,
                event.region);

        return new DropContext(
                event.id,
                event.timestamp,
                actor,
                item,
                location,
                event.action,
                event.cause);
    }

    private boolean hasText(String value) {
        return value != null && !value.trim().isEmpty();
    }
}
