package com.alpharip.staffmod.prototypes.blockinteractions;

/** Immutable normalized facts for one block interaction. */
public final class InteractionContext {
    private final String eventId;
    private final long timestamp;
    private final InteractionActor actor;
    private final InteractionTarget target;
    private final InteractionAction action;

    public InteractionContext(
            String eventId,
            long timestamp,
            InteractionActor actor,
            InteractionTarget target,
            InteractionAction action) {
        this.eventId = eventId == null ? "" : eventId.trim();
        this.timestamp = timestamp;
        this.actor = actor;
        this.target = target;
        this.action = action;
    }

    public String getEventId() {
        return eventId;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public InteractionActor getActor() {
        return actor;
    }

    public InteractionTarget getTarget() {
        return target;
    }

    public InteractionAction getAction() {
        return action;
    }

    public boolean isValid() {
        return !eventId.isEmpty()
                && timestamp >= 0L
                && actor != null
                && !actor.getId().isEmpty()
                && target != null
                && !target.getWorld().isEmpty()
                && !target.getBlockId().isEmpty()
                && action != null;
    }
}
