package com.alpharip.staffmod.prototypes.blockitemuse;

/** Converts a neutral event DTO into a validated internal context. */
public final class UseEventAdapter {
    public UseContext adapt(UseEventData data) {
        if (data == null || blank(data.id) || blank(data.actor) || blank(data.item)
                || data.amount < 1 || data.time < 0L || data.action == null) {
            return null;
        }

        try {
            UseActor actor = new UseActor(data.actor, data.name, data.groups, data.mode);
            UseItem item = new UseItem(data.item, data.itemName, data.category, data.amount,
                    data.metadata, data.durability, data.damaged, data.effect);
            UseTarget target = new UseTarget(data.targetType, data.target, data.world,
                    data.dimension, data.region, data.x, data.y, data.z);
            UseContext context = new UseContext(data.id, data.time, actor, item, target,
                    data.action, data.hand, data.phase);
            return context.isValid() ? context : null;
        } catch (IllegalArgumentException invalidEvent) {
            return null;
        }
    }

    private boolean blank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
